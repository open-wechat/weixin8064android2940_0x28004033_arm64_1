package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class y implements p1 {

    /* renamed from: d, reason: collision with root package name */
    public final p1 f181636d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f181637e = null;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelavatar.e f181638f = null;

    public y(p1 p1Var) {
        this.f181636d = p1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        Bitmap bitmap = this.f181637e;
        if (bitmap != null && !bitmap.isRecycled()) {
            return this.f181637e;
        }
        p1 p1Var = this.f181636d;
        if (p1Var != null) {
            return p1Var.A6();
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 t1Var) {
        p1 p1Var = this.f181636d;
        if (p1Var != null) {
            p1Var.Q4(t1Var);
        }
    }

    public final Bitmap a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return bitmap;
        }
        com.tencent.mm.modelavatar.e eVar = this.f181638f;
        return eVar != null && (eVar.f66335b > 0.0f ? 1 : (eVar.f66335b == 0.0f ? 0 : -1)) > 0 ? com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, eVar.f66335b * bitmap.getWidth()) : bitmap;
    }

    public final Bitmap b(String str) {
        zq4.f fVarA;
        com.tencent.mm.modelavatar.e eVar = this.f181638f;
        if (!(eVar != null && eVar.f66335b > 0.0f) || (fVarA = zq4.e.a()) == null) {
            return null;
        }
        return ((x03.m0) fVarA).da(str + "-" + this.f181638f.f66335b);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        Bitmap bitmapB = b(str);
        if (bitmapB != null && !bitmapB.isRecycled()) {
            return bitmapB;
        }
        p1 p1Var = this.f181636d;
        if (p1Var != null) {
            return p1Var.e0(str);
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        zq4.f fVarA;
        Bitmap bitmapB = b(str);
        if (bitmapB != null && !bitmapB.isRecycled()) {
            return bitmapB;
        }
        p1 p1Var = this.f181636d;
        if (p1Var != null) {
            bitmapB = p1Var.e9(str, i16, i17, i18);
        }
        Bitmap bitmapA = a(bitmapB);
        if (bitmapA != null) {
            com.tencent.mm.modelavatar.e eVar = this.f181638f;
            if ((eVar != null && eVar.f66335b > 0.0f) && (fVarA = zq4.e.a()) != null) {
                ((x03.m0) fVarA).fa(str + "-" + this.f181638f.f66335b, bitmapA);
            }
        }
        return bitmapA;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        zq4.f fVarA;
        Bitmap bitmapB = b(str);
        if (bitmapB != null && !bitmapB.isRecycled()) {
            return bitmapB;
        }
        com.tencent.mm.modelavatar.e eVar = this.f181638f;
        boolean z16 = false;
        if (eVar != null) {
            bitmapB = com.tencent.mm.modelavatar.g.b(str, false, -1, eVar);
        } else {
            p1 p1Var = this.f181636d;
            if (p1Var != null) {
                bitmapB = p1Var.loadBitmap(str);
            }
        }
        Bitmap bitmapA = a(bitmapB);
        if (bitmapA != null) {
            com.tencent.mm.modelavatar.e eVar2 = this.f181638f;
            if (eVar2 != null && eVar2.f66335b > 0.0f) {
                z16 = true;
            }
            if (z16 && (fVarA = zq4.e.a()) != null) {
                ((x03.m0) fVarA).fa(str + "-" + this.f181638f.f66335b, bitmapA);
            }
        }
        return bitmapA;
    }
}
