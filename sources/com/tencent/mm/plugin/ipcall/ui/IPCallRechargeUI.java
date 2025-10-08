package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import wq4.ai3;
import wq4.is6;

/* loaded from: classes10.dex */
public class IPCallRechargeUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: e */
    public String[] f134179e;

    /* renamed from: f */
    public String[] f134180f;

    /* renamed from: g */
    public String[] f134181g;

    /* renamed from: h */
    public String f134182h;

    /* renamed from: i */
    public int f134183i;

    /* renamed from: o */
    public String f134186o;

    /* renamed from: p */
    public String f134187p;

    /* renamed from: t */
    public ListView f134191t;

    /* renamed from: u */
    public y3 f134192u;

    /* renamed from: v */
    public TextView f134193v;

    /* renamed from: w */
    public ProgressDialog f134194w;

    /* renamed from: x */
    public yy2.f f134195x;

    /* renamed from: m */
    public int f134184m = -1;

    /* renamed from: n */
    public int f134185n = -1;

    /* renamed from: q */
    public final zy2.g f134188q = new zy2.g();

    /* renamed from: r */
    public final zy2.f f134189r = new zy2.f();

    /* renamed from: s */
    public final zy2.i f134190s = new zy2.i();

    /* renamed from: y */
    public final s70.e f134196y = new n3(this);

    /* renamed from: z */
    public final com.tencent.mm.sdk.platformtools.q3 f134197z = new l3(this);

    public final void K6(String str) {
        com.tencent.mm.plugin.ipcall.model.j jVarA = com.tencent.mm.plugin.ipcall.model.j.a();
        if (!jVarA.f134003c) {
            jVarA.b(false);
        }
        ArrayList arrayList = jVarA.f134001a;
        this.f134195x = new yy2.f(arrayList.size() == 0 ? cz2.c.g(cz2.f.f()) : cz2.c.g(((Integer) arrayList.get(0)).toString()), str);
        n8.e().g(this.f134195x);
    }

    public final void L6(String str) {
        if (TextUtils.isEmpty(str)) {
            str = getString(R.string.g5l);
        }
        tw4.e1.s(this, str, getString(R.string.g5l), new v3(this));
    }

    public final boolean M6(String str) {
        int i16;
        if ((((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("WCOSecondPurchaseSwitch", 0) > 0) && (i16 = this.f134185n) >= 0) {
            Object item = this.f134192u.getItem(i16);
            if (item instanceof is6) {
                is6 is6Var = (is6) item;
                if (!x8.K0(is6Var.f401862o)) {
                    String str2 = is6Var.f401862o;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "tryHandleShowWebViewPayDialog:" + str2, null);
                    tw4.e1.B(this, str, getString(R.string.g5l), getString(R.string.g4z), getString(R.string.sg), true, new k3(this, str2), null);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bm8;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        int intExtra;
        int intExtra2;
        String string;
        int i18;
        int intExtra3;
        int i19;
        int i26;
        int i27;
        String str;
        int i28;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult. requestCode:[%d] resultCode:[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
        String string2 = "";
        if (i16 != 2001) {
            if (i16 == 2002) {
                ProgressDialog progressDialog = this.f134194w;
                if (progressDialog != null && progressDialog.isShowing()) {
                    this.f134194w.dismiss();
                }
                boolean z16 = false;
                if (intent != null) {
                    intExtra = intent.getIntExtra("key_err_code", 0);
                    string2 = intent.getStringExtra("key_err_msg");
                    intExtra2 = intent.getIntExtra("key_response_position", 0);
                    z16 = intExtra == 100000001;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult restore.errCode:[%d] errMsg:[%s] errPosition:[%d] isFailedConsume:[%s]", Integer.valueOf(intExtra), string2, Integer.valueOf(intExtra2), String.valueOf(z16));
                } else {
                    intExtra = 0;
                    intExtra2 = 0;
                }
                zy2.i iVar = this.f134190s;
                iVar.f448232f = intExtra;
                long j16 = 0;
                iVar.f448230d = j16;
                if (i17 != -1) {
                    iVar.f448231e = 2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult. restore failed", null);
                    co.a.makeText(this, R.string.g60, 0).show();
                } else if (intent == null || intExtra != 0) {
                    if (z16) {
                        iVar.f448231e = 1;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 17L, 1L, true);
                        string2 = getString(R.string.g61);
                    } else if (intExtra2 == 3) {
                        iVar.f448231e = 2;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 16L, 1L, true);
                    } else {
                        iVar.f448231e = 2;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult. restore not ok", null);
                    co.a.makeText(this, string2, 0).show();
                } else {
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_response_product_ids");
                    if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
                        iVar.f448231e = 3;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult. no product can be restored", null);
                        co.a.makeText(this, R.string.g61, 0).show();
                    } else {
                        iVar.f448231e = j16;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 15L, 1L, true);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult. restore ok", null);
                        tw4.e1.s(this, getString(R.string.g62), getString(R.string.g63), new u3(this));
                    }
                }
                iVar.getClass();
                boolean z17 = x8.f182599a;
                iVar.f448229c = System.currentTimeMillis();
                iVar.b();
                return;
            }
            return;
        }
        if (intent != null) {
            intExtra3 = intent.getIntExtra("key_err_code", 0);
            String stringExtra = intent.getStringExtra("key_err_msg");
            long longExtra = intent.getLongExtra("key_launch_ts", 0L);
            int intExtra4 = intent.getIntExtra("key_gw_error_code", 0);
            int intExtra5 = intent.getIntExtra("key_response_position", 0);
            boolean z18 = intExtra3 == 100000001;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onActivityResult pay.errCode:[%d] errMsg:[%s] errGWCode:[%s] errPosition:[%d] isFailedConsume:[%s]", Integer.valueOf(intExtra3), stringExtra, Integer.valueOf(intExtra4), Integer.valueOf(intExtra5), String.valueOf(z18));
            zy2.f fVar = this.f134189r;
            if (intExtra3 != 6 || intExtra4 == 0) {
                fVar.f448220h = intExtra3;
            } else {
                fVar.f448220h = intExtra4;
            }
            if (intExtra5 == 3) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(257L, 9L, 1L, true);
                g0Var.idkeyStat(257L, 11L, 1L, true);
                fVar.f448220h = 0;
                fVar.f448221i = 2;
                string = getString(R.string.g6k);
                i27 = intExtra5;
                i28 = intExtra4;
            } else if (intExtra5 != 1) {
                if (i17 == -1 && intExtra3 == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 9L, 1L, true);
                } else {
                    if (z18) {
                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var2.idkeyStat(257L, 9L, 1L, true);
                        g0Var2.idkeyStat(257L, 12L, 1L, true);
                        i27 = intExtra5;
                        str = stringExtra;
                        fVar.f448220h = 0;
                        i28 = intExtra4;
                        fVar.f448221i = 1;
                    }
                    string = str;
                }
                i27 = intExtra5;
                str = stringExtra;
                i28 = intExtra4;
                string = str;
            } else {
                i27 = intExtra5;
                str = stringExtra;
                i28 = intExtra4;
                string = str;
            }
            fVar.f448219g = longExtra;
            fVar.getClass();
            boolean z19 = x8.f182599a;
            fVar.f448215c = System.currentTimeMillis();
            fVar.b();
            i26 = i28;
            i19 = i27;
            i18 = -1;
        } else {
            string = "";
            i18 = -1;
            intExtra3 = 0;
            i19 = 0;
            i26 = 0;
        }
        if (i17 == i18) {
            if (intent != null && intExtra3 == 0) {
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_response_product_ids");
                intent.getStringArrayListExtra("key_response_series_ids");
                Iterator<String> it = stringArrayListExtra2.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    Object[] objArr = new Object[1];
                    boolean z26 = x8.f182599a;
                    if (next == null) {
                        next = "";
                    }
                    objArr[0] = next;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "buy product ok productId:", objArr);
                }
                com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var3.idkeyStat(257L, 6L, 1L, true);
                g0Var3.idkeyStat(257L, 10L, 1L, true);
                co.a.makeText(this, R.string.g5m, 0).show();
                finish();
                return;
            }
            if (intent != null && intExtra3 == 100000002) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 6L, 1L, true);
                L6(string);
                return;
            }
            if (intent != null && intExtra3 == 109) {
                L6(string);
                return;
            }
            if (intent != null && intExtra3 == 1) {
                String string3 = getString(R.string.g5k);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 8L, 1L, true);
                co.a.makeText(this, string3, 0).show();
                return;
            }
            if (intent != null && intExtra3 == 113) {
                tw4.e1.s(this, getString(R.string.g56), getString(R.string.g5l), new t3(this));
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 7L, 1L, true);
            if (i19 == 3) {
                L6(string);
                return;
            }
            if (intExtra3 == 100000001 || intExtra3 == 6) {
                if (i26 == 0) {
                    co.a.makeText(this, getString(R.string.g3w), 0).show();
                    return;
                }
                String string4 = getString(R.string.g3y);
                if (M6(string4)) {
                    return;
                }
                co.a.makeText(this, string4, 0).show();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n8.e().a(v2helper.EMethodGetNetworkQuality, this);
        setMMTitle(R.string.g4b);
        setBackBtn(new o3(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new p3(this));
        this.f134191t = (ListView) findViewById(R.id.lmx);
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.bm6, null);
        this.f134191t.addFooterView(viewGroup, null, false);
        y3 y3Var = new y3(this);
        this.f134192u = y3Var;
        this.f134191t.setAdapter((ListAdapter) y3Var);
        this.f134193v = (TextView) viewGroup.findViewById(R.id.o_q);
        String string = getString(R.string.g4h);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string);
        spannableNewSpannable.setSpan(new q3(this), 0, string.length(), 33);
        this.f134193v.setText(spannableNewSpannable);
        this.f134193v.setMovementMethod(LinkMovementMethod.getInstance());
        this.f134194w = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.g3z), true, true, new r3(this));
        K6("");
        this.f134188q.d();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 4L, 1L, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        zy2.g gVar = this.f134188q;
        gVar.getClass();
        boolean z16 = x8.f182599a;
        gVar.f448224c = System.currentTimeMillis();
        gVar.b();
        n8.e().s(v2helper.EMethodGetNetworkQuality, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onSceneEnd>errCode:%d,onSceneEnd>errMsg:%s", Integer.valueOf(i17), str);
        if (n1Var instanceof yy2.f) {
            zy2.g gVar = this.f134188q;
            gVar.getClass();
            boolean z16 = x8.f182599a;
            gVar.f448225d = System.currentTimeMillis();
            gVar.f448226e = i17;
            int i18 = 0;
            if (i16 != 0 || i17 != 0) {
                ProgressDialog progressDialog = this.f134194w;
                if (progressDialog != null && progressDialog.isShowing()) {
                    this.f134194w.dismiss();
                }
                co.a.makeText(getContext(), getString(R.string.g3w), 0).show();
                finish();
                return;
            }
            yy2.f fVar = (yy2.f) n1Var;
            ai3 ai3Var = fVar.f440543e;
            y3 y3Var = this.f134192u;
            y3Var.f134608d = ai3Var.f394814e;
            y3Var.f134610f = ai3Var;
            y3Var.notifyDataSetChanged();
            LinkedList linkedList = ai3Var.f394814e;
            this.f134179e = new String[linkedList.size()];
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                this.f134179e[i18] = ((is6) it.next()).f401855e;
                i18++;
            }
            this.f134186o = ai3Var.f394819m;
            this.f134187p = ai3Var.f394820n;
            this.f134182h = ai3Var.f394818i;
            this.f134183i = ai3Var.f394817h;
            if (fVar.f440544f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onSceneEnd IsUnkownCurency=true", null);
                String[] strArr = this.f134179e;
                if (strArr == null || strArr.length <= 0) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "startQueryGooglePrice", null);
                com.tencent.mm.pluginsdk.model.f2.a(this, this.f134179e, this.f134196y);
                return;
            }
            ProgressDialog progressDialog2 = this.f134194w;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                this.f134194w.dismiss();
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f134197z;
            if (q3Var != null) {
                q3Var.sendEmptyMessage(1002);
            }
        }
    }
}
