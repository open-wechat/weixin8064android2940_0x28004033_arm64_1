package vm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import um1.a0;
import um1.g0;
import wq4.s20;

/* loaded from: classes13.dex */
public class g extends a {

    /* renamed from: g, reason: collision with root package name */
    public View f384609g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f384610h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f384611i;

    /* renamed from: j, reason: collision with root package name */
    public View f384612j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f384613k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f384614l;

    /* renamed from: m, reason: collision with root package name */
    public View f384615m;

    /* renamed from: n, reason: collision with root package name */
    public View f384616n;

    /* renamed from: o, reason: collision with root package name */
    public View f384617o;

    @Override // vm1.a
    public void g() {
        this.f384609g = this.f384583c.findViewById(R.id.kri);
        this.f384610h = (TextView) this.f384583c.findViewById(R.id.krk);
        this.f384611i = (TextView) this.f384583c.findViewById(R.id.krj);
        this.f384612j = this.f384583c.findViewById(R.id.ahi);
        this.f384613k = (TextView) this.f384583c.findViewById(R.id.ahk);
        this.f384614l = (TextView) this.f384583c.findViewById(R.id.ahj);
        this.f384616n = this.f384583c.findViewById(R.id.bcu);
        this.f384617o = this.f384583c.findViewById(R.id.b89);
    }

    @Override // vm1.a
    public void h() {
        s20 s20Var;
        s20 s20Var2;
        if (this.f384581a.x0().f397578s == null || this.f384581a.x0().f397578s.size() <= 0) {
            m2.j("MicroMsg.CardWidgetInvoice", "primary_fields is null", null);
        } else {
            LinkedList linkedList = this.f384581a.x0().f397578s;
            if (linkedList.size() == 1) {
                s20Var2 = (s20) linkedList.get(0);
                s20Var = null;
            } else {
                s20 s20Var3 = (s20) linkedList.get(0);
                s20Var = (s20) linkedList.get(1);
                s20Var2 = s20Var3;
            }
            if (s20Var2 != null) {
                View view = this.f384609g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "uppdatePrimaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "uppdatePrimaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f384610h.setText(s20Var2.f409521d);
                this.f384611i.setText(s20Var2.f409522e);
                if (!TextUtils.isEmpty(s20Var2.f409526i)) {
                    this.f384610h.setTextColor(a0.d(s20Var2.f409526i));
                }
                if (!TextUtils.isEmpty(s20Var2.f409527m)) {
                    this.f384611i.setTextColor(a0.d(s20Var2.f409527m));
                }
            }
            if (s20Var != null) {
                View view2 = this.f384612j;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "uppdatePrimaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "uppdatePrimaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f384613k.setText(s20Var.f409521d);
                this.f384614l.setText(s20Var.f409522e);
                if (!TextUtils.isEmpty(s20Var.f409526i)) {
                    this.f384613k.setTextColor(a0.d(s20Var.f409526i));
                }
                if (!TextUtils.isEmpty(s20Var.f409527m)) {
                    this.f384614l.setTextColor(a0.d(s20Var.f409527m));
                }
            }
        }
        if (this.f384581a.z() && !this.f384581a.v0()) {
            m2.j("MicroMsg.CardWidgetInvoice", "is not invoice, don't updateCardSecondaryFieldListView", null);
        } else if (this.f384581a.q0().f416324q == null || this.f384581a.q0().f416324q.size() < 1) {
            View view3 = this.f384615m;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "updateCardSecondaryFieldListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "updateCardSecondaryFieldListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById = this.f384583c.findViewById(R.id.b89);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "updateCardSecondaryFieldListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "updateCardSecondaryFieldListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            if (this.f384615m == null) {
                this.f384615m = ((ViewStub) this.f384583c.findViewById(R.id.bbt)).inflate();
            }
            View viewFindViewById2 = this.f384583c.findViewById(R.id.b89);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "updateCardSecondaryFieldListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "updateCardSecondaryFieldListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f384615m;
            cm1.j jVar = this.f384581a;
            View.OnClickListener onClickListener = this.f384586f;
            LinkedList linkedList2 = jVar.q0().f416324q;
            if (linkedList2.size() == 1) {
                View viewFindViewById3 = view4.findViewById(R.id.bbx);
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/card/util/CardViewUtil", "updateCardSecondaryFieldListView", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/card/util/CardViewUtil", "updateCardSecondaryFieldListView", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                s20 s20Var4 = (s20) linkedList2.get(0);
                ((TextView) view4.findViewById(R.id.mg_)).setText(s20Var4.f409521d);
                ((TextView) view4.findViewById(R.id.mg7)).setText(s20Var4.f409522e);
                view4.findViewById(R.id.bbx).setOnClickListener(onClickListener);
                if (!TextUtils.isEmpty(s20Var4.f409526i)) {
                    ((TextView) view4.findViewById(R.id.mg_)).setTextColor(a0.d(s20Var4.f409526i));
                }
                if (!TextUtils.isEmpty(s20Var4.f409527m)) {
                    ((TextView) view4.findViewById(R.id.mg7)).setTextColor(a0.d(s20Var4.f409527m));
                }
                View viewFindViewById4 = view4.findViewById(R.id.bby);
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/card/util/CardViewUtil", "updateCardSecondaryFieldListView", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/card/util/CardViewUtil", "updateCardSecondaryFieldListView", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (linkedList2.size() >= 2) {
                s20 s20Var5 = (s20) linkedList2.get(0);
                ((TextView) view4.findViewById(R.id.mg_)).setText(s20Var5.f409521d);
                ((TextView) view4.findViewById(R.id.mg7)).setText(s20Var5.f409522e);
                if (!TextUtils.isEmpty(s20Var5.f409526i)) {
                    ((TextView) view4.findViewById(R.id.mg_)).setTextColor(a0.d(s20Var5.f409526i));
                }
                if (!TextUtils.isEmpty(s20Var5.f409527m)) {
                    ((TextView) view4.findViewById(R.id.mg7)).setTextColor(a0.d(s20Var5.f409527m));
                }
                s20 s20Var6 = (s20) linkedList2.get(1);
                ((TextView) view4.findViewById(R.id.mga)).setText(s20Var6.f409521d);
                ((TextView) view4.findViewById(R.id.mg8)).setText(s20Var6.f409522e);
                if (!TextUtils.isEmpty(s20Var6.f409526i)) {
                    ((TextView) view4.findViewById(R.id.mga)).setTextColor(a0.d(s20Var6.f409526i));
                }
                if (!TextUtils.isEmpty(s20Var6.f409527m)) {
                    ((TextView) view4.findViewById(R.id.mg8)).setTextColor(a0.d(s20Var6.f409527m));
                }
                view4.findViewById(R.id.bbx).setOnClickListener(onClickListener);
                view4.findViewById(R.id.bby).setOnClickListener(onClickListener);
            }
        }
        if (this.f384581a.C()) {
            View view5 = this.f384616n;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view5, arrayList8.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view6 = this.f384616n;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view6, arrayList9.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) this.f384616n.findViewById(R.id.bc6);
            if (TextUtils.isEmpty(this.f384581a.x0().T)) {
                g0.e(textView, this.f384581a.q0().f416314d);
            } else {
                textView.setText(this.f384581a.x0().T);
            }
        }
        if (this.f384581a.q0().f416333z == null && this.f384581a.C()) {
            View view7 = this.f384617o;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view7, arrayList10.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view8 = this.f384617o;
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(8);
        Collections.reverse(arrayList11);
        ie0.a.d(view8, arrayList11.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/card/widget/CardWidgetInvoice", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
