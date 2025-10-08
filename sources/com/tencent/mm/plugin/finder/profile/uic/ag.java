package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ag extends po2.k {

    /* renamed from: k, reason: collision with root package name */
    public final int f116601k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116602l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(FinderProfileTabUIC finderProfileTabUIC, int i16) {
        super(finderProfileTabUIC.s4(i16));
        this.f116602l = finderProfileTabUIC;
        this.f116601k = i16;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.f45133b72;
    }

    @Override // po2.i
    public int[] b() {
        return new int[]{0, 0};
    }

    @Override // po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        super.c(viewGroup);
        FinderProfileTabUIC finderProfileTabUIC = this.f116602l;
        int i16 = this.f116601k;
        if (i16 == 5) {
            if (viewGroup != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f329215j, "finder_profile_ting_music_tab");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f329215j, new uf(viewGroup, finderProfileTabUIC));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f329215j, 40, 25496);
                return;
            }
            return;
        }
        if (i16 == 6) {
            if (viewGroup != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f329215j, "finder_profile_song_sheet_tab");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f329215j, new vf(viewGroup, finderProfileTabUIC));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f329215j, 40, 25496);
                return;
            }
            return;
        }
        if (i16 == 1) {
            if (viewGroup != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f329215j, "profile_first_tab");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f329215j, new wf(viewGroup, finderProfileTabUIC));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f329215j, 40, 25496);
                return;
            }
            return;
        }
        if (i16 == 7) {
            if (viewGroup != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f329215j, "finder_profile_audio_tab");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f329215j, new xf(viewGroup, finderProfileTabUIC));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f329215j, 40, 25496);
                return;
            }
            return;
        }
        if (i16 == 10) {
            if (viewGroup != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f329215j, "template_tab");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f329215j, new yf(viewGroup, finderProfileTabUIC));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f329215j, 40, 25496);
                return;
            }
            return;
        }
        if (i16 != 15 || viewGroup == null) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f329215j, new zf(viewGroup, finderProfileTabUIC));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f329215j, "profile_paid_collection_tab");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f329215j, 40, 25496);
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        super.d(z16, tabView);
        if (z16) {
            FinderProfileTabUIC finderProfileTabUIC = this.f116602l;
            long longExtra = finderProfileTabUIC.getIntent().getLongExtra("finder_from_feed_id", 0L);
            Map mapK = ph5.c1.k(new oh5.l("profile_tabid", Integer.valueOf(this.f116601k)), new oh5.l("author_finder_username", finderProfileTabUIC.t4()));
            if (longExtra != 0) {
                mapK.put("source_feedid", ah0.v.t(longExtra));
            }
            fk2.x1 x1Var = fk2.x1.f230685a;
            fk2.x1.e(x1Var, finderProfileTabUIC.getContext(), "profile_tab", "view_clk", 0, mapK, 8, null);
            fk2.x1.h(x1Var, finderProfileTabUIC.getContext(), "profile_tab", "view_clk", false, mapK, 8, null);
        }
    }

    @Override // po2.k
    public void f(ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        super.f(tabView);
        int i16 = this.f116601k;
        if (i16 == 9) {
            Context context = tabView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(g4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            g4.P3((g4) c1VarA, "tab_profile_emoji", 1, null, 0, null, 28, null);
            return;
        }
        if (i16 != 13) {
            return;
        }
        Context context2 = tabView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context2).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        g4.P3((g4) c1VarA2, "drafttab", 1, null, 0, null, 28, null);
    }

    @Override // po2.k
    public void k(boolean z16) {
        TextView textView = this.f329215j;
        if (textView != null) {
            FinderProfileTabUIC finderProfileTabUIC = this.f116602l;
            int color = finderProfileTabUIC.f116541v ? textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode) : textView.getContext().getResources().getColor(R.color.a0c);
            int color2 = finderProfileTabUIC.f116541v ? textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode) : textView.getContext().getResources().getColor(R.color.f35705jj);
            if (z16) {
                textView.setTextColor(color);
            } else {
                textView.setTextColor(color2);
            }
        }
    }
}
