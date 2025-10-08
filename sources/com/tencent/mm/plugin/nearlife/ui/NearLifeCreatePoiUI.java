package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.xa;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import tw4.e1;
import wq4.rv3;

/* loaded from: classes10.dex */
public class NearLifeCreatePoiUI extends MMActivity implements u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: e, reason: collision with root package name */
    public rv3 f143441e;

    /* renamed from: f, reason: collision with root package name */
    public String f143442f;

    /* renamed from: g, reason: collision with root package name */
    public String f143443g;

    /* renamed from: h, reason: collision with root package name */
    public Addr f143444h;

    /* renamed from: i, reason: collision with root package name */
    public String f143445i;

    /* renamed from: m, reason: collision with root package name */
    public EditText f143446m;

    /* renamed from: n, reason: collision with root package name */
    public EditText f143447n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f143448o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f143449p;

    /* renamed from: q, reason: collision with root package name */
    public r3 f143450q;

    /* renamed from: r, reason: collision with root package name */
    public vb3.j f143451r;

    /* renamed from: s, reason: collision with root package name */
    public String f143452s;

    /* renamed from: t, reason: collision with root package name */
    public final View.OnClickListener f143453t = new r(this);

    /* renamed from: u, reason: collision with root package name */
    public final View.OnClickListener f143454u = new s(this);

    /* renamed from: v, reason: collision with root package name */
    public final View.OnClickListener f143455v = new t(this);

    /* renamed from: w, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f143456w = new v(this);

    /* renamed from: x, reason: collision with root package name */
    public final o20.e f143457x = new w(this);

    /* renamed from: y, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f143458y = new x(this);

    /* renamed from: z, reason: collision with root package name */
    public final TextWatcher f143459z = new y(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c5v;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.h9k);
        ((ViewGroup) findViewById(R.id.iii)).setOnClickListener(this.f143453t);
        ((ViewGroup) findViewById(R.id.iih)).setOnClickListener(this.f143454u);
        ((TextView) findViewById(R.id.oo8)).setOnClickListener(this.f143455v);
        View viewFindViewById = findViewById(R.id.oo8);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.iih);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = findViewById(R.id.iij);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f143446m = (EditText) findViewById(R.id.f40827di0);
        this.f143447n = (EditText) findViewById(R.id.dht);
        this.f143448o = (TextView) findViewById(R.id.f43622op2);
        this.f143449p = (TextView) findViewById(R.id.f43621op1);
        EditText editText = this.f143446m;
        TextWatcher textWatcher = this.f143459z;
        editText.addTextChangedListener(textWatcher);
        this.f143447n.addTextChangedListener(textWatcher);
        this.f143448o.addTextChangedListener(textWatcher);
        String stringExtra = getIntent().getStringExtra("get_poi_name");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.length() != 0) {
            this.f143446m.setText(stringExtra);
            this.f143446m.setSelection(stringExtra.length());
        }
        a45.f fVarB = a45.f.b(this.f143446m);
        fVarB.f1004f = 0;
        fVarB.f1003e = 100;
        fVarB.d(null);
        a45.f fVarB2 = a45.f.b(this.f143447n);
        fVarB2.f1004f = 0;
        fVarB2.f1003e = 400;
        fVarB2.d(null);
        a45.f fVarB3 = a45.f.b((EditText) findViewById(R.id.f40828di1));
        fVarB3.f1004f = 0;
        fVarB3.f1003e = 100;
        fVarB3.d(null);
        addTextOptionMenu(0, getString(R.string.f46412v5), this.f143456w, null, xa.GREEN);
        enableOptionMenu(0, false);
        setBackBtn(this.f143458y);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            String stringExtra = intent.getStringExtra("karea_result");
            if (x8.K0(stringExtra)) {
                return;
            }
            ((TextView) findViewById(R.id.f43622op2)).setText(stringExtra.replace(" ", ""));
            return;
        }
        if (i16 == 2 && -1 == i17 && intent != null) {
            String stringExtra2 = intent.getStringExtra("poi_category");
            boolean z16 = x8.f182599a;
            this.f143449p.setText(stringExtra2 != null ? stringExtra2 : "");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n8.e().a(a71.c.CTRL_INDEX, this);
        rv3 rv3Var = new rv3();
        this.f143441e = rv3Var;
        rv3Var.f409328e = getIntent().getFloatExtra("get_lat", -85.0f);
        this.f143441e.f409327d = getIntent().getFloatExtra("get_lng", -1000.0f);
        this.f143441e.f409329f = getIntent().getIntExtra("get_preci", 0);
        rv3 rv3Var2 = this.f143441e;
        rv3Var2.f409331h = "";
        rv3Var2.f409332i = 0;
        rv3Var2.f409330g = "";
        o20.f fVarAa = ((n20.e) ((o20.g) n0.c(o20.g.class))).aa();
        if (fVarAa != null) {
            rv3 rv3Var3 = this.f143441e;
            ((ru0.g) fVarAa).b(new o20.h(rv3Var3.f409328e, rv3Var3.f409327d), this.f143457x);
        }
        this.f143452s = getIntent().getStringExtra("search_id");
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(a71.c.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (4 != keyEvent.getKeyCode()) {
            return super.onKeyDown(i16, keyEvent);
        }
        e1.n(this, R.string.h9e, R.string.h9k, new z(this), null);
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.NearLifeCreatePoiUI", "errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            this.f143450q.dismiss();
            co.a.makeText(getContext(), getString(R.string.h9i), 1).show();
            this.f143451r = null;
            return;
        }
        this.f143450q.dismiss();
        vb3.j jVar = (vb3.j) n1Var;
        jVar.getClass();
        Intent intent = new Intent();
        rv3 rv3Var = this.f143441e;
        if (rv3Var != null) {
            intent.putExtra("get_lat", rv3Var.f409328e);
            intent.putExtra("get_lng", this.f143441e.f409327d);
            m2.j("MicroMsg.NearLifeCreatePoiUI", "onSceneEnd: put lat lng: %f,%f", Float.valueOf(this.f143441e.f409328e), Float.valueOf(this.f143441e.f409327d));
        }
        Addr addr = this.f143444h;
        if (addr != null) {
            intent.putExtra("get_city", addr.f66776g);
            intent.putExtra("get_poi_city", this.f143444h.f66776g);
        }
        intent.putExtra("get_poi_address", this.f143443g);
        intent.putExtra("get_poi_classify_id", jVar.f380860f);
        intent.putExtra("get_poi_name", this.f143442f);
        intent.putExtra("get_poi_classify_type", 1);
        setResult(-1, intent);
        finish();
    }
}
