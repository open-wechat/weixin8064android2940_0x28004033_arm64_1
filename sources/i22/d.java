package i22;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Collections;
import wq4.vr2;

/* loaded from: classes.dex */
public final class d extends b22.d {
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public float E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.B = oh5.h.a(new c(activity));
        this.C = oh5.h.a(new b(activity));
        this.D = oh5.h.a(new a(this));
        this.E = -1.0f;
    }

    @Override // b22.d
    public void K3(AppBarLayout view, float f16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.K3(view, f16);
        float fAbs = Math.abs(f16) / ((Number) ((oh5.n) this.B).getValue()).intValue();
        if (fAbs > 1.0f) {
            fAbs = 1.0f;
        }
        if (fAbs < 0.0f) {
            fAbs = 0.0f;
        }
        if (this.E == fAbs) {
            return;
        }
        this.E = fAbs;
        ((View) ((oh5.n) this.D).getValue()).setTranslationY((1.0f - fAbs) * ((Number) ((oh5.n) this.C).getValue()).intValue());
    }

    @Override // b22.d
    public z12.g L3() {
        return new h22.i((vr2) this.f11289d, getActivity());
    }

    @Override // b22.d
    public String M3() {
        return "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        oh5.g gVar = this.D;
        View view = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicActionBarUIC", "onCreateAfter", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicActionBarUIC", "onCreateAfter", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((View) ((oh5.n) gVar).getValue()).setTranslationY(((Number) ((oh5.n) this.C).getValue()).intValue());
    }
}
