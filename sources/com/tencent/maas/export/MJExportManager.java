package com.tencent.maas.export;

import com.facebook.jni.HybridData;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.autogen.events.TemplateBackgroundVideoResultEvent;
import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsTemplateAsyncClipMockError;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.qy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import ls0.pc;
import rd5.t0;
import s.e;
import ss0.d;
import ss0.j;
import v55.c1;

/* loaded from: classes4.dex */
public class MJExportManager implements NativeCallback {

    /* renamed from: a */
    public final List f29506a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public final List f29507b = Collections.synchronizedList(new ArrayList());
    private final HybridData mHybridData;

    private MJExportManager(HybridData hybridData) {
        this.mHybridData = hybridData;
        nativeSetNativeStateChangeListener(this);
    }

    private native MJError nativeCancelTaskById(String str);

    private native Map<String, MJExportRequest> nativeGetAllPausedTasksInfo();

    private native Map<String, MJExportRequest> nativeGetScheduledTasksInfo();

    private native boolean nativeIsServicePaused();

    private native void nativePauseService();

    private native MJError nativePauseTaskById(String str);

    private native void nativeResumeService();

    private native void nativeSetNativeStateChangeListener(NativeCallback nativeCallback);

    private native MJError nativeStartTaskById(String str);

    private native String nativeSubmitAndStartNewTask(MJExportRequest mJExportRequest);

    private native String nativeSubmitNewTask(MJExportRequest mJExportRequest);

    public MJError a(c cVar) {
        return nativeCancelTaskById(cVar.f29512a);
    }

    public Map b() {
        Map<String, MJExportRequest> mapNativeGetScheduledTasksInfo = nativeGetScheduledTasksInfo();
        HashMap map = new HashMap();
        for (Map.Entry<String, MJExportRequest> entry : mapNativeGetScheduledTasksInfo.entrySet()) {
            String key = entry.getKey();
            map.put(new c(key), entry.getValue());
        }
        return map;
    }

    public MJError c(c cVar) {
        return nativeStartTaskById(cVar.f29512a);
    }

    public c d(MJExportRequest mJExportRequest) {
        return new c(nativeSubmitNewTask(mJExportRequest));
    }

    @Override // com.tencent.maas.export.NativeCallback
    public void onServiceStateChange(int i16) {
        Iterator it = this.f29507b.iterator();
        while (it.hasNext()) {
            e.a(it.next());
        }
    }

    @Override // com.tencent.maas.export.NativeCallback
    public void onStateChange(String str, int i16, float f16, String finalVideoPath) {
        for (a aVar : this.f29506a) {
            if (aVar != null) {
                if (i16 == 1) {
                    TemplateBackgroundVideoResultEvent templateBackgroundVideoResultEvent = new TemplateBackgroundVideoResultEvent();
                    qy qyVar = templateBackgroundVideoResultEvent.f52227g;
                    qyVar.f213960a = 4001;
                    qyVar.f213961b = ((d) aVar).f358550a;
                    qyVar.f213963d = (int) (100 * f16);
                    qyVar.f213962c = -1;
                    templateBackgroundVideoResultEvent.e();
                } else if (i16 == 2) {
                    c cVar = new c(str);
                    d dVar = (d) aVar;
                    o.g(finalVideoPath, "finalVideoPath");
                    m2.j(dVar.f358554e, "onFinish: " + str + ", " + Thread.currentThread().getName(), null);
                    if ((cVar.equals(c.f29511b) ^ true) && o.b(str, dVar.f358550a) && w6.k(finalVideoPath)) {
                        if (c1.f378898a.g(new RepairerConfigSnsTemplateAsyncClipMockError()) == 1) {
                            m2.e("MicroMsg.TemplateBackgroundWork", "onFinish: hardcode local error", null);
                            dVar.a(cVar);
                        } else {
                            TemplateBackgroundWork templateBackgroundWork = dVar.f358555f;
                            ss0.c cVar2 = new ss0.c(finalVideoPath, dVar, templateBackgroundWork);
                            templateBackgroundWork.getClass();
                            ((t0) t0.f344539d).h(new j(templateBackgroundWork, cVar2), "sns_template_background_thread");
                        }
                    }
                } else if (i16 == 3) {
                    ((d) aVar).a(new c(str));
                } else if (i16 == 4) {
                    d dVar2 = (d) aVar;
                    m2.j(dVar2.f358554e, "onCancelled: workTagId=" + dVar2.f358550a + ", " + str, null);
                    l.d(y0.b(), null, null, new ss0.a(dVar2, null), 3, null);
                    long j16 = dVar2.f358552c;
                    dVar2.f358555f.getClass();
                    pc.i("3002", j16, null, false, 300, 12, null);
                } else if (i16 == 5) {
                    d dVar3 = (d) aVar;
                    m2.j(dVar3.f358554e, "onPaused: workTagId=" + dVar3.f358550a + ", " + str, null);
                    long j17 = dVar3.f358552c;
                    dVar3.f358555f.getClass();
                    pc.i("3001", j17, null, false, 300, 12, null);
                }
            }
        }
    }
}
