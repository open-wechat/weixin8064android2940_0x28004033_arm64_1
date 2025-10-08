package cb4;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f21801a;

    /* renamed from: b, reason: collision with root package name */
    public int f21802b;

    /* renamed from: c, reason: collision with root package name */
    public final b[] f21803c;

    /* renamed from: d, reason: collision with root package name */
    public final ReentrantLock f21804d;

    /* renamed from: e, reason: collision with root package name */
    public final Condition f21805e;

    /* renamed from: f, reason: collision with root package name */
    public final Condition f21806f;

    /* renamed from: g, reason: collision with root package name */
    public int f21807g;

    /* renamed from: h, reason: collision with root package name */
    public int f21808h;

    /* renamed from: i, reason: collision with root package name */
    public int f21809i;

    /* renamed from: j, reason: collision with root package name */
    public int f21810j;

    public c(int i16, int i17, String tag) {
        o.g(tag, "tag");
        this.f21801a = i16;
        this.f21802b = i17;
        b[] bVarArr = new b[i16];
        for (int i18 = 0; i18 < i16; i18++) {
            bVarArr[i18] = null;
        }
        this.f21803c = bVarArr;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f21804d = reentrantLock;
        this.f21805e = reentrantLock.newCondition();
        this.f21806f = reentrantLock.newCondition();
        if (this.f21801a != 0) {
            return;
        }
        throw new IllegalArgumentException("Invalid count " + this.f21801a);
    }

    public final int a(long j16) {
        ReentrantLock reentrantLock = this.f21804d;
        reentrantLock.lock();
        try {
            if (this.f21808h == this.f21809i && j16 > 0 && !this.f21805e.await(j16, TimeUnit.MICROSECONDS)) {
                reentrantLock.unlock();
                return -1;
            }
            int i16 = this.f21809i;
            this.f21809i = i16 + 1;
            return i16 % this.f21801a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int b(long j16) {
        ReentrantLock reentrantLock = this.f21804d;
        reentrantLock.lock();
        try {
            int i16 = this.f21807g - this.f21810j;
            int i17 = this.f21801a;
            if (i16 >= i17 && j16 > 0 && !this.f21806f.await(j16, TimeUnit.MICROSECONDS)) {
                reentrantLock.unlock();
                return -1;
            }
            int i18 = this.f21807g;
            this.f21807g = i18 + 1;
            return i18 % i17;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final b c(int i16) {
        b[] bVarArr = this.f21803c;
        ReentrantLock reentrantLock = this.f21804d;
        reentrantLock.lock();
        try {
            b bVar = bVarArr[i16];
            if (bVar == null) {
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(this.f21802b).order(ByteOrder.nativeOrder());
                o.f(byteBufferOrder, "order(...)");
                bVar = new b(bufferInfo, byteBufferOrder);
                bVarArr[i16] = bVar;
            }
            return bVar;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.f21804d;
        reentrantLock.lock();
        try {
            this.f21810j++;
            this.f21806f.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    public String toString() {
        return "[" + this.f21810j + ", " + this.f21809i + "; " + this.f21808h + ", " + this.f21807g + "] " + (this.f21807g - this.f21810j);
    }
}
