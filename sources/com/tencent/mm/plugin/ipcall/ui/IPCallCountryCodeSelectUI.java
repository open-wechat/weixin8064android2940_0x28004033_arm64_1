package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.platformtools.SpellMap;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@tw4.a(3)
/* loaded from: classes10.dex */
public class IPCallCountryCodeSelectUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public ListView f134108e;

    /* renamed from: f, reason: collision with root package name */
    public h1 f134109f;

    /* renamed from: g, reason: collision with root package name */
    public IPCallCountryCodeScrollbar f134110g;

    /* renamed from: h, reason: collision with root package name */
    public List f134111h;

    /* renamed from: i, reason: collision with root package name */
    public String f134112i;

    /* renamed from: m, reason: collision with root package name */
    public String f134113m;

    /* renamed from: o, reason: collision with root package name */
    public k7 f134115o;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f134118r;

    /* renamed from: n, reason: collision with root package name */
    public String f134114n = "";

    /* renamed from: p, reason: collision with root package name */
    public boolean f134116p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f134117q = false;

    public static void K6(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI) {
        String str;
        h1 h1Var = iPCallCountryCodeSelectUI.f134109f;
        if (h1Var == null || (str = iPCallCountryCodeSelectUI.f134114n) == null) {
            return;
        }
        h1Var.f134371g = str.trim();
        List list = h1Var.f134369e;
        list.clear();
        ArrayList arrayList = (ArrayList) h1Var.f134368d;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((a) arrayList.get(i16)).f134266a.toUpperCase().contains(h1Var.f134371g.toUpperCase()) || ((a) arrayList.get(i16)).f134269d.toUpperCase().contains(h1Var.f134371g.toUpperCase()) || ((a) arrayList.get(i16)).f134267b.contains(h1Var.f134371g)) {
                list.add((a) arrayList.get(i16));
            }
        }
        h1Var.c();
        int size2 = list.size();
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI2 = h1Var.f134370f;
        if (size2 == 0) {
            iPCallCountryCodeSelectUI2.f134118r.setVisibility(0);
        } else {
            iPCallCountryCodeSelectUI2.f134118r.setVisibility(8);
        }
        h1Var.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(-1, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blo;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws IOException {
        setMMTitle(R.string.f45902fy);
        k7 k7Var = new k7(true, true);
        this.f134115o = k7Var;
        k7Var.f197216i = new l1(this);
        addSearchMenu(true, k7Var);
        this.f134110g = (IPCallCountryCodeScrollbar) findViewById(R.id.f39489mx);
        System.currentTimeMillis();
        com.tencent.mm.plugin.ipcall.model.j jVarA = com.tencent.mm.plugin.ipcall.model.j.a();
        if (!jVarA.f134003c) {
            jVarA.b(false);
        }
        Iterator it = jVarA.f134001a.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (i16 >= 5) {
                break;
            }
            String strF = cz2.c.f(iIntValue + "");
            if (!x8.K0(strF) && !com.tencent.mm.plugin.ipcall.model.j.a().e(iIntValue)) {
                ((ArrayList) this.f134111h).add(new a(strF, iIntValue + "", 0, "0"));
                i16++;
            }
        }
        if (i16 > 0) {
            this.f134117q = true;
        }
        if (com.tencent.mm.sdk.platformtools.k2.j()) {
            HashMap map = cz2.c.f207028b;
            if (map.size() == 0) {
                cz2.c.k();
            }
            for (Map.Entry entry : map.entrySet()) {
                cz2.d dVar = (cz2.d) entry.getValue();
                String string = dVar.f207035c;
                if (string != null && !"".equals(string.trim())) {
                    char[] charArray = string.toCharArray();
                    StringBuffer stringBuffer = new StringBuffer();
                    int length = charArray.length;
                    for (int i17 = 0; i17 < length; i17++) {
                        String strA = SpellMap.a(charArray[i17]);
                        if (x8.K0(strA)) {
                            stringBuffer.append(charArray[i17]);
                        } else {
                            stringBuffer.append(strA);
                        }
                    }
                    string = stringBuffer.toString();
                }
                String upperCase = string.toUpperCase();
                if (x8.K0(upperCase)) {
                    upperCase = " ";
                }
                if (!com.tencent.mm.plugin.ipcall.model.j.a().e(x8.O(dVar.f207034b, 0))) {
                    ((ArrayList) this.f134111h).add(new a(dVar.f207035c, dVar.f207034b, upperCase.charAt(0), upperCase));
                }
            }
        } else {
            HashMap map2 = cz2.c.f207028b;
            if (map2.size() == 0) {
                cz2.c.k();
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                cz2.d dVar2 = (cz2.d) entry2.getValue();
                String upperCase2 = dVar2.f207035c.toUpperCase();
                if (x8.K0(upperCase2)) {
                    upperCase2 = " ";
                }
                if (!com.tencent.mm.plugin.ipcall.model.j.a().e(x8.O(dVar2.f207034b, 0))) {
                    ((ArrayList) this.f134111h).add(new a(dVar2.f207035c, dVar2.f207034b, upperCase2.charAt(0), upperCase2));
                }
            }
        }
        Collections.sort(this.f134111h, new p1(this));
        Iterator it5 = ((ArrayList) this.f134111h).iterator();
        while (it5.hasNext()) {
            int iA = ((a) it5.next()).a();
            if (iA != 0) {
                String strValueOf = String.valueOf((char) iA);
                IPCallCountryCodeScrollbar iPCallCountryCodeScrollbar = this.f134110g;
                iPCallCountryCodeScrollbar.getClass();
                String[] strArr = IPCallCountryCodeScrollbar.f134096r;
                boolean z16 = false;
                for (int i18 = 0; i18 < 26; i18++) {
                    if (strArr[i18].equals(strValueOf)) {
                        z16 = true;
                    }
                }
                if (!z16) {
                    strValueOf = "#";
                }
                String[] strArr2 = iPCallCountryCodeScrollbar.f134099f;
                int length2 = strArr2.length + 1;
                String[] strArr3 = new String[length2];
                int length3 = strArr2.length;
                int i19 = 0;
                int i26 = 0;
                while (true) {
                    if (i19 >= length3) {
                        strArr3[length2 - 1] = strValueOf;
                        iPCallCountryCodeScrollbar.f134099f = strArr3;
                        break;
                    }
                    String str = strArr2[i19];
                    if (str.equals(strValueOf)) {
                        break;
                    }
                    strArr3[i26] = str;
                    i26++;
                    i19++;
                }
            }
        }
        System.currentTimeMillis();
        this.f134118r = (LinearLayout) findViewById(R.id.f39495n3);
        this.f134108e = (ListView) findViewById(R.id.f39476mf);
        h1 h1Var = new h1(this, this.f134111h);
        this.f134109f = h1Var;
        h1Var.f134373i = this.f134116p;
        h1Var.f134374m = this.f134117q;
        this.f134108e.setAdapter((ListAdapter) h1Var);
        this.f134108e.setVisibility(0);
        this.f134110g.setOnScrollBarTouchListener(new m1(this));
        setBackBtn(new n1(this));
        this.f134108e.setOnItemClickListener(new o1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        super.onCreate(bundle);
        this.f134111h = new ArrayList();
        String stringExtra = getIntent().getStringExtra("country_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f134112i = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("couttry_code");
        this.f134113m = stringExtra2 != null ? stringExtra2 : "";
        this.f134116p = getIntent().getBooleanExtra("CountryCodeUI_isShowCountryCode", false);
        setBackBtn(new k1(this));
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        Intent intent = new Intent();
        intent.putExtra("country_name", this.f134112i);
        intent.putExtra("couttry_code", this.f134113m);
        setResult(100, intent);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k7 k7Var = this.f134115o;
        if (k7Var != null) {
            k7Var.b();
        }
    }
}
