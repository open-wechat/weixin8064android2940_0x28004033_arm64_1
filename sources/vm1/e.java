package vm1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.plugin.card.ui.y;
import com.tencent.mm.plugin.card.ui.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import gm1.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import um1.a0;
import um1.g0;
import wq4.ii6;
import wq4.s20;

/* loaded from: classes13.dex */
public class e extends a {

    /* renamed from: g, reason: collision with root package name */
    public TextView f384592g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f384593h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f384594i;

    /* renamed from: j, reason: collision with root package name */
    public Button f384595j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f384596k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f384597l;

    /* renamed from: m, reason: collision with root package name */
    public WeImageView f384598m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f384599n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f384600o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f384601p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f384602q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f384603r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f384604s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f384605t;

    /* renamed from: u, reason: collision with root package name */
    public View f384606u;

    @Override // vm1.a, vm1.j
    public void c(boolean z16) {
    }

    @Override // vm1.a, vm1.j
    public void d(boolean z16, boolean z17) {
        if (this.f384595j != null) {
            s20 s20Var = this.f384581a.q0().f416332y;
            if (s20Var != null && !TextUtils.isEmpty(s20Var.f409521d) && s20Var.f409525h != 0 && this.f384581a.C()) {
                this.f384595j.setClickable(false);
                this.f384595j.setVisibility(0);
                this.f384598m.setVisibility(8);
                return;
            }
            if (this.f384581a.q0().f416331x != null && !TextUtils.isEmpty(this.f384581a.q0().f416331x.f409521d) && !TextUtils.isEmpty(this.f384581a.q0().f416331x.f409524g) && this.f384581a.C()) {
                this.f384595j.setVisibility(0);
                this.f384595j.setEnabled(true);
                if (TextUtils.isEmpty(this.f384581a.q0().f416322o) || this.f384581a.q0().f416323p == 0) {
                    this.f384598m.setVisibility(8);
                    return;
                } else {
                    this.f384598m.setVisibility(0);
                    return;
                }
            }
            if (z16 && !TextUtils.isEmpty(this.f384581a.q0().f416322o) && this.f384581a.C()) {
                this.f384595j.setVisibility(0);
                this.f384595j.setEnabled(z17);
                this.f384598m.setVisibility(8);
            } else if (!z16 || this.f384581a.C()) {
                this.f384595j.setVisibility(8);
                this.f384598m.setVisibility(8);
            } else {
                this.f384595j.setVisibility(0);
                this.f384595j.setEnabled(false);
                this.f384598m.setVisibility(8);
            }
        }
    }

    @Override // vm1.a, vm1.j
    public void e(int i16) {
    }

    @Override // vm1.a
    public void g() {
        this.f384592g = (TextView) this.f384583c.findViewById(R.id.bcg);
        this.f384593h = (TextView) this.f384583c.findViewById(R.id.bc8);
        this.f384594i = (TextView) this.f384583c.findViewById(R.id.b7u);
        this.f384595j = (Button) this.f384583c.findViewById(R.id.b96);
        this.f384596k = (LinearLayout) this.f384583c.findViewById(R.id.pm9);
        this.f384606u = this.f384583c.findViewById(R.id.cka);
        this.f384598m = (WeImageView) this.f384583c.findViewById(R.id.b8y);
        this.f384597l = (TextView) this.f384583c.findViewById(R.id.bb6);
        this.f384599n = (ImageView) this.f384583c.findViewById(R.id.f39909yk);
        this.f384602q = (ViewGroup) this.f384583c.findViewById(R.id.ckb);
        this.f384603r = (ImageView) this.f384583c.findViewById(R.id.f42951m40);
        this.f384604s = (TextView) this.f384583c.findViewById(R.id.f42952m41);
        this.f384605t = (ImageView) this.f384583c.findViewById(R.id.m3z);
        this.f384600o = (ImageView) this.f384583c.findViewById(R.id.f40593ck4);
        this.f384601p = (ImageView) this.f384583c.findViewById(R.id.f40594ck5);
        oj.p0(this.f384585e.getPaint());
        oj.p0(this.f384592g.getPaint());
    }

