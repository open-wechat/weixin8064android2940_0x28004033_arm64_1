package w04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f388259d;

    /* renamed from: e */
    public final /* synthetic */ v04.d f388260e;

    /* renamed from: f */
    public final /* synthetic */ e f388261f;

    /* renamed from: g */
    public final /* synthetic */ a f388262g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(x0 x0Var, v04.d dVar, e eVar, a aVar) {
        super(0);
        this.f388259d = x0Var;
        this.f388260e = dVar;
        this.f388261f = eVar;
        this.f388262g = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1$1");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f388259d.hashCode());
        sb6.append(" deal result in main: ");
        v04.d dVar = this.f388260e;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMediaKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        SnsMethodCalculate.markEndTimeMs("getMediaKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        sb6.append(dVar.f377736a);
        sb6.append(" res: ");
        sb6.append(dVar.a());
        sb6.append(" isRelease: ");
        SnsMethodCalculate.markStartTimeMs("access$isRelease$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        e eVar = this.f388261f;
        boolean z16 = eVar.f388275i;
        SnsMethodCalculate.markEndTimeMs("access$isRelease$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        sb6.append(z16);
        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", sb6.toString(), null);
        SnsPublishLivePhotoItem snsPublishLivePhotoItemB = this.f388262g.b();
        SnsMethodCalculate.markStartTimeMs("access$dealResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        SnsMethodCalculate.markStartTimeMs("dealResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        HashMap map = eVar.f388273g;
        SnsMethodCalculate.markStartTimeMs("getMediaKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        SnsMethodCalculate.markEndTimeMs("getMediaKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        a aVar = (a) map.get(dVar.f377736a);
        LinkedList linkedList = eVar.f388271e;
        LinkedList linkedList2 = eVar.f388272f;
        LinkedList linkedList3 = eVar.f388268b;
        if (aVar == null) {
            m2.e("SnsPublish.SnsPublishLivePhotoWorkMgr", "dealResult >> get job error", null);
            SnsMethodCalculate.markEndTimeMs("dealResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            str = "invoke";
        } else {
            SnsMethodCalculate.markStartTimeMs("isOk", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
            int i16 = dVar.f377737b;
            boolean z17 = i16 == 0;
            SnsMethodCalculate.markEndTimeMs("isOk", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
            if (z17) {
                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "result is ok removeFromRunningQueueRes >> " + linkedList3.remove(aVar), null);
                eVar.f388269c.addLast(aVar);
                str = "invoke";
            } else {
                SnsMethodCalculate.markStartTimeMs("isOriginDataErr", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
                str = "invoke";
                boolean z18 = i16 == 2 || i16 == 1;
                SnsMethodCalculate.markEndTimeMs("isOriginDataErr", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
                if (z18) {
                    m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "result is originDataErr removeFromRunningQueueRes >> " + linkedList3.remove(aVar), null);
                    linkedList2.addLast(aVar);
                } else {
                    SnsMethodCalculate.markStartTimeMs("isCancel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
                    boolean z19 = i16 == 4;
                    SnsMethodCalculate.markEndTimeMs("isCancel", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
                    if (z19) {
                        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "result is isCancel removeFromRunningQueueRes >> " + linkedList3.remove(aVar), null);
                        eVar.f388270d.addLast(aVar);
                        l lVar = eVar.f388276j;
                        if (lVar != null) {
                            lVar.invoke(snsPublishLivePhotoItemB);
                        }
                    } else {
                        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "result is deal error removeFromRunningQueueRes >> " + linkedList3.remove(aVar), null);
                        linkedList.addLast(aVar);
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("dealResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        }
        SnsMethodCalculate.markEndTimeMs("access$dealResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        SnsMethodCalculate.markStartTimeMs("access$isRelease$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        boolean z26 = eVar.f388275i;
        SnsMethodCalculate.markEndTimeMs("access$isRelease$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        if (!z26) {
            SnsMethodCalculate.markStartTimeMs("access$findWaitJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            SnsMethodCalculate.markStartTimeMs("findWaitJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            LinkedList linkedList4 = eVar.f388267a;
            int size = linkedList4.size();
            m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", eVar.hashCode() + " findWaitJob >> waitJobSize: " + size, null);
            if (size > 0) {
                a aVar2 = (a) linkedList4.removeFirst();
                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", eVar.hashCode() + " find first wait job mediaId: " + aVar2.b().f(), null);
                linkedList3.addLast(aVar2);
                SnsMethodCalculate.markStartTimeMs("launchJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                kotlinx.coroutines.l.d(eVar.f388274h, null, null, new d(aVar2, eVar, null), 3, null);
                SnsMethodCalculate.markEndTimeMs("launchJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            } else {
                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "is no had wait job", null);
                int size2 = linkedList3.size();
                m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "findWaitJob >> running job size: " + size2, null);
                if (size2 == 0) {
                    int size3 = linkedList2.size();
                    int size4 = linkedList.size();
                    m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "all job is finish originErrJobSize: " + size3 + " dealErrJobSize: " + size4, null);
                    if (size4 > 0) {
                        ArrayList<String> arrayListB = eVar.b();
                        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "WORK_ERR_DEAL >> errorIdList " + arrayListB.size(), null);
                        Bundle bundle = new Bundle();
                        bundle.putInt("key_err_code", 2);
                        bundle.putStringArrayList("key_work_err_media_ids", arrayListB);
                        eVar.a(new oh5.l(2, bundle));
                    } else if (size3 > 0) {
                        ArrayList<String> arrayListB2 = eVar.b();
                        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "WORK_ERR_ORIGIN_DADA_ERROR >> errorIdList " + arrayListB2.size(), null);
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("key_err_code", 1);
                        bundle2.putStringArrayList("key_work_err_media_ids", arrayListB2);
                        eVar.a(new oh5.l(2, bundle2));
                    } else {
                        eVar.a(new oh5.l(1, new Bundle()));
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("findWaitJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
            SnsMethodCalculate.markEndTimeMs("access$findWaitJob", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
        }
        String str2 = str;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1$1");
        return f0Var;
    }
}
