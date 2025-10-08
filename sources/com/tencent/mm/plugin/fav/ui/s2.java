package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f95745d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(w2 w2Var) {
        super(1);
        this.f95745d = w2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        w2 w2Var = this.f95745d;
        if (iIntValue == 4) {
            w2Var.c().B3(7, false);
        } else if (iIntValue == 6) {
            w2Var.c().B3(3, false);
        } else if (iIntValue == 8) {
            w2Var.b().C3();
            w2Var.c().B3(3, false);
        } else if (iIntValue == 10) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[CONTEXT_OPERATE_DELETE_SUCCESS] removeItemsAndRefresh indexs = " + w2Var.f95835h, null);
            if (w2Var.f95835h != -1) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(Integer.valueOf(w2Var.f95835h));
                ((FinderGlobalFavFeedFragment) w2Var.f95833f).k0(arrayList);
                w2Var.c().B3(6, false);
            }
        } else if (iIntValue == 13) {
            List listE3 = w2Var.a().E3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[CONTEXT_OPERATE_BATCH_DELETE_SUCCESS] removeItemsAndRefresh indexs = " + listE3, null);
            ((FinderGlobalFavFeedFragment) w2Var.f95833f).k0(listE3);
            w2Var.a().B3();
            w2Var.b().C3();
            w2Var.c().B3(6, false);
        } else if (iIntValue == 15) {
            List listE32 = w2Var.a().E3();
            StringBuilder sb6 = new StringBuilder("[CONTEXT_OPERATE_MORE_STATE_ENTER] enterMultiSelectType selectIndexList size = ");
            ArrayList arrayList2 = (ArrayList) listE32;
            sb6.append(arrayList2.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", sb6.toString(), null);
            ((FinderGlobalFavFeedFragment) w2Var.f95833f).e0(((Number) arrayList2.get(0)).intValue());
        } else if (iIntValue == 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[CONTEXT_OPERATE_MORE_STATE_EXIT] exitMultiSelectType", null);
            ((FinderGlobalFavFeedFragment) w2Var.f95833f).f0();
            w2Var.a().B3();
        }
        return oh5.f0.f319900a;
    }
}
