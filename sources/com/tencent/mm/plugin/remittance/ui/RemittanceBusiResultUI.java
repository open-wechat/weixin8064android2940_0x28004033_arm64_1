package com.tencent.mm.plugin.remittance.ui;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.plugin.remittance.model.BusiRemittanceResp;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.in;
import wq4.io;
import wq4.lp;
import wq4.up;
import wq4.wm;
import wq4.zm;

@tw4.a(19)
/* loaded from: classes8.dex */
public class RemittanceBusiResultUI extends WalletBaseUI {

    /* renamed from: u1 */
    public static final /* synthetic */ int f147850u1 = 0;
    public String A;
    public String B;
    public double C;
    public String D;
    public String E;
    public int F;
    public int G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f147851J;
    public String L;
    public BusiRemittanceResp M;
    public zm N;
    public int P;
    public ResultReceiver R;
    public LinearLayout S;
    public LinearLayout T;
    public int X;
    public String Y;
    public fl5.c Z;

    /* renamed from: e */
    public TextView f147852e;

    /* renamed from: f */
    public TextView f147853f;

    /* renamed from: g */
    public TextView f147854g;

    /* renamed from: h */
    public TextView f147855h;

    /* renamed from: i */
    public TextView f147856i;

    /* renamed from: l1 */
    public ViewGroup f147857l1;

    /* renamed from: m */
    public TextView f147858m;

    /* renamed from: n */
    public CdnImageView f147859n;

    /* renamed from: o */
    public TextView f147860o;

    /* renamed from: p */
    public TextView f147861p;

    /* renamed from: p0 */
    public WalletSuccPageAwardWidget f147862p0;

    /* renamed from: q */
    public Button f147864q;

    /* renamed from: q1 */
    public String f147865q1;

    /* renamed from: r */
    public Button f147866r;

    /* renamed from: s */
    public ViewGroup f147868s;

    /* renamed from: t */
    public ViewGroup f147870t;

    /* renamed from: u */
    public ViewGroup f147872u;

    /* renamed from: v */
    public ViewGroup f147873v;

    /* renamed from: w */
    public View f147874w;

    /* renamed from: x */
    public LinearLayout f147875x;

    /* renamed from: x0 */
    public ViewGroup f147876x0;

    /* renamed from: y */
    public String f147877y;

    /* renamed from: y0 */
    public ViewGroup f147878y0;

    /* renamed from: z */
    public String f147879z;
    public boolean K = false;
    public boolean Q = false;
    public final Runnable U = new s1(this);
    public final wq4.z5 V = new wq4.z5();
    public final lp W = new lp();

    /* renamed from: p1 */
    public boolean f147863p1 = false;

