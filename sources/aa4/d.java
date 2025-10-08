package aa4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import wq4.ym0;

/* loaded from: classes9.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ym0 f2079d;

    /* renamed from: e */
    public final /* synthetic */ TextView f2080e;

    /* renamed from: f */
    public final /* synthetic */ Context f2081f;

    /* renamed from: g */
    public final /* synthetic */ h f2082g;

    public d(h hVar, ym0 ym0Var, TextView textView, Context context) {
        this.f2082g = hVar;
        this.f2079d = ym0Var;
        this.f2080e = textView;
        this.f2081f = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f2082g;
        HashSet hashSet = (HashSet) hVar.f2091e;
        ym0 ym0Var = this.f2079d;
        boolean zContains = hashSet.contains(ym0Var);
        Context context = this.f2081f;
        TextView textView = this.f2080e;
        if (zContains) {
            ((HashSet) hVar.f2091e).remove(ym0Var);
            textView.setTextColor(context.getResources().getColor(R.color.a98));
            textView.setBackgroundResource(R.drawable.b7q);
        } else {
            ((HashSet) hVar.f2091e).add(ym0Var);
            textView.setTextColor(context.getResources().getColor(R.color.a97));
            textView.setBackgroundResource(R.drawable.b7p);
        }
        if (((HashSet) hVar.f2091e).isEmpty()) {
            hVar.f2094h.setText(hVar.f2097n.f415325e);
        } else {
            hVar.f2094h.setText(context.getString(R.string.k03));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
