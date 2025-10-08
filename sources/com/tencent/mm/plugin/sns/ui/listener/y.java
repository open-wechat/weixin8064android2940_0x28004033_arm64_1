package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.h7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dl.je;
import java.util.ArrayList;
import vr.v1;
import wq4.m1;
import wq4.q1;

/* loaded from: classes4.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159858d;

    public y(i iVar) {
        this.f159858d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$21");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TimeLineObject timeLine = l4.ic().J1((String) view.getTag()).getTimeLine();
        q1 q1Var = timeLine.actionInfo;
        if (q1Var.f407899m == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$21");
            return;
        }
        String strDa = ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).da(q1Var.f407899m.f404578d, false);
        if (SnsInfo.isPhotoType(timeLine.ContentObj.f408747e)) {
            i16 = 2;
        } else {
            int i17 = timeLine.ContentObj.f408747e;
            i16 = i17 == 3 ? 5 : i17 == 15 ? 38 : 0;
        }
        i iVar = this.f159858d;
        if (mx3.z0.z(timeLine, i.s(iVar), 11, false)) {
            qo4.q1 q1VarAa = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
            Activity activityS = i.s(iVar);
            m1 m1Var = q1Var.f407899m;
            ((f7) q1VarAa).ma(activityS, m1Var.f404578d, strDa, timeLine.UserName, i16, 11, 9, m1Var.f404579e, 0L, timeLine.Id);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$21");
            return;
        }
        int i18 = q1Var.f407893d;
        if (i18 == 4) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", q1Var.f407894e);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, i.s(iVar));
            qo4.q1 q1VarAa2 = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
            Activity activityS2 = i.s(iVar);
            m1 m1Var2 = q1Var.f407899m;
            ((f7) q1VarAa2).ma(activityS2, m1Var2.f404578d, strDa, timeLine.UserName, i16, 11, 1, m1Var2.f404579e, 0L, timeLine.Id);
        } else if (i18 != 5) {
            if (i18 == 6) {
                int iB = h7.b(i.s(iVar), q1Var);
                if (iB == 1) {
                    GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
                    Activity activityS3 = i.s(iVar);
                    je jeVar = gameCenterOperationEvent.f51702g;
                    jeVar.f213271b = activityS3;
                    jeVar.f213270a = 2;
                    m1 m1Var3 = q1Var.f407899m;
                    jeVar.f213272c = m1Var3.f404578d;
                    jeVar.f213273d = m1Var3.f404581g;
                    jeVar.f213274e = m1Var3.f404580f;
                    jeVar.f213275f = 3;
                    gameCenterOperationEvent.e();
                    qo4.q1 q1VarAa3 = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
                    Activity activityS4 = i.s(iVar);
                    m1 m1Var4 = q1Var.f407899m;
                    ((f7) q1VarAa3).ma(activityS4, m1Var4.f404578d, strDa, timeLine.UserName, i16, 11, 6, m1Var4.f404579e, 0L, timeLine.Id);
                } else if (iB == 2) {
                    GameCenterOperationEvent gameCenterOperationEvent2 = new GameCenterOperationEvent();
                    Activity activityS5 = i.s(iVar);
                    je jeVar2 = gameCenterOperationEvent2.f51702g;
                    jeVar2.f213271b = activityS5;
                    jeVar2.f213270a = 1;
                    m1 m1Var5 = q1Var.f407899m;
                    jeVar2.f213272c = m1Var5.f404578d;
                    jeVar2.f213273d = m1Var5.f404581g;
                    jeVar2.f213274e = m1Var5.f404580f;
                    jeVar2.f213275f = 3;
                    gameCenterOperationEvent2.e();
                    qo4.q1 q1VarAa4 = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
                    Activity activityS6 = i.s(iVar);
                    m1 m1Var6 = q1Var.f407899m;
                    ((f7) q1VarAa4).ma(activityS6, m1Var6.f404578d, strDa, timeLine.UserName, i16, 11, 3, m1Var6.f404579e, 0L, timeLine.Id);
                }
            }
        } else if (q1Var.f407895f == 1) {
            GameCenterOperationEvent gameCenterOperationEvent3 = new GameCenterOperationEvent();
            je jeVar3 = gameCenterOperationEvent3.f51702g;
            jeVar3.f213270a = 2;
            jeVar3.f213275f = 3;
            jeVar3.f213272c = q1Var.f407899m.f404578d;
            jeVar3.f213271b = i.s(iVar);
            gameCenterOperationEvent3.e();
            qo4.q1 q1VarAa5 = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
            Activity activityS7 = i.s(iVar);
            m1 m1Var7 = q1Var.f407899m;
            ((f7) q1VarAa5).ma(activityS7, m1Var7.f404578d, strDa, timeLine.UserName, i16, 11, 6, m1Var7.f404579e, 0L, timeLine.Id);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$21");
    }
}
