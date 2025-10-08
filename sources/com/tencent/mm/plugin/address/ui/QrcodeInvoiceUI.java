package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import tw4.d5;

/* loaded from: classes13.dex */
public class QrcodeInvoiceUI extends MMActivity {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f70077y = 0;

    /* renamed from: f, reason: collision with root package name */
    public TextView f70079f;

    /* renamed from: g, reason: collision with root package name */
    public InvoiceQrcodeTextView f70080g;

    /* renamed from: h, reason: collision with root package name */
    public InvoiceQrcodeTextView f70081h;

    /* renamed from: i, reason: collision with root package name */
    public InvoiceQrcodeTextView f70082i;

    /* renamed from: m, reason: collision with root package name */
    public InvoiceQrcodeTextView f70083m;

    /* renamed from: n, reason: collision with root package name */
    public InvoiceQrcodeTextView f70084n;

    /* renamed from: o, reason: collision with root package name */
    public InvoiceQrcodeTextView f70085o;

    /* renamed from: p, reason: collision with root package name */
    public InvoiceQrcodeTextView f70086p;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f70088r;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f70090t;

    /* renamed from: u, reason: collision with root package name */
    public View f70091u;

    /* renamed from: e, reason: collision with root package name */
    public int f70078e = 0;

    /* renamed from: q, reason: collision with root package name */
    public ry2.b f70087q = null;

    /* renamed from: s, reason: collision with root package name */
    public d5 f70089s = null;

    /* renamed from: v, reason: collision with root package name */
    public float f70092v = 0.0f;

    /* renamed from: w, reason: collision with root package name */
    public final View.OnClickListener f70093w = new s0(this);

