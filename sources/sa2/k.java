package sa2;

import android.content.Context;
import android.view.View;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes14.dex */
public final class k extends a {

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f354246b = oh5.h.a(j.f354245d);

    @Override // r92.c
    public String d() {
        return "SingleVoiceRoomLayout";
    }

    @Override // sa2.a
    public void h(LiveVoiceRoomLayoutView parent, View anchorView, int i16) {
        int i17;
        o.g(parent, "parent");
        o.g(anchorView, "anchorView");
        View space = new Space(parent.getContext());
        space.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
        layoutParams.f6566g = 0;
        layoutParams.setMargins(0, 0, lk.a(a3.f181960a, i16 > 5 ? 128 : 0), 0);
        parent.addView(space, layoutParams);
        int iB = is4.a.b(parent.getContext(), i16 == 1 ? 136 : 112);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(iB, iB);
        layoutParams2.f6568h = 0;
        layoutParams2.f6560d = 0;
        layoutParams2.f6566g = space.getId();
        Context context = a3.f181960a;
        if (i16 == 1) {
            g82.a aVar = g82.a.f236748a;
            i17 = g82.a.f236752e;
        } else {
            g82.a aVar2 = g82.a.f236748a;
            i17 = g82.a.f236752e + 12;
        }
        layoutParams2.setMargins(0, lk.a(context, i17), 0, 0);
        parent.addView(anchorView, layoutParams2);
        g(parent, anchorView.getId(), is4.a.b(parent.getContext(), 32));
    }

    @Override // sa2.a
    public void i(View anchorView, LiveVoiceRoomLayoutView parent, ArrayList viewList, r92.d adapter) {
        o.g(anchorView, "anchorView");
        o.g(parent, "parent");
        o.g(viewList, "viewList");
        o.g(adapter, "adapter");
        j(0, viewList, adapter, parent, 0, -1, is4.a.b(parent.getContext(), 8));
        View view = (View) n0.Y(viewList, 1);
        j(4, viewList, adapter, parent, -1, view != null ? view.getId() : 0, 0);
    }

    public final void j(int i16, ArrayList arrayList, r92.d dVar, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, int i17, int i18, int i19) {
        int iB = is4.a.b(liveVoiceRoomLayoutView.getContext(), 64);
        int iB2 = is4.a.b(liveVoiceRoomLayoutView.getContext(), 183);
        int iB3 = is4.a.b(liveVoiceRoomLayoutView.getContext(), 20);
        int i26 = i16 + 1;
        View view = (View) n0.Y(arrayList, i26);
        if (view != null) {
            f(view, dVar, i26);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iB, -2);
            layoutParams.f6568h = 0;
            if (i17 != -1) {
                layoutParams.f6566g = i17;
            }
            if (i18 != -1) {
                layoutParams.f6564f = i18;
            }
            layoutParams.setMargins(0, iB2, i19, 0);
            liveVoiceRoomLayoutView.addView(view, layoutParams);
        }
        int i27 = i16 + 2;
        View view2 = (View) n0.Y(arrayList, i27);
        if (view2 != null) {
            f(view2, dVar, i27);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(iB, -2);
            View view3 = (View) n0.Y(arrayList, i26);
            if (view3 != null) {
                layoutParams2.f6570i = view3.getId();
            }
            if (i17 != -1) {
                layoutParams2.f6566g = i17;
            }
            if (i18 != -1) {
                layoutParams2.f6564f = i18;
            }
            layoutParams2.setMargins(0, iB3, i19, 0);
            liveVoiceRoomLayoutView.addView(view2, layoutParams2);
        }
        int i28 = i16 + 3;
        View view4 = (View) n0.Y(arrayList, i28);
        if (view4 != null) {
            f(view4, dVar, i28);
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(iB, -2);
            View view5 = (View) n0.Y(arrayList, i27);
            if (view5 != null) {
                layoutParams3.f6570i = view5.getId();
            }
            if (i17 != -1) {
                layoutParams3.f6566g = i17;
            }
            if (i18 != -1) {
                layoutParams3.f6564f = i18;
            }
            layoutParams3.setMargins(0, iB3, i19, 0);
            liveVoiceRoomLayoutView.addView(view4, layoutParams3);
        }
        int i29 = i16 + 4;
        View view6 = (View) n0.Y(arrayList, i29);
        if (view6 != null) {
            f(view6, dVar, i29);
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(iB, -2);
            View view7 = (View) n0.Y(arrayList, i28);
            if (view7 != null) {
                layoutParams4.f6570i = view7.getId();
            }
            if (i17 != -1) {
                layoutParams4.f6566g = i17;
            }
            if (i18 != -1) {
                layoutParams4.f6564f = i18;
            }
            layoutParams4.setMargins(0, iB3, i19, 0);
            liveVoiceRoomLayoutView.addView(view6, layoutParams4);
        }
    }
}
