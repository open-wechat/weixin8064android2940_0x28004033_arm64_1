package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.f40;
import wq4.e41;
import wq4.nh4;

/* loaded from: classes2.dex */
public final class kc extends a6 {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f117028e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117028e = oh5.h.a(new hc(this));
    }

    public final y32.k0 B3() {
        return (y32.k0) this.f117028e.getValue();
    }

    public final void C3(e41 e41Var) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[refreshPostBanner] scene:" + e41Var.getInteger(1) + " cover_url:" + e41Var.getString(3) + " title:" + e41Var.getString(5) + " words:" + e41Var.getString(2) + " operation_name:" + e41Var.getString(6), null);
        boolean z16 = e41Var.getInteger(1) == 1;
        oh5.g gVar = c70.f119444a;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) c70.f119469z).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[canShowPoiBanner] isPoiScene:" + z16 + " isSwitchOpen:" + z17, null);
        if (!(z16 && z17)) {
            boolean z18 = e41Var.getInteger(1) == 2;
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[canShowMusicFavBanner] isMusicFavScene:" + z18, null);
            if (!z18) {
                B3().V.setVisibility(8);
                return;
            }
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(e41Var.getString(3), f40.f119622f), p1Var.h(oe2.o1.f319037s));
        ImageView finderProfilePostBannerCover = B3().X;
        kotlin.jvm.internal.o.f(finderProfilePostBannerCover, "finderProfilePostBannerCover");
        cVarB.c(finderProfilePostBannerCover);
        B3().Y.setText(e41Var.getString(5));
        B3().Z.setText(e41Var.getString(2));
        TextView textView = B3().Z;
        String string = e41Var.getString(2);
        textView.setVisibility(string == null || string.length() == 0 ? 8 : 0);
        B3().W.setText(e41Var.getString(6));
        TextView finderProfilePostBannerBtn = B3().W;
        kotlin.jvm.internal.o.f(finderProfilePostBannerBtn, "finderProfilePostBannerBtn");
        com.tencent.mm.ui.sj.a(finderProfilePostBannerBtn);
        B3().V.setVisibility(0);
        B3().V.setOnClickListener(new ic(this, e41Var));
        B3().W.setOnClickListener(new jc(this, e41Var));
        ConstraintLayout finderProfilePostBanner = B3().V;
        kotlin.jvm.internal.o.f(finderProfilePostBanner, "finderProfilePostBanner");
        int integer = e41Var.getInteger(1);
        nh4 nh4Var = (nh4) e41Var.getCustom(8);
        D3(finderProfilePostBanner, "view_exp", integer, nh4Var != null ? nh4Var.getLong(7) : 0L, 0);
    }

    public final void D3(View view, String str, int i16, long j16, int i17) {
        fk2.x1.j(fk2.x1.f230685a, view, "profile_post_banner", str, false, ph5.c1.j(new oh5.l("banner_scene", Integer.valueOf(i16)), new oh5.l("collection_feedid", ah0.v.t(j16)), new oh5.l("click_banner_position", Integer.valueOf(i17))), null, 40, null);
    }

    public final String getUsername() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.assist.y5.f97202a = null;
        com.tencent.mm.plugin.finder.assist.y5.f97203b = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        oh5.g gVar = c70.f119444a;
        ((o32.g) ((oh5.n) c70.f119469z).getValue()).j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117028e = oh5.h.a(new hc(this));
    }
}
