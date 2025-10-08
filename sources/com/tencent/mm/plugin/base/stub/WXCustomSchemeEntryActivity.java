package com.tencent.mm.plugin.base.stub;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.R;
import com.tencent.mm.framework.app.ThirdPayCallbackActivity;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public class WXCustomSchemeEntryActivity extends AutoLoginActivity {

    /* renamed from: g */
    public static final /* synthetic */ int f88256g = 0;

    /* renamed from: e */
    public List f88257e;

    /* renamed from: f */
    public boolean f88258f = false;

    /* JADX WARN: Removed duplicated region for block: B:183:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04df A[RETURN] */
    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M6(com.tencent.mm.pluginsdk.ui.p r20, android.content.Intent r21) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXCustomSchemeEntryActivity.M6(com.tencent.mm.pluginsdk.ui.p, android.content.Intent):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        Uri data;
        oh5.f0 f0Var;
        Activity activity;
        try {
            data = getIntent().getData();
        } catch (Exception e16) {
            m2.e("MicroMsg.WXCustomSchemeEntryActivity", "get url from intent failed : %s", e16.getMessage());
            data = null;
        }
        if (data != null) {
            data = Uri.parse(qo4.x.v(data.toString()));
        }
        if (data != null) {
            String string = data.toString();
            String str = qo4.x.f338566a;
            if (!x8.K0(string) && string.startsWith("weixin://biz/")) {
                Intent intent2 = new Intent();
                intent2.putExtra("biz_common_scheme_url", data.toString());
                oq4.l.j(this, "biz", ".scheme.BizComSchIntermediateUI", intent2, null);
                m2.j("MicroMsg.WXCustomSchemeEntryActivity", "Jump to BizComSchIntermediateUI.", null);
                finish();
                return false;
            }
        }
        if (data != null) {
            if (qo4.x.c(data.toString())) {
                return true;
            }
            String scheme = data.getScheme();
            String host = data.getHost();
            String query = data.getQuery();
            String path = data.getPath();
            m2.j("MicroMsg.WXCustomSchemeEntryActivity", "uri is %s,scheme is %s, host is %s, query is %s", data.toString(), scheme, host, query);
            if (!x8.K0(host) && ((ArrayList) this.f88257e).contains(host)) {
                m2.j("MicroMsg.WXCustomSchemeEntryActivity", "match the host : %s", host);
                if (host.equals("cardpackage")) {
                    String queryParameter = data.getQueryParameter("encrystr");
                    m2.j("MicroMsg.WXCustomSchemeEntryActivity", "card encrypt value = %s", queryParameter);
                    if (!x8.K0(queryParameter) && queryParameter.length() < 1024) {
                        return true;
                    }
                }
                if (host.equals("connectToFreeWifi")) {
                    if (!x8.K0(query) && query.startsWith("apKey=") && query.length() > 6) {
                        String strSubstring = query.substring(6);
                        m2.j("MicroMsg.WXCustomSchemeEntryActivity", "apKey value = %s", strSubstring);
                        if (!x8.K0(strSubstring) && strSubstring.length() < 1024) {
                            return true;
                        }
                    } else if (data.toString().startsWith("weixin://connectToFreeWifi/friendWifi")) {
                        return true;
                    }
                }
                if (host.equals("wap") && data.toString().startsWith("weixin://wap/pay")) {
                    m2.j("MicroMsg.WXCustomSchemeEntryActivity", "preLogin for WX_WAP_PAY", null);
                    return true;
                }
                if (host.equals("pay") && scheme.equals("weixin") && path.contains("thirdpay/dcep")) {
                    m2.j("MicroMsg.WXCustomSchemeEntryActivity", "jump to dcep logic", null);
                    ((cc.s) ((dc.m) bv4.n0.c(dc.m.class))).getClass();
                    kotlin.jvm.internal.o.g(intent, "intent");
                    HashMap map = pd0.c.f326620a;
                    Uri data2 = intent.getData();
                    m2.j("MicroMsg.DCEPHandler", "process callback: " + data2, null);
                    if (data2 != null) {
                        String queryParameter2 = data2.getQueryParameter("orderNo");
                        String queryParameter3 = data2.getQueryParameter("procSts");
                        m2.j("MicroMsg.DCEPHandler", "move appbrand task to front", null);
                        WeakReference weakReference = pd0.c.f326621b;
                        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
                            Intent intent3 = new Intent(activity, (Class<?>) ThirdPayCallbackActivity.class);
                            intent3.addFlags(536870912);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(intent3);
                            Collections.reverse(arrayList);
                            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/framework/app/modal/DCEPHandler", "processCallback", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            activity.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(activity, "com/tencent/mm/framework/app/modal/DCEPHandler", "processCallback", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putString("orderNo", queryParameter2);
                        iTransmitKvDataCreate.putString("procSts", queryParameter3);
                        iTransmitKvDataCreate.putInt("ret_scene", 1);
                        VoidITransmitKvDataCallback voidITransmitKvDataCallback = (VoidITransmitKvDataCallback) kotlin.jvm.internal.m0.c(pd0.c.f326620a).remove(queryParameter2);
                        if (voidITransmitKvDataCallback != null) {
                            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                            f0Var = oh5.f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            m2.s("MicroMsg.DCEPHandler", "can't find callback, use notify", null);
                            iTransmitKvDataCreate.putString("notifyType", "processDCEPCallback");
                            ((mq4.p) bv4.n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
                        }
                    }
                }
            }
        }
        finish();
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        ActivityManager.RunningTaskInfo runningTaskInfoZ;
        if ((this.f88258f || (runningTaskInfoZ = x8.z(this, getTaskId())) == null || getComponentName() == null || !getComponentName().equals(runningTaskInfoZ.topActivity) || (!getComponentName().equals(runningTaskInfoZ.baseActivity) && !isTaskRoot())) ? false : true) {
            super.finishAndRemoveTask();
        } else {
            super.finish();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.l1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f88258f = false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.WXCustomSchemeEntryActivity", "onCreate", null);
        ArrayList arrayList = new ArrayList();
        this.f88257e = arrayList;
        arrayList.add("cardpackage");
        this.f88257e.add("connectToFreeWifi");
        this.f88257e.add("wap");
        this.f88257e.add("pay");
        super.onCreate(bundle);
        setTitleVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f88258f = false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16, bundle);
        this.f88258f = intent == null || (intent.getFlags() & 268435456) != 268435456;
    }
}
