package vm1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import um1.a0;
import um1.g0;
import wq4.s20;
import wq4.vr;

/* loaded from: classes13.dex */
public class i extends a {

    /* renamed from: g, reason: collision with root package name */
    public TextView f384627g;

    /* renamed from: h, reason: collision with root package name */
    public View f384628h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f384629i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f384630j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f384631k;

    /* renamed from: l, reason: collision with root package name */
    public View f384632l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f384633m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f384634n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f384635o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f384636p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f384637q;

    @Override // vm1.a
    public void g() {
        this.f384627g = (TextView) this.f384583c.findViewById(R.id.bcg);
        this.f384628h = this.f384583c.findViewById(R.id.b88);
        this.f384629i = (ImageView) this.f384583c.findViewById(R.id.o7b);
        this.f384630j = (TextView) this.f384583c.findViewById(R.id.o7a);
        this.f384631k = (TextView) this.f384583c.findViewById(R.id.o7_);
        this.f384632l = this.f384583c.findViewById(R.id.o7d);
        this.f384633m = (TextView) this.f384583c.findViewById(R.id.o7f);
        this.f384634n = (TextView) this.f384583c.findViewById(R.id.o7e);
        this.f384635o = (ImageView) this.f384583c.findViewById(R.id.o7c);
        this.f384636p = (TextView) this.f384583c.findViewById(R.id.o79);
    }

    @Override // vm1.a
    public void h() {
        if (this.f384581a.x0().X != null && !TextUtils.isEmpty(this.f384581a.x0().X.f409521d)) {
            this.f384585e.setText(this.f384581a.x0().X.f409521d);
        } else if (TextUtils.isEmpty(this.f384581a.x0().f397568m)) {
            this.f384585e.setText("");
        } else {
            this.f384585e.setText(this.f384581a.x0().f397568m);
        }
        if (this.f384581a.x0().X == null || TextUtils.isEmpty(this.f384581a.x0().X.f409522e)) {
            this.f384627g.setText("");
            this.f384627g.setVisibility(8);
        } else {
            this.f384627g.setText(this.f384581a.x0().X.f409522e);
            this.f384627g.setVisibility(0);
        }
        m2.j("MicroMsg.CardWidgetTicket", "updateContentView()", null);
        if (x8.K0(this.f384581a.x0().C)) {
            g0.d(this.f384582b, this.f384629i, R.drawable.bz6, a0.d(this.f384581a.x0().f397571p));
        } else {
            g0.c(this.f384582b, this.f384629i, this.f384581a.x0().C, this.f384582b.getResources().getDimensionPixelSize(R.dimen.f37017r9), R.drawable.bz6, false, a0.d(this.f384581a.x0().f397571p));
        }
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        if (this.f384581a.x0().f397578s != null && this.f384581a.x0().f397578s.size() >= 2) {
            m2.j("MicroMsg.CardWidgetTicket", "primary_fields length is >= 2", null);
            s20 s20Var = (s20) this.f384581a.x0().f397578s.get(0);
            s20 s20Var2 = (s20) this.f384581a.x0().f397578s.get(1);
            sb6.append(s20Var.f409521d);
            sb6.append(" - ");
            sb6.append(s20Var2.f409521d);
            if (!TextUtils.isEmpty(s20Var.f409523f) && !TextUtils.isEmpty(s20Var2.f409523f)) {
                sb7.append(s20Var.f409523f);
                sb7.append(" ");
                sb7.append(s20Var.f409522e);
                sb7.append(" - ");
                sb7.append(s20Var2.f409523f);
                sb7.append(" ");
                sb7.append(s20Var2.f409522e);
            }
        } else if (this.f384581a.x0().f397578s != null && this.f384581a.x0().f397578s.size() == 1) {
            m2.j("MicroMsg.CardWidgetTicket", "primary_fields length is == 1", null);
            s20 s20Var3 = (s20) this.f384581a.x0().f397578s.get(0);
            sb6.append(s20Var3.f409521d);
            sb7.append(s20Var3.f409522e);
        }
        if (TextUtils.isEmpty(sb6.toString())) {
            this.f384630j.setText("");
        } else {
            this.f384630j.setText(sb6.toString());
        }
        if (!TextUtils.isEmpty(sb7.toString())) {
            m2.j("MicroMsg.CardWidgetTicket", "sub_title_builder is not empty!", null);
            this.f384631k.setText(sb7.toString());
            this.f384631k.setVisibility(0);
        } else if (TextUtils.isEmpty(this.f384581a.x0().K)) {
            this.f384631k.setVisibility(8);
        } else {
            m2.j("MicroMsg.CardWidgetTicket", "primary_sub_title is not empty!", null);
            this.f384631k.setText(this.f384581a.x0().K);
            this.f384631k.setVisibility(0);
        }
        m2.e("MicroMsg.CardWidgetTicket", "updateShopView(), shop_count:" + this.f384581a.x0().f397587x, null);
        if (this.f384581a.x0().f397587x <= 0) {
            View view = this.f384632l;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "updateShopView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "updateShopView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f384636p.setVisibility(8);
        } else {
            View view2 = this.f384632l;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "updateShopView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "updateShopView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f384632l.setOnClickListener(this.f384586f);
            g0.d(this.f384582b, this.f384635o, R.drawable.bz7, a0.d(this.f384581a.x0().f397571p));
            ArrayList arrayList3 = this.f384637q;
            vr vrVar = (arrayList3 == null || arrayList3.size() < 1) ? null : (vr) this.f384637q.get(0);
            if (this.f384581a.x0().f397587x == 1 && vrVar != null) {
                this.f384633m.setText(vrVar.f412745d);
                TextView textView = this.f384634n;
                Context context = this.f384582b;
                textView.setText(context.getString(R.string.avi, a0.D(context, vrVar.f412752n), vrVar.f412751m));
                this.f384636p.setVisibility(8);
                this.f384632l.setTag(vrVar.f412745d);
            } else if (this.f384581a.x0().f397587x > 1 && vrVar != null) {
                this.f384633m.setText(vrVar.f412745d);
                TextView textView2 = this.f384634n;
                Context context2 = this.f384582b;
                textView2.setText(context2.getString(R.string.avi, a0.D(context2, vrVar.f412752n), vrVar.f412751m));
                this.f384636p.setVisibility(0);
                this.f384636p.setOnClickListener(this.f384586f);
                this.f384632l.setTag(vrVar.f412745d);
            } else if (this.f384581a.x0().f397587x >= 1) {
                this.f384633m.setText(R.string.arn);
                this.f384634n.setText(this.f384582b.getString(R.string.f46792aw4, Integer.valueOf(this.f384581a.x0().f397587x)));
                this.f384636p.setVisibility(8);
                this.f384636p.setOnClickListener(null);
                this.f384632l.setTag(this.f384582b.getString(R.string.arn));
            }
        }
        if (this.f384581a.y()) {
            View view3 = this.f384628h;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.f384628h;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/card/widget/CardWidgetTicket", "refreshExtraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
