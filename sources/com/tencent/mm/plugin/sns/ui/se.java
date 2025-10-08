package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class se implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.q1 f160563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f160564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f160565f;

    public se(SnsBrowseUI snsBrowseUI, wq4.q1 q1Var, TimeLineObject timeLineObject) {
        this.f160565f = snsBrowseUI;
        this.f160563d = q1Var;
        this.f160564e = timeLineObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsBrowseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wq4.q1 q1Var = this.f160563d;
        if (q1Var.f407899m == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsBrowseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$3");
            return;
        }
        String strDa = ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).da(q1Var.f407899m.f404578d, false);
        TimeLineObject timeLineObject = this.f160564e;
        if (SnsInfo.isPhotoType(timeLineObject.ContentObj.f408747e)) {
            i16 = 2;
        } else {
            int i17 = timeLineObject.ContentObj.f408747e;
            i16 = i17 == 3 ? 5 : i17 == 15 ? 4 : 0;
        }
        SnsBrowseUI snsBrowseUI = this.f160565f;
        if (mx3.z0.z(timeLineObject, snsBrowseUI, 11, false)) {
            qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            SnsBrowseUI snsBrowseUI2 = this.f160565f;
            wq4.m1 m1Var = q1Var.f407899m;
            ((com.tencent.mm.app.f7) q1VarAa).ma(snsBrowseUI2, m1Var.f404578d, strDa, timeLineObject.UserName, i16, 18, 9, m1Var.f404579e, 0L, timeLineObject.Id);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsBrowseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$3");
            return;
        }
        int i18 = q1Var.f407893d;
        if (i18 == 4) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", q1Var.f407894e);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent, snsBrowseUI);
            qo4.q1 q1VarAa2 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            SnsBrowseUI snsBrowseUI3 = this.f160565f;
            wq4.m1 m1Var2 = q1Var.f407899m;
            ((com.tencent.mm.app.f7) q1VarAa2).ma(snsBrowseUI3, m1Var2.f404578d, strDa, timeLineObject.UserName, i16, 18, 1, m1Var2.f404579e, 0L, timeLineObject.Id);
        } else if (i18 != 5) {
            if (i18 == 6) {
                int iB = h7.b(snsBrowseUI, q1Var);
                if (iB == 1) {
                    GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
                    dl.je jeVar = gameCenterOperationEvent.f51702g;
                    jeVar.f213271b = snsBrowseUI;
                    jeVar.f213270a = 2;
                    wq4.m1 m1Var3 = q1Var.f407899m;
                    jeVar.f213272c = m1Var3.f404578d;
                    jeVar.f213273d = m1Var3.f404581g;
                    jeVar.f213274e = m1Var3.f404580f;
                    jeVar.f213275f = 3;
                    gameCenterOperationEvent.e();
                    qo4.q1 q1VarAa3 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
                    SnsBrowseUI snsBrowseUI4 = this.f160565f;
                    wq4.m1 m1Var4 = q1Var.f407899m;
                    ((com.tencent.mm.app.f7) q1VarAa3).ma(snsBrowseUI4, m1Var4.f404578d, strDa, timeLineObject.UserName, i16, 18, 6, m1Var4.f404579e, 0L, timeLineObject.Id);
                } else if (iB == 2) {
                    GameCenterOperationEvent gameCenterOperationEvent2 = new GameCenterOperationEvent();
                    dl.je jeVar2 = gameCenterOperationEvent2.f51702g;
                    jeVar2.f213271b = snsBrowseUI;
                    jeVar2.f213270a = 1;
                    wq4.m1 m1Var5 = q1Var.f407899m;
                    jeVar2.f213272c = m1Var5.f404578d;
                    jeVar2.f213273d = m1Var5.f404581g;
                    jeVar2.f213274e = m1Var5.f404580f;
                    jeVar2.f213275f = 3;
                    gameCenterOperationEvent2.e();
                    qo4.q1 q1VarAa4 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
                    SnsBrowseUI snsBrowseUI5 = this.f160565f;
                    wq4.m1 m1Var6 = q1Var.f407899m;
                    ((com.tencent.mm.app.f7) q1VarAa4).ma(snsBrowseUI5, m1Var6.f404578d, strDa, timeLineObject.UserName, i16, 18, 3, m1Var6.f404579e, 0L, timeLineObject.Id);
                }
            }
        } else if (q1Var.f407895f == 1) {
            GameCenterOperationEvent gameCenterOperationEvent3 = new GameCenterOperationEvent();
            dl.je jeVar3 = gameCenterOperationEvent3.f51702g;
            jeVar3.f213270a = 2;
            jeVar3.f213275f = 3;
            jeVar3.f213272c = q1Var.f407899m.f404578d;
            jeVar3.f213271b = snsBrowseUI;
            gameCenterOperationEvent3.e();
            qo4.q1 q1VarAa5 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            SnsBrowseUI snsBrowseUI6 = this.f160565f;
            wq4.m1 m1Var7 = q1Var.f407899m;
            ((com.tencent.mm.app.f7) q1VarAa5).ma(snsBrowseUI6, m1Var7.f404578d, strDa, timeLineObject.UserName, i16, 18, 6, m1Var7.f404579e, 0L, timeLineObject.Id);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsBrowseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$3");
    }
}
