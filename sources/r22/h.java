package r22;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import gf5.us;
import java.util.ArrayList;
import java.util.Collections;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import to2.j2;
import wq4.gm6;
import wq4.vr2;
import wq4.w30;
import wq4.wt2;

/* loaded from: classes2.dex */
public final class h extends b22.d {
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public float G;
    public final oh5.g H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.B = oh5.h.a(new f(activity));
        this.C = oh5.h.a(new b(activity));
        this.D = oh5.h.a(new a(this));
        oh5.i iVar = oh5.i.f319905f;
        this.E = oh5.h.b(iVar, new c(this));
        this.F = oh5.h.b(iVar, new d(this));
        this.G = -1.0f;
        this.H = oh5.h.a(g.f341526d);
    }

    @Override // b22.d, b22.q
    public void E3() throws Resources.NotFoundException {
        super.E3();
        LinearLayout linearLayout = (LinearLayout) getActivity().findViewById(R.id.r6w);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new e(this));
        }
        oh5.g gVar = this.F;
        TextView textView = (TextView) gVar.getValue();
        kotlin.jvm.internal.o.f(textView, "<get-designerTextView>(...)");
        sj.b(textView);
        oh5.g gVar2 = this.H;
        us usVar = ((j2) ((np2.j) ((oh5.n) gVar2).getValue())).f366268e;
        String str = "";
        String str2 = usVar != null ? usVar.f245120g[3] ? usVar.f245119f : "" : null;
        boolean z16 = true;
        if (!(str2 == null || str2.length() == 0)) {
            ((TextView) gVar.getValue()).setText(str2);
        }
        us usVar2 = ((j2) ((np2.j) ((oh5.n) gVar2).getValue())).f366268e;
        if (usVar2 == null) {
            str = null;
        } else if (usVar2.f245120g[2]) {
            str = usVar2.f245118e;
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        oh5.g gVar3 = this.E;
        if (z16) {
            WeImageView weImageView = (WeImageView) gVar3.getValue();
            Activity context = getContext();
            Object obj = u3.j.f369215a;
            weImageView.setIconColor(u3.f.a(context, R.color.Brand_100));
            return;
        }
        ((WeImageView) gVar3.getValue()).setEnableColorFilter(false);
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        z3 z3Var = new z3(str, f40.f119622f);
        WeImageView weImageView2 = (WeImageView) gVar3.getValue();
        kotlin.jvm.internal.o.f(weImageView2, "<get-designerIconView>(...)");
        dVarE.c(z3Var, weImageView2, p1Var.h(o1.C));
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
        if (this.G == fAbs) {
            return;
        }
        this.G = fAbs;
        ((View) ((oh5.n) this.D).getValue()).setTranslationY((1.0f - fAbs) * ((Number) ((oh5.n) this.C).getValue()).intValue());
    }

    @Override // b22.d
    public z12.g L3() {
        return new s22.b(getActivity(), (vr2) this.f11289d);
    }

    @Override // b22.d
    public String M3() {
        wt2 wt2Var;
        gm6 gm6Var;
        w30 w30Var;
        vr2 vr2Var = (vr2) this.f11289d;
        String str = (vr2Var == null || (wt2Var = (wt2) vr2Var.getCustom(23)) == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null || (w30Var = gm6Var.f400054g) == null) ? null : w30Var.f413113d;
        return str == null ? "" : str;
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
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicActionBarUIC", "onCreateAfter", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicActionBarUIC", "onCreateAfter", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((View) ((oh5.n) gVar).getValue()).setTranslationY(((Number) ((oh5.n) this.C).getValue()).intValue());
    }
}