    @Override // vm1.a
    public void h() {
        if (this.f384581a.x0().f397578s != null && this.f384581a.x0().f397578s.size() > 0) {
            s20 s20Var = (s20) this.f384581a.x0().f397578s.get(0);
            if (!x8.K0(s20Var.f409521d)) {
                this.f384592g.setText(s20Var.f409521d);
            }
            if (x8.K0(s20Var.f409522e)) {
                this.f384593h.setVisibility(8);
            } else {
                this.f384593h.setText(s20Var.f409522e);
                this.f384593h.setVisibility(0);
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f384593h.getLayoutParams();
            if (x8.K0(s20Var.f409523f)) {
                this.f384594i.setVisibility(8);
                layoutParams.bottomMargin = this.f384582b.getResources().getDimensionPixelSize(R.dimen.f36680hi);
            } else {
                this.f384594i.setText(s20Var.f409523f);
                this.f384594i.setVisibility(0);
                layoutParams.bottomMargin = 0;
            }
            this.f384593h.setLayoutParams(layoutParams);
            this.f384593h.invalidate();
        }
        if (x8.K0(this.f384581a.x0().f397581t1)) {
            this.f384599n.setVisibility(8);
        } else {
            a0.I(this.f384599n, this.f384581a.x0().f397581t1);
            this.f384599n.setVisibility(0);
        }
        if (this.f384581a.q0() != null) {
            if (this.f384581a.q0().G != null) {
                s20 s20Var2 = this.f384581a.q0().G;
                this.f384602q.setVisibility(0);
                this.f384602q.setForeground(this.f384582b.getResources().getDrawable(R.drawable.auq));
                a0.I(this.f384603r, s20Var2.f409532r);
                this.f384604s.setText(s20Var2.f409521d);
                a0.I(this.f384605t, s20Var2.f409533s);
                this.f384602q.setOnClickListener(new b(this, s20Var2));
            } else {
                this.f384602q.setVisibility(8);
            }
            if (this.f384581a.q0().H != null) {
                s20 s20Var3 = this.f384581a.q0().H;
                this.f384600o.setVisibility(0);
                View view = this.f384606u;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetCommon", "refreshData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/card/widget/CardWidgetCommon", "refreshData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                j(s20Var3.f409535u, this.f384600o, is4.a.b(this.f384582b, 1));
                if (x8.K0(s20Var3.f409536v)) {
                    this.f384601p.setVisibility(8);
                } else {
                    j(s20Var3.f409536v, this.f384601p, 0);
                    this.f384601p.setVisibility(0);
                }
                this.f384600o.setOnClickListener(new c(this, s20Var3));
            } else {
                this.f384600o.setVisibility(8);
                this.f384601p.setVisibility(8);
                View view2 = this.f384606u;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetCommon", "refreshData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/card/widget/CardWidgetCommon", "refreshData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.card.ui.a0 a0Var = (com.tencent.mm.plugin.card.ui.a0) ((MMActivity) this.f384582b).component(com.tencent.mm.plugin.card.ui.a0.class);
            ImageView imageView = (ImageView) a0Var.findViewById(R.id.f40594ck5);
            if (imageView == null || !imageView.isShown()) {
                a0Var.view(R.layout.f44391p8, R.id.f40593ck4).desc(new z(a0Var)).type(ViewType.Button);
            } else {
                a0Var.view(R.layout.f44391p8, R.id.f40593ck4).desc(new y(a0Var)).type(ViewType.Button);
            }
        }
        if (this.f384595j == null || this.f384598m == null) {
            m2.e("MicroMsg.CardWidgetCommon", "consumeBtn == null || mCardCodeImg == null", null);
        } else if (this.f384581a.q0() == null) {
            m2.e("MicroMsg.CardWidgetCommon", "mCardInfo.getDataInfo() == null", null);
            this.f384595j.setVisibility(8);
            this.f384598m.setVisibility(8);
        } else {
            if (this.f384581a.q0().f416331x != null) {
                m2.j("MicroMsg.CardWidgetCommon", "operate_field.title is " + this.f384581a.q0().f416331x.f409521d, null);
                String str = this.f384581a.q0().f416331x.f409524g;
                m2.j("MicroMsg.CardWidgetCommon", "operate_field.aux_title is " + this.f384581a.q0().f416331x.f409523f, null);
            }
            s20 s20Var4 = this.f384581a.q0().f416332y;
            if (s20Var4 != null) {
                m2.j("MicroMsg.CardWidgetCommon", "limit_field.title is " + s20Var4.f409521d, null);
                m2.j("MicroMsg.CardWidgetCommon", "limit_field.show_flag is " + s20Var4.f409525h, null);
                m2.j("MicroMsg.CardWidgetCommon", "limit_field.aux_title is " + s20Var4.f409523f, null);
            }
            ii6 ii6Var = this.f384581a.x0().N;
            LinearLayout linearLayout = (LinearLayout) this.f384596k.findViewById(R.id.b9k);
            if (ii6Var == null || x8.L0(ii6Var.f401631g)) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                linearLayout.removeAllViews();
                Iterator it = ii6Var.f401631g.iterator();
                while (it.hasNext()) {
                    s20 s20Var5 = (s20) it.next();
                    View viewInflate = LayoutInflater.from(this.f384582b).inflate(R.layout.p_, (ViewGroup) linearLayout, false);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.b9n);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.b9j);
                    textView.setText(s20Var5.f409521d);
                    textView2.setText(s20Var5.f409522e);
                    linearLayout.addView(viewInflate);
                }
            }
            if (s20Var4 != null && !TextUtils.isEmpty(s20Var4.f409521d) && s20Var4.f409525h != 0 && this.f384581a.C()) {
                this.f384595j.setClickable(false);
                this.f384595j.setVisibility(0);
                this.f384595j.setTextColor(this.f384582b.getResources().getColor(R.color.f35393an));
                this.f384595j.setText(s20Var4.f409521d);
                if (TextUtils.isEmpty(s20Var4.f409522e)) {
                    this.f384597l.setVisibility(8);
                } else {
                    this.f384597l.setText(s20Var4.f409522e);
                    this.f384597l.setVisibility(0);
                }
                this.f384598m.setVisibility(8);
                long j16 = s20Var4.f409525h;
                if ((2 & j16) > 0) {
                    this.f384595j.setBackgroundDrawable(a0.m(this.f384582b, a0.e(this.f384581a.x0().f397571p, 150)));
                } else if ((j16 & 4) > 0) {
                    Button button = this.f384595j;
                    Context context = this.f384582b;
                    button.setBackgroundDrawable(a0.m(context, context.getResources().getColor(R.color.f36132vj)));
                    this.f384595j.setTextColor(this.f384582b.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                } else {
                    this.f384595j.setBackgroundDrawable(a0.m(this.f384582b, a0.d(this.f384581a.x0().f397571p)));
                }
            } else if (this.f384581a.q0().f416331x != null && !TextUtils.isEmpty(this.f384581a.q0().f416331x.f409521d) && !TextUtils.isEmpty(this.f384581a.q0().f416331x.f409524g) && this.f384581a.C()) {
                this.f384595j.setClickable(true);
                this.f384595j.setForeground(this.f384582b.getResources().getDrawable(R.drawable.f37902kq));
                this.f384595j.setVisibility(0);
                this.f384595j.setBackgroundDrawable(a0.m(this.f384582b, a0.d(this.f384581a.x0().f397571p)));
                this.f384595j.setTextColor(this.f384582b.getResources().getColorStateList(R.color.f35393an));
                this.f384595j.setText(this.f384581a.q0().f416331x.f409521d);
                if (this.f384581a.q0().f416331x == null || TextUtils.isEmpty(this.f384581a.q0().f416331x.f409523f)) {
                    this.f384597l.setVisibility(8);
                } else {
                    this.f384597l.setText(this.f384581a.q0().f416331x.f409523f);
                    this.f384597l.setVisibility(0);
                }
                if (TextUtils.isEmpty(this.f384581a.q0().f416322o)) {
                    this.f384598m.setVisibility(8);
                } else {
                    this.f384598m.setVisibility(0);
                }
            } else if (!TextUtils.isEmpty(this.f384581a.q0().f416322o) && this.f384581a.C()) {
                m2.j("MicroMsg.CardWidgetCommon", "mCardInfo.getDataInfo().code is valid", null);
                this.f384598m.setVisibility(8);
                this.f384597l.setVisibility(8);
                this.f384595j.setClickable(true);
                this.f384595j.setForeground(this.f384582b.getResources().getDrawable(R.drawable.f37902kq));
                this.f384595j.setVisibility(0);
                this.f384595j.setBackgroundDrawable(a0.m(this.f384582b, a0.d(this.f384581a.x0().f397571p)));
                this.f384595j.setTextColor(this.f384582b.getResources().getColorStateList(R.color.f35393an));
                this.f384595j.setText(R.string.avs);
            } else if (this.f384581a.C()) {
                m2.j("MicroMsg.CardWidgetCommon", "operate_field and code is empty!", null);
                this.f384595j.setVisibility(8);
                this.f384597l.setVisibility(8);
                this.f384598m.setVisibility(8);
            } else {
                m2.j("MicroMsg.CardWidgetCommon", "mCardInfo.getDataInfo().status is " + this.f384581a.q0().f416314d, null);
                this.f384598m.setVisibility(8);
                this.f384597l.setVisibility(8);
                this.f384595j.setClickable(true);
                this.f384595j.setVisibility(0);
                this.f384595j.setTextColor(this.f384582b.getResources().getColor(R.color.f36041sz));
                Button button2 = this.f384595j;
                Context context2 = this.f384582b;
                button2.setBackgroundDrawable(a0.m(context2, context2.getResources().getColor(R.color.f35615gx)));
                if (TextUtils.isEmpty(this.f384581a.x0().T)) {
                    g0.e(this.f384595j, this.f384581a.q0().f416314d);
                } else {
                    this.f384595j.setText(this.f384581a.x0().T);
                }
            }
        }
        this.f384583c.post(new d(this));
        this.f384583c.invalidate();
    }

    public final void j(String str, ImageView imageView, int i16) {
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = q.m(str);
        fVar.f417281b = true;
        if (i16 > 0) {
            fVar.f417300u = i16;
            fVar.f417299t = true;
        } else {
            fVar.f417299t = false;
        }
        fVar.f417280a = true;
        vu0.a.b().h(str, imageView, fVar.a());
    }

    @Override // vm1.a, vm1.j
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f384586f = onClickListener;
        Button button = this.f384595j;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
        WeImageView weImageView = this.f384598m;
        if (weImageView != null) {
            weImageView.setOnClickListener(onClickListener);
        }
    }
}
