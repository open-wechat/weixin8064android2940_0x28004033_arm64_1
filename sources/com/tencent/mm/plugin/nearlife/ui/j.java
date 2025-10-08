package com.tencent.mm.plugin.nearlife.ui;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.BackwardSupportUtil$ExifHelper$LatLongData;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import qo4.j2;
import tw4.e1;
import wq4.rv3;

/* loaded from: classes13.dex */
public class j implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLifeUI f143498d;

    public j(BaseLifeUI baseLifeUI) {
        this.f143498d = baseLifeUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        BaseLifeUI baseLifeUI = this.f143498d;
        baseLifeUI.getClass();
        if (baseLifeUI.L) {
            return false;
        }
        if (!z16) {
            if (!baseLifeUI.S && !l2.a()) {
                BaseLifeUI baseLifeUI2 = this.f143498d;
                baseLifeUI2.S = true;
                e1.B(baseLifeUI2, baseLifeUI2.getString(R.string.fs_), baseLifeUI.getString(R.string.f46545yv), baseLifeUI.getString(R.string.g6z), baseLifeUI.getString(R.string.f46319sg), false, new i(this), null);
            }
            return true;
        }
        int i17 = (int) d17;
        ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(2003, f16, f17, i17);
        baseLifeUI.L = true;
        ru0.e eVar = baseLifeUI.f143413q;
        if (eVar != null) {
            ((ru0.p) eVar).k(baseLifeUI.U);
        }
        m2.j("MicroMsg.BaseLifeUI", "on get location %f %f " + System.currentTimeMillis(), Float.valueOf(f17), Float.valueOf(f16));
        baseLifeUI.f143417u = new rv3();
        rv3 rv3Var = baseLifeUI.f143417u;
        rv3Var.f409331h = "";
        rv3Var.f409332i = 0;
        rv3Var.f409328e = f17;
        rv3Var.f409327d = f16;
        rv3Var.f409330g = "";
        rv3Var.f409329f = i17;
        baseLifeUI.f143418v = f17;
        baseLifeUI.f143419w = f16;
        baseLifeUI.f143420x = i16;
        baseLifeUI.f143421y = (float) d17;
        ru0.e eVar2 = baseLifeUI.f143413q;
        baseLifeUI.f143422z = eVar2 == null ? false : ((ru0.p) eVar2).f349604a;
        double d19 = f17;
        double d26 = f16;
        baseLifeUI.S6(d19, d26);
        ArrayList arrayList = baseLifeUI.f143407h.f143479i;
        if (arrayList == null || arrayList.size() <= 0) {
            baseLifeUI.R6(d19, d26);
        } else {
            BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData = (BackwardSupportUtil$ExifHelper$LatLongData) arrayList.get(arrayList.size() - 1);
            baseLifeUI.R6(backwardSupportUtil$ExifHelper$LatLongData.f181919d, backwardSupportUtil$ExifHelper$LatLongData.f181920e);
            float f18 = backwardSupportUtil$ExifHelper$LatLongData.f181919d;
            float f19 = backwardSupportUtil$ExifHelper$LatLongData.f181920e;
            baseLifeUI.getClass();
            baseLifeUI.F = j2.a((double) f18, (double) f19, d19, d26) > 1000.0d;
        }
        a aVar = baseLifeUI.f143407h;
        rv3 rv3Var2 = baseLifeUI.f143417u;
        float f26 = rv3Var2.f409328e;
        float f27 = rv3Var2.f409327d;
        aVar.f143483p = new BackwardSupportUtil$ExifHelper$LatLongData(f26, f27);
        a aVar2 = baseLifeUI.f143408i;
        aVar2.f143483p = new BackwardSupportUtil$ExifHelper$LatLongData(f26, f27);
        if (baseLifeUI.f143403J) {
            aVar = aVar2;
        }
        BaseLifeUI.L6(baseLifeUI, aVar);
        baseLifeUI.U6(false);
        baseLifeUI.addSearchMenu(true, baseLifeUI.I);
        return false;
    }
}
