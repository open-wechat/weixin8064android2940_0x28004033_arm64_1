package fj2;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import oe2.p4;

/* loaded from: classes12.dex */
public final class n implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f229760d;

    /* renamed from: e, reason: collision with root package name */
    public final long f229761e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f229762f;

    /* renamed from: g, reason: collision with root package name */
    public final p4 f229763g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f229764h;

    public n(g0 g0Var, int i16, long j16, HashMap loadingMap, ConcurrentLinkedQueue preLoadCallbacks, p4 video) {
        kotlin.jvm.internal.o.g(loadingMap, "loadingMap");
        kotlin.jvm.internal.o.g(preLoadCallbacks, "preLoadCallbacks");
        kotlin.jvm.internal.o.g(video, "video");
        this.f229764h = g0Var;
        this.f229760d = i16;
        this.f229761e = j16;
        this.f229762f = loadingMap;
        this.f229763g = video;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream byteArrayOutputStream) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r19, int r20, dm.f r21, dm.g r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fj2.n.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
