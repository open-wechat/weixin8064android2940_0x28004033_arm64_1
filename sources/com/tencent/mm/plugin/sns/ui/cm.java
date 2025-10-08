package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class cm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.q1 f158314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f158315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f158316f;

    public cm(SnsOnlineVideoActivity snsOnlineVideoActivity, wq4.q1 q1Var, TimeLineObject timeLineObject) {
        this.f158316f = snsOnlineVideoActivity;
        this.f158314d = q1Var;
        this.f158315e = timeLineObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$9");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wq4.q1 q1Var = this.f158314d;
        if (q1Var.f407899m == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$9");
            return;
        }
        int i17 = SnsOnlineVideoActivity.f157536t1;
        SnsMethodCalculate.markStartTimeMs("access$2402", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f158316f;
        snsOnlineVideoActivity.G = true;
        SnsMethodCalculate.markEndTimeMs("access$2402", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String strDa = ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).da(q1Var.f407899m.f404578d, false);
        TimeLineObject timeLineObject = this.f158315e;
        if (SnsInfo.isPhotoType(timeLineObject.ContentObj.f408747e)) {
            i16 = 2;
        } else {
            int i18 = timeLineObject.ContentObj.f408747e;
            i16 = i18 == 3 ? 5 : i18 == 15 ? 38 : 0;
        }
        if (mx3.z0.z(timeLineObject, snsOnlineVideoActivity, 11, false)) {
            qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            SnsOnlineVideoActivity snsOnlineVideoActivity2 = this.f158316f;
            wq4.m1 m1Var = q1Var.f407899m;
            ((com.tencent.mm.app.f7) q1VarAa).ma(snsOnlineVideoActivity2, m1Var.f404578d, strDa, timeLineObject.UserName, i16, 19, 9, m1Var.f404579e, 0L, timeLineObject.Id);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$9");
            return;
        }
        int i19 = q1Var.f407893d;
        if (i19 == 4) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", q1Var.f407894e);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent, snsOnlineVideoActivity);
            qo4.q1 q1VarAa2 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            SnsOnlineVideoActivity snsOnlineVideoActivity3 = this.f158316f;
            wq4.m1 m1Var2 = q1Var.f407899m;
            ((com.tencent.mm.app.f7) q1VarAa2).ma(snsOnlineVideoActivity3, m1Var2.f404578d, strDa, timeLineObject.UserName, i16, 19, 1, m1Var2.f404579e, 0L, timeLineObject.Id);
        } else if (i19 != 5) {
            if (i19 == 6) {
                int iB = h7.b(snsOnlineVideoActivity, q1Var);
                if (iB == 1) {
                    GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
                    dl.je jeVar = gameCenterOperationEvent.f51702g;
                    jeVar.f213271b = snsOnlineVideoActivity;
                    jeVar.f213270a = 2;
                    wq4.m1 m1Var3 = q1Var.f407899m;
                    jeVar.f213272c = m1Var3.f404578d;
                    jeVar.f213273d = m1Var3.f404581g;
                    jeVar.f213274e = m1Var3.f404580f;
                    jeVar.f213275f = 3;
                    gameCenterOperationEvent.e();
                    qo4.q1 q1VarAa3 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
                    SnsOnlineVideoActivity snsOnlineVideoActivity4 = this.f158316f;
                    wq4.m1 m1Var4 = q1Var.f407899m;
                    ((com.tencent.mm.app.f7) q1VarAa3).ma(snsOnlineVideoActivity4, m1Var4.f404578d, strDa, timeLineObject.UserName, i16, 19, 6, m1Var4.f404579e, 0L, timeLineObject.Id);
                } else if (iB == 2) {
                    GameCenterOperationEvent gameCenterOperationEvent2 = new GameCenterOperationEvent();
                    dl.je jeVar2 = gameCenterOperationEvent2.f51702g;
                    jeVar2.f213271b = snsOnlineVideoActivity;
                    jeVar2.f213270a = 1;
                    wq4.m1 m1Var5 = q1Var.f407899m;
                    jeVar2.f213272c = m1Var5.f404578d;
                    jeVar2.f213273d = m1Var5.f404581g;
                    jeVar2.f213274e = m1Var5.f404580f;
                    jeVar2.f213275f = 3;
                    gameCenterOperationEvent2.e();
                    qo4.q1 q1VarAa4 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
                    SnsOnlineVideoActivity snsOnlineVideoActivity5 = this.f158316f;
                    wq4.m1 m1Var6 = q1Var.f407899m;
                    ((com.tencent.mm.app.f7) q1VarAa4).ma(snsOnlineVideoActivity5, m1Var6.f404578d, strDa, timeLineObject.UserName, i16, 19, 3, m1Var6.f404579e, 0L, timeLineObject.Id);
                }
            }
        } else if (q1Var.f407895f == 1) {
            GameCenterOperationEvent gameCenterOperationEvent3 = new GameCenterOperationEvent();
            dl.je jeVar3 = gameCenterOperationEvent3.f51702g;
            jeVar3.f213270a = 2;
            jeVar3.f213275f = 3;
            jeVar3.f213272c = q1Var.f407899m.f404578d;
            jeVar3.f213271b = snsOnlineVideoActivity;
            gameCenterOperationEvent3.e();
            qo4.q1 q1VarAa5 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            SnsOnlineVideoActivity snsOnlineVideoActivity6 = this.f158316f;
            wq4.m1 m1Var7 = q1Var.f407899m;
            ((com.tencent.mm.app.f7) q1VarAa5).ma(snsOnlineVideoActivity6, m1Var7.f404578d, strDa, timeLineObject.UserName, i16, 19, 6, m1Var7.f404579e, 0L, timeLineObject.Id);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$9");
    }
}
