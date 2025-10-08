package com.tencent.mm.plugin.remittance.mobile.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.mobile.cgi.NetSceneMobileRemitGetRecord$HisRcvrParcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import tw4.u7;
import wq4.ub6;
import wq4.wb6;
import wq4.xm3;
import wq4.yb6;

/* loaded from: classes10.dex */
public class MobileRemitHistoryRecodUI extends MobileRemitBaseUI {

    /* renamed from: s */
    public static final /* synthetic */ int f147254s = 0;

    /* renamed from: e */
    public RecyclerView f147255e;

    /* renamed from: f */
    public TextView f147256f;

    /* renamed from: n */
    public LinearLayoutManager f147261n;

    /* renamed from: o */
    public v f147262o;

    /* renamed from: g */
    public String f147257g = null;

    /* renamed from: h */
    public String f147258h = null;

    /* renamed from: i */
    public boolean f147259i = false;

    /* renamed from: m */
    public final List f147260m = new ArrayList();

    /* renamed from: p */
    public int f147263p = 0;

    /* renamed from: q */
    public final int[] f147264q = new int[2];

    /* renamed from: r */
    public final Runnable f147265r = new o(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c24;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(getString(R.string.gx3));
        setBackBtn(new i(this));
        this.f147255e = (RecyclerView) findViewById(R.id.jnj);
        this.f147256f = (TextView) findViewById(R.id.jni);
        List list = this.f147260m;
        if (((ArrayList) list).isEmpty()) {
            this.f147255e.setVisibility(8);
            this.f147256f.setVisibility(0);
            return;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f147261n = linearLayoutManager;
        linearLayoutManager.Q(1);
        this.f147255e.setLayoutManager(this.f147261n);
        this.f147255e.N(new w(getContext()));
        v vVar = new v(getContext(), this.f147259i, list, new l(this));
        this.f147262o = vVar;
        this.f147255e.setAdapter(vVar);
        this.f147255e.f(new m(this));
        this.f147262o.notifyDataSetChanged();
        this.f147255e.post(this.f147265r);
        this.f147255e.P(new n(this));
        this.f147255e.setVisibility(0);
        this.f147256f.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f147257g = getIntent().getStringExtra("key_homepage_ext");
        this.f147259i = getIntent().getBooleanExtra("key_finish", true);
        this.f147258h = getIntent().getStringExtra("key_last_id");
        ArrayList<NetSceneMobileRemitGetRecord$HisRcvrParcel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_history_record");
        List list = this.f147260m;
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            int i16 = zk3.f.f445911u;
            ArrayList arrayList = new ArrayList();
            for (NetSceneMobileRemitGetRecord$HisRcvrParcel netSceneMobileRemitGetRecord$HisRcvrParcel : parcelableArrayListExtra) {
                xm3 xm3Var = new xm3();
                xm3Var.f414470d = netSceneMobileRemitGetRecord$HisRcvrParcel.f147240d;
                xm3Var.f414471e = netSceneMobileRemitGetRecord$HisRcvrParcel.f147241e;
                xm3Var.f414472f = netSceneMobileRemitGetRecord$HisRcvrParcel.f147242f;
                xm3Var.f414473g = netSceneMobileRemitGetRecord$HisRcvrParcel.f147243g;
                xm3Var.f414474h = netSceneMobileRemitGetRecord$HisRcvrParcel.f147244h;
                xm3Var.f414475i = netSceneMobileRemitGetRecord$HisRcvrParcel.f147245i;
                arrayList.add(xm3Var);
            }
            ((ArrayList) list).addAll(arrayList);
        }
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "initData() mFinish:%s mLastId:%s mHisRecord.size:%s", Boolean.valueOf(this.f147259i), this.f147258h, Integer.valueOf(((ArrayList) list).size()));
        initView();
        addSceneEndListener(2993);
        addSceneEndListener(1495);
        addSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.finder.e1.CTRL_INDEX);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2993);
        removeSceneEndListener(1495);
        removeSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.finder.e1.CTRL_INDEX);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof zk3.f;
            List list = this.f147260m;
            if (z16) {
                wb6 wb6Var = ((zk3.f) n1Var).f445912t;
                wb6 wb6Var2 = wb6Var != null ? wb6Var : null;
                if (wb6Var2 == null || wb6Var2.f413274d != 0) {
                    u7.makeText(getContext(), (wb6Var2 == null || x8.K0(wb6Var2.f413275e)) ? getString(R.string.kkk) : wb6Var2.f413275e, 0).show();
                } else {
                    this.f147258h = wb6Var2.f413278h;
                    boolean z17 = wb6Var2.f413277g;
                    this.f147259i = z17;
                    this.f147262o.f147415d = z17;
                    LinkedList linkedList = wb6Var2.f413276f;
                    if (!linkedList.isEmpty()) {
                        ((ArrayList) list).addAll(linkedList);
                    }
                    this.f147262o.notifyDataSetChanged();
                }
                return true;
            }
            if (n1Var instanceof zk3.h) {
                zk3.h hVar = (zk3.h) n1Var;
                yb6 yb6Var = hVar.f445916v;
                if (yb6Var == null) {
                    yb6Var = null;
                }
                if (yb6Var == null) {
                    m2.e("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "NetSceneMobileRemitGetRecvInfo rcvrResp is null", null);
                    return true;
                }
                Integer numValueOf = Integer.valueOf(yb6Var.f415086d);
                String str2 = yb6Var.f415087e;
                String str3 = hVar.f445914t;
                m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "NetSceneMobileRemitGetRecvInfo rcvrId:%s ret_code:%s ret_msg:%s", str3, numValueOf, str2);
                if (yb6Var.f415086d == 0) {
                    if (yb6Var.f415089g != null) {
                        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "show remark or nickname change dialog!", null);
                        com.tencent.mm.wallet_core.model.f0.d(this, yb6Var.f415089g, null, new p(this, yb6Var));
                    } else if (yb6Var.f415102w != null) {
                        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "show free oneself from dialog!", null);
                        com.tencent.mm.wallet_core.model.f0.d(this, yb6Var.f415102w, null, new q(this, yb6Var));
                    } else {
                        al3.b.a(getContext(), yb6Var);
                    }
                    return true;
                }
                if (yb6Var.f415088f == 1) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        xm3 xm3Var = (xm3) it.next();
                        if (x8.D0(xm3Var.f414470d, str3)) {
                            xm3Var.f414475i = 1;
                            break;
                        }
                    }
                    this.f147262o.notifyDataSetChanged();
                }
                tw4.e1.D(getContext(), x8.K0(yb6Var.f415087e) ? getString(R.string.kkk) : yb6Var.f415087e, "", getResources().getString(R.string.gww), false, null).show();
                return true;
            }
            if (n1Var instanceof zk3.c) {
                ub6 ub6Var = ((zk3.c) n1Var).f445908t;
                ub6 ub6Var2 = ub6Var != null ? ub6Var : null;
                if (ub6Var2 == null || ub6Var2.f411476d != 0) {
                    u7.makeText(getContext(), (ub6Var2 == null || x8.K0(ub6Var2.f411477e)) ? getString(R.string.kkk) : ub6Var2.f411477e, 0).show();
                }
                return true;
            }
        } else {
            if (!(n1Var instanceof zk3.f) && !(n1Var instanceof zk3.h)) {
                boolean z18 = n1Var instanceof zk3.c;
            }
            if (i17 == 0) {
                AppCompatActivity context = getContext();
                if (x8.K0(str)) {
                    str = getString(R.string.gwx);
                }
                u7.makeText(context, str, 0).show();
            }
        }
        return false;
    }
}
