package sa2;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes14.dex */
public class c extends a {

    /* renamed from: b */
    public static final oh5.g f354240b = oh5.h.a(b.f354239d);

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
    }

    @Override // sa2.a
    public void i(View firstItemView, LiveVoiceRoomLayoutView parent, ArrayList viewList, r92.d adapter) {
        o.g(firstItemView, "firstItemView");
        o.g(parent, "parent");
        o.g(viewList, "viewList");
        o.g(adapter, "adapter");
        j(0, viewList, adapter, parent, firstItemView.getId());
        View view = (View) n0.Y(viewList, 1);
        j(4, viewList, adapter, parent, view != null ? view.getId() : firstItemView.getId());
        View view2 = (View) n0.Y(viewList, 6);
        g(parent, view2 != null ? view2.getId() : firstItemView.getId(), 0);
    }

    public final void j(int i16, ArrayList arrayList, r92.d dVar, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, int i17) {
        int iB = is4.a.b(liveVoiceRoomLayoutView.getContext(), 16);
        int i18 = i16 + 1;
        View view = (View) n0.Y(arrayList, i18);
        if (view != null) {
            f(view, dVar, i18);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.f6570i = i17;
            layoutParams.f6560d = 0;
            View view2 = (View) n0.Y(arrayList, i16 + 2);
            if (view2 != null) {
                layoutParams.f6564f = view2.getId();
            }
            layoutParams.F = 2;
            layoutParams.setMargins(0, iB, 0, 0);
            liveVoiceRoomLayoutView.addView(view, layoutParams);
        }
        int i19 = i16 + 2;
        View view3 = (View) n0.Y(arrayList, i19);
        if (view3 != null) {
            f(view3, dVar, i19);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams2.f6570i = i17;
            View view4 = (View) n0.Y(arrayList, i18);
            if (view4 != null) {
                layoutParams2.f6562e = view4.getId();
            }
            View view5 = (View) n0.Y(arrayList, i16 + 3);
            if (view5 != null) {
                layoutParams2.f6564f = view5.getId();
            }
            layoutParams2.setMargins(0, iB, 0, 0);
            liveVoiceRoomLayoutView.addView(view3, layoutParams2);
        }
        int i26 = i16 + 3;
        View view6 = (View) n0.Y(arrayList, i26);
        if (view6 != null) {
            f(view6, dVar, i26);
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams3.f6570i = i17;
            View view7 = (View) n0.Y(arrayList, i19);
            if (view7 != null) {
                layoutParams3.f6562e = view7.getId();
            }
            View view8 = (View) n0.Y(arrayList, i16 + 4);
            if (view8 != null) {
                layoutParams3.f6564f = view8.getId();
            }
            layoutParams3.setMargins(0, iB, 0, 0);
            liveVoiceRoomLayoutView.addView(view6, layoutParams3);
        }
        int i27 = i16 + 4;
        View view9 = (View) n0.Y(arrayList, i27);
        if (view9 != null) {
            f(view9, dVar, i27);
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams4.f6570i = i17;
            View view10 = (View) n0.Y(arrayList, i26);
            if (view10 != null) {
                layoutParams4.f6562e = view10.getId();
            }
            layoutParams4.f6566g = 0;
            layoutParams4.setMargins(0, iB, 0, 0);
            liveVoiceRoomLayoutView.addView(view9, layoutParams4);
        }
    }
}
