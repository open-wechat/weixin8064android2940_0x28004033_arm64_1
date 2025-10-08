package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.VerticalScrollBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes13.dex */
public class CountryCodeUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public ListView f196763e;

    /* renamed from: f, reason: collision with root package name */
    public w0 f196764f;

    /* renamed from: g, reason: collision with root package name */
    public VerticalScrollBar f196765g;

    /* renamed from: h, reason: collision with root package name */
    public List f196766h;

    /* renamed from: i, reason: collision with root package name */
    public String f196767i;

    /* renamed from: m, reason: collision with root package name */
    public String f196768m;

    /* renamed from: n, reason: collision with root package name */
    public String f196769n;

    /* renamed from: o, reason: collision with root package name */
    public tw4.o9 f196770o;

    /* renamed from: p, reason: collision with root package name */
    public k7 f196771p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f196772q = false;

    /* renamed from: r, reason: collision with root package name */
    public String[] f196773r = null;

    /* renamed from: s, reason: collision with root package name */
    public String f196774s = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return com.tencent.mm.sdk.platformtools.k2.m() ? R.layout.f44802a33 : R.layout.f44801a32;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        boolean z16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f196774s)) {
            setMMTitle(R.string.f45902fy);
        } else {
            setMMTitle(this.f196774s);
        }
        ArrayList arrayList = new ArrayList(cv0.b.d(null, null, true).values());
        this.f196766h = arrayList;
        String[] strArr = this.f196773r;
        if (strArr != null && strArr.length > 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = ((cv0.a) ((ArrayList) this.f196766h).get(size)).f206378a;
                String[] strArr2 = this.f196773r;
                int length = strArr2.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        z16 = false;
                        break;
                    } else {
                        if (strArr2[i16].equals(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CountryCodeUI", "exclude country: %s", str);
                            z16 = true;
                            break;
                        }
                        i16++;
                    }
                }
                if (z16) {
                    ((ArrayList) this.f196766h).remove(size);
                }
            }
        }
        if (com.tencent.mm.sdk.platformtools.k2.m()) {
            Collections.sort(this.f196766h, new y0(this));
        } else {
            Collections.sort(this.f196766h, new x0(this));
        }
        k7 k7Var = new k7(true, true);
        this.f196771p = k7Var;
        k7Var.f197216i = new z0(this);
        addSearchMenu(true, k7Var);
        this.f196763e = (ListView) findViewById(R.id.f39476mf);
        w0 w0Var = new w0(this, this.f196766h);
        this.f196764f = w0Var;
        w0Var.f197476i = this.f196772q;
        this.f196763e.setAdapter((ListAdapter) w0Var);
        this.f196763e.setVisibility(0);
        this.f196765g = (VerticalScrollBar) findViewById(R.id.f39489mx);
        if (com.tencent.mm.sdk.platformtools.k2.m()) {
            this.f196770o = new b1(this);
        } else {
            this.f196770o = new a1(this);
        }
        this.f196765g.setOnScrollBarTouchListener(this.f196770o);
        setBackBtn(new c1(this));
        this.f196763e.setOnItemClickListener(new d1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("country_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f196767i = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f196768m = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("iso_code");
        this.f196769n = stringExtra3 != null ? stringExtra3 : "";
        this.f196772q = getIntent().getBooleanExtra("CountryCodeUI_isShowCountryCode", true);
        this.f196773r = getIntent().getStringArrayExtra("exclude_countries_iso");
        this.f196774s = getIntent().getStringExtra("ui_title");
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        Intent intent = new Intent();
        intent.putExtra("country_name", this.f196767i);
        intent.putExtra("couttry_code", this.f196768m);
        intent.putExtra("iso_code", this.f196769n);
        setResult(100, intent);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k7 k7Var = this.f196771p;
        if (k7Var != null) {
            k7Var.b();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw4.w.class);
    }
}
