package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsViewV2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class l8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r8 f112413d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(r8 r8Var) {
        super(1);
        this.f112413d = r8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = xb5.f.f422275a;
        r8 r8Var = this.f112413d;
        if (iIntValue == -1) {
            Iterator it = ((ArrayList) r8.a(r8Var)).iterator();
            while (it.hasNext()) {
                r8.b(r8Var, (vi0.i) it.next(), 0);
            }
            qb2.d.f334249a.g(iIntValue);
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = r8Var.f113016d;
            if (finderLiveCameraOptBeautyPowerfulDetailsViewV2 == null) {
                kotlin.jvm.internal.o.o("detailsView");
                throw null;
            }
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.g();
        } else {
            qb2.d.f334249a.g(iIntValue);
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV22 = r8Var.f113016d;
            if (finderLiveCameraOptBeautyPowerfulDetailsViewV22 == null) {
                kotlin.jvm.internal.o.o("detailsView");
                throw null;
            }
            finderLiveCameraOptBeautyPowerfulDetailsViewV22.g();
            Iterator it5 = ((ArrayList) r8.a(r8Var)).iterator();
            while (it5.hasNext()) {
                vi0.i iVar = (vi0.i) it5.next();
                r8.b(r8Var, iVar, qb2.d.f334249a.b(iIntValue, iVar.f382003a, 0));
            }
        }
        return oh5.f0.f319900a;
    }
}
