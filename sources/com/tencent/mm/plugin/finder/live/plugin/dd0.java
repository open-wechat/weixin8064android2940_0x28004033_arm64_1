package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class dd0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f106372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(ld0 ld0Var) {
        super(0);
        this.f106372d = ld0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17;
        com.tencent.mm.plugin.finder.live.widget.g40 g40Var = this.f106372d.f107312y;
        i iVar = g40Var.f111865f;
        if (((zd2.x0) iVar.P0(zd2.x0.class)).N3()) {
            i16 = R.raw.icon_join_singing_filled;
        } else {
            l92.b bVar = ((zd2.p2) iVar.P0(zd2.p2.class)).f443988r;
            i16 = (bVar == null || !((i17 = bVar.f296811d) == 4 || i17 == 5 || i17 == 6)) ? R.raw.finder_icons_filled_link_mic : R.raw.icons_live_connectmic_pk_icon;
        }
        WeImageView weImageView = g40Var.f111872p;
        weImageView.setImageResource(i16);
        boolean zN = g40Var.n();
        View view = g40Var.f111871o;
        ViewGroup viewGroup = g40Var.f111863d;
        if (zN) {
            weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            view.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.f38548a70));
        } else {
            if (((zd2.x0) iVar.P0(zd2.x0.class)).N3()) {
                weImageView.setIconColor(0);
            } else {
                weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
            view.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.a6z));
            ld0 ld0Var = (ld0) iVar.W0(ld0.class);
            if (ld0Var != null) {
                ah0.v.V(new bd0(view, ld0Var.f106299r));
            }
            View view2 = g40Var.f111873q;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "checkLinkMicGroup", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "checkLinkMicGroup", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
