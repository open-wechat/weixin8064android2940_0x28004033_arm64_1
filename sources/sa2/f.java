package sa2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes14.dex */
public class f extends c {

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f354242c;

    static {
        new e(null);
        f354242c = oh5.h.a(d.f354241d);
    }

    @Override // sa2.c, r92.c
    public String d() {
        return "MultiVoiceRoomSinglePkLayout";
    }

    @Override // sa2.c, sa2.a
    public void h(LiveVoiceRoomLayoutView parent, View firstItemView, int i16) {
        o.g(parent, "parent");
        o.g(firstItemView, "firstItemView");
        View singleBattleBarViewLayout = parent.getSingleBattleBarViewLayout();
        f0 f0Var = null;
        if (singleBattleBarViewLayout != null) {
            ViewParent parent2 = singleBattleBarViewLayout.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(singleBattleBarViewLayout);
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.f6568h = 0;
            layoutParams.f6560d = 0;
            layoutParams.f6566g = 0;
            layoutParams.setMargins(0, lk.a(a3.f181960a, 172), 0, 0);
            parent.addView(singleBattleBarViewLayout, layoutParams);
        }
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        View singleBattleBarViewLayout2 = parent.getSingleBattleBarViewLayout();
        if (singleBattleBarViewLayout2 != null) {
            layoutParams2.f6570i = singleBattleBarViewLayout2.getId();
            layoutParams2.setMargins(0, lk.a(a3.f181960a, 16), 0, 0);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            layoutParams2.f6568h = 0;
            layoutParams2.setMargins(0, lk.a(a3.f181960a, 172), 0, 0);
        }
        layoutParams2.f6560d = 0;
        layoutParams2.f6566g = 0;
        parent.addView(firstItemView, layoutParams2);
    }
}
