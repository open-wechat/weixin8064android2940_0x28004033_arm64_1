package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nt0.n8;

/* loaded from: classes13.dex */
public class InvoiceListUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p */
    public static final /* synthetic */ int f70057p = 0;

    /* renamed from: e */
    public ry2.b f70058e;

    /* renamed from: f */
    public c0 f70059f;

    /* renamed from: g */
    public ListView f70060g;

    /* renamed from: h */
    public final Object f70061h = new Object();

    /* renamed from: i */
    public TextView f70062i = null;

    /* renamed from: m */
    public LinkedList f70063m = new LinkedList();

    /* renamed from: n */
    public boolean f70064n = false;

    /* renamed from: o */
    public boolean f70065o = false;

    public final void K6(int i16) {
        Intent intent = new Intent();
        if (i16 != 0) {
            intent.setClass(this, QrcodeInvoiceUI.class);
            intent.putExtra("invoice_id", i16);
        } else {
            intent.setClass(this, AddInvoiceUI.class);
            intent.putExtra("launch_from_invoicelist_webview", this.f70064n);
            intent.putExtra("invoice_id", i16);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/InvoiceListUI", "editInvoiceUI", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/address/ui/InvoiceListUI", "editInvoiceUI", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void L6() {
        synchronized (this.f70061h) {
            m01.l.aa();
            LinkedList linkedList = m01.l.da().f307910a.f350662d;
            this.f70063m = linkedList;
            this.f70059f.f70155e = linkedList;
            linkedList.size();
            this.f70059f.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.hb7);
        this.f70062i = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (this.f70064n) {
            TextView textView2 = (TextView) findViewById(R.id.hp_);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            TextView textView3 = (TextView) findViewById(R.id.hp_);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        this.f70062i.setOnClickListener(new u(this));
        this.f70060g = (ListView) findViewById(R.id.mpv);
        c0 c0Var = new c0(this, this);
        this.f70059f = c0Var;
        this.f70060g.setAdapter((ListAdapter) c0Var);
        this.f70060g.setOnItemClickListener(new v(this));
        this.f70060g.setOnItemLongClickListener(new x(this));
        this.f70059f.notifyDataSetChanged();
        setBackBtn(new y(this));
        addIconOptionMenu(0, R.string.ip6, R.raw.actionbar_icon_dark_add, new z(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ry2.b bVar;
        if (i16 == 1) {
            if (-1 == i17) {
                if (intent == null) {
                    bVar = null;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InvoiceUtil", "intent is null", null);
                } else {
                    bVar = new ry2.b();
                    String stringExtra = intent.getStringExtra("type");
                    bVar.f350664e = stringExtra;
                    if (stringExtra == null || !stringExtra.equals("1")) {
                        bVar.f350665f = intent.getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        bVar.f350667h = intent.getStringExtra("tax_number");
                        bVar.f350674r = intent.getStringExtra("company_address");
                        bVar.f350671o = intent.getStringExtra("telephone");
                        bVar.f350669m = intent.getStringExtra("bank_name");
                        bVar.f350668i = intent.getStringExtra("bank_account");
                    } else {
                        bVar.f350666g = intent.getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    }
                }
                Intent intent2 = new Intent();
                intent2.putExtra("choose_invoice_title_info", r01.b.a(bVar));
                setResult(-1, intent2);
            } else {
                setResult(0);
            }
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f70064n = intent.getBooleanExtra("launch_from_webview", false);
        boolean booleanExtra = intent.getBooleanExtra("launch_from_appbrand", false);
        if (this.f70064n || booleanExtra) {
            this.f70064n = true;
        }
        if (this.f70064n) {
            com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_INVOICE_HAS_SHOW_DISCLAIMER_DIALOG_BOOLEAN_SYNC;
            boolean zBooleanValue = ((Boolean) r2VarQ.m(y2Var, Boolean.TRUE)).booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InvoiceListUI", "showDisclaimerDailog..isShowDisclaimerDialog " + zBooleanValue, null);
            if (zBooleanValue) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InvoiceListUI", "showDisclaimerDialog", null);
                tw4.e1.D(this, getString(R.string.g33), getString(R.string.g34), getString(R.string.h), false, new a0(this));
                n8.b().q().x(y2Var, Boolean.FALSE);
            }
        }
        setMMTitle(R.string.itr);
        n8.e().a(aj.d.CTRL_INDEX, this);
        n8.e().a(com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, this);
        initView();
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(aj.d.CTRL_INDEX, this);
        n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().g(new o01.m());
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() != 1191) {
                if (n1Var.getType() == 1194) {
                    n8.e().g(new o01.m());
                    this.f70065o = true;
                    return;
                }
                return;
            }
            L6();
            if (this.f70064n) {
                m01.l.aa();
                if (m01.l.da().f307910a.f350662d.size() != 0 || this.f70065o) {
                    return;
                }
                Intent intent = new Intent();
                intent.setClass(this, AddInvoiceUI.class);
                intent.putExtra("launch_from_webview", true);
                startActivityForResult(intent, 1);
            }
        }
    }
}
