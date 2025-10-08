package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import androidx.appcompat.app.b;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.v1;
import eo.q0;
import ht4.b1;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import jo.l;
import ko1.p6;
import kotlin.Metadata;
import p55.d;
import ql3.f;
import qo4.l1;
import rd5.t0;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class StorageDisableAlertUI extends MMActivity {

    /* renamed from: i */
    public static final /* synthetic */ int f90400i = 0;

    /* renamed from: e */
    public double f90401e = -1.0d;

    /* renamed from: f */
    public boolean f90402f = true;

    /* renamed from: g */
    public String f90403g = FlattProperty.PROC_MM;

    /* renamed from: h */
    public v1 f90404h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        m2.j("MicroMsg.StorageDisableAlertUI", "onCreate", null);
        boolean z16 = b1.f264818a;
        if (b1.f264821d) {
            m2.j("MicroMsg.StorageDisableAlertUI", "dialogShowing return", null);
            return;
        }
        ((t0) t0.f344539d).p(new p6(this));
        if (b1.f264820c) {
            this.f90403g = "start";
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.StorageDisableAlertUI", "onResume, fistResume = " + this.f90402f, null);
        if (this.f90402f) {
            this.f90402f = false;
            return;
        }
        if (q0.f222342a.d() || l.b(this)) {
            m2.j("MicroMsg.StorageDisableAlertUI", "onResume, storage is still not sufficient", null);
            f.INSTANCE.g(25984, true, true, false, 204, this.f90403g);
            return;
        }
        m2.j("MicroMsg.StorageDisableAlertUI", "onResume, storage is sufficient", null);
        f.INSTANCE.g(25984, true, true, false, 205, this.f90403g);
        boolean z16 = b1.f264818a;
        if (!b1.f264820c) {
            b1.f264821d = false;
            finish();
            return;
        }
        Context context = a3.f181960a;
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(), 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        long jCurrentTimeMillis = System.currentTimeMillis() + 100;
        je0.a aVar = new je0.a();
        aVar.c(activity);
        ThreadLocal threadLocal = c.f279565a;
        aVar.c(Long.valueOf(jCurrentTimeMillis));
        aVar.c(1);
        ie0.a.d(alarmManager, aVar.b(), "com/tencent/mm/ui/MMAppMgr", "restartApp", "()V", "android/app/AlarmManager_EXEC_", "set", "(IJLandroid/app/PendingIntent;)V");
        int iIntValue = ((Integer) aVar.a(0)).intValue();
        c.f279565a.set(aVar);
        alarmManager.set(iIntValue, ((Long) aVar.a(1)).longValue(), (PendingIntent) c.a().a(2));
        ie0.a.f(alarmManager, "com/tencent/mm/ui/MMAppMgr", "restartApp", "()V", "android/app/AlarmManager_EXEC_", "set", "(IJLandroid/app/PendingIntent;)V");
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/MMAppMgr", "restartApp", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/ui/MMAppMgr", "restartApp", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/ui/MMAppMgr", "restartApp", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/ui/MMAppMgr", "restartApp", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
    }
}
