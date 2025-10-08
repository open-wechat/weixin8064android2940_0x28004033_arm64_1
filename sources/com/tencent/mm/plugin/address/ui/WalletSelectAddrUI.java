package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;

/* loaded from: classes10.dex */
public class WalletSelectAddrUI extends MMActivity implements p01.a {
    public static final /* synthetic */ int A = 0;

    /* renamed from: h */
    public q01.b f70123h;

    /* renamed from: i */
    public o3 f70124i;

    /* renamed from: m */
    public ListView f70125m;

    /* renamed from: o */
    public View f70127o;

    /* renamed from: r */
    public rj.v f70130r;

    /* renamed from: y */
    public boolean f70137y;

    /* renamed from: z */
    public boolean f70138z;

    /* renamed from: e */
    public List f70120e = new LinkedList();

    /* renamed from: f */
    public int f70121f = 0;

    /* renamed from: g */
    public boolean f70122g = false;

    /* renamed from: n */
    public p01.c f70126n = null;

    /* renamed from: p */
    public TextView f70128p = null;

    /* renamed from: q */
    public final Object f70129q = new Object();

    /* renamed from: s */
    public boolean f70131s = false;

    /* renamed from: t */
    public boolean f70132t = false;

    /* renamed from: u */
    public boolean f70133u = false;

    /* renamed from: v */
    public boolean f70134v = false;

    /* renamed from: w */
    public int f70135w = 0;

    /* renamed from: x */
    public com.tencent.mm.ui.widget.dialog.g0 f70136x = null;

    public static void K6(WalletSelectAddrUI walletSelectAddrUI, q01.b bVar) {
        walletSelectAddrUI.getClass();
        if (bVar == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(bVar.f332035n)) {
            sb6.append(walletSelectAddrUI.getString(R.string.lnx));
            sb6.append("\uff1a");
            sb6.append(bVar.f332035n);
            sb6.append(" \n");
        }
        if (!TextUtils.isEmpty(bVar.f332036o)) {
            sb6.append(walletSelectAddrUI.getString(R.string.m1b));
            sb6.append("\uff1a");
            if (!TextUtils.isEmpty(bVar.f332039r)) {
                sb6.append(bVar.f332039r);
                sb6.append(" ");
            }
            sb6.append(bVar.f332036o);
            sb6.append(" \n");
        }
        sb6.append(walletSelectAddrUI.getString(R.string.m4h));
        sb6.append("\uff1a");
        if (!TextUtils.isEmpty(bVar.f332030f)) {
            sb6.append(bVar.f332030f);
            sb6.append(" ");
        }
        if (!TextUtils.isEmpty(bVar.f332031g)) {
            sb6.append(bVar.f332031g);
            sb6.append(" ");
        }
        if (!TextUtils.isEmpty(bVar.f332032h)) {
            sb6.append(bVar.f332032h);
            sb6.append(" ");
        }
        if (!TextUtils.isEmpty(bVar.f332038q)) {
            sb6.append(bVar.f332038q);
            sb6.append(" ");
        }
        if (!TextUtils.isEmpty(bVar.f332034m)) {
            sb6.append("\n");
            sb6.append(walletSelectAddrUI.getString(R.string.g0v));
            sb6.append("\uff1a");
            sb6.append(bVar.f332034m);
        }
        try {
            com.tencent.mm.sdk.platformtools.b0.d(walletSelectAddrUI.getContext(), null, sb6.toString(), null);
            AppCompatActivity context = walletSelectAddrUI.getContext();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = walletSelectAddrUI.getString(R.string.guh);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletSelectAddrUI", e16, "", new Object[0]);
        }
    }

