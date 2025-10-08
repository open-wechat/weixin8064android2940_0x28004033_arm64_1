package com.tencent.mm.plugin.honey_pay.ui;

import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import ay2.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import dy2.h;
import ey2.d;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import w90.e;
import wq4.ln3;
import wq4.s45;
import x90.x;

/* loaded from: classes4.dex */
public class HoneyPayCardDetailUI extends HoneyPayBaseUI {

    /* renamed from: g, reason: collision with root package name */
    public ImageView f133803g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f133804h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f133805i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f133806m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f133807n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f133808o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f133809p;

    /* renamed from: q, reason: collision with root package name */
    public WcPayBannerView f133810q;

    /* renamed from: r, reason: collision with root package name */
    public s45 f133811r;

    /* renamed from: s, reason: collision with root package name */
    public int f133812s;

    /* renamed from: t, reason: collision with root package name */
    public String f133813t;

    public final void M6() {
        ln3 ln3Var = this.f133811r.f409597f;
        if (ln3Var == null) {
            return;
        }
        setMMTitle(ln3Var.f404267p);
        this.f133804h.setText(ln3Var.f404266o);
        int i16 = ln3Var.f404261g;
        if (i16 == 2) {
            this.f133803g.setImageResource(R.raw.icons_outlined_done2);
            this.f133803g.setColorFilter(getContext().getResources().getColor(R.color.f35342m), PorterDuff.Mode.SRC_ATOP);
            if (!x8.K0(ln3Var.f404271t)) {
                ln3Var.f404271t = h.j(ln3Var.f404271t, this.f133811r.f409597f.f404259e, -1);
                this.f133805i.setText(((e) ((x) n0.c(x.class))).Pa(this, ln3Var.f404271t, (int) this.f133805i.getTextSize(), 1, null));
            }
            View viewFindViewById = findViewById(R.id.f41725h25);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.h26);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = findViewById(R.id.h2c);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(viewFindViewById3, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (i16 == 3) {
            this.f133803g.setImageResource(R.raw.remittance_timed_out);
            if (!x8.K0(ln3Var.f404271t)) {
                this.f133805i.setText(ln3Var.f404271t);
            }
            this.f133806m.setText(R.string.fxk);
            this.f133807n.setText(R.string.fxm);
            this.f133808o.setText(h.b(this.f133811r.f409597f.f404262h));
            this.f133809p.setText(h.b(this.f133811r.f409597f.f404263i));
        } else if (i16 == 4) {
            this.f133803g.setImageResource(R.raw.remittance_timed_out);
            int i17 = this.f133811r.f409597f.f404265n;
            if (!x8.K0(ln3Var.f404271t)) {
                this.f133805i.setText(((e) ((x) n0.c(x.class))).Na(this, ln3Var.f404271t, (int) this.f133805i.getTextSize(), 1, null));
            }
            this.f133806m.setText(R.string.fxl);
            this.f133808o.setText(h.b(this.f133811r.f409597f.f404264m));
            View viewFindViewById4 = findViewById(R.id.h2c);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(viewFindViewById4, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardDetailUI", "onSceneSuccEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f133810q.setBannerData(this.f133811r.f409601m);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjh;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f133803g = (ImageView) findViewById(R.id.h2h);
        this.f133804h = (TextView) findViewById(R.id.h2g);
        this.f133805i = (TextView) findViewById(R.id.h2f);
        this.f133808o = (TextView) findViewById(R.id.h28);
        this.f133809p = (TextView) findViewById(R.id.h2e);
        this.f133806m = (TextView) findViewById(R.id.h27);
        this.f133807n = (TextView) findViewById(R.id.h2d);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f133810q = wcPayBannerView;
        wcPayBannerView.a();
        this.f133805i.setClickable(true);
        this.f133805i.setOnTouchListener(new w0(this));
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f133795f = R.color.f36065tn;
        super.onCreate(bundle);
        addSceneEndListener(2613);
        this.f133812s = getIntent().getIntExtra("key_scene", 0);
        this.f133813t = getIntent().getStringExtra("key_card_no");
        initView();
        if (this.f133812s == 0) {
            m mVar = new m(this.f133813t);
            mVar.N(this);
            doSceneProgress(mVar, true);
            return;
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_qry_response");
        try {
            s45 s45Var = new s45();
            this.f133811r = s45Var;
            s45Var.parseFrom(byteArrayExtra);
            M6();
        } catch (IOException e16) {
            m2.n(this.f133794e, e16, "", new Object[0]);
            m mVar2 = new m(this.f133813t);
            mVar2.N(this);
            doSceneProgress(mVar2, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2613);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof m)) {
            return true;
        }
        m mVar = (m) n1Var;
        mVar.R(new d(this, mVar));
        return true;
    }
}
