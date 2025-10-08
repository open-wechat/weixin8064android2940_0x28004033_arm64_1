package com.tencent.mm.plugin.luckymoney.appbrand.ui.detail;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import n13.j;
import p13.a;
import p13.b;
import p13.d;
import p13.e;
import p13.f;
import p13.g;
import p13.i;
import tw4.e1;

/* loaded from: classes10.dex */
public class WxaLuckyMoneyDetailUI extends WxaLuckyMoneyBaseUI implements b {
    public static final /* synthetic */ int B = 0;

    /* renamed from: o */
    public ListView f136351o;

    /* renamed from: p */
    public ImageView f136352p;

    /* renamed from: q */
    public TextView f136353q;

    /* renamed from: r */
    public TextView f136354r;

    /* renamed from: s */
    public ImageView f136355s;

    /* renamed from: t */
    public View f136356t;

    /* renamed from: u */
    public TextView f136357u;

    /* renamed from: v */
    public View f136358v;

    /* renamed from: w */
    public TextView f136359w;

    /* renamed from: x */
    public TextView f136360x;

    /* renamed from: y */
    public View f136361y;

    /* renamed from: z */
    public d f136362z;

    /* renamed from: i */
    public final a f136348i = new i();

    /* renamed from: m */
    public r3 f136349m = null;

    /* renamed from: n */
    public Intent f136350n = null;
    public final AbsListView.OnScrollListener A = new e(this);

