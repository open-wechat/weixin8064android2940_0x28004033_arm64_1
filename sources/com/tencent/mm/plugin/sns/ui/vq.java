package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class vq implements y55.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160839a;

    public vq(SnsTimeLineUI snsTimeLineUI) {
        this.f160839a = snsTimeLineUI;
    }

    @Override // y55.e
    public void a(Object obj) {
        String str;
        String str2;
        Iterator it;
        String str3;
        String str4;
        String str5;
        long j16;
        AdSnsInfo adSnsInfoX0;
        List list;
        String str6 = "resolved";
        SnsMethodCalculate.markStartTimeMs("resolved", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$36");
        c14.i iVar = (c14.i) obj;
        SnsMethodCalculate.markStartTimeMs("resolved", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$36");
        if (iVar == null) {
            SnsMethodCalculate.markEndTimeMs("resolved", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$36");
        } else {
            int i16 = iVar.f19063b;
            SnsTimeLineUI snsTimeLineUI = this.f160839a;
            if (i16 > 0 || (((list = iVar.f19064c) != null && ((ArrayList) list).size() > 0) || (SnsTimeLineUI.e7(snsTimeLineUI).f157766p != null && SnsTimeLineUI.e7(snsTimeLineUI).f157766p.l()))) {
                SnsTimeLineUI.b7(snsTimeLineUI).setVisibility(0);
            } else {
                SnsTimeLineUI.b7(snsTimeLineUI).setVisibility(8);
            }
            String str7 = "MicroMsg.SnsTimeLineUI";
            String str8 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI";
            if (iVar.f19063b <= 0 || snsTimeLineUI.f157697m2 != 0) {
                View viewFindViewById = SnsTimeLineUI.b7(snsTimeLineUI).findViewById(R.id.n_m);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$36", "resolved", "(Lcom/tencent/mm/plugin/sns/vending/TimelineIndex$TimelineNotifyListStruct;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$36", "resolved", "(Lcom/tencent/mm/plugin/sns/vending/TimelineIndex$TimelineNotifyListStruct;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markStartTimeMs("setNotify", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                if (snsTimeLineUI.findViewById(R.id.n_t) == null) {
                    SnsMethodCalculate.markEndTimeMs("setNotify", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                } else {
                    TextView textView = (TextView) snsTimeLineUI.findViewById(R.id.n_t);
                    Resources resources = snsTimeLineUI.getResources();
                    int i17 = iVar.f19063b;
                    textView.setText(resources.getQuantityString(R.plurals.f45666a4, i17, Integer.valueOf(i17)));
                    ImageView imageView = (ImageView) snsTimeLineUI.findViewById(R.id.n_o);
                    try {
                        j16 = iVar.f19065d;
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineUI", "trySetAdBossCommentAvater exp=" + e16.toString(), null);
                    }
                    boolean zL = (j16 == 0 || (adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(j16)) == null) ? false : com.tencent.mm.plugin.sns.ui.widget.q2.l(imageView, adSnsInfoX0.convertToSnsInfo(), iVar.f19062a);
                    if (!zL) {
                        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, iVar.f19062a);
                    }
                    SnsMethodCalculate.markEndTimeMs("setNotify", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                }
                SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                View viewFindViewById2 = SnsTimeLineUI.b7(snsTimeLineUI).findViewById(R.id.n_m);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$36", "resolved", "(Lcom/tencent/mm/plugin/sns/vending/TimelineIndex$TimelineNotifyListStruct;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$36", "resolved", "(Lcom/tencent/mm/plugin/sns/vending/TimelineIndex$TimelineNotifyListStruct;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            List list2 = iVar.f19064c;
            if (list2 == null || ((ArrayList) list2).size() <= 0) {
                str = "resolved";
                str2 = "MicroMsg.SnsTimeLineUI";
                SnsTimeLineUI.c7(snsTimeLineUI).setVisibility(8);
            } else {
                SnsTimeLineUI.c7(snsTimeLineUI).setVisibility(0);
                SnsTimeLineUI.c7(snsTimeLineUI).removeAllViews();
                Iterator it5 = ((ArrayList) iVar.f19064c).iterator();
                while (it5.hasNext()) {
                    long jLongValue = ((Long) it5.next()).longValue();
                    SnsMethodCalculate.markStartTimeMs("access$4500", str8);
                    SnsMethodCalculate.markStartTimeMs("notifyMediaContentCollapse", str8);
                    SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(jLongValue);
                    if (snsInfoE1 == null) {
                        SnsMethodCalculate.markEndTimeMs("notifyMediaContentCollapse", str8);
                        it = it5;
                        str3 = str6;
                        str4 = str7;
                        str5 = str8;
                    } else {
                        TimeLineObject timeLine = snsInfoE1.getTimeLine();
                        it = it5;
                        str3 = str6;
                        str4 = str7;
                        str5 = str8;
                        snsTimeLineUI.runOnUiThread(new ns(snsTimeLineUI, LayoutInflater.from(snsTimeLineUI), timeLine, snsInfoE1, jLongValue));
                        SnsMethodCalculate.markEndTimeMs("notifyMediaContentCollapse", str5);
                    }
                    SnsMethodCalculate.markEndTimeMs("access$4500", str5);
                    it5 = it;
                    str8 = str5;
                    str7 = str4;
                    str6 = str3;
                }
                str = str6;
                str2 = str7;
            }
            if (SnsTimeLineUI.M6(snsTimeLineUI) != null && SnsTimeLineUI.d7(snsTimeLineUI).hasDrawed()) {
                SnsTimeLineUI.M6(snsTimeLineUI).a2("");
                com.tencent.mm.sdk.platformtools.m2.j(str2, "has not show view, pass", null);
            }
            str6 = str;
            SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$36");
        }
        SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$36");
    }
}
