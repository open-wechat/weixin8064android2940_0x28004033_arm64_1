package com.tencent.mm.plugin.account.friend.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import nh5.a;
import rg0.j1;
import rz0.f1;
import sz0.c0;
import sz0.l0;
import sz0.o0;
import sz0.p0;
import sz0.q0;
import sz0.r0;
import tw4.e1;
import wq4.dw2;
import wq4.ui4;
import wq4.xi4;

/* loaded from: classes8.dex */
public class RecommendFriendUI extends MMActivity implements u0 {

    /* renamed from: q */
    public static final /* synthetic */ int f68929q = 0;

    /* renamed from: f */
    public c0 f68931f;

    /* renamed from: g */
    public ListView f68932g;

    /* renamed from: h */
    public TextView f68933h;

    /* renamed from: o */
    public boolean f68937o;

    /* renamed from: e */
    public ProgressDialog f68930e = null;

    /* renamed from: i */
    public LinkedList f68934i = new LinkedList();

    /* renamed from: m */
    public LinkedList f68935m = new LinkedList();

    /* renamed from: n */
    public int f68936n = -1;

    /* renamed from: p */
    public boolean f68938p = false;

    public final void K6() {
        a.g("dealGetInviteFriendGroupSuccess just only qq", this.f68936n == 0);
        m2.j("MicroMsg.RecommendFriendUI", "dealGetInviteFriendGroupSuccess  respList.size:" + this.f68935m.size(), null);
        c0 c0Var = this.f68931f;
        c0Var.f359715f = this.f68935m;
        this.f68932g.setAdapter((ListAdapter) c0Var);
        showOptionMenu(false);
        this.f68937o = true;
        setMMTitle(R.string.irk);
        c0 c0Var2 = this.f68931f;
        c0Var2.f359716g = this.f68937o;
        c0Var2.notifyDataSetChanged();
    }

    public final void L6(int i16) {
        m2.j("MicroMsg.RecommendFriendUI", "dealGetInviteFriendSuccess  respList.size:" + this.f68934i.size(), null);
        c0 c0Var = this.f68931f;
        LinkedList linkedList = this.f68934i;
        if (i16 < 0) {
            c0Var.f359714e = linkedList;
        } else {
            c0Var.getClass();
            c0Var.f359714e = new LinkedList();
            for (int i17 = 0; i17 < linkedList.size(); i17++) {
                if (i16 == ((xi4) linkedList.get(i17)).f414363m) {
                    c0Var.f359714e.add((xi4) linkedList.get(i17));
                }
            }
        }
        c0Var.f359717h = new boolean[c0Var.f359714e.size()];
        this.f68932g.setAdapter((ListAdapter) this.f68931f);
        this.f68937o = false;
        if (this.f68936n == 0) {
            String str = "";
            for (int i18 = 0; i18 < this.f68935m.size(); i18++) {
                if (i16 == ((dw2) this.f68935m.get(i18)).f397702d) {
                    str = ((dw2) this.f68935m.get(i18)).f397703e;
                }
            }
            setMMTitle(str);
        }
        c0 c0Var2 = this.f68931f;
        c0Var2.f359716g = this.f68937o;
        c0Var2.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68933h = (TextView) findViewById(R.id.dfx);
        int i16 = this.f68936n;
        if (i16 == 1) {
            setMMTitle(R.string.ix9);
            this.f68933h.setText(R.string.ixc);
        } else if (i16 == 2) {
            setMMTitle(R.string.ix8);
            this.f68933h.setText(R.string.ixb);
        } else {
            setMMTitle(R.string.irk);
            this.f68933h.setText(R.string.ixd);
        }
        this.f68931f = new c0(getLayoutInflater());
        ListView listView = (ListView) findViewById(R.id.hfc);
        this.f68932g = listView;
        listView.setOnItemClickListener(new l0(this));
        this.f68932g.setAdapter((ListAdapter) this.f68931f);
        addTextOptionMenu(0, getString(R.string.g27), new o0(this));
        showOptionMenu(false);
        this.f68938p = true;
        f1 f1Var = new f1(this.f68936n);
        j1.d().g(f1Var);
        this.f68930e = e1.P(getContext(), getString(R.string.yv), getString(R.string.g2_), true, true, new r0(this, f1Var));
        setBackBtn(new p0(this));
        setToTop(new q0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68936n = x8.O(getIntent().getStringExtra("recommend_type"), 0);
        this.f68937o = false;
        j1.d().a(135, this);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(135, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (this.f68936n != 0) {
            finish();
            return true;
        }
        if (this.f68937o || this.f68938p) {
            finish();
            return true;
        }
        K6();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.RecommendFriendUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f68930e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f68930e = null;
        }
        if (i16 != 0 || i17 != 0 || n1Var.getType() != 135) {
            this.f68933h.setVisibility(0);
            this.f68932g.setVisibility(8);
            return;
        }
        ui4 ui4Var = (ui4) ((f1) n1Var).f350924d.f66621b.f66604a;
        LinkedList linkedList = ui4Var.f411648e;
        this.f68934i = linkedList;
        this.f68935m = ui4Var.f411650g;
        this.f68938p = false;
        if (linkedList.size() <= 0) {
            this.f68933h.setVisibility(0);
            this.f68932g.setVisibility(8);
        } else if (this.f68936n == 0 && this.f68935m.size() <= 0) {
            this.f68933h.setVisibility(0);
            this.f68932g.setVisibility(8);
        } else if (this.f68936n != 0) {
            L6(-1);
        } else {
            K6();
        }
    }
}
