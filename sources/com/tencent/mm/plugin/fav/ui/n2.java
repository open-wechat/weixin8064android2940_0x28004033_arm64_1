package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavFinderFilterUI f95612d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(FavFinderFilterUI favFinderFilterUI) {
        super(1);
        this.f95612d = favFinderFilterUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        FavFinderFilterUI favFinderFilterUI = this.f95612d;
        if (iIntValue == 4) {
            int i16 = FavFinderFilterUI.f94803p;
            favFinderFilterUI.N6().B3(7, false);
        } else if (iIntValue == 6) {
            int i17 = FavFinderFilterUI.f94803p;
            favFinderFilterUI.N6().B3(3, false);
        } else if (iIntValue == 8) {
            int i18 = FavFinderFilterUI.f94803p;
            favFinderFilterUI.M6().C3();
            favFinderFilterUI.N6().B3(3, false);
        } else if (iIntValue == 10) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[CONTEXT_OPERATE_DELETE_SUCCESS] removeItemsAndRefresh indexs = " + favFinderFilterUI.f94808i, null);
            if (favFinderFilterUI.f94808i != -1) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(Integer.valueOf(favFinderFilterUI.f94808i));
                q00.g gVar = favFinderFilterUI.f94806g;
                if (gVar == null) {
                    kotlin.jvm.internal.o.o("mGlobalFavFragment");
                    throw null;
                }
                ((FinderGlobalFavFeedFragment) gVar).k0(arrayList);
                favFinderFilterUI.N6().B3(6, false);
            }
        } else if (iIntValue == 13) {
            int i19 = FavFinderFilterUI.f94803p;
            List listE3 = favFinderFilterUI.L6().E3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[CONTEXT_OPERATE_BATCH_DELETE_SUCCESS] removeItemsAndRefresh indexs = " + listE3, null);
            q00.g gVar2 = favFinderFilterUI.f94806g;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("mGlobalFavFragment");
                throw null;
            }
            ((FinderGlobalFavFeedFragment) gVar2).k0(listE3);
            favFinderFilterUI.L6().B3();
            favFinderFilterUI.M6().C3();
            favFinderFilterUI.N6().B3(6, false);
        } else if (iIntValue == 15) {
            int i26 = FavFinderFilterUI.f94803p;
            List listE32 = favFinderFilterUI.L6().E3();
            StringBuilder sb6 = new StringBuilder("[CONTEXT_OPERATE_MORE_STATE_ENTER] enterMultiSelectType selectIndexList size = ");
            ArrayList arrayList2 = (ArrayList) listE32;
            sb6.append(arrayList2.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", sb6.toString(), null);
            q00.g gVar3 = favFinderFilterUI.f94806g;
            if (gVar3 == null) {
                kotlin.jvm.internal.o.o("mGlobalFavFragment");
                throw null;
            }
            ((FinderGlobalFavFeedFragment) gVar3).e0(((Number) arrayList2.get(0)).intValue());
        } else if (iIntValue == 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[CONTEXT_OPERATE_MORE_STATE_EXIT] exitMultiSelectType", null);
            q00.g gVar4 = favFinderFilterUI.f94806g;
            if (gVar4 == null) {
                kotlin.jvm.internal.o.o("mGlobalFavFragment");
                throw null;
            }
            ((FinderGlobalFavFeedFragment) gVar4).f0();
            favFinderFilterUI.L6().B3();
        }
        return oh5.f0.f319900a;
    }
}
