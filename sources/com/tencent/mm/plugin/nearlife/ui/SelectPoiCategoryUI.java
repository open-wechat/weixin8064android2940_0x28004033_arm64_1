package com.tencent.mm.plugin.nearlife.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PoiCategoriesUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import mv0.g0;
import nt0.n8;

/* loaded from: classes8.dex */
public class SelectPoiCategoryUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final String f143466n = z2.f184811a + "poi_categories";

    /* renamed from: e, reason: collision with root package name */
    public EventListener f143467e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f143468f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayAdapter f143469g;

    /* renamed from: h, reason: collision with root package name */
    public List f143470h;

    /* renamed from: i, reason: collision with root package name */
    public final AdapterView.OnItemClickListener f143471i = new a0(this);

    /* renamed from: m, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f143472m = new b0(this);

    public class EventListener extends IListener<PoiCategoriesUpdateEvent> {

        /* renamed from: d, reason: collision with root package name */
        public SelectPoiCategoryUI f143473d;

        public EventListener(SelectPoiCategoryUI selectPoiCategoryUI, int i16) {
            super(com.tencent.mm.app.b0.f50648d, i16);
            this.__eventId = -459979365;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            PoiCategoriesUpdateEvent poiCategoriesUpdateEvent = (PoiCategoriesUpdateEvent) iEvent;
            if (poiCategoriesUpdateEvent instanceof PoiCategoriesUpdateEvent) {
                SelectPoiCategoryUI selectPoiCategoryUI = this.f143473d;
                byte[] bArr = poiCategoriesUpdateEvent.f51966g.f213686a;
                selectPoiCategoryUI.getClass();
                String str = SelectPoiCategoryUI.f143466n;
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                b3 b3Var = a3.f199467a;
                com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                try {
                    String strConcat = str.concat("/lastest_poi_categories.dat");
                    r6 r6Var = new r6(strConcat);
                    if (!r6Var.m()) {
                        r6Var.k();
                    }
                    w6.T(strConcat, bArr, 0, bArr.length);
                } catch (Exception e16) {
                    m2.e("MicroMsg.SelectPoiCategoryUI", "write file failed: " + e16.getMessage(), null);
                }
                String[] strArrSplit = new String(bArr).split("\n");
                ((ArrayList) selectPoiCategoryUI.f143470h).clear();
                for (String str3 : strArrSplit) {
                    ((ArrayList) selectPoiCategoryUI.f143470h).add(str3.trim());
                }
                selectPoiCategoryUI.K6();
            }
            return false;
        }
    }

    public final void K6() {
        this.f143469g.clear();
        for (int i16 = 0; i16 < this.f143470h.size(); i16++) {
            this.f143469g.add((String) this.f143470h.get(i16));
        }
        this.f143469g.notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L6(java.io.InputStream r6) throws java.lang.Throwable {
        /*
            r5 = this;
            if (r6 != 0) goto L4
            r6 = 0
            return r6
        L4:
            java.util.List r0 = r5.f143470h
            r0.clear()
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            java.lang.String r3 = "UTF-8"
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
        L16:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            if (r0 == 0) goto L22
            java.util.List r2 = r5.f143470h     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            r2.add(r0)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            goto L16
        L22:
            r1.close()     // Catch: java.lang.Exception -> L29
            r6.close()     // Catch: java.lang.Exception -> L29
            goto L46
        L29:
            r6 = move-exception
            r6.getMessage()
            goto L46
        L2e:
            r0 = move-exception
            goto L48
        L30:
            r0 = move-exception
            goto L3b
        L32:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L48
        L37:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L3b:
            r0.getMessage()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L43
            r1.close()     // Catch: java.lang.Exception -> L29
        L43:
            r6.close()     // Catch: java.lang.Exception -> L29
        L46:
            r6 = 1
            return r6
        L48:
            if (r1 == 0) goto L4d
            r1.close()     // Catch: java.lang.Exception -> L51
        L4d:
            r6.close()     // Catch: java.lang.Exception -> L51
            goto L55
        L51:
            r6 = move-exception
            r6.getMessage()
        L55:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.nearlife.ui.SelectPoiCategoryUI.L6(java.io.InputStream):boolean");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjz;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        setMMTitle(R.string.h9v);
        setBackBtn(this.f143472m);
        this.f143469g = new ArrayAdapter(this, R.layout.c9z);
        ListView listView = (ListView) findViewById(R.id.bdf);
        this.f143468f = listView;
        listView.setAdapter((ListAdapter) this.f143469g);
        this.f143468f.setOnItemClickListener(this.f143471i);
        String str = f143466n + "/lastest_poi_categories.dat";
        boolean zL6 = false;
        if (!x8.K0(str)) {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                try {
                    zL6 = L6(w6.E(z7VarA, b3Var.o(z7VarA, z2VarO)));
                } catch (FileNotFoundException e16) {
                    e16.getMessage();
                }
            }
        }
        if (!zL6) {
            try {
                L6(getAssets().open("default_poi_categories.dat"));
            } catch (IOException e17) {
                e17.getMessage();
            }
        }
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        this.f143470h = new ArrayList();
        initView();
        EventListener eventListener = new EventListener(this, 0);
        this.f143467e = eventListener;
        eventListener.alive();
        this.f143467e.f143473d = this;
        n8.e().g(new g0(17));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f143467e.dead();
    }
}
