package com.tencent.mm.plugin.address.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import wq4.bi5;
import wq4.hk3;

/* loaded from: classes13.dex */
public class AddInvoiceUI extends MMActivity implements com.tencent.mm.modelbase.u0, t {
    public static final /* synthetic */ int A = 0;

    /* renamed from: h */
    public TextView f70014h;

    /* renamed from: i */
    public TextView f70015i;

    /* renamed from: m */
    public InvoiceEditView f70016m;

    /* renamed from: n */
    public InvoiceEditView f70017n;

    /* renamed from: o */
    public InvoiceEditView f70018o;

    /* renamed from: p */
    public InvoiceEditView f70019p;

    /* renamed from: q */
    public InvoiceEditView f70020q;

    /* renamed from: r */
    public InvoiceEditView f70021r;

    /* renamed from: s */
    public InvoiceEditView f70022s;

    /* renamed from: t */
    public InvoiceEditView f70023t;

    /* renamed from: e */
    public int f70011e = 0;

    /* renamed from: f */
    public Button f70012f = null;

    /* renamed from: g */
    public Button f70013g = null;

    /* renamed from: u */
    public ry2.b f70024u = null;

    /* renamed from: v */
    public ry2.b f70025v = new ry2.b();

    /* renamed from: w */
    public Dialog f70026w = null;

    /* renamed from: x */
    public boolean f70027x = false;

    /* renamed from: y */
    public boolean f70028y = false;

    /* renamed from: z */
    public int f70029z = 0;

