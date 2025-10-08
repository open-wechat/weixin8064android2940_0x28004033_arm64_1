package hd3;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OmitAllResendSnsEvent;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import cw3.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.n8;
import rg0.j1;

/* loaded from: classes4.dex */
public class o extends com.tencent.mm.plugin.notification.base.j {
    @Override // com.tencent.mm.plugin.notification.base.j
    public boolean b(String str, long j16) {
        if (q0.e() != null) {
            a2 a2Var = (a2) q0.e();
            a2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("checkIfExistByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            z = a2Var.G1((int) j16) != null;
            SnsMethodCalculate.markEndTimeMs("checkIfExistByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        }
        return z;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public ArrayList e(Object obj) {
        ArrayList arrayListV1 = ((a2) q0.e()).v1();
        if (arrayListV1.size() == 0) {
            m2.e("MicroMsg.SendSnsFailNotification", "getAllFailMsgFromDb, resendList is empty", null);
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListV1.iterator();
        while (it.hasNext()) {
            arrayList.add(new g73.a(((Long) it.next()).longValue(), ""));
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String f(int i16) {
        return this.f143617d.getString(R.string.had, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public long g(Object obj) {
        return ((g) obj).f260685a;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public g73.a h(Object obj) {
        return new g73.a(((g) obj).f260685a, "");
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String i(int i16, int i17, int i18) {
        Context context = this.f143617d;
        return i18 <= 0 ? context.getString(R.string.hbj, Integer.valueOf(i17)) : context.getString(R.string.hae, Integer.valueOf(i17), Integer.valueOf(i18));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String j(int i16, int i17, int i18) {
        return this.f143617d.getString(R.string.hbn, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i18));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String k(int i16, int i17) {
        return this.f143617d.getString(R.string.hbm, Integer.valueOf(i17), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public int l() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void n(ArrayList arrayList) {
        OmitAllResendSnsEvent omitAllResendSnsEvent = new OmitAllResendSnsEvent();
        omitAllResendSnsEvent.f51905g.f212725a = arrayList;
        omitAllResendSnsEvent.e();
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void o() {
        if (j1.a()) {
            n8.b().q().w(589825, Boolean.FALSE);
        }
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void p() throws SecurityException {
        ComponentName componentName;
        Context context = this.f143617d;
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1);
        if (runningTasks == null || runningTasks.size() <= 0 || (componentName = runningTasks.get(0).topActivity) == null || !componentName.getClassName().contains("SnsTimeLineUI")) {
            Intent intent = new Intent();
            intent.putExtra("sns_resume_state", false);
            intent.putExtra("sns_timeline_NeedFirstLoadint", true);
            intent.putExtra("preferred_tab", 2);
            intent.putExtra("From_fail_notify", true);
            intent.putExtra("jump_sns_from_notify", true);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            oq4.l.u(context, "com.tencent.mm.ui.LauncherUI", intent, null);
        }
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void v(String str, long j16) {
        x3.h(new n(this, j16));
    }
}
