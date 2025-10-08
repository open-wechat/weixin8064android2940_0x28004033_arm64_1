package tm1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.s4;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.s20;

/* loaded from: classes13.dex */
public class c0 extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365763b;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365763b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardOperateFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardOperateFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() throws Resources.NotFoundException {
        if (this.f365763b == null) {
            this.f365763b = ((ViewStub) b(R.id.bb7)).inflate();
        }
        s4 s4Var = this.f365826a;
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).E;
        MMActivity mMActivity = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89558e;
        s20 s20Var = jVar.q0().f416331x;
        View view = this.f365763b;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.bb8);
            textView.setText(s20Var.f409521d);
            textView.setTextColor(um1.a0.d(jVar.x0().f397571p));
            TextView textView2 = (TextView) this.f365763b.findViewById(R.id.bb6);
            LinearLayout linearLayout = (LinearLayout) this.f365763b.findViewById(R.id.bct);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            if (jVar.o()) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                if (TextUtils.isEmpty(s20Var.f409523f)) {
                    textView2.setVisibility(8);
                    layoutParams.height = mMActivity.getResources().getDimensionPixelOffset(R.dimen.f37001qt);
                } else {
                    textView2.setText(s20Var.f409523f);
                    textView2.setVisibility(0);
                    layoutParams.height = mMActivity.getResources().getDimensionPixelOffset(R.dimen.f37000qs);
                    layoutParams2.bottomMargin = mMActivity.getResources().getDimensionPixelSize(R.dimen.f36380f);
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                    layoutParams3.topMargin = mMActivity.getResources().getDimensionPixelSize(R.dimen.f36380f);
                    textView2.setLayoutParams(layoutParams3);
                    textView2.invalidate();
                }
                layoutParams2.height = mMActivity.getResources().getDimensionPixelSize(R.dimen.f37002qu);
                textView.setLayoutParams(layoutParams2);
                textView.invalidate();
                int dimensionPixelSize = mMActivity.getResources().getDimensionPixelSize(R.dimen.f37004qw);
                String str = jVar.x0().f397571p;
                ShapeDrawable shapeDrawableL = um1.a0.l(mMActivity, um1.a0.d(str), dimensionPixelSize);
                ShapeDrawable shapeDrawableN = um1.a0.n(mMActivity, um1.a0.d(str), dimensionPixelSize);
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableN);
                stateListDrawable.addState(new int[0], shapeDrawableL);
                textView.setBackgroundDrawable(stateListDrawable);
                textView.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, new int[0]}, new int[]{mMActivity.getResources().getColor(R.color.f36366ab0), um1.a0.d(jVar.x0().f397571p)}));
                linearLayout.setBackgroundDrawable(null);
                textView.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
            } else {
                if (TextUtils.isEmpty(s20Var.f409523f)) {
                    textView2.setVisibility(8);
                    layoutParams.height = mMActivity.getResources().getDimensionPixelOffset(R.dimen.f37013r5);
                } else {
                    textView2.setText(s20Var.f409523f);
                    textView2.setVisibility(0);
                    layoutParams.height = mMActivity.getResources().getDimensionPixelOffset(R.dimen.f37012r4);
                }
                linearLayout.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
            }
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.invalidate();
            this.f365763b.invalidate();
            if (jVar.o()) {
            }
        }
    }
}
