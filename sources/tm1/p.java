package tm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.na0;
import wq4.s20;

/* loaded from: classes6.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ na0 f365828d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f365829e;

    /* renamed from: f */
    public final /* synthetic */ LayoutInflater f365830f;

    /* renamed from: g */
    public final /* synthetic */ q f365831g;

    public p(q qVar, na0 na0Var, LinkedList linkedList, LayoutInflater layoutInflater) {
        this.f365831g = qVar;
        this.f365828d = na0Var;
        this.f365829e = linkedList;
        this.f365830f = layoutInflater;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardDetailTableView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f365831g;
        qVar.f365834d = true;
        View viewFindViewById = qVar.f365832b.findViewById(R.id.cwd);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailTableView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDetailTableView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = this.f365828d.f405531f;
        while (true) {
            LinkedList linkedList = this.f365829e;
            if (i16 >= linkedList.size()) {
                qVar.f365833c.invalidate();
                ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardDetailTableView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                TextView textView = (TextView) this.f365830f.inflate(R.layout.re, (ViewGroup) null, false);
                textView.setText(((s20) linkedList.get(i16)).f409521d);
                qVar.f365833c.addView(textView);
                i16++;
            }
        }
    }
}
