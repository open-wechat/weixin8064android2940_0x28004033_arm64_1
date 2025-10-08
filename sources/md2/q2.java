package md2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class q2 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f304166a;

    public q2(us4.n nVar) {
        this.f304166a = nVar;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "#loadImageToBitmap result=" + bitmap, null);
        this.f304166a.a(bitmap);
    }
}
