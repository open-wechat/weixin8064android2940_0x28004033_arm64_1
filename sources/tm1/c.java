package tm1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.s4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ev2;

/* loaded from: classes13.dex */
public class c extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365758b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f365759c;

    /* renamed from: d, reason: collision with root package name */
    public cm1.j f365760d;

    /* renamed from: e, reason: collision with root package name */
    public MMActivity f365761e;

    /* renamed from: f, reason: collision with root package name */
    public qm1.g f365762f;

    @Override // tm1.m
    public void c() {
        s4 s4Var = this.f365826a;
        this.f365761e = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89558e;
        this.f365762f = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89559f;
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365758b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.m
    public void e() throws Resources.NotFoundException {
        if (this.f365758b == null) {
            View viewInflate = ((ViewStub) b(R.id.b7f)).inflate();
            this.f365758b = viewInflate;
            viewInflate.findViewById(R.id.b76).setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
        }
        s4 s4Var = this.f365826a;
        this.f365760d = ((com.tencent.mm.plugin.card.ui.b0) s4Var).E;
        qm1.g gVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89559f;
        this.f365762f = gVar;
        boolean zM = gVar.m();
        boolean z16 = ((qm1.a) this.f365762f).f338069f;
        if (!zM) {
            m2.j("MicroMsg.CardAcceptView", "updateAcceptView(), mAcceptCardView is Gone", null);
            View view = this.f365758b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f365758b;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("MicroMsg.CardAcceptView", "updateAcceptView() acceptViewVisible:" + zM + " acceptViewEnabled:" + z16, null);
        Button button = (Button) this.f365758b.findViewById(R.id.b76);
        View viewFindViewById = this.f365758b.findViewById(R.id.b7e);
        viewFindViewById.setBackgroundDrawable(null);
        viewFindViewById.setOnClickListener(null);
        int dimensionPixelSize = this.f365761e.getResources().getDimensionPixelSize(R.dimen.f37004qw);
        if (z16) {
            if (!TextUtils.isEmpty(this.f365760d.x0().D)) {
                button.setText(this.f365760d.x0().D);
            }
            if (this.f365760d.o()) {
                button.setTextColor(um1.a0.d(this.f365760d.x0().f397571p));
                ShapeDrawable shapeDrawableL = um1.a0.l(this.f365761e, um1.a0.d(this.f365760d.x0().f397571p), dimensionPixelSize);
                ShapeDrawable shapeDrawableN = um1.a0.n(this.f365761e, um1.a0.d(this.f365760d.x0().f397571p), dimensionPixelSize);
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableN);
                stateListDrawable.addState(new int[0], shapeDrawableL);
                int[] iArr = {this.f365761e.getResources().getColor(R.color.aaw), um1.a0.d(this.f365760d.x0().f397571p)};
                int[][] iArr2 = {new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, new int[0]};
                button.setBackgroundDrawable(stateListDrawable);
                button.setTextColor(new ColorStateList(iArr2, iArr));
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f365758b.getLayoutParams();
                layoutParams.topMargin = this.f365761e.getResources().getDimensionPixelSize(R.dimen.f36984qb);
                this.f365758b.setLayoutParams(layoutParams);
                View viewFindViewById2 = this.f365758b.findViewById(R.id.d1o);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                fm1.k kVar = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).H;
                this.f365758b.setBackgroundColor(this.f365761e.getResources().getColor(R.color.aaw));
                CheckBox checkBox = (CheckBox) this.f365758b.findViewById(R.id.b9z);
                kVar.b();
                if (kVar.b().f254382v) {
                    m2.j("MicroMsg.CardAcceptView", "updateFollowBox() show followbox", null);
                    checkBox.setVisibility(0);
                    ev2 ev2Var = this.f365760d.x0().P;
                    if (ev2Var == null || TextUtils.isEmpty(ev2Var.f398527d)) {
                        checkBox.setText(kVar.b().f410998d);
                    } else {
                        checkBox.setText(ev2Var.f398527d);
                    }
                    checkBox.setChecked(kVar.b().f254383w);
                    checkBox.setOnClickListener(new b(this, kVar));
                } else {
                    m2.j("MicroMsg.CardAcceptView", "updateFollowBox() not show followbox", null);
                    checkBox.setVisibility(8);
                }
            } else if (this.f365760d.d() || this.f365760d.i() || this.f365760d.W()) {
                ShapeDrawable shapeDrawableN2 = um1.a0.n(this.f365761e, um1.a0.d(this.f365760d.x0().f397571p), dimensionPixelSize);
                ShapeDrawable shapeDrawableN3 = um1.a0.n(this.f365761e, um1.a0.e(this.f365760d.x0().f397571p, 175), dimensionPixelSize);
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                stateListDrawable2.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableN3);
                stateListDrawable2.addState(new int[0], shapeDrawableN2);
                button.setBackgroundDrawable(stateListDrawable2);
                button.setTextColor(this.f365761e.getResources().getColor(R.color.f36369ab3));
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams2.width = -1;
                button.setLayoutParams(layoutParams2);
            } else {
                ShapeDrawable shapeDrawableN4 = um1.a0.n(this.f365761e, um1.a0.d(this.f365760d.x0().f397571p), dimensionPixelSize);
                ShapeDrawable shapeDrawableN5 = um1.a0.n(this.f365761e, um1.a0.e(this.f365760d.x0().f397571p, 175), dimensionPixelSize);
                StateListDrawable stateListDrawable3 = new StateListDrawable();
                stateListDrawable3.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableN5);
                stateListDrawable3.addState(new int[0], shapeDrawableN4);
                button.setBackgroundDrawable(stateListDrawable3);
                button.setTextColor(this.f365761e.getResources().getColor(R.color.f36369ab3));
            }
        } else {
            this.f365758b.setEnabled(false);
            viewFindViewById.setEnabled(false);
            button.setEnabled(false);
            button.setText(this.f365760d.o() ? this.f365760d.x0().D : ((qm1.a) this.f365762f).s());
            if (this.f365760d.o()) {
                button.setTextColor(um1.a0.e(this.f365760d.x0().f397571p, 125));
                button.setBackgroundDrawable(um1.a0.l(this.f365761e, um1.a0.e(this.f365760d.x0().f397571p, 125), dimensionPixelSize));
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f365758b.getLayoutParams();
                layoutParams3.topMargin = this.f365761e.getResources().getDimensionPixelSize(R.dimen.f36985qc);
                this.f365758b.setLayoutParams(layoutParams3);
                View viewFindViewById3 = this.f365758b.findViewById(R.id.d1o);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/card/ui/view/CardAcceptView", "updateAcceptView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (this.f365760d.d() || this.f365760d.i() || this.f365760d.W()) {
                button.setTextColor(this.f365761e.getResources().getColor(R.color.f36041sz));
                MMActivity mMActivity = this.f365761e;
                button.setBackgroundDrawable(um1.a0.m(mMActivity, mMActivity.getResources().getColor(R.color.f35615gx)));
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams4.width = -1;
                button.setLayoutParams(layoutParams4);
            } else {
                button.setTextColor(this.f365761e.getResources().getColor(R.color.f36041sz));
                MMActivity mMActivity2 = this.f365761e;
                button.setBackgroundDrawable(um1.a0.m(mMActivity2, mMActivity2.getResources().getColor(R.color.f35615gx)));
            }
        }
        if (this.f365760d.d() || this.f365760d.i()) {
            return;
        }
        if (this.f365760d.x0().Q == null || x8.K0(this.f365760d.x0().Q.f409497d)) {
            TextView textView = this.f365759c;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f365759c == null) {
            this.f365759c = (TextView) this.f365758b.findViewById(R.id.b7c);
        }
        this.f365759c.setText(this.f365760d.x0().Q.f409497d);
        if (!x8.K0(this.f365760d.x0().Q.f409498e)) {
            this.f365759c.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
            this.f365759c.setTextColor(um1.a0.d(this.f365760d.x0().f397571p));
        }
        this.f365759c.setVisibility(0);
    }
}
