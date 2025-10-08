package com.tencent.mm.plugin.card.sharecard.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cm1.j;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import fm1.f;
import fm1.g;
import fm1.h;
import fm1.i;
import gm1.t0;
import ie0.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je0.c;
import pm1.d;
import pm1.e;
import um1.a0;
import um1.g0;
import um1.r;
import wq4.s20;

/* loaded from: classes13.dex */
public class CardConsumeCodeUI extends MMActivity implements h, f, View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public j f89315e;

    /* renamed from: i, reason: collision with root package name */
    public d f89319i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f89320m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f89321n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f89322o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f89323p;

    /* renamed from: q, reason: collision with root package name */
    public View f89324q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f89325r;

    /* renamed from: s, reason: collision with root package name */
    public View f89326s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f89327t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f89328u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f89329v;

    /* renamed from: w, reason: collision with root package name */
    public Vibrator f89330w;

    /* renamed from: f, reason: collision with root package name */
    public int f89316f = 3;

    /* renamed from: g, reason: collision with root package name */
    public int f89317g = 3;

    /* renamed from: h, reason: collision with root package name */
    public int f89318h = 0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f89331x = false;

    @Override // fm1.f
    public void C1() throws Resources.NotFoundException {
        this.f89319i.a();
    }

    @Override // fm1.h
    public void L4(j jVar) throws Resources.NotFoundException {
        m2.j("MicroMsg.CardConsumeCodeUI", "onDataChange", null);
        if (jVar == null || jVar.g() == null || !jVar.g().equals(this.f89315e.g())) {
            return;
        }
        this.f89315e = jVar;
        d dVar = this.f89319i;
        dVar.f328741k = jVar;
        dVar.a();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44388p5;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        if (this.f89315e.o()) {
            if (TextUtils.isEmpty(this.f89315e.x0().f397589y)) {
                setMMTitle(getString(R.string.ary, getString(R.string.f46781au3)));
            } else {
                setMMTitle(getString(R.string.ary, this.f89315e.x0().f397589y));
            }
        }
        setBackBtn(new e(this));
        if (this.f89319i == null) {
            d dVar = new d(this, getContentView());
            this.f89319i = dVar;
            dVar.f328745o = dVar.f328732b.getWindow().getAttributes().screenBrightness;
            d dVar2 = this.f89319i;
            View view = dVar2.f328731a;
            dVar2.f328738h = (TextView) view.findViewById(R.id.f40264bb2);
            dVar2.f328739i = (TextView) view.findViewById(R.id.bbc);
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.kga);
            dVar2.f328740j = checkBox;
            checkBox.setChecked(true);
            dVar2.f328740j.setOnClickListener(dVar2.f328746p);
            if (dVar2.f328745o < 0.8f) {
                WindowManager.LayoutParams attributes = dVar2.f328732b.getWindow().getAttributes();
                attributes.screenBrightness = 0.8f;
                dVar2.f328732b.getWindow().setAttributes(attributes);
            }
            this.f89319i.f328744n = new pm1.f(this);
        }
        d dVar3 = this.f89319i;
        j jVar = this.f89315e;
        dVar3.f328741k = jVar;
        dVar3.f328743m = true;
        if (jVar.i()) {
            this.f89319i.f328742l = 1;
        }
        this.f89330w = (Vibrator) getSystemService("vibrator");
        this.f89320m = (TextView) findViewById(R.id.aws);
        this.f89321n = (TextView) findViewById(R.id.obc);
        this.f89322o = (LinearLayout) findViewById(R.id.a1f);
        this.f89323p = (ImageView) findViewById(R.id.a1e);
        this.f89324q = findViewById(R.id.cqd);
        this.f89325r = (LinearLayout) findViewById(R.id.c0k);
        if (this.f89315e.o()) {
            findViewById(R.id.b97).setBackgroundColor(getResources().getColor(R.color.f35618h0));
            setActionbarColor(getResources().getColor(R.color.aaw));
        } else {
            findViewById(R.id.b97).setBackgroundColor(a0.d(this.f89315e.x0().f397571p));
            setActionbarColor(a0.d(this.f89315e.x0().f397571p));
        }
        if (!this.f89315e.o() || TextUtils.isEmpty(this.f89315e.x0().f397562e)) {
            this.f89320m.setText(this.f89315e.x0().f397568m);
            this.f89321n.setText(this.f89315e.x0().f397569n);
        } else {
            this.f89322o.setVisibility(0);
            this.f89320m.setVisibility(8);
            this.f89321n.setVisibility(8);
            View view2 = this.f89324q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g0.b(this.f89323p, this.f89315e.x0().f397562e, getResources().getDimensionPixelSize(R.dimen.f36986qd), R.drawable.cbt, true);
        }
        if (this.f89315e.x0().Z != null) {
            s20 s20Var = this.f89315e.x0().Z;
            if (!TextUtils.isEmpty(s20Var.f409521d)) {
                if (this.f89326s == null) {
                    this.f89326s = ((ViewStub) findViewById(R.id.bbd)).inflate();
                }
                this.f89326s.setOnClickListener(this);
                this.f89327t = (TextView) this.f89326s.findViewById(R.id.bbf);
                this.f89328u = (TextView) this.f89326s.findViewById(R.id.bbe);
                this.f89329v = (TextView) this.f89326s.findViewById(R.id.bbb);
                this.f89327t.setVisibility(0);
                this.f89327t.setText(s20Var.f409521d);
                Drawable drawable = getResources().getDrawable(R.drawable.byh);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                drawable.setColorFilter(a0.d(this.f89315e.x0().f397571p), PorterDuff.Mode.SRC_IN);
                this.f89327t.setCompoundDrawables(null, null, drawable, null);
                this.f89327t.setTextColor(a0.d(this.f89315e.x0().f397571p));
                this.f89327t.setOnClickListener(this);
                if (TextUtils.isEmpty(s20Var.f409522e)) {
                    this.f89328u.setVisibility(0);
                    this.f89328u.setText(getString(R.string.f46782au4));
                } else {
                    this.f89328u.setVisibility(0);
                    this.f89328u.setText(s20Var.f409522e);
                }
                if (!TextUtils.isEmpty(s20Var.f409523f)) {
                    this.f89329v.setVisibility(0);
                    this.f89329v.setText(s20Var.f409523f);
                }
                ViewGroup.LayoutParams layoutParams = this.f89323p.getLayoutParams();
                layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f36987qe);
                layoutParams.width = getResources().getDimensionPixelSize(R.dimen.f36987qe);
                this.f89323p.setLayoutParams(layoutParams);
                ViewGroup.LayoutParams layoutParams2 = this.f89322o.getLayoutParams();
                layoutParams2.height = is4.a.b(this, 54);
                layoutParams2.width = is4.a.b(this, 54);
                this.f89322o.setLayoutParams(layoutParams2);
                g0.b(this.f89323p, this.f89315e.x0().f397562e, getResources().getDimensionPixelSize(R.dimen.f36987qe), R.drawable.cbt, true);
                this.f89325r.setPadding(0, is4.a.b(this, 10), 0, is4.a.b(this, 30));
            }
        }
        i iVarFa = t0.fa();
        if (iVarFa.f231684e == null) {
            iVarFa.f231684e = new ArrayList();
        }
        ((ArrayList) iVarFa.f231684e).add(new WeakReference(this));
        if (this.f89315e.K()) {
            g gVarDa = t0.da();
            if (gVarDa.f231665d == null) {
                gVarDa.f231665d = new ArrayList();
            }
            ((ArrayList) gVarDa.f231665d).add(new WeakReference(this));
            if (!t0.da().c()) {
                t0.da().d();
            } else {
                m2.j("MicroMsg.CardConsumeCodeUI", "registerListener doGetCardCodes", null);
                t0.da().a(this.f89315e.g());
            }
        }
    }

    @Override // fm1.f
    public void j1(int i16, String str) {
        r.e(this, str, true);
    }

    @Override // fm1.h
    public void o5(String str) {
        m2.j("MicroMsg.CardConsumeCodeUI", "onStartConsumedSuccUI", null);
        if (this.f89331x) {
            m2.e("MicroMsg.CardConsumeCodeUI", "has start CardConsumeSuccessUI!", null);
            return;
        }
        m2.j("MicroMsg.CardConsumeCodeUI", "startConsumedSuccUI() ", null);
        this.f89331x = true;
        Intent intent = new Intent(this, (Class<?>) CardConsumeSuccessUI.class);
        intent.putExtra("KEY_CARD_ID", this.f89315e.g());
        intent.putExtra("KEY_CARD_CONSUMED_JSON", str);
        intent.putExtra("KEY_CARD_COLOR", this.f89315e.x0().f397571p);
        intent.putExtra("key_stastic_scene", this.f89316f);
        intent.putExtra("key_from_scene", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeUI", "startConsumedSuccUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeUI", "startConsumedSuccUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.bbf || view.getId() == R.id.bba) {
            if (this.f89315e.w0()) {
                um1.d.g(this, 0, null, false, this.f89315e);
            } else {
                s20 s20Var = this.f89315e.x0().Z;
                if (!um1.d.e(this.f89315e.g(), s20Var, this.f89317g, this.f89318h) && s20Var != null && !TextUtils.isEmpty(s20Var.f409524g)) {
                    um1.d.j(this, a0.k(s20Var.f409524g, s20Var.f409525h), 1);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 9, this.f89315e.g(), this.f89315e.f(), "", s20Var.f409521d);
                    if (a0.C(s20Var, this.f89315e.g())) {
                        a0.L(this.f89315e.g(), s20Var.f409521d);
                        um1.d.h(this, this.f89315e.x0().f397568m);
                    }
                }
            }
            finish();
        }
        a.h(this, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeCodeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        m2.j("MicroMsg.CardConsumeCodeUI", "onCreate()", null);
        setResult(0);
        this.f89315e = (j) getIntent().getParcelableExtra("key_card_info_data");
        this.f89316f = getIntent().getIntExtra("key_from_scene", 3);
        this.f89317g = getIntent().getIntExtra("key_previous_scene", 3);
        getIntent().getStringExtra("key_mark_user");
        this.f89318h = getIntent().getIntExtra("key_from_appbrand_type", 0);
        j jVar = this.f89315e;
        if (jVar == null || jVar.x0() == null || this.f89315e.q0() == null) {
            m2.e("MicroMsg.CardConsumeCodeUI", "mCardInfo == null or mCardInfo.getCardTpInfo() == null or mCardInfo.getDataInfo() == null", null);
            finish();
        } else {
            initView();
            t0.Pa().a("", "", 3);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d dVar = this.f89319i;
        float f16 = dVar.f328745o;
        WindowManager.LayoutParams attributes = dVar.f328732b.getWindow().getAttributes();
        attributes.screenBrightness = f16;
        dVar.f328732b.getWindow().setAttributes(attributes);
        a0.F(dVar.f328736f);
        a0.F(dVar.f328737g);
        dVar.f328744n = null;
        dVar.f328732b = null;
        i iVarFa = t0.fa();
        if (iVarFa.f231685f == null) {
            iVarFa.f231685f = new HashMap();
        }
        iVarFa.f231685f.remove(this);
        t0.fa().f(this);
        if (this.f89315e.K()) {
            t0.da().g(this);
            t0.da().f();
        }
        this.f89330w.cancel();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            m2.e("MicroMsg.CardConsumeCodeUI", "onKeyDown finishUI", null);
            setResult(-1);
            finish();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        t0.fa().e(this, false);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        this.f89319i.a();
        t0.fa().e(this, true);
        super.onResume();
    }

    @Override // fm1.f
    public void onSuccess() throws Resources.NotFoundException {
        this.f89319i.a();
    }

    @Override // fm1.h
    public void t3() {
        this.f89330w.vibrate(300L);
    }

    @Override // fm1.h
    public void z4() {
        m2.j("MicroMsg.CardConsumeCodeUI", "onFinishUI", null);
        finish();
    }
}
