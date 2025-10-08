package com.tencent.mm.vfs;

import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class u4 extends m0 implements Handler.Callback {

    /* renamed from: e */
    public final q2 f199885e;

    /* renamed from: f */
    public final List f199886f;

    /* renamed from: g */
    public final long f199887g;

    /* renamed from: h */
    public final long f199888h;

    /* renamed from: i */
    public final long f199889i;

    /* renamed from: m */
    public final boolean f199890m;

    /* renamed from: n */
    public final Object f199891n;

    /* renamed from: o */
    public HashMap f199892o;

    /* renamed from: p */
    public final Handler f199893p;

    /* renamed from: q */
    public final /* synthetic */ QuotaFileSystem f199894q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(QuotaFileSystem quotaFileSystem, q2 q2Var, long j16, long j17, long j18, boolean z16, Map map) {
        super(quotaFileSystem, map);
        this.f199894q = quotaFileSystem;
        this.f199891n = new Object();
        this.f199885e = q2Var;
        this.f199886f = Collections.singletonList(q2Var);
        this.f199887g = j16;
        this.f199888h = j17;
        this.f199889i = j18;
        this.f199890m = z16;
        if (z16) {
            this.f199892o = new HashMap();
            this.f199893p = new Handler(a3.f199467a.f199510r.getLooper(), this);
        } else {
            this.f199892o = null;
            this.f199893p = null;
        }
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199886f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199885e;
    }

    public final void L(String str, boolean z16) {
        boolean zIsEmpty;
        if (this.f199890m) {
            if (z16) {
                synchronized (this.f199891n) {
                    this.f199892o.remove(str);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f199891n) {
                zIsEmpty = this.f199892o.isEmpty();
                this.f199892o.put(str, Long.valueOf(jCurrentTimeMillis));
            }
            if (zIsEmpty) {
                this.f199893p.sendMessageDelayed(Message.obtain(), 60000L);
            }
        }
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public InputStream a(String str) {
        InputStream inputStreamA = this.f199885e.a(str);
        L(str, false);
        return inputStreamA;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) {
        OutputStream outputStreamC = this.f199885e.c(str, z16);
        L(str, true);
        return outputStreamC;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) obj;
        if (!this.f199885e.equals(u4Var.f199885e)) {
            return false;
        }
        QuotaFileSystem quotaFileSystem = u4Var.f199894q;
        if (this.f199887g != quotaFileSystem.f199427f) {
            return false;
        }
        if (this.f199888h == quotaFileSystem.f199428g) {
            return this.f199890m == quotaFileSystem.f199430i;
        }
        return false;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) {
        WritableByteChannel writableByteChannelH = this.f199885e.h(str, z16);
        L(str, true);
        return writableByteChannelH;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        HashMap map;
        synchronized (this.f199891n) {
            if (this.f199892o.isEmpty()) {
                map = null;
            } else {
                map = this.f199892o;
                this.f199892o = new HashMap();
            }
        }
        if (map == null) {
            return true;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f199885e.o((String) entry.getKey(), ((Long) entry.getValue()).longValue());
        }
        map.size();
        return true;
    }

    public int hashCode() {
        int iHashCode = u4.class.hashCode();
        Object[] objArr = {this.f199885e, Long.valueOf(this.f199887g), Long.valueOf(this.f199888h), Boolean.valueOf(this.f199890m)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:347:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x034e  */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r23) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.u4.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "quota(" + e8.f(this.f199887g) + " / " + e8.f(this.f199888h) + ") <- " + this.f199885e;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) {
        ReadableByteChannel readableByteChannelU = this.f199885e.u(str);
        L(str, false);
        return readableByteChannelU;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) {
        ParcelFileDescriptor parcelFileDescriptorW = this.f199885e.w(str, str2);
        L(str, str2.contains("w"));
        return parcelFileDescriptorW;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199894q;
    }
}