    /* renamed from: x, reason: collision with root package name */
    public final View.OnClickListener f70094x = new t0(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str;
        ry2.b bVar;
        String str2;
        String str3;
        InvoiceQrcodeTextView invoiceQrcodeTextView = (InvoiceQrcodeTextView) findViewById(R.id.lfe);
        this.f70080g = invoiceQrcodeTextView;
        if (invoiceQrcodeTextView != null) {
            invoiceQrcodeTextView.b();
        }
        InvoiceQrcodeTextView invoiceQrcodeTextView2 = (InvoiceQrcodeTextView) findViewById(R.id.lfa);
        this.f70081h = invoiceQrcodeTextView2;
        if (invoiceQrcodeTextView2 != null) {
            invoiceQrcodeTextView2.b();
        }
        InvoiceQrcodeTextView invoiceQrcodeTextView3 = (InvoiceQrcodeTextView) findViewById(R.id.lfd);
        this.f70082i = invoiceQrcodeTextView3;
        if (invoiceQrcodeTextView3 != null) {
            invoiceQrcodeTextView3.b();
        }
        InvoiceQrcodeTextView invoiceQrcodeTextView4 = (InvoiceQrcodeTextView) findViewById(R.id.lf_);
        this.f70083m = invoiceQrcodeTextView4;
        if (invoiceQrcodeTextView4 != null) {
            invoiceQrcodeTextView4.b();
        }
        InvoiceQrcodeTextView invoiceQrcodeTextView5 = (InvoiceQrcodeTextView) findViewById(R.id.lfb);
        this.f70084n = invoiceQrcodeTextView5;
        if (invoiceQrcodeTextView5 != null) {
            invoiceQrcodeTextView5.b();
        }
        InvoiceQrcodeTextView invoiceQrcodeTextView6 = (InvoiceQrcodeTextView) findViewById(R.id.lf8);
        this.f70085o = invoiceQrcodeTextView6;
        if (invoiceQrcodeTextView6 != null) {
            invoiceQrcodeTextView6.b();
        }
        InvoiceQrcodeTextView invoiceQrcodeTextView7 = (InvoiceQrcodeTextView) findViewById(R.id.lf9);
        this.f70086p = invoiceQrcodeTextView7;
        if (invoiceQrcodeTextView7 != null) {
            invoiceQrcodeTextView7.b();
        }
        this.f70082i.getClass();
        this.f70082i.f70074o = true;
        if (this.f70078e != 0) {
            this.f70079f = (TextView) findViewById(R.id.lfm);
            n01.a aVarDa = m01.l.da();
            int i16 = this.f70078e;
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
            this.f70087q = bVar;
            if (bVar == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QrcodeInvoiceUI", "invoiceSvrObj is null ,now finish..", null);
                finish();
            }
            ry2.b bVar2 = this.f70087q;
            if (bVar2 == null || (str3 = bVar2.f350664e) == null || !str3.equals("0")) {
                ry2.b bVar3 = this.f70087q;
                if (bVar3 != null && (str2 = bVar3.f350664e) != null && str2.equals("1")) {
                    this.f70079f.setText(getString(R.string.g2u));
                    this.f70080g.setVisibility(8);
                    this.f70082i.setVisibility(8);
                    this.f70083m.setVisibility(8);
                    this.f70084n.setVisibility(8);
                    this.f70085o.setVisibility(8);
                    this.f70086p.setVisibility(8);
                }
            } else {
                this.f70079f.setText(getString(R.string.g2q));
                this.f70081h.setVisibility(8);
                String str4 = this.f70087q.f350667h;
                if (str4 == null || str4.equals("")) {
                    this.f70082i.setVisibility(8);
                } else {
                    this.f70082i.setVisibility(0);
                    this.f70082i.setValStr(this.f70087q.f350667h);
                }
                String str5 = this.f70087q.f350674r;
                if (str5 == null || str5.equals("")) {
                    this.f70083m.setVisibility(8);
                } else {
                    this.f70083m.setVisibility(0);
                    this.f70083m.setValStr(this.f70087q.f350674r);
                }
                String str6 = this.f70087q.f350671o;
                if (str6 == null || str6.equals("")) {
                    this.f70084n.setVisibility(8);
                } else {
                    this.f70084n.setVisibility(0);
                    this.f70084n.setValStr(this.f70087q.f350671o);
                }
                String str7 = this.f70087q.f350669m;
                if (str7 == null || str7.equals("")) {
                    this.f70085o.setVisibility(8);
                } else {
                    this.f70085o.setVisibility(0);
                    this.f70085o.setValStr(this.f70087q.f350669m);
                }
                String str8 = this.f70087q.f350668i;
                if (str8 == null || str8.equals("")) {
                    this.f70086p.setVisibility(8);
                } else {
                    this.f70086p.setVisibility(0);
                    this.f70086p.setValStr(this.f70087q.f350668i);
                }
            }
            this.f70079f.setVisibility(0);
            ry2.b bVar4 = this.f70087q;
            if (bVar4 != null) {
                this.f70080g.setValStr(bVar4.f350665f);
                this.f70081h.setValStr(this.f70087q.f350666g);
            }
            if (this.f70089s == null) {
                View viewInflate = View.inflate(this, R.layout.blh, null);
                viewInflate.setOnClickListener(new q0(this));
                this.f70091u = viewInflate.findViewById(R.id.hfq);
                this.f70090t = (ImageView) viewInflate.findViewById(R.id.hfp);
                d5 d5Var = new d5(viewInflate, -1, -1, true);
                this.f70089s = d5Var;
                d5Var.setClippingEnabled(false);
                this.f70089s.update();
                this.f70089s.setBackgroundDrawable(new ColorDrawable(16777215));
                this.f70089s.setOnDismissListener(new r0(this));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QrcodeInvoiceUI", "serverId is 0,now finish...", null);
            finish();
        }
        setBackBtn(new o0(this));
        addTextOptionMenu(0, getString(R.string.f46352te), new p0(this), null, xa.GREEN);
        ry2.b bVar5 = this.f70087q;
        if (bVar5 == null || (str = bVar5.f350675s) == null || str.equals("")) {
            ImageView imageView = (ImageView) findViewById(R.id.hfr);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View viewFindViewById = findViewById(R.id.hfs);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = (TextView) findViewById(R.id.lex);
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.hfr);
        if (imageView2 != null) {
            imageView2.setVisibility(0);
            Bitmap bitmapFa = ((v80.w1) ((w80.b2) bv4.n0.c(w80.b2.class))).fa(this, this.f70087q.f350675s, 12, 3);
            this.f70088r = bitmapFa;
            imageView2.setImageBitmap(bitmapFa);
            imageView2.setOnClickListener(this.f70094x);
        }
        View viewFindViewById2 = findViewById(R.id.hfs);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView2 = (TextView) findViewById(R.id.lex);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            if (i16 == 3 && i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QrcodeInvoiceUI", "MallRecharge pay result : cancel", null);
                return;
            }
            return;
        }
        if (i17 == -1) {
            String stringExtra = intent.getStringExtra("karea_result");
            if (!x8.K0(stringExtra)) {
                this.f70084n.setValStr(stringExtra);
            }
            String stringExtra2 = intent.getStringExtra("kpost_code");
            if (x8.K0(stringExtra2)) {
                return;
            }
            this.f70084n.setValStr(stringExtra2);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f70078e = getIntent().getIntExtra("invoice_id", 0);
        setMMTitle(R.string.g2y);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        setResult(0);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        getWindow().setSoftInputMode(3);
        super.onResume();
        initView();
    }

    public void showPopupWindow(View view) {
        d5 d5Var = this.f70089s;
        if (d5Var == null || d5Var.isShowing()) {
            return;
        }
        this.f70089s.showAtLocation(view.getRootView(), 17, 0, 0);
        this.f70089s.setFocusable(true);
        this.f70089s.setTouchable(true);
        this.f70089s.setBackgroundDrawable(new ColorDrawable(16777215));
        this.f70089s.setOutsideTouchable(true);
        View view2 = this.f70091u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI", "showPopupWindow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI", "showPopupWindow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f70090t.setOnClickListener(this.f70093w);
        this.f70090t.setImageBitmap(this.f70088r);
        if (this.f70088r != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QrcodeInvoiceUI", "updatePopWindowContent mQRCodeBmp != null", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QrcodeInvoiceUI", "updatePopWindowContent mQRCodeBmp == null", null);
        }
        this.f70089s.update();
    }
}
