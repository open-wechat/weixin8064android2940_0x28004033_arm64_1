package tm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.s20;

/* loaded from: classes13.dex */
public class e0 extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365769b;

    /* renamed from: c, reason: collision with root package name */
    public View f365770c;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365769b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f365770c;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        int i16;
        int i17;
        com.tencent.mm.plugin.card.ui.b0 b0Var = (com.tencent.mm.plugin.card.ui.b0) this.f365826a;
        cm1.j jVar = b0Var.E;
        qm1.g gVar = b0Var.f89559f;
        if (jVar.q0().f416324q != null && jVar.q0().f416324q.size() > 1) {
            if (this.f365769b == null) {
                this.f365769b = ((ViewStub) b(R.id.bbv)).inflate();
            }
            View view = this.f365770c;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.card.ui.b0 b0Var2 = (com.tencent.mm.plugin.card.ui.b0) this.f365826a;
            MMActivity mMActivity = b0Var2.f89558e;
            View view2 = this.f365769b;
            View.OnClickListener onClickListener = b0Var2.X;
            LinkedList linkedList = jVar.q0().f416324q;
            int iD = um1.a0.d(jVar.x0().f397571p);
            ViewGroup viewGroup = (ViewGroup) view2;
            viewGroup.removeAllViews();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                s20 s20Var = (s20) it.next();
                View viewInflate = ad.b(mMActivity).inflate(R.layout.f44452qx, viewGroup, false);
                viewInflate.setId(R.id.bbw);
                viewInflate.setTag(Integer.valueOf(linkedList.indexOf(s20Var)));
                viewInflate.setOnClickListener(onClickListener);
                if (TextUtils.isEmpty(s20Var.f409524g) && x8.K0(s20Var.f409530p)) {
                    viewInflate.setEnabled(false);
                }
                ((TextView) viewInflate.findViewById(R.id.mg9)).setText(s20Var.f409521d);
                TextView textView = (TextView) viewInflate.findViewById(R.id.mg6);
                textView.setText(s20Var.f409522e);
                textView.setTextColor(iD);
                viewGroup.addView(viewInflate);
                if (linkedList.indexOf(s20Var) + 1 != linkedList.size()) {
                    viewGroup.addView(ad.b(mMActivity).inflate(R.layout.f44453qy, viewGroup, false));
                }
            }
            if (!jVar.o() || jVar.q0().f416331x == null || TextUtils.isEmpty(jVar.q0().f416331x.f409521d)) {
                i17 = R.drawable.f38748ap3;
            } else {
                View view3 = this.f365769b;
                i17 = R.drawable.f38748ap3;
                view3.setBackgroundResource(R.drawable.f38748ap3);
            }
            if (jVar.o() || !gVar.a()) {
                return;
            }
            this.f365769b.setBackgroundResource(i17);
            return;
        }
        if (jVar.q0().f416324q == null || jVar.q0().f416324q.size() != 1) {
            View view4 = this.f365769b;
            if (view4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = this.f365770c;
            if (view5 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (this.f365770c == null) {
            this.f365770c = ((ViewStub) b(R.id.bbu)).inflate();
        }
        View view6 = this.f365769b;
        if (view6 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/card/ui/view/CardSecondaryFieldView", "updateCardSecondaryFieldView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view7 = this.f365770c;
        View.OnClickListener onClickListener2 = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X;
        LinkedList linkedList2 = jVar.q0().f416324q;
        if (linkedList2.size() == 1) {
            View viewFindViewById = view7.findViewById(R.id.bbx);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/card/util/CardViewUtil", "updateCardSecondaryFieldSingleView", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/util/CardViewUtil", "updateCardSecondaryFieldSingleView", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s20 s20Var2 = (s20) linkedList2.get(0);
            ((TextView) view7.findViewById(R.id.mg_)).setText(s20Var2.f409521d);
            ((TextView) view7.findViewById(R.id.mg7)).setText(s20Var2.f409522e);
            ((TextView) view7.findViewById(R.id.mg7)).setTextColor(um1.a0.d(jVar.x0().f397571p));
            view7.findViewById(R.id.bbx).setOnClickListener(onClickListener2);
            if (TextUtils.isEmpty(s20Var2.f409524g)) {
                view7.findViewById(R.id.bbx).setEnabled(false);
            }
        }
        if (!jVar.o() || jVar.q0().f416331x == null || TextUtils.isEmpty(jVar.q0().f416331x.f409521d)) {
            i16 = R.drawable.f38748ap3;
        } else {
            View view8 = this.f365770c;
            i16 = R.drawable.f38748ap3;
            view8.setBackgroundResource(R.drawable.f38748ap3);
        }
        if (jVar.o() || !gVar.a()) {
            return;
        }
        this.f365770c.setBackgroundResource(i16);
    }
}
