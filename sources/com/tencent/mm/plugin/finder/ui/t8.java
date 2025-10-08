package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import com.tencent.mm.R;
import wq4.bc4;

/* loaded from: classes.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f122110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShareProductUI f122111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(qp2.f fVar, FinderLiveShareProductUI finderLiveShareProductUI) {
        super(1);
        this.f122110d = fVar;
        this.f122111e = finderLiveShareProductUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        bc4 bc4Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f122110d.b();
        boolean z16 = true;
        String string = (fVar == null || (bc4Var = (bc4) fVar.f66523d) == null) ? null : bc4Var.getString(1);
        boolean z17 = fVar != null && fVar.f66520a == 0;
        FinderLiveShareProductUI finderLiveShareProductUI = this.f122111e;
        if (z17 && fVar.f66521b == 0) {
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                int i16 = FinderLiveShareProductUI.f120945q;
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShareProductUI", "MmecGetProductTagLinkReq get empty link", null);
                tw4.u7.g(finderLiveShareProductUI.getContext(), finderLiveShareProductUI.getContext().getResources().getString(R.string.leh));
            } else {
                com.tencent.mm.sdk.platformtools.b0.e(string);
                tw4.u7.i(finderLiveShareProductUI.getContext(), finderLiveShareProductUI.getContext().getResources().getString(R.string.lei), R.raw.icons_filled_done);
            }
        } else {
            int i17 = FinderLiveShareProductUI.f120945q;
            StringBuilder sb6 = new StringBuilder("MmecGetProductTagLinkReq failed, err code = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            sb6.append(", errType = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb6.append(", errMsg = ");
            sb6.append(fVar != null ? fVar.f66522c : null);
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShareProductUI", sb6.toString(), null);
            String string2 = fVar != null ? fVar.f66522c : null;
            if (string2 == null) {
                string2 = finderLiveShareProductUI.getContext().getResources().getString(R.string.leh);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
            }
            tw4.u7.g(finderLiveShareProductUI.getContext(), string2);
        }
        return oh5.f0.f319900a;
    }
}
