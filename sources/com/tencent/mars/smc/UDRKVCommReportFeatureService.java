package com.tencent.mars.smc;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import rd5.u0;
import wv4.h;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J(\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mars/smc/UDRKVCommReportFeatureService;", "Lwv4/h;", "", "getProjectId", "", "addToPeriod", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getParameter", "Lcom/tencent/mm/udr/api/WxUdrResource;", "resource", "Loh5/f0;", "postProcess", "<init>", "()V", "Companion", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class UDRKVCommReportFeatureService implements h {
    private static final String TAG = "UDRKVCommReportFeatureService";

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mars.smc.UDRKVCommReportFeatureService$postProcess$1 */
    public static final class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m2.j(UDRKVCommReportFeatureService.TAG, "KV_IDKey_Config PATH:%s", wxUdrResource.getPath());
            SmcConfig.INSTANCE.updateConfig();
        }
    }

    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    @Override // wv4.h
    public HashMap<String, Object> getParameter() {
        return null;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_6eea8388";
    }

    @Override // wv4.h
    public /* bridge */ /* synthetic */ List getProjectIdList() {
        return null;
    }

    @Override // wv4.h
    public /* bridge */ /* synthetic */ void haveSpecifiedResource(String str, String str2, int i16, int i17, int i18) {
        super.haveSpecifiedResource(str, str2, i16, i17, i18);
    }

    @Override // wv4.h
    public /* bridge */ /* synthetic */ void onCallBackCheckSuccess(String str, String str2, int i16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        super.onCallBackCheckSuccess(str, str2, i16, uDRConstants$UDRResourceScene);
    }

    @Override // wv4.h
    public /* bridge */ /* synthetic */ void onCallBackFail(int i16, int i17, String str, String str2, int i18, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        super.onCallBackFail(i16, i17, str, str2, i18, uDRConstants$UDRResourceScene);
    }

    @Override // wv4.h
    public void onCallBackStartPeriod(String projectId) {
        o.g(projectId, "projectId");
    }

    @Override // wv4.h
    public /* bridge */ /* synthetic */ void onCallBackSuccess(String str, String str2, int i16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        super.onCallBackSuccess(str, str2, i16, uDRConstants$UDRResourceScene);
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        o.g(resource, "resource");
        u0 u0Var = t0.f344539d;
        AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.tencent.mars.smc.UDRKVCommReportFeatureService.postProcess.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m2.j(UDRKVCommReportFeatureService.TAG, "KV_IDKey_Config PATH:%s", wxUdrResource.getPath());
                SmcConfig.INSTANCE.updateConfig();
            }
        };
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.w(anonymousClass1, 5000L, null);
    }
}
