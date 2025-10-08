package com.tencent.mm.plugin.product.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class MallProductSelectSkuUI extends MallBaseUI implements s20.e {

    /* renamed from: u */
    public static final /* synthetic */ int f144412u = 0;

    /* renamed from: f */
    public ImageView f144413f;

    /* renamed from: g */
    public TextView f144414g;

    /* renamed from: h */
    public TextView f144415h;

    /* renamed from: i */
    public TextView f144416i;

    /* renamed from: m */
    public Button f144417m;

    /* renamed from: n */
    public ListView f144418n;

    /* renamed from: o */
    public MallProductSelectAmountView f144419o = null;

    /* renamed from: p */
    public r0 f144420p = null;

    /* renamed from: q */
    public nf3.j f144421q;

    /* renamed from: r */
    public nf3.t f144422r;

    /* renamed from: s */
    public nf3.l f144423s;

    /* renamed from: t */
    public w f144424t;

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(this.f144421q.e())) {
            return;
        }
        this.f144413f.post(new p0(this, bitmap));
    }

    public final void K6() {
        of3.c cVar;
        nf3.t tVar = this.f144422r;
        if (tVar != null) {
            nf3.l lVar = this.f144423s;
            if (lVar == null || (cVar = tVar.f310949e) == null) {
                TextView textView = this.f144415h;
                of3.c cVar2 = tVar.f310949e;
                textView.setText(nf3.h.c(cVar2.f319316g, cVar2.f319317h, cVar2.f319329w));
            } else {
                this.f144415h.setText(nf3.h.c(lVar.f310919i, lVar.f310920m, cVar.f319329w));
            }
            of3.c cVar3 = this.f144422r.f310949e;
            if (cVar3 != null) {
                this.f144414g.setText(cVar3.f319313d);
            }
        }
        if (!x8.K0(this.f144421q.e())) {
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            o oVar = new o(this.f144421q.e());
            ((r20.e) fVar).getClass();
            this.f144413f.setImageBitmap(yy0.w0.d(oVar));
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        }
        this.f144416i.setVisibility(8);
        MallProductSelectAmountView mallProductSelectAmountView = this.f144419o;
        int iG = this.f144421q.g();
        int i16 = this.f144421q.f310899b.f310948d;
        if (iG > i16) {
            mallProductSelectAmountView.f144408h = 3;
            mallProductSelectAmountView.f144407g = i16;
        } else {
            mallProductSelectAmountView.f144408h = 1;
            mallProductSelectAmountView.f144407g = iG;
        }
        mallProductSelectAmountView.a();
        k0 k0Var = mallProductSelectAmountView.f144411n;
        if (k0Var != null) {
            ((n0) k0Var).a(mallProductSelectAmountView.f144410m);
        }
        this.f144420p.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.caj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        of3.c cVar;
        LinkedList linkedList;
        setMMTitle(R.string.grz);
        this.f144413f = (ImageView) findViewById(R.id.j_x);
        this.f144414g = (TextView) findViewById(R.id.ja1);
        this.f144415h = (TextView) findViewById(R.id.j_z);
        this.f144416i = (TextView) findViewById(R.id.j_w);
        this.f144417m = (Button) findViewById(R.id.j_y);
        this.f144418n = (ListView) findViewById(R.id.ja4);
        MallProductSelectAmountView mallProductSelectAmountView = (MallProductSelectAmountView) findViewById(R.id.mi2);
        this.f144419o = mallProductSelectAmountView;
        mallProductSelectAmountView.setAmount(this.f144421q.f310903f);
        r0 r0Var = new r0(this);
        this.f144420p = r0Var;
        nf3.t tVar = this.f144422r;
        if (tVar == null || (cVar = tVar.f310949e) == null || (linkedList = cVar.f319326t) == null) {
            m2.e("MicroMsg.MallProductSelectSkuUI", "Illage mProductInfo.base_attr.sku_table", null);
        } else {
            r0Var.f144537e = linkedList;
        }
        r0 r0Var2 = this.f144420p;
        r0Var2.f144538f = new m0(this);
        this.f144418n.setAdapter((ListAdapter) r0Var2);
        this.f144419o.setOnAmountChangeListener(new n0(this));
        this.f144417m.setOnClickListener(new o0(this));
        this.f144413f.setFocusable(true);
        this.f144413f.setFocusableInTouchMode(true);
        this.f144413f.requestFocus();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f144424t.b(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.product.ui.MallBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f144424t = new w(getContext(), new l0(this));
        nf3.j jVarDa = mf3.e.aa().da();
        this.f144421q = jVarDa;
        this.f144422r = jVarDa.f310899b;
        initView();
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        this.f144424t.c();
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        this.f144424t.d();
        super.onStop();
    }
}
