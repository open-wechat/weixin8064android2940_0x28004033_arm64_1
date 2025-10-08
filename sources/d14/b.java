package d14;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a */
    public final ArrayList f207462a;

    /* renamed from: b */
    public HandlerThread f207463b;

    /* renamed from: c */
    public Handler f207464c;

    /* renamed from: d */
    public final Runnable f207465d;

    public b() {
        ArrayList arrayList = new ArrayList();
        this.f207462a = arrayList;
        a aVar = new a(this);
        this.f207465d = aVar;
        SnsMethodCalculate.markStartTimeMs("initTask", "com.tencent.mm.plugin.sns.waid.InitTaskMgr");
        arrayList.add(aVar);
        SnsMethodCalculate.markEndTimeMs("initTask", "com.tencent.mm.plugin.sns.waid.InitTaskMgr");
        SnsMethodCalculate.markStartTimeMs("initWorkThread", "com.tencent.mm.plugin.sns.waid.InitTaskMgr");
        try {
            HandlerThread handlerThread = new HandlerThread("waidproviderInitTask");
            this.f207463b = handlerThread;
            handlerThread.start();
            this.f207464c = new Handler(this.f207463b.getLooper());
        } catch (Exception e16) {
            m2.e("InitTaskMgr", "initWorkThread exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initWorkThread", "com.tencent.mm.plugin.sns.waid.InitTaskMgr");
    }
}