    public final void L6(j jVar) {
        AppCompatActivity context = getContext();
        z4.b(this.f136352p, jVar.f308209b, jVar.f308208a);
        z4.E(context, this.f136353q, jVar.f308210c);
        z4.E(context, this.f136354r, jVar.f308214g);
        if (jVar.f308213f == 1) {
            this.f136355s.setVisibility(0);
            this.f136355s.setImageResource(R.drawable.c_h);
        } else {
            this.f136355s.setVisibility(8);
        }
        if (jVar.f308212e == 2) {
            this.f136357u.setText(r1.o(jVar.f308211d / 100.0d));
            this.f136362z.getClass();
            View view = this.f136356t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f136356t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (x8.K0(jVar.f308215h)) {
            View view3 = this.f136358v;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view4 = this.f136358v;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/appbrand/model/WxaLuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f136359w.setText(jVar.f308215h);
            this.f136359w.setTextColor(getResources().getColor(R.color.xm));
        }
        if (x8.K0(jVar.f308216i)) {
            this.f136360x.setText((CharSequence) null);
        } else {
            this.f136360x.setText(jVar.f308216i);
        }
    }

    public void M6() {
        r3 r3Var = this.f136349m;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f136349m.dismiss();
    }

    public void N6(int i16, List list, List list2) {
        d dVar = this.f136362z;
        if (list2 == null) {
            dVar.getClass();
            dVar.f323677d = new LinkedList();
        } else {
            dVar.f323677d = list2;
        }
        dVar.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bub;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.gjt);
        setBackBtn(new f(this));
        this.f136351o = (ListView) findViewById(R.id.izx);
        this.f136362z = new d(getContext());
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.bu7, (ViewGroup) null);
        this.f136361y = viewInflate;
        this.f136351o.addHeaderView(viewInflate);
        this.f136351o.setAdapter((ListAdapter) this.f136362z);
        this.f136362z.getClass();
        this.f136351o.setOnScrollListener(this.A);
        this.f136352p = (ImageView) this.f136361y.findViewById(R.id.j01);
        this.f136353q = (TextView) this.f136361y.findViewById(R.id.j0j);
        this.f136355s = (ImageView) this.f136361y.findViewById(R.id.izf);
        this.f136354r = (TextView) this.f136361y.findViewById(R.id.j0m);
        this.f136356t = this.f136361y.findViewById(R.id.iyx);
        this.f136357u = (TextView) this.f136361y.findViewById(R.id.iyw);
        this.f136358v = this.f136361y.findViewById(R.id.izi);
        this.f136359w = (TextView) this.f136361y.findViewById(R.id.j0e);
        this.f136360x = (TextView) this.f136361y.findViewById(R.id.iz3);
        r3 r3VarP = e1.P(getContext(), null, getString(R.string.ggc), true, true, new g(this));
        this.f136349m = r3VarP;
        r3VarP.show();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = this.f136350n;
        if (intent != null) {
            setResult(0, intent);
        } else {
            setResult(-1, null);
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006e  */
    @Override // com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            r5.initView()
            p13.a r6 = r5.f136348i
            android.content.Intent r0 = r5.getIntent()
            p13.i r6 = (p13.i) r6
            r6.getClass()
            r6.f323688a = r5
            java.lang.String r1 = "key_sendid"
            java.lang.String r1 = r0.getStringExtra(r1)
            r6.f323689b = r1
            java.lang.String r1 = "key_appid"
            java.lang.String r1 = r0.getStringExtra(r1)
            r6.f323690c = r1
            java.lang.String r1 = "key_data"
            byte[] r1 = r0.getByteArrayExtra(r1)
            java.lang.String r2 = "key_from"
            java.lang.String r0 = r0.getStringExtra(r2)
            r2 = 0
            if (r0 == 0) goto Lbb
            java.lang.String r3 = "value_open"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto Lbb
            r0 = 0
            java.lang.String r3 = "MicroMsg.WxaLuckyMoneyLogicDetail"
            if (r1 == 0) goto L5d
            int r4 = r1.length
            if (r4 != 0) goto L44
            goto L5d
        L44:
            wq4.gq4 r4 = new wq4.gq4
            r4.<init>()
            r4.parseFrom(r1)     // Catch: java.io.IOException -> L52
            java.lang.String r1 = "parseFrom succeed."
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r0)
            goto L63
        L52:
            r1 = move-exception
            java.lang.String r4 = "parseFrom failed. IOException: %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r1)
            goto L62
        L5d:
            java.lang.String r1 = "parseFrom failed. No data found."
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r0)
        L62:
            r4 = r0
        L63:
            if (r4 != 0) goto L6e
            java.lang.String r1 = "parse OpenWxaHBResponse failed."
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r0)
            r6.b(r2)
            goto Lbe
        L6e:
            int r0 = r4.f400172w
            r6.f323691d = r0
            java.util.List r0 = r6.f323693f
            java.util.LinkedList r1 = r4.f400165p
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            r0.addAll(r1)
            p13.b r0 = r6.f323688a
            com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI r0 = (com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI) r0
            r0.M6()
            p13.b r6 = r6.f323688a
            com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI r6 = (com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI) r6
            r6.getClass()
            n13.j r0 = new n13.j
            r0.<init>()
            java.lang.String r2 = r4.f400167r
            r0.f308208a = r2
            java.lang.String r2 = r4.f400169t
            r0.f308209b = r2
            java.lang.String r2 = r4.f400168s
            r0.f308210c = r2
            long r2 = r4.f400159g
            r0.f308211d = r2
            java.lang.String r2 = r4.f400173x
            r0.f308215h = r2
            java.lang.String r2 = r4.f400171v
            r0.f308216i = r2
            int r2 = r4.f400164o
            r0.f308213f = r2
            int r2 = r4.f400158f
            r0.f308212e = r2
            java.lang.String r2 = r4.f400166q
            r0.f308214g = r2
            r6.L6(r0)
            int r0 = r4.f400172w
            r6.N6(r0, r1, r1)
            goto Lbe
        Lbb:
            r6.b(r2)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i16, menu);
        TextView textView = (TextView) findViewById(R.id.fu);
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.x3));
        }
        return zOnCreatePanelMenu;
    }

    @Override // com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r3 r3Var = this.f136349m;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f136349m.dismiss();
    }
}
