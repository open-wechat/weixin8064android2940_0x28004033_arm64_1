package tm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.na0;
import wq4.s20;

/* loaded from: classes6.dex */
public class q extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365832b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f365833c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f365834d = false;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365832b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailTableView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardDetailTableView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        if (this.f365832b == null) {
            this.f365832b = ((ViewStub) b(R.id.b9o)).inflate();
        }
        na0 na0Var = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E.q0().f416333z;
        ((TextView) this.f365832b.findViewById(R.id.cwf)).setText(na0Var.f405529d);
        LinkedList linkedList = na0Var.f405532g;
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.f365832b.findViewById(R.id.cwe);
        this.f365833c = linearLayout;
        linearLayout.removeAllViews();
        LinkedList linkedList2 = na0Var.f405532g;
        LayoutInflater layoutInflater = (LayoutInflater) ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89558e.getSystemService("layout_inflater");
        if (na0Var.f405531f >= linkedList2.size() || this.f365834d) {
            View viewFindViewById = this.f365832b.findViewById(R.id.cwd);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailTableView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDetailTableView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            for (int i16 = 0; i16 < linkedList2.size(); i16++) {
                TextView textView = (TextView) layoutInflater.inflate(R.layout.f44469re, (ViewGroup) null, false);
                textView.setText(((s20) linkedList2.get(i16)).f409521d);
                this.f365833c.addView(textView);
            }
            this.f365833c.invalidate();
            return;
        }
        for (int i17 = 0; i17 < na0Var.f405531f; i17++) {
            TextView textView2 = (TextView) layoutInflater.inflate(R.layout.f44469re, (ViewGroup) null, false);
            textView2.setText(((s20) linkedList2.get(i17)).f409521d);
            this.f365833c.addView(textView2);
        }
        this.f365833c.invalidate();
        View viewFindViewById2 = this.f365832b.findViewById(R.id.cwd);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDetailTableView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardDetailTableView", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f365832b.findViewById(R.id.cwd).setOnClickListener(new p(this, na0Var, linkedList2, layoutInflater));
    }
}