    public final boolean K6() {
        ry2.b bVar;
        ry2.b bVar2;
        Button button;
        String str;
        String str2;
        Button button2 = this.f70013g;
        boolean z16 = true;
        if ((button2 == null || !button2.isActivated()) && ((bVar = this.f70024u) == null || (str2 = bVar.f350664e) == null || !str2.equals("0"))) {
            Button button3 = this.f70012f;
            if ((button3 != null && button3.isActivated()) || ((bVar2 = this.f70024u) != null && (str = bVar2.f350664e) != null && str.equals("1"))) {
                this.f70019p.setVisibility(8);
                this.f70020q.setVisibility(8);
                this.f70021r.setVisibility(8);
                this.f70022s.setVisibility(8);
                this.f70023t.setVisibility(8);
                this.f70017n.setVisibility(8);
                this.f70018o.setVisibility(0);
                if (!this.f70012f.isActivated() && !this.f70024u.f350664e.equals("1")) {
                    z16 = false;
                }
                if (!this.f70018o.b()) {
                    if (this.f70018o.getText().length() > 100) {
                        M6(getString(R.string.g35), 100);
                    }
                    z16 = false;
                }
                Button button4 = this.f70012f;
                boolean z17 = (button4 != null && button4.isActivated() && this.f70018o.getText().length() == 0) ? false : z16;
                enableOptionMenu(z17);
                return z17;
            }
            this.f70019p.setVisibility(0);
            this.f70020q.setVisibility(0);
            this.f70021r.setVisibility(0);
            this.f70022s.setVisibility(0);
            this.f70023t.setVisibility(0);
            this.f70018o.setVisibility(8);
            this.f70017n.setVisibility(0);
            this.f70018o.setVisibility(8);
            Button button5 = this.f70012f;
            if (button5 != null && !button5.isActivated() && (button = this.f70013g) != null && !button.isActivated()) {
                z16 = false;
            }
            if (!this.f70017n.b()) {
                z16 = false;
            }
            if (!this.f70019p.b()) {
                z16 = false;
            }
            if (!this.f70020q.b()) {
                z16 = false;
            }
            if (!this.f70021r.b()) {
                z16 = false;
            }
            if (!this.f70022s.b()) {
                z16 = false;
            }
            if (!this.f70023t.b()) {
                return false;
            }
        } else {
            this.f70019p.setVisibility(0);
            this.f70020q.setVisibility(0);
            this.f70021r.setVisibility(0);
            this.f70022s.setVisibility(0);
            this.f70023t.setVisibility(0);
            this.f70017n.setVisibility(0);
            this.f70018o.setVisibility(8);
            if (!this.f70013g.isActivated() && !this.f70024u.f350664e.equals("0")) {
                z16 = false;
            }
            if (!this.f70017n.b()) {
                if (this.f70017n.getText().length() > 100) {
                    M6(getString(R.string.g35), 100);
                }
                z16 = false;
            }
            Button button6 = this.f70013g;
            if (button6 != null && button6.isActivated() && this.f70017n.getText().length() == 0) {
                z16 = false;
            }
            enableOptionMenu(z16);
            if (this.f70019p.b()) {
                TextView textView = this.f70014h;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else if (this.f70019p.getText().length() > 0) {
                ViewStub viewStub = (ViewStub) findViewById(R.id.p33);
                if (viewStub != null) {
                    viewStub.inflate();
                    this.f70014h = (TextView) findViewById(R.id.p32);
                }
                TextView textView2 = this.f70014h;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
            if (!this.f70020q.b()) {
                if (this.f70020q.getText().length() > 100) {
                    M6(getString(R.string.g2n), 100);
                }
                z16 = false;
            }
            if (!this.f70021r.b()) {
                if (this.f70021r.getText().length() > 100) {
                    M6(getString(R.string.g2w), 100);
                }
                z16 = false;
            }
            if (!this.f70022s.b()) {
                if (this.f70022s.getText().length() > 100) {
                    M6(getString(R.string.g2g), 100);
                }
                z16 = false;
            }
            if (!this.f70023t.b()) {
                if (this.f70023t.getText().length() <= 48) {
                    return false;
                }
                M6(getString(R.string.g2i), 39);
                return false;
            }
        }
        return z16;
    }

    public final void L6() {
        String str;
        String str2;
        boolean z16 = ((this.f70011e == 0 || this.f70024u == null || (str2 = this.f70025v.f350664e) == null || str2.equals("") || this.f70025v.f350664e.equals(this.f70024u.f350664e)) && (this.f70011e != 0 || (str = this.f70025v.f350664e) == null || str.equals(""))) ? false : true;
        Button button = this.f70012f;
        if (button != null && this.f70013g != null && !button.isActivated() && !this.f70013g.isActivated() && this.f70024u == null) {
            z16 = true;
        }
        if (this.f70017n.c()) {
            z16 = true;
        }
        if (this.f70018o.c()) {
            z16 = true;
        }
        if (this.f70019p.c()) {
            z16 = true;
        }
        if (this.f70020q.c()) {
            z16 = true;
        }
        if (this.f70021r.c()) {
            z16 = true;
        }
        if (this.f70022s.c()) {
            z16 = true;
        }
        if (this.f70023t.c() ? true : z16) {
            tw4.e1.J(this, false, getContext().getString(R.string.g2f), "", getContext().getString(R.string.g2e), getContext().getString(R.string.g2d), new e(this), null);
        } else {
            setResult(0);
            finish();
        }
    }

    public void M6(String str, int i16) {
        tw4.e1.F(this, getString(R.string.g2l, str, Integer.valueOf(i16)), getString(R.string.yv), false, null);
    }

    public void N6() {
        tw4.e1.F(this, getString(R.string.g36), getString(R.string.yv), false, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bxq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ry2.b bVar;
        String str;
        String str2;
        Button button;
        this.f70029z = 0;
        MMScrollView mMScrollView = (MMScrollView) findViewById(R.id.hfv);
        if (mMScrollView != null) {
            mMScrollView.a(mMScrollView, mMScrollView);
        }
        Button button2 = (Button) findViewById(R.id.hfm);
        this.f70012f = button2;
        if (button2 != null) {
            button2.setVisibility(0);
        }
        Button button3 = (Button) findViewById(R.id.hfk);
        this.f70013g = button3;
        if (button3 != null) {
            button3.setVisibility(0);
        }
        if (this.f70011e == 0 && (button = this.f70013g) != null) {
            button.setActivated(true);
        }
        Button button4 = this.f70013g;
        if (button4 != null) {
            button4.setOnTouchListener(new a(this));
        }
        Button button5 = this.f70012f;
        if (button5 != null) {
            button5.setOnTouchListener(new b(this));
        }
        this.f70016m = (InvoiceEditView) findViewById(R.id.hfy);
        this.f70017n = (InvoiceEditView) findViewById(R.id.hfx);
        this.f70018o = (InvoiceEditView) findViewById(R.id.hfn);
        this.f70019p = (InvoiceEditView) findViewById(R.id.hfw);
        this.f70020q = (InvoiceEditView) findViewById(R.id.hfj);
        this.f70021r = (InvoiceEditView) findViewById(R.id.hfo);
        this.f70022s = (InvoiceEditView) findViewById(R.id.hfg);
        this.f70023t = (InvoiceEditView) findViewById(R.id.hfh);
        InvoiceEditView invoiceEditView = this.f70019p;
        invoiceEditView.f70043d = true;
        invoiceEditView.f70054r = true;
        invoiceEditView.setOnInputValidChangeListener(this);
        this.f70016m.setOnInputValidChangeListener(this);
        this.f70017n.setOnInputValidChangeListener(this);
        this.f70018o.setOnInputValidChangeListener(this);
        this.f70020q.setOnInputValidChangeListener(this);
        this.f70021r.setOnInputValidChangeListener(this);
        this.f70022s.setOnInputValidChangeListener(this);
        this.f70023t.setOnInputValidChangeListener(this);
        if (this.f70011e != 0) {
            ((TextView) findViewById(R.id.o_q)).setVisibility(8);
            this.f70015i = (TextView) findViewById(R.id.oru);
            n01.a aVarDa = m01.l.da();
            int i16 = this.f70011e;
            Iterator it = aVarDa.f307910a.f350662d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    bVar = null;
                    break;
                } else {
                    bVar = (ry2.b) it.next();
                    if (bVar.f350663d == i16) {
                        break;
                    }
                }
            }
            this.f70024u = bVar;
            if (bVar == null || (str2 = bVar.f350664e) == null || !str2.equals("0")) {
                ry2.b bVar2 = this.f70024u;
                if (bVar2 != null && (str = bVar2.f350664e) != null && str.equals("1")) {
                    this.f70015i.setText(getString(R.string.g2u));
                }
            } else {
                this.f70015i.setText(getString(R.string.g2q));
            }
            this.f70015i.setVisibility(0);
            this.f70013g.setVisibility(8);
            this.f70012f.setVisibility(8);
            ry2.b bVar3 = this.f70024u;
            if (bVar3 != null) {
                this.f70016m.setValStr(bVar3.f350664e);
                this.f70017n.setValStr(this.f70024u.f350665f);
                this.f70018o.setValStr(this.f70024u.f350666g);
                this.f70019p.setValStr(this.f70024u.f350667h);
                this.f70020q.setValStr(this.f70024u.f350674r);
                this.f70021r.setValStr(this.f70024u.f350671o);
                this.f70022s.setValStr(this.f70024u.f350669m);
                this.f70023t.setValStr(this.f70024u.f350668i);
            }
        }
        if (this.f70028y || this.f70027x) {
            TextView textView = (TextView) findViewById(R.id.hp_);
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = (TextView) findViewById(R.id.hp_);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        setBackBtn(new c(this));
        addTextOptionMenu(0, getString(R.string.y6), new d(this), null, xa.GREEN);
        enableOptionMenu(false);
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            if (i16 == 3 && i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddInvoiceUI", "MallRecharge pay result : cancel", null);
                return;
            }
            return;
        }
        if (i17 == -1) {
            String stringExtra = intent.getStringExtra("karea_result");
            if (!x8.K0(stringExtra)) {
                this.f70021r.setValStr(stringExtra);
            }
            String stringExtra2 = intent.getStringExtra("kpost_code");
            if (!x8.K0(stringExtra2)) {
                this.f70021r.setValStr(stringExtra2);
            }
            intent.getStringExtra("kwcode");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f70027x = intent.getBooleanExtra("launch_from_webview", false);
        this.f70028y = intent.getBooleanExtra("launch_from_invoicelist_webview", false);
        n8.e().a(com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, this);
        this.f70025v = new ry2.b();
        int intExtra = getIntent().getIntExtra("invoice_id", 0);
        this.f70011e = intExtra;
        if (intExtra == 0) {
            setMMTitle(R.string.ip6);
        } else {
            setMMTitle(R.string.it7);
        }
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(x31.d.CTRL_INDEX, this);
        n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, this);
        getWindow().setSoftInputMode(3);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        L6();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        Intent intent = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddInvoiceUI", "errType " + i16 + ",errCode " + i17 + ",errMsg " + str, null);
        Dialog dialog = this.f70026w;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.F(this, getString(R.string.g2z), getString(R.string.yv), false, null);
            return;
        }
        if (n1Var.getType() == 1180) {
            bi5 bi5Var = ((o01.r) n1Var).f315842f;
            if (bi5Var != null && (linkedList = bi5Var.f395583d) != null && linkedList.size() > 0 && linkedList.get(0) != null) {
                this.f70029z = ((hk3) linkedList.get(0)).f400854e;
            }
            n8.e().s(x31.d.CTRL_INDEX, this);
            n8.e().g(new o01.m());
            return;
        }
        if (n1Var.getType() == 1191) {
            n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, this);
            if (!this.f70027x) {
                if (this.f70011e == 0 && this.f70029z != 0) {
                    Intent intent2 = new Intent();
                    intent2.setClass(this, QrcodeInvoiceUI.class);
                    intent2.putExtra("invoice_id", this.f70029z);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/AddInvoiceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/address/ui/AddInvoiceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    this.f70029z = 0;
                }
                finish();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddInvoiceUI", "isLaunchFromWebview true...", null);
            ry2.b bVar = this.f70025v;
            if (bVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InvoiceUtil", "invoiceObj == null", null);
            } else {
                intent = new Intent();
                intent.putExtra("type", bVar.f350664e);
                String str2 = bVar.f350664e;
                if (str2 == null || !str2.equals("1")) {
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bVar.f350665f);
                    intent.putExtra("tax_number", bVar.f350667h);
                    intent.putExtra("company_address", bVar.f350674r);
                    intent.putExtra("telephone", bVar.f350671o);
                    intent.putExtra("bank_name", bVar.f350669m);
                    intent.putExtra("bank_account", bVar.f350668i);
                } else {
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bVar.f350666g);
                }
            }
            setResult(-1, intent);
            finish();
        }
    }
}
