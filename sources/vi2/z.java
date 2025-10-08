package vi2;

import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderPostTextModifyView;
import com.tencent.mm.plugin.finder.view.ko;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import pp2.f5;
import sf2.n6;
import sf2.p6;

/* loaded from: classes2.dex */
public final class z implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p6 f382453e;

    public z(u0 u0Var, p6 p6Var) {
        this.f382452d = u0Var;
        this.f382453e = p6Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        u0 u0Var = this.f382452d;
        u0Var.getClass();
        p6 p6Var = p6.f355523e;
        boolean z16 = false;
        p6 textType = this.f382453e;
        boolean z17 = textType == p6Var && u0Var.F3(u0Var.E, u0Var.F) != null;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf != null && numValueOf.intValue() == 1) {
                sf2.k kVar = z17 ? sf2.k.f355437e : sf2.k.f355436d;
                FinderPostTextModifyView finderPostTextModifyView = u0Var.G;
                if (finderPostTextModifyView != null) {
                    String text = u0Var.D;
                    int i17 = u0Var.E;
                    int i18 = u0Var.F;
                    kotlin.jvm.internal.o.g(text, "text");
                    kotlin.jvm.internal.o.g(textType, "textType");
                    finderPostTextModifyView.f123611s = textType;
                    if (!finderPostTextModifyView.g(i17, i18, textType)) {
                        finderPostTextModifyView.j(text, i17, i18);
                        String str = finderPostTextModifyView.f123608p;
                        finderPostTextModifyView.p(str, str, finderPostTextModifyView.f123611s, false);
                        int length = str.length() - finderPostTextModifyView.f123608p.length();
                        finderPostTextModifyView.o(length, finderPostTextModifyView.f123609q);
                        finderPostTextModifyView.q(new n6(finderPostTextModifyView.f123608p, str, finderPostTextModifyView.f123609q, finderPostTextModifyView.f123610r + length, finderPostTextModifyView.f123611s, sf2.a.f355240f, kVar, 0, null, 0L, y61.h.CTRL_INDEX, null));
                        finderPostTextModifyView.n();
                        finderPostTextModifyView.k();
                        ko koVar = finderPostTextModifyView.f123616x;
                        if (koVar != null) {
                            ((u0) koVar).W3(finderPostTextModifyView.f123608p, str, finderPostTextModifyView.f123609q, finderPostTextModifyView.f123610r, finderPostTextModifyView.f123611s, false, true);
                        }
                    }
                }
                u0Var.E3(textType == p6Var ? u0Var.f382394J : u0Var.K);
                return;
            }
            return;
        }
        if (z17) {
            FinderPostTextModifyView finderPostTextModifyView2 = u0Var.G;
            if (finderPostTextModifyView2 != null && finderPostTextModifyView2.b(u0Var.D, u0Var.E, u0Var.F, textType)) {
                z16 = true;
            }
            if (z16) {
                f5 f5Var = (f5) bv4.n0.c(f5.class);
                AppCompatActivity activity = u0Var.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((w6) f5Var).gf((MMActivity) activity, 20001, null, 1);
                return;
            }
            return;
        }
        FinderPostTextModifyView finderPostTextModifyView3 = u0Var.G;
        if (finderPostTextModifyView3 != null) {
            String text2 = u0Var.D;
            int i19 = u0Var.E;
            int i26 = u0Var.F;
            kotlin.jvm.internal.o.g(text2, "text");
            kotlin.jvm.internal.o.g(textType, "textType");
            finderPostTextModifyView3.f123611s = textType;
            if (!finderPostTextModifyView3.g(i19, i26, textType)) {
                finderPostTextModifyView3.j(text2, i19, i26);
                finderPostTextModifyView3.f123600e.setVisibility(8);
                View view = finderPostTextModifyView3.f123603h;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView", "showModify", "(Ljava/lang/String;IILcom/tencent/mm/plugin/finder/model/TextType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView", "showModify", "(Ljava/lang/String;IILcom/tencent/mm/plugin/finder/model/TextType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RecyclerView recyclerView = finderPostTextModifyView3.f123607o;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                finderPostTextModifyView3.f123605m.setText(finderPostTextModifyView3.getContext().getResources().getString(R.string.nqi, finderPostTextModifyView3.f123608p));
                finderPostTextModifyView3.f123604i.requestFocus();
                ko koVar2 = finderPostTextModifyView3.f123616x;
                if (koVar2 != null) {
                    ((u0) koVar2).C3();
                }
            }
        }
        AppCompatActivity activity2 = u0Var.getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity2).showVKB();
    }
}
