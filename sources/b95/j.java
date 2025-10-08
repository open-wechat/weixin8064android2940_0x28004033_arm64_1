package b95;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public final class j implements Closeable {

    /* renamed from: d */
    public final x f13607d;

    /* renamed from: e */
    public final c95.c f13608e;

    /* renamed from: f */
    public final x0 f13609f;

    /* renamed from: g */
    public final h95.h f13610g;

    /* renamed from: h */
    public final di5.q f13611h;

    /* renamed from: i */
    public final x0 f13612i;

    /* renamed from: m */
    public final SparseArray f13613m;

    /* renamed from: n */
    public final SparseArray f13614n;

    /* renamed from: o */
    public final ConcurrentHashMap f13615o;

    public j(x hwCodecManager, c95.c engineOp, x0 glScope, h95.h handlerDispatcher, di5.q decodeTextureInfoGetter) {
        kotlin.jvm.internal.o.g(hwCodecManager, "hwCodecManager");
        kotlin.jvm.internal.o.g(engineOp, "engineOp");
        kotlin.jvm.internal.o.g(glScope, "glScope");
        kotlin.jvm.internal.o.g(handlerDispatcher, "handlerDispatcher");
        kotlin.jvm.internal.o.g(decodeTextureInfoGetter, "decodeTextureInfoGetter");
        this.f13607d = hwCodecManager;
        this.f13608e = engineOp;
        this.f13609f = glScope;
        this.f13610g = handlerDispatcher;
        this.f13611h = decodeTextureInfoGetter;
        this.f13612i = y0.a(((b3) r3.a(null, 1, null)).plus(handlerDispatcher));
        this.f13613m = new SparseArray();
        this.f13614n = new SparseArray();
        this.f13615o = new ConcurrentHashMap();
    }

    public final void a(short s16, int i16) {
        m2.s("MicroMsg.ILinkVoIP.DecoderManager", "closeCodec() called with: targetCodec = " + ((int) s16) + ", codecFlag = " + i16, null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(6);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN).clear();
        byteBufferAllocateDirect.putShort((short) i16).putShort(s16).putShort((short) 0);
        this.f13608e.b(39, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(c95.a r17) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b95.j.b(c95.a):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SparseArray sparseArray = this.f13613m;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            sparseArray.keyAt(i16);
            ((c) sparseArray.valueAt(i16)).a();
        }
        sparseArray.clear();
    }
}