    public final void L6(int i16, int i17) {
        Intent intent = new Intent();
        HashMap map = new HashMap();
        map.put("enter_scene_address", Integer.valueOf(this.f70135w));
        map.put("page_state", Integer.valueOf(this.f70137y ? 2 : 1));
        map.put("oper_enter_type", Integer.valueOf(i17));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).qc(50135, "edit_address", map, 33328);
        intent.setClass(this, WalletAddAddressUI.class);
        intent.putExtra("address_id", i16);
        intent.putExtra("force_light_mode", this.f70138z);
        intent.putExtra("enter_scene_address", this.f70135w);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "editAddressUI", "(II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "editAddressUI", "(II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void M6() {
        synchronized (this.f70129q) {
            m01.l.aa();
            LinkedList<q01.b> linkedList = m01.l.fa().f315816a.f332027d;
            this.f70120e = linkedList;
            for (q01.b bVar : linkedList) {
                if (bVar.f332028d == this.f70121f) {
                    this.f70123h = bVar;
                    this.f70121f = 0;
                }
            }
            o3 o3Var = this.f70124i;
            o3Var.f70235e = this.f70120e;
            o3Var.notifyDataSetChanged();
            if (this.f70120e.isEmpty()) {
                View viewFindViewById = findViewById(R.id.me);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = findViewById(R.id.ptt);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewFindViewById3 = findViewById(R.id.me);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById4 = findViewById(R.id.ptt);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "notfiyList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return !this.f70137y;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.WalletSelectAddrUI", "finish", new Object[0]);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d50;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.hb6);
        this.f70128p = textView;
        textView.setVisibility(8);
        this.f70128p.setOnClickListener(new d3(this));
        this.f70125m = (ListView) findViewById(R.id.mps);
        if (getIntent().getBooleanExtra("needHeader", false)) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.ed2, (ViewGroup) this.f70125m, false);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.sbe);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.sbd);
            View viewFindViewById = viewInflate.findViewById(R.id.sbb);
            final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.sbc);
            textView2.setText(getIntent().getStringExtra("headerTitle"));
            textView3.setText(getIntent().getStringExtra("headerDesc"));
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.address.ui.WalletSelectAddrUI$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i16 = WalletSelectAddrUI.A;
                    WalletSelectAddrUI walletSelectAddrUI = this.f70139d;
                    walletSelectAddrUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    ImageView imageView2 = imageView;
                    arrayList.add(imageView2);
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", walletSelectAddrUI, array);
                    imageView2.setImageResource(R.raw.radio_on);
                    Intent intent = new Intent();
                    intent.putExtra("result_if_header_selected", true);
                    walletSelectAddrUI.setResult(-1, intent);
                    walletSelectAddrUI.finish();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "[setResult] OK, header selected", null);
                    ie0.a.h(walletSelectAddrUI, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            this.f70125m.addHeaderView(viewInflate);
        }
        o3 o3Var = new o3(this, this);
        this.f70124i = o3Var;
        o3Var.f70236f = this.f70122g;
        View viewFindViewById2 = findViewById(R.id.l_);
        this.f70127o = viewFindViewById2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f70125m.setAdapter((ListAdapter) this.f70124i);
        this.f70125m.setOnItemClickListener(new e3(this));
        this.f70125m.setOnItemLongClickListener(new f3(this));
        M6();
        this.f70127o.setOnClickListener(new g3(this));
        this.f70124i.notifyDataSetChanged();
        setBackBtn(new h3(this));
        addIconOptionMenu(0, getString(R.string.cuj), R.raw.icons_outlined_add2, new i3(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        q01.b bVar;
        if (i16 == 1) {
            if (-1 == i17) {
                if (intent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddrUtil", "intent == null", null);
                    bVar = null;
                } else {
                    bVar = new q01.b();
                    bVar.f332037p = intent.getStringExtra("nationalCode");
                    bVar.f332035n = intent.getStringExtra("userName");
                    bVar.f332036o = intent.getStringExtra("telNumber");
                    bVar.f332033i = intent.getStringExtra("addressPostalCode");
                    bVar.f332030f = intent.getStringExtra("proviceFirstStageName");
                    bVar.f332031g = intent.getStringExtra("addressCitySecondStageName");
                    bVar.f332032h = intent.getStringExtra("addressCountiesThirdStageName");
                    bVar.f332038q = intent.getStringExtra("addressCountiesFourStageName");
                    bVar.f332034m = intent.getStringExtra("addressDetailInfo");
                }
                setResult(-1, r01.a.a(bVar));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "[setResult] OK, create new address success", null);
            } else {
                setResult(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "[setResult] Cancel, create new address success", null);
            }
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f70132t = intent.getBooleanExtra("launch_from_appbrand", false);
        this.f70133u = intent.getBooleanExtra("launch_from_remittance", false);
        this.f70134v = intent.getBooleanExtra("launch_from_select_addr", false);
        boolean booleanExtra = intent.getBooleanExtra("launch_from_webview", false);
        boolean booleanExtra2 = intent.getBooleanExtra("launch_from_ecs_gift", false);
        this.f70122g = intent.getBooleanExtra("item_selectable", false);
        this.f70121f = intent.getIntExtra("init_addr_id", 0);
        this.f70135w = intent.getIntExtra("enter_scene_address", 0);
        if (booleanExtra || this.f70132t || booleanExtra2) {
            this.f70131s = true;
            View viewFindViewById = getContentView().findViewById(R.id.me);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if ((this.f70132t || booleanExtra2) && !this.f70137y) {
                getWindow().setBackgroundDrawableResource(R.color.zy);
            }
            if (booleanExtra) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "showDisclaimerDailog()", null);
                com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_ADDRESS_HAS_SHOW_DISCLAIMER_DIALOG_BOOLEAN_SYNC;
                if (((Boolean) r2VarQ.m(y2Var, Boolean.TRUE)).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "isShowDisclaimerDialog", null);
                    tw4.e1.x(this, getString(R.string.fr), getString(R.string.fs), getString(R.string.h), new b3(this));
                    n8.b().q().x(y2Var, Boolean.FALSE);
                }
            }
        }
        setActionbarColor(getColor(R.color.aaw));
        hideActionbarLine();
        ((ScrollView) findViewById(R.id.cgi)).setOnScrollChangeListener(new z2(this));
        findViewById(R.id.pts).setOnClickListener(new a3(this));
        this.f70126n = new p01.c(this, this);
        setMMTitle(R.string.fq);
        if (this.f70134v || this.f70133u || this.f70131s) {
            setMMTitle(R.string.ld7);
        }
        if (!x8.K0(intent.getStringExtra("pageTitle"))) {
            setMMTitle(intent.getStringExtra("pageTitle"));
        }
        this.f70126n.a(417);
        this.f70126n.a(v2helper.EMethodEhanceHeadsetEC);
        this.f70126n.a(419);
        this.f70126n.a(j61.i1.CTRL_INDEX);
        this.f70126n.b(new o01.o(0, intent.getStringExtra("req_url"), intent.getStringExtra("req_app_id"), 2), false);
        this.f70130r = new rj.v(x8.j1((Integer) n8.b().q().l(9, null), 0));
        m01.l.fa().g();
        initView();
        boolean booleanExtra3 = intent.getBooleanExtra("force_light_mode", false);
        this.f70138z = booleanExtra3;
        if (booleanExtra3) {
            getContentView().findViewById(R.id.cgi).setBackgroundColor(getContext().getResources().getColor(R.color.BW_BG_100));
            getContentView().findViewById(R.id.me).setBackgroundColor(getContext().getResources().getColor(R.color.BW_BG_100));
            setActionbarColor(getContext().getResources().getColor(R.color.UN_BW_93));
            setNavigationbarColor(getContext().getResources().getColor(R.color.UN_BW_93));
        }
        n8.e().g(new mv0.g0(12));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("content_view_height", -1);
        boolean z16 = intExtra != -1;
        this.f70137y = z16;
        if (z16) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.height = intExtra;
            attributes.width = -1;
            attributes.gravity = 80;
            getWindow().setAttributes(attributes);
            setFinishOnTouchOutside(intent.getBooleanExtra("click_empty_close", false));
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            tw4.f.c(this, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "forceTransparent = " + this.f70137y, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f70126n.c(417);
        this.f70126n.c(v2helper.EMethodEhanceHeadsetEC);
        this.f70126n.c(419);
        this.f70126n.c(j61.i1.CTRL_INDEX);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        HashMap map = new HashMap();
        map.put("enter_scene_address", Integer.valueOf(this.f70135w));
        map.put("page_state", Integer.valueOf(this.f70137y ? 2 : 1));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).qc(50135, "page_in", map, 33328);
        M6();
    }
}
