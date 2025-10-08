package vm1;

import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import gm1.q;
import java.util.ArrayList;
import java.util.Collections;
import um1.g0;
import wq4.s20;

/* loaded from: classes13.dex */
public class h extends a {

    /* renamed from: g, reason: collision with root package name */
    public TextView f384618g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f384619h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f384620i;

    /* renamed from: j, reason: collision with root package name */
    public View f384621j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f384622k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f384623l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f384624m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f384625n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f384626o;

    @Override // vm1.a, vm1.j
    public void a(ShapeDrawable shapeDrawable) {
        if (!TextUtils.isEmpty(this.f384581a.q0().A)) {
            this.f384625n.setBackgroundDrawable(null);
            this.f384626o.setVisibility(0);
            j();
        } else if (this.f384583c != null) {
            this.f384625n.setBackgroundDrawable(shapeDrawable);
            this.f384626o.setVisibility(8);
        }
    }

    @Override // vm1.a, vm1.j
    public void b(boolean z16) {
        if (TextUtils.isEmpty(this.f384581a.q0().f416322o) || !z16 || this.f384581a.q0().f416323p == 0 || this.f384581a.x0().f397567l1) {
            this.f384622k.setVisibility(8);
            View view = this.f384621j;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetMembership", "updateCodeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/widget/CardWidgetMembership", "updateCodeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f384622k.setVisibility(0);
        View view2 = this.f384621j;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetMembership", "updateCodeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/widget/CardWidgetMembership", "updateCodeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // vm1.a, vm1.j
    public void c(boolean z16) {
        if (TextUtils.isEmpty(this.f384581a.q0().A)) {
            this.f384624m.setVisibility(0);
            this.f384623l.setVisibility(0);
        } else {
            this.f384624m.setVisibility(8);
            this.f384623l.setVisibility(8);
        }
    }

    @Override // vm1.a, vm1.j
    public void d(boolean z16, boolean z17) {
    }

    @Override // vm1.a, vm1.j
    public void e(int i16) {
        if (!TextUtils.isEmpty(this.f384581a.q0().A)) {
            this.f384625n.setBackgroundDrawable(null);
            this.f384626o.setVisibility(0);
            j();
        } else if (this.f384583c != null) {
            this.f384625n.setBackgroundResource(i16);
            this.f384626o.setVisibility(8);
        }
    }

    @Override // vm1.a
    public void g() {
        this.f384618g = (TextView) this.f384583c.findViewById(R.id.bcg);
        this.f384619h = (RelativeLayout) this.f384583c.findViewById(R.id.bax);
        this.f384620i = (TextView) this.f384583c.findViewById(R.id.c0u);
        this.f384621j = this.f384583c.findViewById(R.id.b8x);
        this.f384622k = (ImageView) this.f384583c.findViewById(R.id.b8y);
        this.f384623l = (ImageView) this.f384583c.findViewById(R.id.f42272jg0);
        this.f384624m = (ImageView) this.f384583c.findViewById(R.id.jfz);
        this.f384625n = (ImageView) this.f384583c.findViewById(R.id.bau);
        this.f384626o = (ImageView) this.f384583c.findViewById(R.id.baw);
    }

    @Override // vm1.a
    public void h() throws Resources.NotFoundException {
        TextView textView = this.f384585e;
        if (textView != null) {
            textView.setText(this.f384581a.x0().f397568m);
        }
        if (this.f384581a.x0().f397578s != null && this.f384581a.x0().f397578s.size() > 0) {
            s20 s20Var = (s20) this.f384581a.x0().f397578s.get(0);
            if (TextUtils.isEmpty(s20Var.f409521d)) {
                this.f384618g.setText("");
            } else {
                this.f384618g.setText(s20Var.f409521d);
            }
        }
        if (this.f384581a.C()) {
            b(true);
            this.f384625n.setAlpha(255);
            if (this.f384625n.getBackground() != null) {
                this.f384625n.getBackground().setAlpha(255);
            }
            String str = this.f384581a.q0().f416322o;
            if (TextUtils.isEmpty(str)) {
                m2.e("MicroMsg.CardWidgetMembership", "don't updateCodeLayout, code is empty!", null);
                b(false);
                ((a0) ((MMActivity) this.f384582b).component(a0.class)).B3(false);
            } else {
                this.f384621j.setOnClickListener(this.f384586f);
                this.f384622k.setOnClickListener(this.f384586f);
                this.f384620i.setOnClickListener(this.f384586f);
                ((a0) ((MMActivity) this.f384582b).component(a0.class)).B3(true);
                int i16 = this.f384581a.q0().f416323p;
                if (i16 != 0) {
                    if (i16 == 1 || i16 == 2) {
                        if (str.length() > 40 || !this.f384581a.l()) {
                            this.f384620i.setText("");
                        } else {
                            this.f384620i.setText(g0.a(4, str, true));
                        }
                    }
                } else if (str.length() <= 40) {
                    this.f384620i.setText(g0.a(4, str, true));
                } else {
                    this.f384620i.setText("");
                }
            }
        } else {
            this.f384620i.setText("");
            this.f384622k.setVisibility(8);
            View view = this.f384621j;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetMembership", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/widget/CardWidgetMembership", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f384625n.setAlpha(90);
            if (this.f384625n.getBackground() != null) {
                this.f384625n.getBackground().setAlpha(90);
            }
        }
        ViewGroup.LayoutParams layoutParams = this.f384619h.getLayoutParams();
        layoutParams.height = ((this.f384582b.getResources().getDisplayMetrics().widthPixels - (this.f384582b.getResources().getDimensionPixelSize(R.dimen.f36680hi) * 2)) * 3) / 5;
        this.f384619h.setLayoutParams(layoutParams);
    }

    public final void j() {
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = q.m(this.f384581a.q0().A);
        fVar.f417281b = true;
        fVar.f417299t = true;
        fVar.f417300u = this.f384582b.getResources().getDimensionPixelSize(R.dimen.f37003qv);
        fVar.f417301v = true;
        fVar.f417280a = true;
        fVar.f417294o = R.drawable.f37939lm;
        fVar.f417290k = is4.a.h(this.f384582b, R.dimen.f37006qy);
        fVar.f417289j = is4.a.B(this.f384582b);
        vu0.a.b().h(this.f384581a.q0().A, this.f384625n, fVar.a());
        m2.j("MicroMsg.CardWidgetMembership", "the member back ground url is " + this.f384581a.q0().A, null);
    }
}