    /* renamed from: r1 */
    public final IListener f147867r1 = new IListener<WalletPayResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiResultUI.2
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "receive pay result event, do finish", null);
            int i16 = ((WalletPayResultEvent) iEvent).f52306g.f213970b;
            if (i16 != 1000 && i16 != 1001) {
                return false;
            }
            RemittanceBusiResultUI.this.finish();
            return false;
        }
    };

    /* renamed from: s1 */
    public boolean f147869s1 = true;

    /* renamed from: t1 */
    public final Runnable f147871t1 = new y1(this);

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiResultUI$2 */
    public class AnonymousClass2 extends IListener<WalletPayResultEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "receive pay result event, do finish", null);
            int i16 = ((WalletPayResultEvent) iEvent).f52306g.f213970b;
            if (i16 != 1000 && i16 != 1001) {
                return false;
            }
            RemittanceBusiResultUI.this.finish();
            return false;
        }
    }

    public final boolean L6(View view) {
        return view == null || view.getVisibility() == 8;
    }

    public final void M6() {
        if (!WalletSuccPageAwardWidget.e(this.Z)) {
            this.f147862p0.setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "setAwardWidget, mTransId: %s", this.E);
        this.f147862p0.n(this, this.Z, this.E, true, (ImageView) findViewById(R.id.aai));
        this.f147862p0.g();
        this.f147862p0.setVisibility(0);
        ImageView imageView = (ImageView) findViewById(R.id.aai);
        imageView.post(new u1(this, imageView, (ViewGroup) findViewById(R.id.mcr)));
        Q6(this.f147862p0);
    }

    public final void N6(com.tencent.mm.plugin.remittance.model.r rVar) {
        in inVar;
        String str;
        this.f147878y0.setVisibility(8);
        this.f147876x0.setVisibility(8);
        this.f147857l1.setVisibility(8);
        TextView textView = (TextView) findViewById(R.id.ohi);
        View viewFindViewById = findViewById(R.id.ohj);
        if (rVar == null || (inVar = rVar.f147676e) == null || inVar.f401733i.size() <= 0) {
            return;
        }
        LinkedList linkedList = rVar.f147676e.f401733i;
        Object[] objArr = new Object[3];
        objArr[0] = linkedList;
        objArr[1] = Integer.valueOf(linkedList != null ? linkedList.size() : 0);
        objArr[2] = Long.valueOf(rVar.f147676e.f401732h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "discountInfoList: %s, size: %s received_amount: %s", objArr);
        int size = linkedList.size();
        if (linkedList.size() > 0) {
            this.f147878y0.removeAllViews();
            this.f147876x0.setOnClickListener(null);
            if (size > 1) {
                str = rVar.f147676e.f401736o;
                this.f147869s1 = true;
                viewFindViewById.setOnClickListener(new w1(this, viewFindViewById));
                this.f147876x0.setOnClickListener(new x1(this, viewFindViewById));
            } else {
                str = "";
            }
            if (size == 1 && linkedList.get(0) != null) {
                str = (String) linkedList.get(0);
            }
            for (int i16 = 0; i16 < linkedList.size(); i16++) {
                String str2 = (String) linkedList.get(i16);
                TextView textView2 = new TextView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.bottomMargin = is4.a.b(this, 6);
                textView2.setLayoutParams(layoutParams);
                textView2.setTextSize(1, 12.0f);
                textView2.setTextColor(getResources().getColor(R.color.a7));
                textView2.setText(str2);
                this.f147878y0.addView(textView2);
            }
            this.f147878y0.setVisibility(0);
            this.f147876x0.setVisibility(0);
        } else {
            str = "";
        }
        if (this.f147869s1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setDiscountInfo", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setDiscountInfo", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            SpannableString spannableString = new SpannableString(str.concat(" "));
            if (size > 1) {
                View viewFindViewById2 = findViewById(R.id.ohk);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setDiscountInfo", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setDiscountInfo", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewFindViewById3 = findViewById(R.id.ohk);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setDiscountInfo", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setDiscountInfo", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            textView.setText(spannableString);
            this.f147876x0.setVisibility(8);
        }
    }

    public final void O6(com.tencent.mm.plugin.remittance.model.r rVar) {
        String strK;
        this.f147875x.removeAllViews();
        BusiRemittanceResp busiRemittanceResp = this.M;
        if (busiRemittanceResp != null && !com.tencent.mm.sdk.platformtools.x8.K0(busiRemittanceResp.f147458s)) {
            strK = this.M.f147458s;
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f147877y)) {
            strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(this.B), 6);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.L)) {
                strK = getString(R.string.hyz, strK, this.L);
            }
        } else {
            strK = com.tencent.mm.wallet_core.ui.r1.K(this.f147877y, 6);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.L)) {
                strK = getString(R.string.hyz, strK, this.L);
            }
        }
        if (L6(this.f147868s) && L6(this.f147870t) && L6(this.f147857l1) && L6(this.f147872u) && L6(this.f147873v) && !WalletSuccPageAwardWidget.e(this.Z) && L6(findViewById(R.id.ohj)) && L6(this.f147876x0)) {
            ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.a_v, (ViewGroup) this.f147875x, false);
            this.f147875x.addView(viewGroup);
            CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.lut);
            TextView textView = (TextView) viewGroup.findViewById(R.id.lj2);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.Y)) {
                if (this.X == 1) {
                    cdnImageView.setRoundCorner(true);
                }
                cdnImageView.setUrl(this.Y);
            } else if (this.X == 1) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(cdnImageView, this.B);
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(cdnImageView, this.B);
            }
            textView.setText(strK);
        } else {
            this.f147875x.addView((ViewGroup) getLayoutInflater().inflate(R.layout.cdz, (ViewGroup) this.f147875x, false));
            CdnImageView cdnImageView2 = (CdnImageView) findViewById(R.id.lut);
            TextView textView2 = (TextView) findViewById(R.id.lj2);
            View viewFindViewById = findViewById(R.id.hxf);
            TextView textView3 = (TextView) findViewById(R.id.lj1);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, strK));
            cdnImageView2.setVisibility(0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.Y)) {
                if (this.X == 1) {
                    cdnImageView2.setRoundCorner(true);
                }
                cdnImageView2.setUrl(this.Y);
            } else if (this.X == 1) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(cdnImageView2, this.B);
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(cdnImageView2, this.B);
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setF2fAvatarNameImp", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setF2fAvatarNameImp", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setVisibility(8);
            if (rVar != null) {
                if (rVar.f147676e.f401735n == 1) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setF2fAvatarNameImp", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setF2fAvatarNameImp", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView3.setVisibility(0);
                    textView3.setText(com.tencent.mm.wallet_core.ui.r1.m(rVar.f147676e.f401732h / 100.0d));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setF2fAvatarNameImp", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setF2fAvatarNameImp", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneBusiF2fSucpage;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView3.setVisibility(8);
                }
            }
        }
        Q6(this.f147875x);
    }

    public final void P6(com.tencent.mm.plugin.remittance.model.r rVar) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(rVar.f147676e.f401737p)) {
            this.f147872u.setVisibility(8);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(rVar.f147676e.f401738q)) {
            this.f147858m.setTextColor(getResources().getColor(R.color.a09));
        } else {
            this.f147858m.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(rVar.f147676e.f401738q, true));
        }
        this.f147858m.setText(rVar.f147676e.f401737p);
        this.f147872u.setVisibility(0);
    }

    public final void Q6(View view) {
        com.tencent.mm.ui.tools.s6.b(this, (ScrollView) findViewById(R.id.mcr), findViewById(R.id.b2x), findViewById(R.id.uh), findViewById(R.id.auj), 32, 0.0f, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "finish this %s %s", this, new com.tencent.mm.sdk.platformtools.c4());
        if (this.f147863p1) {
            return;
        }
        super.finish();
        this.f147863p1 = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ce0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f147852e = (TextView) findViewById(R.id.lj3);
        this.f147853f = (TextView) findViewById(R.id.lit);
        this.f147854g = (TextView) findViewById(R.id.liu);
        this.f147855h = (TextView) findViewById(R.id.lj0);
        this.f147856i = (TextView) findViewById(R.id.liw);
        this.f147858m = (TextView) findViewById(R.id.liy);
        this.f147868s = (LinearLayout) findViewById(R.id.liz);
        this.f147870t = (LinearLayout) findViewById(R.id.liv);
        this.f147872u = (LinearLayout) findViewById(R.id.lix);
        this.f147859n = (CdnImageView) findViewById(R.id.lio);
        this.f147860o = (TextView) findViewById(R.id.liq);
        this.f147861p = (TextView) findViewById(R.id.lip);
        this.f147864q = (Button) findViewById(R.id.lim);
        this.f147873v = (ViewGroup) findViewById(R.id.lin);
        this.f147866r = (Button) findViewById(R.id.lir);
        this.f147874w = findViewById(R.id.mza);
        this.f147875x = (LinearLayout) findViewById(R.id.lug);
        this.S = (LinearLayout) findViewById(R.id.dma);
        this.T = (LinearLayout) findViewById(R.id.lis);
        oj.o0(((TextView) findViewById(R.id.kra)).getPaint(), 0.8f);
        this.f147853f.setText(com.tencent.mm.wallet_core.ui.r1.o(this.C));
        this.f147853f.setTextSize(1, 48.0f);
        this.f147854g.setTextSize(1, 48.0f);
        com.tencent.mm.sdk.platformtools.x3.i(this.f147871t1, 500L);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f147879z)) {
            this.f147868s.setVisibility(8);
        } else {
            this.f147855h.setText(this.f147879z);
            this.f147868s.setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            this.f147870t.setVisibility(8);
        } else {
            this.f147856i.setText(this.A);
            this.f147870t.setVisibility(0);
        }
        this.f147866r.setOnClickListener(new t1(this));
        this.f147862p0 = (WalletSuccPageAwardWidget) findViewById(R.id.a_t);
        this.f147876x0 = (ViewGroup) findViewById(R.id.d0g);
        this.f147878y0 = (ViewGroup) findViewById(R.id.d0e);
        this.f147857l1 = (ViewGroup) findViewById(R.id.km3);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "onBackPressed()", null);
        if (this.G == 65 && this.R != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "mPayScene == WalletConstantsProtocal.MMPAY_PAY_SCENE_PERSONAL_PAYMENT_PROCESS", null);
            this.R.send(-1, null);
        } else if (this.F == 71) {
            new BusiF2fPaySuccEvent().e();
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1537);
        addSceneEndListener(1680);
        addSceneEndListener(2504);
        addSceneEndListener(4587);
        this.f147867r1.alive();
        if (eo.h.c(21)) {
            if (eo.h.c(23)) {
                getWindow().setStatusBarColor(getContext().getResources().getColor(R.color.aaw));
            } else {
                getWindow().setStatusBarColor(getContext().getResources().getColor(R.color.BW_93));
            }
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        setBackBtn(null);
        showHomeBtn(false);
        enableBackMenu(false);
        this.f147877y = getIntent().getStringExtra("key_mch_name");
        this.M = (BusiRemittanceResp) getIntent().getParcelableExtra("BusiRemittanceResp");
        this.C = getIntent().getDoubleExtra("key_money", 0.0d);
        this.B = getIntent().getStringExtra("key_rcver_name");
        this.L = getIntent().getStringExtra("key_rcver_true_name");
        this.f147879z = getIntent().getStringExtra("key_rcv_desc");
        this.A = getIntent().getStringExtra("key_pay_desc");
        this.D = getIntent().getStringExtra("key_f2f_id");
        this.E = getIntent().getStringExtra("key_trans_id");
        this.I = getIntent().getStringExtra("key_rcvr_open_id");
        this.f147851J = getIntent().getStringExtra("key_check_sign");
        getIntent().getStringExtra("key_pay_desc");
        getIntent().getStringExtra("key_rcv_desc");
        getIntent().getIntExtra("key_scan_sceen", 0);
        this.F = getIntent().getIntExtra("key_channel", 0);
        this.H = getIntent().getStringExtra("key_succ_page_extend");
        String stringExtra = getIntent().getStringExtra("key_succ_fault_config");
        zm zmVar = new zm();
        try {
            JSONObject jSONObject = new JSONObject(stringExtra);
            zmVar.f416193d = jSONObject.optInt("flag");
            zmVar.f416194e = jSONObject.optInt("succpage_first_delay_ms");
            zmVar.f416195f = jSONObject.optInt("succpage_max_retry_cnt");
            zmVar.f416196g = jSONObject.optInt("succpage_retry_waiting_ms");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBusiF2fPlaceOrder", "createBusiF2FFaultConfigFromJSONObject() Exception: %s", e16.getMessage());
        }
        this.N = zmVar;
        this.R = (ResultReceiver) getIntent().getParcelableExtra("key_open_result_receiver");
        int intExtra = getIntent().getIntExtra("pay_scene", 0);
        this.G = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "mPayScene:%s", Integer.valueOf(intExtra));
        int i16 = this.G;
        lp lpVar = this.W;
        if (i16 == 65) {
            try {
                lpVar.parseFrom(getIntent().getByteArrayExtra("AfterPlaceOrderCommReqC2C"));
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceBusiResultUI", e17, "parse reqC2C failed", new Object[0]);
            }
        } else {
            try {
                this.V.parseFrom(getIntent().getByteArrayExtra("AfterPlaceOrderCommReq"));
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceBusiResultUI", e18, "parse req failed", new Object[0]);
            }
        }
        this.X = getIntent().getIntExtra("key_succ_show_avatar_type", 0);
        getIntent().getIntExtra("key_succ_show_avatar_show", 0);
        this.Y = getIntent().getStringExtra("key_succ_show_avatar_url");
        this.f147865q1 = getIntent().getStringExtra(ConstantsKinda.INTENT_LITEAPP_APPID);
        this.K = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "fetch data", null);
        if (this.G == 65) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "mPayScene == WalletConstantsProtocal.MMPAY_PAY_SCENE_PERSONAL_PAYMENT_PROCESS\uff0cdo NetSceneC2CSuccPage", null);
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.i0(lpVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "fetchData() mBusiF2FFaultConfig.flag:%s mBusiF2FFaultConfig.succpage_first_delay_ms:%s", Integer.valueOf(this.N.f416193d), Integer.valueOf(this.N.f416194e));
            int i17 = this.N.f416193d;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i17 == 1) {
                com.tencent.mm.sdk.platformtools.x3.i(this.U, r11.f416194e);
            } else {
                doSceneProgress(new com.tencent.mm.plugin.remittance.model.r(this.V, this.H, 0, 0, 0L));
            }
        }
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1537);
        removeSceneEndListener(1680);
        removeSceneEndListener(2504);
        removeSceneEndListener(4587);
        this.f147867r1.dead();
        if (this.Z != null) {
            this.f147862p0.j();
        }
        com.tencent.mm.sdk.platformtools.x3.l(this.f147871t1);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.K) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "do act qry", null);
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.k(this.D, this.E, this.I, (int) Math.round(this.C * 100.0d), null, this.f147851J), false);
            this.K = false;
        }
        if (this.Z != null) {
            this.f147862p0.k();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        boolean z16 = n1Var instanceof com.tencent.mm.plugin.remittance.model.r;
        Runnable runnable = this.f147871t1;
        Runnable runnable2 = this.U;
        if (z16) {
            com.tencent.mm.plugin.remittance.model.r rVar = (com.tencent.mm.plugin.remittance.model.r) n1Var;
            if (i16 == 0 && i17 == 0) {
                boolean z17 = this.Q;
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "NetSceneBusiF2fSucpage success(mIfSuccNetSceneBusiF2fSucpage:%s)", Boolean.valueOf(z17));
                } else {
                    int i18 = rVar.f147676e.f401728d;
                    if (i18 == 0) {
                        this.Q = true;
                        com.tencent.mm.sdk.platformtools.x3.l(runnable2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "exposure info: %s", rVar.f147676e.f401731g);
                        this.Z = rVar.f147676e.f401731g;
                        M6();
                        N6(rVar);
                        com.tencent.mm.sdk.platformtools.x3.l(runnable);
                        P6(rVar);
                        O6(rVar);
                    } else {
                        Integer numValueOf = Integer.valueOf(i18);
                        in inVar = rVar.f147676e;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiResultUI", "result response: %s, %s, %s", numValueOf, inVar.f401729e, Boolean.valueOf(inVar.f401739r));
                        if (!rVar.f147676e.f401739r) {
                            this.Q = true;
                            com.tencent.mm.sdk.platformtools.x3.l(runnable2);
                        }
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiResultUI", "net error: %s", rVar);
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.remittance.model.i0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "scene instanceof NetSceneC2CSuccPage", null);
            if (i16 == 0 && i17 == 0) {
                boolean z18 = this.Q;
                if (z18) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "NetSceneBusiF2fSucpage success(mIfSuccNetSceneBusiF2fSucpage:%s)", Boolean.valueOf(z18));
                } else {
                    up upVar = ((com.tencent.mm.plugin.remittance.model.i0) n1Var).f147545f;
                    if (upVar == null) {
                        upVar = new up();
                    }
                    com.tencent.mm.plugin.remittance.model.r rVar2 = new com.tencent.mm.plugin.remittance.model.r();
                    in inVar2 = new in();
                    rVar2.f147676e = inVar2;
                    int i19 = upVar.f411820d;
                    inVar2.f401728d = i19;
                    inVar2.f401729e = upVar.f411821e;
                    inVar2.f401731g = upVar.f411822f;
                    inVar2.f401732h = upVar.f411823g;
                    inVar2.f401735n = upVar.f411824h;
                    inVar2.f401733i = upVar.f411825i;
                    inVar2.f401734m = upVar.f411826m;
                    inVar2.f401736o = upVar.f411827n;
                    inVar2.f401737p = upVar.f411828o;
                    inVar2.f401738q = upVar.f411829p;
                    if (i19 == 0) {
                        this.Q = true;
                        com.tencent.mm.sdk.platformtools.x3.l(runnable2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "exposure info: %s", rVar2.f147676e.f401731g);
                        this.Z = rVar2.f147676e.f401731g;
                        M6();
                        N6(rVar2);
                        com.tencent.mm.sdk.platformtools.x3.l(runnable);
                        P6(rVar2);
                        this.f147875x.removeAllViews();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "setF2fAvatarNameImpC2C: name\uff1a%s\uff0cmoney\uff1a%s\uff0cphotourl\uff1a%s", this.B, Double.valueOf(this.C), this.Y);
                        ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.a_v, (ViewGroup) this.f147875x, false);
                        this.f147875x.addView(viewGroup);
                        String str2 = this.B;
                        TextView textView = (TextView) viewGroup.findViewById(R.id.lj2);
                        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str2));
                        CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.lut);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(this.Y)) {
                            cdnImageView.setVisibility(8);
                        } else {
                            cdnImageView.setRoundCorner(true);
                            cdnImageView.setRoundCornerRate(0.1f);
                            cdnImageView.setUrl(this.Y);
                        }
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.S.getLayoutParams();
                        layoutParams.topMargin = is4.a.b(getContext(), 48);
                        this.S.setLayoutParams(layoutParams);
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.T.getLayoutParams();
                        layoutParams2.topMargin = is4.a.b(getContext(), 0);
                        this.T.setLayoutParams(layoutParams2);
                        this.f147852e.setVisibility(8);
                        Q6(this.f147875x);
                    } else {
                        Integer numValueOf2 = Integer.valueOf(i19);
                        in inVar3 = rVar2.f147676e;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiResultUI", "result response: %s, %s, %s", numValueOf2, inVar3.f401729e, Boolean.valueOf(inVar3.f401739r));
                        if (!rVar2.f147676e.f401739r) {
                            this.Q = true;
                            com.tencent.mm.sdk.platformtools.x3.l(runnable2);
                        }
                    }
                }
            } else {
                co.a.makeText(this, R.string.kkk, 1).show();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiResultUI", "NetSceneC2CSuccPage net error", null);
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.remittance.model.k) {
            com.tencent.mm.plugin.remittance.model.k kVar = (com.tencent.mm.plugin.remittance.model.k) n1Var;
            if (i16 == 0 && i17 == 0) {
                wm wmVar = kVar.f147561e;
                int i26 = wmVar.f413532d;
                if (i26 == 0) {
                    io ioVar = wmVar.f413534f;
                    if (ioVar != null) {
                        this.f147859n.setUrl(ioVar.f401760f);
                        this.f147860o.setText(ioVar.f401761g);
                        this.f147861p.setText(ioVar.f401762h);
                        this.f147864q.setText(ioVar.f401759e);
                        this.f147864q.setOnClickListener(new v1(this, ioVar));
                        this.f147864q.setBackgroundResource(R.drawable.ax4);
                        this.f147864q.setTextColor(getResources().getColor(R.color.ab1));
                        this.f147873v.setVisibility(0);
                        Q6(this.f147873v);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "app info is null", null);
                        this.f147873v.setVisibility(8);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiResultUI", "qry response: %s, %s", Integer.valueOf(i26), kVar.f147561e.f413533e);
                    co.a.makeText(this, kVar.f147561e.f413533e, 1).show();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiResultUI", "net error: %s", kVar);
            }
        }
        boolean zL = this.Z != null ? this.f147862p0.l(i16, i17, str, n1Var) : false;
        View view = this.f147874w;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return zL;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
