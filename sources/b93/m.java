package b93;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f13415f;

    public m(v vVar, int i16, Bitmap bitmap) {
        this.f13413d = vVar;
        this.f13414e = i16;
        this.f13415f = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapP;
        int i16 = this.f13414e;
        v vVar = this.f13413d;
        if (vVar.F(i16)) {
            bitmapP = vVar.P(this.f13415f, vVar.f13444q);
        } else {
            bitmapP = null;
        }
        vVar.l(bitmapP, false);
    }
}
