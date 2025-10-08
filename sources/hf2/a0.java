package hf2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Iterator;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a0 extends b22.l {
    public static int E = -1;
    public ViewGroup A;
    public TextView B;
    public ProgressBar C;
    public ViewGroup D;

    /* renamed from: y, reason: collision with root package name */
    public String f261096y;

    /* renamed from: z, reason: collision with root package name */
    public String f261097z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f261096y = "";
        this.f261097z = "";
    }

    @Override // b22.l
    public int k4() {
        return R.layout.b2m;
    }

    @Override // b22.l
    public void n4() {
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f261096y = stringExtra;
        getIntent().getIntExtra("key_finder_member_visitor_status", 0);
        View viewFindViewById = findViewById(R.id.f40819dg3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.A = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.m2g);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.B = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.lbi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.C = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f42257jf1);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.D = (ViewGroup) viewFindViewById4;
        TabLayout tabLayout = this.f125649g;
        if (tabLayout == null) {
            return;
        }
        tabLayout.setTabRippleColor(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1000 && i17 == -1) {
            FinderTabUIC.h4(this, 1, false, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        E = -1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (E != -1) {
            Iterator it = T3().iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                po2.i iVar = (po2.i) it.next();
                if ((iVar instanceof a22.a) && ((a22.a) iVar).f797l == E) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 != -1) {
                FinderTabUIC.h4(this, i16, false, 2, null);
            }
        }
        E = -1;
    }

    @Override // b22.l
    public void q4(int i16, String str) {
        super.q4(i16, str);
        ViewGroup viewGroup = this.A;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        viewGroup.setVisibility(0);
        TextView textView = this.B;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        textView.setVisibility(0);
        ProgressBar progressBar = this.C;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("progressView");
            throw null;
        }
        progressBar.setVisibility(8);
        ViewGroup viewGroup2 = this.A;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(new y(this));
        } else {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
    }

    @Override // b22.l
    public void v4() {
        ViewGroup viewGroup = this.A;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        viewGroup.setVisibility(0);
        TextView textView = this.B;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        textView.setVisibility(8);
        ProgressBar progressBar = this.C;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("progressView");
            throw null;
        }
        progressBar.setVisibility(0);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        this.f261097z = String.valueOf(getIntent().getStringExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION"));
        e65.d dVarS = ah0.v.S(new if2.b(al2VarJ3, this.f261096y, this.f261097z, 0).j(), new z(this));
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        dVarS.m((MMFinderUI) activity);
    }

    public final void x4(Integer num, Integer num2, FinderHomeTabFragment fragment) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        if (num == null || num.intValue() <= 0) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder("+");
            int iIntValue = num.intValue();
            if (iIntValue > 99) {
                iIntValue = 99;
            }
            sb6.append(iIntValue);
            string = sb6.toString();
        }
        if ((num2 != null ? num2.intValue() : 0) > 0) {
            kotlin.jvm.internal.o.d(num2);
            if (num2.intValue() > 999) {
                String str = fragment.f121581q;
                kotlin.jvm.internal.o.d(str);
                string2 = str.concat("(999+)");
            } else {
                StringBuilder sb7 = new StringBuilder();
                String str2 = fragment.f121581q;
                kotlin.jvm.internal.o.d(str2);
                sb7.append(str2);
                sb7.append('(');
                sb7.append(num2);
                sb7.append(')');
                string2 = sb7.toString();
            }
        } else {
            string2 = fragment.f121581q;
            kotlin.jvm.internal.o.d(string2);
        }
        ff2.l lVar = new ff2.l(getContext(), -1, string2, false, fragment.f121580p, 0, R.layout.f45089di0, false);
        lVar.f228691r = string;
        FinderTabUIC.E3(this, lVar, fragment, false, 4, null);
    }
}
