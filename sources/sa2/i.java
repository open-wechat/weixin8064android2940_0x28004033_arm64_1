package sa2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes14.dex */
public final class i extends a {

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f354244b;

    static {
        new h(null);
        f354244b = oh5.h.a(g.f354243d);
    }

    @Override // r92.c
    public String d() {
        return "MultiVoiceRoomLayout";
    }

    @Override // sa2.a
    public void h(LiveVoiceRoomLayoutView parent, View firstItemView, int i16) {
        o.g(parent, "parent");
        o.g(firstItemView, "firstItemView");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.f6568h = 0;
        layoutParams.f6560d = 0;
        layoutParams.f6566g = 0;
        layoutParams.setMargins(0, lk.a(a3.f181960a, 172), 0, 0);
        parent.addView(firstItemView, layoutParams);
        View teamBattleBarViewLayout = parent.getTeamBattleBarViewLayout();
        if (teamBattleBarViewLayout != null) {
            ViewParent parent2 = teamBattleBarViewLayout.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(teamBattleBarViewLayout);
            }
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams2.f6570i = firstItemView.getId();
            layoutParams2.f6560d = 0;
            layoutParams2.f6566g = 0;
            layoutParams2.setMargins(0, lk.a(a3.f181960a, 12), 0, 0);
            parent.addView(teamBattleBarViewLayout, layoutParams2);
        }
    }

    @Override // sa2.a
    public void i(View firstItemView, LiveVoiceRoomLayoutView parent, ArrayList viewList, r92.d adapter) {
        o.g(firstItemView, "firstItemView");
        o.g(parent, "parent");
        o.g(viewList, "viewList");
        o.g(adapter, "adapter");
        Space space = new Space(a3.f181960a);
        space.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.f6560d = 0;
        layoutParams.f6566g = 0;
        parent.addView(space, layoutParams);
        int id6 = firstItemView.getId();
        View view = new View(a3.f181960a);
        view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.cq_));
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, lk.a(a3.f181960a, CdnLogic.kAppTypeFestivalVideo));
        layoutParams2.f6560d = 0;
        layoutParams2.f6566g = space.getId();
        layoutParams2.f6570i = id6;
        layoutParams2.N = 0.5f;
        layoutParams2.setMargins(0, is4.a.b(parent.getContext(), 12), 0, 0);
        parent.addView(view, layoutParams2);
        int id7 = firstItemView.getId();
        View view2 = new View(a3.f181960a);
        view2.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.cob));
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, lk.a(a3.f181960a, CdnLogic.kAppTypeFestivalVideo));
        layoutParams3.f6560d = space.getId();
        layoutParams3.f6566g = 0;
        layoutParams3.f6570i = id7;
        layoutParams3.N = 0.5f;
        layoutParams3.setMargins(0, is4.a.b(parent.getContext(), 12), 0, 0);
        parent.addView(view2, layoutParams3);
        j(0, viewList, adapter, parent, firstItemView.getId(), is4.a.b(parent.getContext(), 48), space);
        k(0, viewList, adapter, parent, firstItemView.getId(), is4.a.b(parent.getContext(), 48), space);
        View view3 = (View) n0.Y(viewList, 1);
        j(4, viewList, adapter, parent, view3 != null ? view3.getId() : firstItemView.getId(), is4.a.b(parent.getContext(), 16), space);
        View view4 = (View) n0.Y(viewList, 1);
        k(4, viewList, adapter, parent, view4 != null ? view4.getId() : firstItemView.getId(), is4.a.b(parent.getContext(), 16), space);
        View view5 = (View) n0.Y(viewList, 6);
        g(parent, view5 != null ? view5.getId() : firstItemView.getId(), is4.a.b(parent.getContext(), 32));
    }

    public final void j(int i16, ArrayList arrayList, r92.d dVar, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, int i17, int i18, Space space) {
        int i19 = i16 + 1;
        View view = (View) n0.Y(arrayList, i19);
        if (view != null) {
            f(view, dVar, i19);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.f6570i = i17;
            layoutParams.f6560d = 0;
            View view2 = (View) n0.Y(arrayList, i16 + 2);
            if (view2 != null) {
                layoutParams.f6564f = view2.getId();
            }
            layoutParams.F = 2;
            layoutParams.setMargins(0, i18, 0, 0);
            liveVoiceRoomLayoutView.addView(view, layoutParams);
        }
        int i26 = i16 + 2;
        View view3 = (View) n0.Y(arrayList, i26);
        if (view3 != null) {
            f(view3, dVar, i26);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams2.f6570i = i17;
            View view4 = (View) n0.Y(arrayList, i19);
            if (view4 != null) {
                layoutParams2.f6562e = view4.getId();
            }
            layoutParams2.f6566g = space.getId();
            layoutParams2.setMargins(0, i18, 0, 0);
            liveVoiceRoomLayoutView.addView(view3, layoutParams2);
        }
    }

    public final void k(int i16, ArrayList arrayList, r92.d dVar, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, int i17, int i18, Space space) {
        int i19 = i16 + 3;
        View view = (View) n0.Y(arrayList, i19);
        if (view != null) {
            f(view, dVar, i19);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.f6570i = i17;
            layoutParams.F = 2;
            layoutParams.f6560d = space.getId();
            View view2 = (View) n0.Y(arrayList, i16 + 4);
            if (view2 != null) {
                layoutParams.f6564f = view2.getId();
            }
            layoutParams.setMargins(0, i18, 0, 0);
            liveVoiceRoomLayoutView.addView(view, layoutParams);
        }
        int i26 = i16 + 4;
        View view3 = (View) n0.Y(arrayList, i26);
        if (view3 != null) {
            f(view3, dVar, i26);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams2.f6570i = i17;
            View view4 = (View) n0.Y(arrayList, i19);
            if (view4 != null) {
                layoutParams2.f6562e = view4.getId();
            }
            layoutParams2.f6566g = 0;
            layoutParams2.setMargins(0, i18, 0, 0);
            liveVoiceRoomLayoutView.addView(view3, layoutParams2);
        }
    }
}
