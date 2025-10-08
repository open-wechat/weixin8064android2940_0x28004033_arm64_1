package com.tencent.mm.plugin.qqmail.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import bh3.m3;
import bh3.r0;
import bh3.s0;
import bh3.t0;
import bh3.u0;
import bh3.w0;
import bh3.x0;
import bh3.z0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import ug3.j;
import ug3.k;
import ug3.s;
import xg3.k0;
import xg3.t;

/* loaded from: classes6.dex */
public class CompressPreviewUI extends MMActivity {

    /* renamed from: t */
    public static final /* synthetic */ int f145642t = 0;

    /* renamed from: h */
    public String f145646h;

    /* renamed from: n */
    public String f145649n;

    /* renamed from: o */
    public ListView f145650o;

    /* renamed from: p */
    public TextView f145651p;

    /* renamed from: q */
    public ProgressBar f145652q;

    /* renamed from: r */
    public z0 f145653r;

    /* renamed from: e */
    public String f145643e = null;

    /* renamed from: f */
    public String f145644f = null;

    /* renamed from: g */
    public long f145645g = 0;

    /* renamed from: i */
    public final m3 f145647i = new m3(this);

    /* renamed from: m */
    public final List f145648m = new ArrayList();

    /* renamed from: s */
    public final j f145654s = new w0(this);

    public final void K6() {
        HashMap map = new HashMap();
        map.put("mailid", this.f145643e);
        map.put("attachid", this.f145644f);
        map.put("fun", "list");
        k0 k0VarAa = ((s) ((t) n0.c(t.class))).aa();
        j jVar = this.f145654s;
        k0VarAa.getClass();
        k0VarAa.g("/cgi-bin/viewcompress", 1, map, null, new k(), jVar);
    }

    public final void L6(String str) {
        x0 x0Var = null;
        m2.j("MicroMsg.CompressPreviewUI", "curPath=" + str, null);
        this.f145652q.setVisibility(8);
        this.f145651p.setVisibility(8);
        this.f145650o.setVisibility(0);
        List list = this.f145648m;
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x0 x0Var2 = (x0) it.next();
            if (x0Var2.f16144a.equals(str)) {
                x0Var = x0Var2;
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (x0Var != null) {
            arrayList.add(x0Var);
        }
        for (int i16 = 0; i16 < ((ArrayList) list).size(); i16++) {
            x0 x0Var3 = (x0) ((ArrayList) list).get(i16);
            boolean zEndsWith = str.endsWith(x0Var3.f16146c);
            String str2 = x0Var3.f16146c;
            if ((zEndsWith && str2.length() > 0) || str2.equals(str)) {
                arrayList.add(x0Var3);
            }
        }
        z0 z0Var = this.f145653r;
        z0Var.f16166d = x0Var;
        z0Var.f16167e = arrayList;
        z0Var.notifyDataSetChanged();
        this.f145650o.setSelection(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bvj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f145650o = (ListView) findViewById(R.id.c93);
        this.f145651p = (TextView) findViewById(R.id.c91);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.c92);
        this.f145652q = progressBar;
        if (this.f145643e == null || this.f145644f == null) {
            progressBar.setVisibility(8);
            this.f145651p.setText(R.string.gps);
            return;
        }
        z0 z0Var = new z0(this, null);
        this.f145653r = z0Var;
        this.f145650o.setAdapter((ListAdapter) z0Var);
        this.f145650o.setOnItemClickListener(new r0(this));
        setBackBtn(new s0(this));
        setToTop(new t0(this));
        addTextOptionMenu(0, getString(R.string.t8), new u0(this));
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145643e = getIntent().getStringExtra("mail_id");
        this.f145644f = getIntent().getStringExtra("attach_id");
        this.f145645g = getIntent().getLongExtra("attach_size", 0L);
        this.f145646h = getIntent().getStringExtra("attach_name");
        initView();
        setMMTitle(this.f145646h);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m3 m3Var = this.f145647i;
        m3Var.getClass();
        j1.n().f345592b.s(138, m3Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4 && this.f145653r.c() != null) {
            L6(this.f145653r.c());
            return true;
        }
        if (keyEvent != null) {
            return super.onKeyDown(i16, keyEvent);
        }
        finish();
        return true;
    }
}
