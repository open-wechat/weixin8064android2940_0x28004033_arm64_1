package com.tencent.mm.vfs;

import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class t extends p1 implements Handler.Callback {

    /* renamed from: i */
    public final Object f199861i;

    /* renamed from: m */
    public HashMap f199862m;

    /* renamed from: n */
    public final Handler f199863n;

    /* renamed from: o */
    public final /* synthetic */ CleanExpireFileSystem f199864o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(CleanExpireFileSystem cleanExpireFileSystem, q2 q2Var, Map map) {
        super(cleanExpireFileSystem, q2Var, cleanExpireFileSystem.f199382i, map);
        this.f199864o = cleanExpireFileSystem;
        this.f199861i = new Object();
        if (cleanExpireFileSystem.f199383m) {
            this.f199862m = new HashMap();
            this.f199863n = new Handler(a3.f199467a.f199510r.getLooper(), this);
        } else {
            this.f199862m = null;
            this.f199863n = null;
        }
    }

    public final void L(String str, boolean z16) {
        boolean zIsEmpty;
        if (this.f199864o.f199383m) {
            if (z16) {
                synchronized (this.f199861i) {
                    this.f199862m.remove(str);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f199861i) {
                zIsEmpty = this.f199862m.isEmpty();
                this.f199862m.put(str, Long.valueOf(jCurrentTimeMillis));
            }
            if (zIsEmpty) {
                this.f199863n.sendMessageDelayed(Message.obtain(), 60000L);
            }
        }
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public InputStream a(String str) {
        InputStream inputStreamA = this.f199806e.a(str);
        L(str, false);
        return inputStreamA;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) {
        OutputStream outputStreamC = this.f199806e.c(str, z16);
        L(str, true);
        return outputStreamC;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) {
        WritableByteChannel writableByteChannelH = this.f199806e.h(str, z16);
        L(str, true);
        return writableByteChannelH;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        HashMap map;
        synchronized (this.f199861i) {
            if (this.f199862m.isEmpty()) {
                map = null;
            } else {
                map = this.f199862m;
                this.f199862m = new HashMap();
            }
        }
        if (map == null) {
            return true;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f199806e.o((String) entry.getKey(), ((Long) entry.getValue()).longValue());
        }
        map.size();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0732 A[LOOP:3: B:419:0x072c->B:421:0x0732, LOOP_END] */
    @Override // com.tencent.mm.vfs.p1, com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r72) {
        /*
            Method dump skipped, instructions count: 1856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.t.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) {
        ReadableByteChannel readableByteChannelU = this.f199806e.u(str);
        L(str, false);
        return readableByteChannelU;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) {
        ParcelFileDescriptor parcelFileDescriptorW = this.f199806e.w(str, str2);
        L(str, str2.contains("w"));
        return parcelFileDescriptorW;
    }
}
