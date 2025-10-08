package tm1;

import android.content.res.ColorStateList;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class e extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365766b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f365767c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f365768d;

    @Override // tm1.m
    public void c() {
        this.f365766b = b(R.id.f39507ng);
        this.f365767c = (TextView) b(R.id.f39508nh);
        this.f365768d = (TextView) b(R.id.bbj);
        this.f365767c.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
        View view = this.f365766b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365766b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.m
    public void e() {
        com.tencent.mm.plugin.card.ui.b0 b0Var = (com.tencent.mm.plugin.card.ui.b0) this.f365826a;
        cm1.j jVar = b0Var.E;
        MMActivity mMActivity = b0Var.f89558e;
        View view = this.f365766b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (TextUtils.isEmpty(jVar.x0().F)) {
            this.f365767c.setVisibility(8);
        } else {
            this.f365767c.setVisibility(0);
            this.f365767c.setText(jVar.x0().F);
            if (jVar.i() || !((!jVar.z() || !jVar.d()) && jVar.z() && jVar.o())) {
                this.f365767c.setTextColor(mMActivity.getResources().getColor(R.color.f36366ab0));
            } else {
                this.f365767c.setTextColor(mMActivity.getResources().getColor(R.color.f35616gy));
                this.f365766b.setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
            }
        }
        View viewFindViewById = this.f365766b.findViewById(R.id.f40268bc0);
        if (!((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89559f.f()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f365768d.setText(mMActivity.getString(R.string.av6));
        this.f365768d.setTextColor(mMActivity.getResources().getColor(R.color.f36366ab0));
        int dimensionPixelOffset = mMActivity.getResources().getDimensionPixelOffset(R.dimen.i_);
        Button button = (Button) this.f365766b.findViewById(R.id.bbh);
        ShapeDrawable shapeDrawableL = um1.a0.l(mMActivity, mMActivity.getResources().getColor(R.color.aaw), dimensionPixelOffset);
        ShapeDrawable shapeDrawableN = um1.a0.n(mMActivity, mMActivity.getResources().getColor(R.color.aaw), dimensionPixelOffset);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableN);
        stateListDrawable.addState(new int[0], shapeDrawableL);
        button.setBackgroundDrawable(stateListDrawable);
        button.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, new int[0]}, new int[]{um1.a0.d(jVar.x0().f397571p), mMActivity.getResources().getColor(R.color.aaw)}));
        button.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
        View viewFindViewById2 = this.f365766b.findViewById(R.id.f42301jk1);
        View viewFindViewById3 = this.f365766b.findViewById(R.id.b_q);
        if (jVar.x0().U == 1) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/card/ui/view/CardAdvertiseView", "updateAdvertise", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
