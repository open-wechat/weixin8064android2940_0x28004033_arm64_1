package y51;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ComponentName f430013d;

    /* renamed from: e */
    public final /* synthetic */ i f430014e;

    public g(i iVar, ComponentName componentName) {
        this.f430014e = iVar;
        this.f430013d = componentName;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f430014e;
        iVar.f430022d = true;
        Intent intent = new Intent("android.nfc.cardemulation.action.ACTION_CHANGE_DEFAULT");
        intent.putExtra("category", "payment");
        intent.putExtra("component", this.f430013d);
        Activity activity = iVar.f430025g;
        if (activity != null && intent.resolveActivity(activity.getPackageManager()) != null) {
            ue.h.a(iVar.f430025g).j(intent, new f(this));
            return;
        }
        m2.e("MicroMsg.HCEActivityMgr", "reuquestSetDefaultNFCApplication can not find activity", null);
        Activity activity2 = iVar.f430025g;
        if (activity2 != null) {
            iVar.f(13004, "not set default NFC application", activity2.getString(R.string.gp4));
        }
    }
}
