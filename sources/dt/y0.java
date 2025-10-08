package dt;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpannableString f215927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f215928e;

    public y0(SpannableString spannableString, a1 a1Var) {
        this.f215927d = spannableString;
        this.f215928e = a1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailTextItemConvert$onBindContainerView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Context context = view.getContext();
        TextView textView = (TextView) view;
        SpannableString spannableString = new SpannableString(textView.getText());
        spannableString.setSpan(new BackgroundColorSpan(context.getResources().getColor(R.color.FG_3)), 0, textView.getText().length(), 33);
        textView.setText(spannableString);
        o55.r rVar = new o55.r(context, textView);
        rVar.C = true;
        SpannableString spannableString2 = this.f215927d;
        a1 a1Var = this.f215928e;
        rVar.f316751y = new v0(context, rVar, spannableString2, a1Var);
        rVar.f316750x = new w0(textView, context, spannableString2, a1Var);
        rVar.L = new x0(textView, spannableString2);
        Object tag = view.getTag(R.id.ohu);
        int[] iArr = tag instanceof int[] ? (int[]) tag : null;
        if (iArr == null) {
            ie0.a.i(false, this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailTextItemConvert$onBindContainerView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        rVar.n(iArr[0], iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailTextItemConvert$onBindContainerView$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
