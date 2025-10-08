package ej2;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import oe2.p4;

/* loaded from: classes12.dex */
public final class p implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f221774d;

    /* renamed from: e, reason: collision with root package name */
    public final long f221775e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f221776f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedQueue f221777g;

    /* renamed from: h, reason: collision with root package name */
    public final p4 f221778h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f221779i;

    public p(b0 b0Var, int i16, long j16, HashMap loadingMap, ConcurrentLinkedQueue preLoadCallbacks, p4 video) {
        kotlin.jvm.internal.o.g(loadingMap, "loadingMap");
        kotlin.jvm.internal.o.g(preLoadCallbacks, "preLoadCallbacks");
        kotlin.jvm.internal.o.g(video, "video");
        this.f221779i = b0Var;
        this.f221774d = i16;
        this.f221775e = j16;
        this.f221776f = loadingMap;
        this.f221777g = preLoadCallbacks;
        this.f221778h = video;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream byteArrayOutputStream) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8 A[LOOP:1: B:41:0x00a2->B:43:0x00a8, LOOP_END] */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r19, int r20, dm.f r21, dm.g r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ej2.p.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
