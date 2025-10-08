package com.tencent.mm.plugin.websearch;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import q90.b5;
import r90.t4;
import wq4.q84;

/* loaded from: classes4.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f171549d;

    public j0(r0 r0Var, TimeLineObject timeLineObject) {
        this.f171549d = timeLineObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        t4 t4Var = (t4) bv4.n0.c(t4.class);
        Context context = a3.f181960a;
        ((b5) t4Var).getClass();
        SnsMethodCalculate.markStartTimeMs("exportVideoPlay", "com.tencent.mm.feature.sns.SnsUtilService");
        SnsMethodCalculate.markStartTimeMs("exportVideoPlay", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        t4 t4Var2 = (t4) bv4.n0.c(t4.class);
        TimeLineObject timeLineObject = this.f171549d;
        String strDa = ((b5) t4Var2).da(timeLineObject.Id);
        SnsInfo snsInfoJ1 = l4.ic().J1(strDa);
        if (snsInfoJ1 == null) {
            m2.j("MicroMsg.TimelineClickListener", "onsight click but info is null localid %s", strDa);
            SnsMethodCalculate.markEndTimeMs("exportVideoPlay", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        } else {
            LinkedList linkedList = timeLineObject.ContentObj.f408750h;
            if (linkedList == null || linkedList.size() == 0) {
                m2.e("MicroMsg.TimelineClickListener", "the obj.ContentObj.MediaObjList is null", null);
                SnsMethodCalculate.markEndTimeMs("exportVideoPlay", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            } else {
                q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
                tv0.w.c(717);
                pw3.x0.V(snsInfoJ1);
                snsInfoJ1.isAd();
                snsInfoJ1.getUxinfo();
                String str3 = q84Var.f408099d;
                tv0.w wVarC = tv0.w.c(745);
                pw3.x0.V(snsInfoJ1);
                snsInfoJ1.isAd();
                String strD = f6.d(l4.ga(), q84Var.f408099d);
                String strT = pw3.x0.T(q84Var);
                if (w6.k(strD + strT)) {
                    str = strD + strT;
                    str2 = strD + pw3.x0.W(q84Var);
                } else {
                    str = "";
                    str2 = "";
                }
                if (w6.k(strD + pw3.x0.a0(q84Var))) {
                    str = strD + pw3.x0.a0(q84Var);
                    str2 = strD + pw3.x0.c0(q84Var);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11444, 3);
                m2.j("MicroMsg.TimelineClickListener", "it not ad video, use online video activity to play.", null);
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.putExtra("intent_videopath", str);
                intent.putExtra("intent_thumbpath", str2);
                intent.putExtra("intent_localid", strDa);
                intent.putExtra("intent_isad", false);
                intent.putExtra("intent_from_scene", 1);
                intent.putExtra("sns_video_scene", 5);
                uy3.l lVar = uy3.l.f376931a;
                wq4.m1 m1Var = timeLineObject.actionInfo.f407899m;
                intent.putExtra("intent_third_sdk_msg", lVar.b(m1Var.f404578d, m1Var.f404580f));
                intent.putExtra("intent_publish_id", pw3.x0.s0(snsInfoJ1.field_snsId));
                intent.putExtra("intent_bottom_height", nk.c(context));
                SnsTimelineVideoView snsTimelineVideoViewB = n04.e0.d().b(timeLineObject.Id);
                if (snsTimelineVideoViewB != null && snsTimelineVideoViewB.t()) {
                    intent.putExtra("intent_fromplayingvideo", true);
                    intent.putExtra("intent_fromplayingvideo_tlobjid", timeLineObject.Id);
                    intent.putExtra("intent_session_id", snsTimelineVideoViewB.getSessionId());
                    intent.putExtra("intent_session_timestamp", snsTimelineVideoViewB.getSessionTimestamp());
                }
                wVarC.g(intent);
                if (!fz3.d.f234378a.c(timeLineObject) || snsInfoJ1.isAd()) {
                    intent.setClass(context, SnsOnlineVideoActivity.class);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener", "exportVideoPlay", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener", "exportVideoPlay", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    SnsFlexibleVideoActivity.f158575e.a(context, intent);
                }
                com.tencent.mm.plugin.sns.ui.listener.i.R(context, snsInfoJ1.getTimeLine());
                SnsMethodCalculate.markEndTimeMs("exportVideoPlay", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
            }
        }
        SnsMethodCalculate.markEndTimeMs("exportVideoPlay", "com.tencent.mm.feature.sns.SnsUtilService");
    }
}
