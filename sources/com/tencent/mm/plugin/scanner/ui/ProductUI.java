package com.tencent.mm.plugin.scanner.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.base.preference.MMPreference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.bc;
import nt0.cc;
import wq4.jj;
import wq4.lj;

/* loaded from: classes13.dex */
public class ProductUI extends MMPreference implements s20.e, com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int T = 0;
    public y0 A;
    public HashMap B;
    public j C;
    public String D;
    public String E;
    public String G;
    public ln3.a I;

    /* renamed from: J */
    public ru0.e f149963J;
    public boolean L;
    public List Q;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f149964e;

    /* renamed from: f */
    public ImageView f149965f;

    /* renamed from: g */
    public ImageView f149966g;

    /* renamed from: h */
    public View f149967h;

    /* renamed from: i */
    public TextView f149968i;

    /* renamed from: m */
    public TextView f149969m;

    /* renamed from: n */
    public ImageView f149970n;

    /* renamed from: o */
    public View f149971o;

    /* renamed from: p */
    public TextView f149972p;

    /* renamed from: q */
    public LinearLayout f149973q;

    /* renamed from: r */
    public go3.e3 f149974r;

    /* renamed from: s */
    public View f149975s;

    /* renamed from: u */
    public long f149977u;

    /* renamed from: v */
    public String f149978v;

    /* renamed from: w */
    public int f149979w;

    /* renamed from: x */
    public int f149980x;

    /* renamed from: y */
    public long f149981y;

    /* renamed from: t */
    public int f149976t = 0;

    /* renamed from: z */
    public ProgressDialog f149982z = null;
    public boolean F = false;
    public boolean H = false;
    public boolean K = false;
    public final ru0.c M = new o0(this);
    public final bc N = new q0(this);
    public final p P = new j0(this);
    public boolean R = true;
    public final IListener S = new IListener<MusicPlayerEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.scanner.ui.ProductUI.13
        public AnonymousClass13(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
            if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 7) {
                return false;
            }
            ProductUI productUI = ProductUI.this;
            if (productUI.f149964e == null) {
                return false;
            }
            productUI.V6();
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ProductUI$13 */
    /* loaded from: classes9.dex */
    public class AnonymousClass13 extends IListener<MusicPlayerEvent> {
        public AnonymousClass13(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
            if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 7) {
                return false;
            }
            ProductUI productUI = ProductUI.this;
            if (productUI.f149964e == null) {
                return false;
            }
            productUI.V6();
            return false;
        }
    }

    public static void M6(ProductUI productUI) {
        go3.e3 e3Var = productUI.f149974r;
        if (e3Var != null) {
            if (!x8.K0(e3Var.field_detailurl)) {
                productUI.O6(10000, productUI.f149974r.field_detailurl);
                productUI.X6(productUI.f149974r.field_detailurl);
                return;
            }
            if (x8.K0(productUI.f149974r.field_xml) || !productUI.F) {
                return;
            }
            productUI.O6(10001, "");
            Intent intent = new Intent();
            intent.setClass(productUI, ProductFurtherInfoUI.class);
            intent.putExtra("key_Product_xml", productUI.f149974r.field_xml);
            intent.putExtra("key_title", productUI.G);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(productUI, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "toProductDetail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            productUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(productUI, "com/tencent/mm/plugin/scanner/ui/ProductUI", "toProductDetail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(str) || this.f149974r == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new m0(this, str, bitmap));
    }

    public final void N6(String str) {
        if (R6(str)) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("finish_direct", true);
            intent.putExtra("add_scene", this.f149976t != 3 ? 49 : 47);
            ((p7) com.tencent.mm.plugin.scanner.h1.a()).h(intent, getContext());
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Contact_User", str);
        intent2.putExtra("force_get_contact", true);
        intent2.putExtra("Contact_Scene", this.f149976t != 3 ? 49 : 47);
        ((p7) com.tencent.mm.plugin.scanner.h1.a()).i(intent2, this);
    }

    public final void O6(int i16, String str) {
        go3.e3 e3Var = this.f149974r;
        if (e3Var == null) {
            return;
        }
        rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.m0(e3Var.field_productid, "", i16, str, 0, 11294, 0, null));
    }

    public final void P6() {
        if (this.f149974r != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "doUpdateActionLogic, flag=:" + this.f149974r.field_getaction, null);
            go3.e3 e3Var = this.f149974r;
            int i16 = e3Var.field_getaction;
            if ((i16 & 2) <= 0) {
                if ((i16 & 1) > 0) {
                    rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.h0(this.D, com.tencent.mm.plugin.scanner.model.s0.a(e3Var.f254886a), this.f149979w, this.E, 0.0d, 0.0d));
                    return;
                }
                return;
            }
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p pVarD = ru0.p.d();
            this.f149963J = pVarD;
            if (pVarD != null) {
                pVarD.j(this.M, true, false, false);
                com.tencent.mm.plugin.report.service.c1.e(22, 10);
            }
        }
    }

    public final void Q6(String str, String str2, boolean z16) {
        this.D = str;
        this.E = str2;
        com.tencent.mm.plugin.scanner.model.i0 i0Var = new com.tencent.mm.plugin.scanner.model.i0(str, this.f149979w, str2);
        rg0.j1.d().g(i0Var);
        if (z16) {
            return;
        }
        this.f149982z = tw4.e1.Q(getContext(), getString(R.string.yv), getString(R.string.i_b), true, true, new n0(this, i0Var));
    }

    public final boolean R6(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        return d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2();
    }

    /* JADX WARN: Removed duplicated region for block: B:251:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x028a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S6(go3.e3 r17) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ProductUI.S6(go3.e3):void");
    }

    public final boolean T6(String str) {
        iv0.r rVarB = iv0.m.b();
        return rVarB != null && rVarB.f272607d == 5 && str.equals(rVarB.f272608e) && iv0.m.c();
    }

    public final void U6(go3.e3 e3Var, boolean z16) {
        int i16;
        if (e3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "refreshViewByProduct(), pd == null", null);
            finish();
            return;
        }
        if (!x8.K0(e3Var.field_thumburl)) {
            this.A = new y0(e3Var);
        }
        this.f149980x = getContext().getResources().getDimensionPixelSize(R.dimen.a7w);
        go3.e3 e3Var2 = this.f149974r;
        if (e3Var2 != null && ((i16 = e3Var2.field_type) == 1 || i16 == 2)) {
            this.f149980x = getContext().getResources().getDimensionPixelSize(R.dimen.a7x);
            ViewGroup.LayoutParams layoutParams = this.f149966g.getLayoutParams();
            layoutParams.height = this.f149980x;
            this.f149966g.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f149967h.getLayoutParams();
            layoutParams2.height = this.f149980x;
            this.f149973q.setLayoutParams(layoutParams2);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.l6x);
            ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
            layoutParams3.height = this.f149980x;
            relativeLayout.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = this.f149973q.getLayoutParams();
            layoutParams4.height = this.f149980x;
            this.f149973q.setLayoutParams(layoutParams4);
        }
        if (x8.K0(e3Var.field_introtitle) || x8.K0(e3Var.field_introlink)) {
            this.f149972p.setVisibility(8);
        } else {
            this.f149972p.setText(e3Var.field_introtitle);
            this.f149972p.setOnClickListener(new w0(this, e3Var));
            this.f149972p.setVisibility(0);
        }
        this.f149976t = this.f149974r.field_functionType;
        int i17 = e3Var.field_xmlType;
        if (i17 == 3) {
            this.f149968i.setText(e3Var.field_title);
            if (x8.K0(e3Var.field_certification)) {
                this.f149969m.setText(e3Var.field_source);
                this.f149970n.setVisibility(8);
                this.f149971o.setOnClickListener(null);
                this.f149971o.setBackgroundDrawable(null);
                this.f149971o.setFocusable(false);
            } else {
                this.f149969m.setText(e3Var.field_certification);
                this.f149970n.setVisibility(0);
            }
            int i18 = e3Var.field_type;
            if (i18 == 1 || i18 == 2) {
                this.f149965f = (ImageView) findViewById(R.id.l6z);
                View viewFindViewById = findViewById(R.id.l6z);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = findViewById(R.id.l72);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                this.f149965f = (ImageView) findViewById(R.id.l72);
                View viewFindViewById3 = findViewById(R.id.l72);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById4 = findViewById(R.id.l6z);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (!x8.K0(e3Var.field_playurl)) {
                ImageView imageView = (ImageView) findViewById(R.id.l6v);
                imageView.setVisibility(0);
                imageView.setOnClickListener(new x0(this, e3Var));
            }
            addIconOptionMenu(0, R.raw.icons_outlined_more, new h0(this));
        } else if (i17 == 4) {
            this.f149965f = (ImageView) findViewById(R.id.l72);
            View viewFindViewById5 = findViewById(R.id.l72);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById6 = findViewById(R.id.l6z);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/scanner/ui/ProductUI", "refreshViewByProduct", "(Lcom/tencent/mm/plugin/scanner/util/ScanXmlHelper$XmlProduct;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f149965f.setImageResource(R.raw.scan_without_commodity_icon);
            this.f149965f.setBackgroundResource(R.raw.scan_without_commodity_icon);
            this.f149968i.setText(R.string.i_a);
            this.f149969m.setText((CharSequence) null);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new i0(this, e3Var));
    }

    public final void V6() {
        LinkedList linkedList;
        LinkedList linkedList2;
        go3.e3 e3Var = this.f149974r;
        if (e3Var == null || (linkedList = e3Var.f254886a) == null || linkedList.size() == 0 || this.f149964e == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f149974r.f254886a.size(); i16++) {
            com.tencent.mm.plugin.scanner.model.b bVar = (com.tencent.mm.plugin.scanner.model.b) this.f149974r.f254886a.get(i16);
            if (bVar != null && (linkedList2 = bVar.f149486f) != null && linkedList2.size() != 0) {
                for (int i17 = 0; i17 < bVar.f149486f.size(); i17++) {
                    com.tencent.mm.plugin.scanner.model.a aVar = (com.tencent.mm.plugin.scanner.model.a) bVar.f149486f.get(i17);
                    if (aVar.f149453a == 5) {
                        String str = "" + ((i16 * 100) + i17);
                        MusicPreference musicPreference = (MusicPreference) ((com.tencent.mm.ui.base.preference.h0) this.f149964e).h(str);
                        if (musicPreference != null) {
                            if (T6(String.format("%s_cd_%s", aVar.f149463k, str))) {
                                musicPreference.T(true);
                            } else {
                                musicPreference.T(false);
                            }
                        }
                    }
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f149964e).notifyDataSetChanged();
    }

    public final void W6(View view, float f16) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f16, f16);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        view.startAnimation(alphaAnimation);
    }

    public final void X6(String str) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("jsapi_args_appid", com.tencent.mm.plugin.scanner.model.p0.a(this.f149976t));
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", str);
        intent.putExtra("pay_channel", 3);
        int i16 = this.f149976t;
        intent.putExtra("geta8key_scene", i16 == 4 ? 11 : i16 == 3 ? 12 : 0);
        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void Y6() {
        i8 i8VarCh;
        this.f149977u = getIntent().getLongExtra("key_ProductUI_chatting_msgId", 0L);
        this.f149978v = getIntent().getStringExtra("key_ProductUI_chatting_talker");
        if (this.f149977u <= 0 || !rg0.j1.a() || (i8VarCh = sn0.g0.ch(this.f149978v, this.f149977u)) == null || i8VarCh.getMsgId() <= 0) {
            return;
        }
        i8VarCh.m1(this.A.l());
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(this.f149977u, i8VarCh, true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.caa;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ca4;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.bc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iab);
        this.f149964e = getPreferenceScreen();
        String queryParameter = null;
        if (getSupportActionBar() != null) {
            getSupportActionBar().w(null);
            getSupportActionBar().j();
        }
        setBackBtn(new r0(this));
        this.f149968i = (TextView) findViewById(R.id.l7s);
        this.f149966g = (ImageView) findViewById(R.id.l6w);
        this.f149967h = findViewById(R.id.l71);
        this.f149970n = (ImageView) findViewById(R.id.l6k);
        this.f149975s = findViewById(R.id.l6d);
        this.f149973q = (LinearLayout) findViewById(R.id.l70);
        this.f149971o = findViewById(R.id.l6j);
        W6(this.f149975s, 0.0f);
        if (is4.a.D(getContext())) {
            this.f149968i.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.bb) * is4.a.z(getContext()));
        } else {
            this.f149968i.setTextSize(0, is4.a.h(getContext(), R.dimen.bb));
        }
        this.f149969m = (TextView) findViewById(R.id.l6i);
        this.f149972p = (TextView) findViewById(R.id.m_t);
        this.B = new HashMap();
        this.C = new s0(this);
        ln3.a aVar = new ln3.a();
        this.I = aVar;
        aVar.field_ScanTime = System.currentTimeMillis();
        ln3.a aVar2 = this.I;
        int i16 = this.f149979w;
        aVar2.field_scene = i16;
        if (i16 == 5) {
            this.H = true;
            String stringExtra = getIntent().getStringExtra("key_Qrcode_Url");
            if (!x8.K0(stringExtra)) {
                try {
                    queryParameter = Uri.parse(stringExtra).getQueryParameter("p");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", stringExtra + ";" + e16.getLocalizedMessage(), null);
                }
            }
            ln3.a aVar3 = this.I;
            aVar3.field_qrcodeUrl = stringExtra;
            aVar3.field_productId = queryParameter;
            Q6(queryParameter, stringExtra, false);
        } else if (i16 == 4) {
            String stringExtra2 = getIntent().getStringExtra("key_product_id");
            String stringExtra3 = getIntent().getStringExtra("key_Qrcode_Url");
            if (x8.K0(stringExtra2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "jsapi jump finish productId null", null);
                finish();
                return;
            }
            Q6(stringExtra2, stringExtra3, false);
        } else {
            getIntent().getBooleanExtra("key_is_from_barcode", false);
            this.H = getIntent().getBooleanExtra("key_need_add_to_history", false);
            String stringExtra4 = getIntent().getStringExtra("key_Product_xml");
            if (x8.K0(stringExtra4)) {
                String stringExtra5 = getIntent().getStringExtra("key_Product_ID");
                if (x8.K0(stringExtra5)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "normal finish productId null", null);
                    finish();
                    return;
                }
                Q6(stringExtra5, null, false);
            } else {
                int intExtra = getIntent().getIntExtra("key_Product_funcType", 0);
                go3.e3 e3VarB = com.tencent.mm.plugin.scanner.model.p0.b(stringExtra4, intExtra);
                this.f149974r = e3VarB;
                if (e3VarB == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "initView(), product == null", null);
                    finish();
                    return;
                }
                String str = e3VarB.field_productid;
                this.D = str;
                this.E = e3VarB.field_extinfo;
                if (!this.H || TextUtils.isEmpty(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "shouldAddToHistory:" + this.H + " mProductId:" + this.D, null);
                } else {
                    ln3.a aVar4 = this.I;
                    aVar4.field_xmlContent = stringExtra4;
                    aVar4.field_qrcodeUrl = this.E;
                    aVar4.field_productId = this.D;
                    aVar4.field_funcType = intExtra;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "mHistoryItem ScanHistoryUtil.shouldShowHistoryList() is false!", null);
                }
                U6(this.f149974r, getIntent().getBooleanExtra("key_ProductUI_addToDB", true));
                if (intExtra != 0 || x8.K0(this.f149974r.field_productid)) {
                    P6();
                } else {
                    go3.e3 e3Var = this.f149974r;
                    Q6(e3Var.field_productid, e3Var.field_extinfo, true);
                }
            }
        }
        findViewById(R.id.l73).setOnClickListener(new t0(this));
        findViewById(R.id.l6r).setOnClickListener(new u0(this));
        this.f149971o.setOnClickListener(new v0(this));
        new a1(this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f149981y = x8.i1();
        this.f149979w = getIntent().getIntExtra("key_ProductUI_getProductInfoScene", 0);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.a(this);
        ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
        cc.f314154a.b("scanproductinfo", this.N, true);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.e(this);
        ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).getClass();
        cc.f314154a.n("scanproductinfo", this.N, true);
        this.S.dead();
        ru0.e eVar = this.f149963J;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.M);
        }
        O6(10100, (x8.i1() - this.f149981y) + "");
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        rg0.j1.d().s(1063, this);
        rg0.j1.d().s(1068, this);
        super.onPause();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0175 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:79:0x001d, B:81:0x002f, B:84:0x003b, B:86:0x0048, B:89:0x0050, B:92:0x005a, B:94:0x0064, B:96:0x006a, B:103:0x008f, B:124:0x0169, B:126:0x016f, B:104:0x0093, B:106:0x009b, B:107:0x00a2, B:108:0x00f3, B:110:0x00fb, B:132:0x01dd, B:111:0x010f, B:113:0x0131, B:120:0x0147, B:121:0x015b, B:123:0x0163, B:127:0x0175, B:129:0x017d, B:130:0x0183, B:134:0x0207, B:136:0x0221), top: B:143:0x001d }] */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r25, com.tencent.mm.ui.base.preference.Preference r26) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ProductUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(1063, this);
        rg0.j1.d().a(1068, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        String str3;
        com.tencent.mm.protobuf.f fVar;
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", "scene == null", null);
            return;
        }
        if (n1Var.getType() != 1063) {
            if (n1Var.getType() == 1068 && i16 == 0 && i17 == 0) {
                LinkedList linkedList = ((jj) ((com.tencent.mm.plugin.scanner.model.h0) n1Var).f149558e.f66621b.f66604a).f402423e;
                go3.e3 e3Var = this.f149974r;
                if (e3Var != null) {
                    LinkedList linkedList2 = e3Var.f254886a;
                    HashMap map = new HashMap();
                    for (int i18 = 0; i18 < linkedList.size(); i18++) {
                        String str4 = (String) linkedList.get(i18);
                        boolean z16 = x8.f182599a;
                        com.tencent.mm.plugin.scanner.model.a aVarA = com.tencent.mm.plugin.scanner.model.b.a(da.c(str4, "action", null), ".action");
                        if (aVarA != null && aVarA.f149460h != 2) {
                            map.put(aVarA.f149472t, aVarA);
                        }
                    }
                    if (com.tencent.mm.plugin.scanner.model.s0.b(linkedList2, map)) {
                        S6(this.f149974r);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "onSceneEnd() errType = [%s], errCode = [%s]", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.plugin.scanner.model.i0) n1Var).f149594e;
        lj ljVar = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (lj) fVar;
        if (ljVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", "onSceneEnd productInfo == null", null);
            return;
        }
        String str5 = ljVar.f404092e;
        if (str5 != null) {
            go3.e3 e3VarB = com.tencent.mm.plugin.scanner.model.p0.b(str5, this.f149976t);
            go3.e3 e3Var2 = this.f149974r;
            if (e3Var2 != null && (str2 = e3Var2.field_xml) != null && e3VarB != null && (str3 = e3VarB.field_xml) != null && !str2.equals(str3)) {
                this.f149974r = e3VarB;
                U6(e3VarB, true);
            } else if (e3VarB != null && e3VarB.field_xml != null) {
                this.f149974r = e3VarB;
                U6(e3VarB, true);
            }
            ProgressDialog progressDialog = this.f149982z;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f149982z.dismiss();
            }
            P6();
            if (this.H && !TextUtils.isEmpty(this.D)) {
                ln3.a aVar = this.I;
                aVar.field_xmlContent = ljVar.f404092e;
                aVar.field_funcType = this.f149976t;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "mHistoryItem ScanHistoryUtil.shouldShowHistoryList() is false!", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "shouldAddToHistory:" + this.H + " mProductId:" + this.D + "  hasAddToHistory:false", null);
        }
    }
}
