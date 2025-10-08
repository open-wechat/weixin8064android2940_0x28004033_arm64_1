package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.model.n1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import wq4.no3;

/* loaded from: classes10.dex */
public class c implements d {

    /* renamed from: l */
    public static final String f171101l = a3.f181961b;

    /* renamed from: m */
    public static long f171102m = 0;

    /* renamed from: a */
    public f f171103a = null;

    /* renamed from: b */
    public f f171104b = null;

    /* renamed from: c */
    public final e f171105c;

    /* renamed from: d */
    public final f f171106d;

    /* renamed from: e */
    public final dg4.c f171107e;

    /* renamed from: f */
    public dg4.d f171108f;

    /* renamed from: g */
    public String f171109g;

    /* renamed from: h */
    public String f171110h;

    /* renamed from: i */
    public String f171111i;

    /* renamed from: j */
    public String f171112j;

    /* renamed from: k */
    public final BroadcastReceiver f171113k;

    public c(Activity activity, e eVar, f fVar) {
        b bVar = new b(this);
        this.f171113k = bVar;
        this.f171106d = fVar;
        f171102m = 0L;
        this.f171105c = eVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.gwallet.ACTION_QUERY_RESPONSE");
        intentFilter.addAction("com.tencent.mm.gwallet.ACTION_PAY_RESPONSE");
        if (eo.h.a(33)) {
            activity.registerReceiver(bVar, intentFilter);
        } else {
            activity.registerReceiver(bVar, intentFilter, 2);
        }
        this.f171107e = new dg4.c();
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public int a() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public void b(MMActivity mMActivity) {
        try {
            mMActivity.unregisterReceiver(this.f171113k);
        } catch (IllegalArgumentException e16) {
            m2.e("MicroMsg.GoogleWallet", e16.toString(), null);
        }
        if (x8.U0(mMActivity)) {
            return;
        }
        Intent intent = new Intent("com.tencent.mm.gwallet.ACTION_CONSUME_REQUEST");
        intent.setPackage(f171101l);
        mMActivity.sendBroadcast(intent);
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public boolean c(MMActivity mMActivity, int i16, int i17, Intent intent) {
        if (i16 == 10001) {
            m2.j("MicroMsg.GoogleWallet", "purchase flow!result_code: %d", Integer.valueOf(i17));
            if (intent == null) {
                g(mMActivity, 1);
                return true;
            }
            int intExtra = intent.getIntExtra("RESPONSE_CODE", 0);
            if (intExtra == 3 || intExtra == 105) {
                n1.c(this.f171112j, this.f171111i, this.f171109g, intExtra, "");
                g(mMActivity, intExtra);
                return true;
            }
            if (intExtra == 100000001) {
                g(mMActivity, intExtra);
                return true;
            }
        }
        f fVar = this.f171104b;
        String str = this.f171112j;
        String str2 = this.f171111i;
        String str3 = this.f171109g;
        int iA = this.f171107e.a(intent);
        String.valueOf(iA);
        eg4.f fVarA = eg4.f.a(iA);
        n1.c(str, str2, str3, iA, fVarA.f221202b);
        if (fVar != null) {
            fVar.a(fVarA, null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public void d(MMActivity mMActivity, ArrayList arrayList, f fVar, boolean z16) {
        this.f171104b = fVar;
        dg4.d dVar = this.f171108f;
        dVar.getClass();
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dg4.e eVar = (dg4.e) ((HashMap) dVar.f211208a).get((String) it.next());
            if (eVar != null) {
                arrayList2.add(eVar.f211213e);
            }
        }
        if (arrayList2.size() > 0) {
            Intent intent = new Intent("com.tencent.mm.gwallet.ACTION_CONSUME_REQUEST");
            intent.setPackage(f171101l);
            intent.putStringArrayListExtra("tokens", arrayList2);
            intent.putExtra("IS_FAILED_CONSUME", z16);
            mMActivity.sendBroadcast(intent);
            return;
        }
        eg4.f fVarA = eg4.f.a(0);
        f fVar2 = this.f171104b;
        if (fVar2 != null) {
            fVar2.a(fVarA, null);
        }
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public void e(MMActivity mMActivity, boolean z16) throws ClassNotFoundException {
        Intent intent = new Intent("com.tencent.mm.gwallet.ACTION_QUERY_REQUEST");
        intent.setPackage(f171101l);
        intent.putExtra("is_direct", z16);
        mMActivity.startActivityForResult(intent, 10001);
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.d
    public int f(MMActivity mMActivity, f fVar) throws ClassNotFoundException {
        this.f171103a = fVar;
        e eVar = this.f171105c;
        no3 no3Var = eVar.f171118d;
        this.f171111i = no3Var.f405856d;
        this.f171109g = no3Var.f405857e;
        this.f171110h = no3Var.f405858f;
        Intent intent = new Intent("com.tencent.mm.gwallet.ACTION_PAY_REQUEST");
        intent.setPackage(f171101l);
        intent.putExtra("product_id", this.f171111i);
        String str = eVar.f171118d.f405859g;
        this.f171112j = str;
        String str2 = this.f171109g;
        String str3 = this.f171110h;
        if (x8.K0(str)) {
            str = "";
        }
        if (x8.K0(str2)) {
            str2 = "";
        }
        if (x8.K0(str3)) {
            str3 = "";
        }
        intent.putExtra("developer_pay_load", str + "[#]" + str2 + "[#]" + str3);
        if (mMActivity.getPackageManager().queryIntentActivities(intent, 65536).isEmpty()) {
            m2.j("MicroMsg.GoogleWallet", "Try to downloading GWallet Moudle!", null);
            eg4.f fVarA = eg4.f.a(3);
            f fVar2 = this.f171103a;
            if (fVar2 != null) {
                fVar2.a(fVarA, null);
            }
        } else {
            f171102m = System.currentTimeMillis();
            m2.j("MicroMsg.GoogleWallet", "GWallet Found!", null);
            mMActivity.startActivityForResult(intent, 10001);
        }
        return 10001;
    }

    public final void g(MMActivity mMActivity, int i16) {
        eg4.f fVarA = eg4.f.a(i16);
        Intent intent = new Intent();
        intent.putExtra("key_err_code", fVarA.f221201a);
        intent.putExtra("key_err_msg", fVarA.f221202b);
        intent.putExtra("key_launch_ts", f171102m);
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
    }
}
