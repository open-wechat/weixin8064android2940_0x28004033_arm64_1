package x83;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f421507d;

    /* renamed from: e */
    public final /* synthetic */ c93.d f421508e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f421509f;

    /* renamed from: g */
    public final /* synthetic */ int f421510g;

    public k(o oVar, c93.d dVar, Bitmap bitmap, int i16) {
        this.f421507d = oVar;
        this.f421508e = dVar;
        this.f421509f = bitmap;
        this.f421510g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f421507d;
        w83.e eVar = oVar.f421523d;
        if (eVar != null) {
            eVar.setTranslationX(0.0f);
        }
        w83.e eVar2 = oVar.f421523d;
        if (eVar2 != null) {
            eVar2.setTranslationY(0.0f);
        }
        w83.e eVar3 = oVar.f421523d;
        if (eVar3 != null) {
            eVar3.setScaleX(1.0f);
        }
        w83.e eVar4 = oVar.f421523d;
        if (eVar4 != null) {
            eVar4.setScaleY(1.0f);
        }
        c93.d dVar = this.f421508e;
        if (dVar != null) {
            dVar.e(this.f421509f, false, this.f421510g);
        }
    }
}
