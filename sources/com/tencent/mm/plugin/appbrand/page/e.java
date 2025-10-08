package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class e extends fc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f81495d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, p5 p5Var, i8 i8Var) {
        super(p5Var, i8Var);
        this.f81495d = aVar;
    }

    @Override // db1.h
    public void b(String str, String str2) {
        int iA;
        a aVar = this.f81495d;
        boolean zG = aVar.J().P().g();
        int i16 = 0;
        if (aVar.J().a0().n() == h21.f3.TRANSPARENT) {
            iA = 0;
        } else {
            Context contextI = aVar.I();
            int i17 = zG ? R.color.f35355w : R.color.f35393an;
            Object obj = u3.j.f369215a;
            iA = u3.f.a(contextI, i17);
            try {
                iA = zc1.z.l(str2);
            } catch (Exception unused) {
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        db1.g gVar = db1.g.LIGHT;
        db1.g gVar2 = db1.g.DARK;
        if (!zIsEmpty) {
            db1.g[] gVarArrValues = db1.g.values();
            int length = gVarArrValues.length;
            while (true) {
                if (i16 < length) {
                    db1.g gVar3 = gVarArrValues[i16];
                    if (ym5.l.d(gVar3.name().toLowerCase(), str)) {
                        gVar = gVar3;
                        break;
                    }
                    i16++;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandPageViewPullDownExtension.BackgroundTextStyle", "fromString(%s), unrecognized", str);
                    if (!zG) {
                    }
                }
            }
        } else if (!zG) {
            gVar = gVar2;
        }
        g(gVar, iA);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.fc, db1.h
    public void g(db1.g gVar, int i16) {
        super.g(gVar, i16);
        a aVar = this.f81495d;
        if (aVar.F() == null) {
            return;
        }
        ((com.tencent.luggage.sdk.jsapi.component.b) aVar.F()).p(new d(this, i16));
    }
}
