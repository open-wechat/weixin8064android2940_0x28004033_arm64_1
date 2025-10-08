package vi2;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f382285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f382286e;

    public j2(CheckBox checkBox, p2 p2Var) {
        this.f382285d = checkBox;
        this.f382286e = p2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostLocationUIC$showGroupPurchaseSharePlanDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zIsChecked = this.f382285d.isChecked();
        p2 p2Var = this.f382286e;
        if (zIsChecked) {
            p2Var.C3();
        } else {
            String string = p2Var.getContext().getResources().getString(R.string.f47201dd0);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            zn2.a aVar = new zn2.a(string, 0, false, new f2(p2Var));
            View viewInflate = ad.b(p2Var.getContext()).inflate(R.layout.f44922b93, (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.mhz);
            if (textView != null) {
                sj.a(textView);
            }
            NeatTextView neatTextView = (NeatTextView) viewInflate.findViewById(R.id.mic);
            if (neatTextView != null) {
                CharSequence charSequenceA = neatTextView.a();
                SpannableString spannableString = new SpannableString(charSequenceA);
                spannableString.setSpan(new rj(charSequenceA.toString(), p2Var.getContext().getResources().getColor(R.color.Link_100), p2Var.getContext().getResources().getColor(R.color.a9e), false, false, new d2(p2Var)), 0, charSequenceA.length(), 17);
                neatTextView.b(spannableString);
            }
            View viewInflate2 = ad.b(p2Var.getContext()).inflate(R.layout.ba8, (ViewGroup) null, false);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.qxi);
            if (textView2 != null) {
                textView2.setText(p2Var.getResources().getString(R.string.f46344t6));
            }
            if (textView2 != null) {
                sj.a(textView2);
            }
            com.tencent.mm.ui.widget.dialog.o3 o3VarD = zn2.e.f446370a.d(p2Var.getContext(), viewInflate, aVar, viewInflate2);
            Button button = o3VarD.f198552x;
            kotlin.jvm.internal.o.f(button, "getBtnSingle(...)");
            sj.a(button);
            textView2.setOnClickListener(new e2(o3VarD));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostLocationUIC$showGroupPurchaseSharePlanDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
