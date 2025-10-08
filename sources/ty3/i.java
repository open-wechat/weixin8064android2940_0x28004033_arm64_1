package ty3;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.h7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import dl.je;
import java.util.ArrayList;
import mx3.z0;
import vr.v1;
import wq4.m1;
import wq4.q1;

/* loaded from: classes4.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f368164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f368165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f368166f;

    public i(q1 q1Var, TimeLineObject timeLineObject, j jVar) {
        this.f368164d = q1Var;
        this.f368165e = timeLineObject;
        this.f368166f = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC$initGameMoreButton$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleGameMoreUIC$initGameMoreButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q1 q1Var = this.f368164d;
        kotlin.jvm.internal.o.d(q1Var);
        if (q1Var.f407899m == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleGameMoreUIC$initGameMoreButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC$initGameMoreButton$1");
            return;
        }
        String strDa = ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).da(q1Var.f407899m.f404578d, false);
        TimeLineObject timeLineObject = this.f368165e;
        if (SnsInfo.isPhotoType(timeLineObject.ContentObj.f408747e)) {
            i16 = 2;
        } else {
            int i17 = timeLineObject.ContentObj.f408747e;
            i16 = i17 == 3 ? 5 : i17 == 15 ? 38 : 0;
        }
        j jVar = this.f368166f;
        if (z0.z(timeLineObject, jVar.getContext(), 11, false)) {
            qo4.q1 q1VarAa = ((ur.d) ((v1) n0.c(v1.class))).aa();
            Activity context = jVar.getContext();
            m1 m1Var = q1Var.f407899m;
            ((f7) q1VarAa).ma(context, m1Var.f404578d, strDa, timeLineObject.UserName, i16, 19, 9, m1Var.f404579e, 0L, timeLineObject.Id);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleGameMoreUIC$initGameMoreButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC$initGameMoreButton$1");
            return;
        }
        int i18 = q1Var.f407893d;
        if (i18 == 4) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", q1Var.f407894e);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intent, jVar.getContext());
            qo4.q1 q1VarAa2 = ((ur.d) ((v1) n0.c(v1.class))).aa();
            Activity context2 = jVar.getContext();
            m1 m1Var2 = q1Var.f407899m;
            ((f7) q1VarAa2).ma(context2, m1Var2.f404578d, strDa, timeLineObject.UserName, i16, 19, 1, m1Var2.f404579e, 0L, timeLineObject.Id);
        } else if (i18 != 5) {
            if (i18 == 6) {
                int iB = h7.b(jVar.getContext(), q1Var);
                if (iB == 1) {
                    GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
                    Activity context3 = jVar.getContext();
                    je jeVar = gameCenterOperationEvent.f51702g;
                    jeVar.f213271b = context3;
                    jeVar.f213270a = 2;
                    m1 m1Var3 = q1Var.f407899m;
                    jeVar.f213272c = m1Var3.f404578d;
                    jeVar.f213273d = m1Var3.f404581g;
                    jeVar.f213274e = m1Var3.f404580f;
                    jeVar.f213275f = 3;
                    gameCenterOperationEvent.e();
                    qo4.q1 q1VarAa3 = ((ur.d) ((v1) n0.c(v1.class))).aa();
                    Activity context4 = jVar.getContext();
                    m1 m1Var4 = q1Var.f407899m;
                    ((f7) q1VarAa3).ma(context4, m1Var4.f404578d, strDa, timeLineObject.UserName, i16, 19, 6, m1Var4.f404579e, 0L, timeLineObject.Id);
                } else if (iB == 2) {
                    GameCenterOperationEvent gameCenterOperationEvent2 = new GameCenterOperationEvent();
                    Activity context5 = jVar.getContext();
                    je jeVar2 = gameCenterOperationEvent2.f51702g;
                    jeVar2.f213271b = context5;
                    jeVar2.f213270a = 1;
                    m1 m1Var5 = q1Var.f407899m;
                    jeVar2.f213272c = m1Var5.f404578d;
                    jeVar2.f213273d = m1Var5.f404581g;
                    jeVar2.f213274e = m1Var5.f404580f;
                    jeVar2.f213275f = 3;
                    gameCenterOperationEvent2.e();
                    qo4.q1 q1VarAa4 = ((ur.d) ((v1) n0.c(v1.class))).aa();
                    Activity context6 = jVar.getContext();
                    m1 m1Var6 = q1Var.f407899m;
                    ((f7) q1VarAa4).ma(context6, m1Var6.f404578d, strDa, timeLineObject.UserName, i16, 19, 3, m1Var6.f404579e, 0L, timeLineObject.Id);
                }
            }
        } else if (q1Var.f407895f == 1) {
            GameCenterOperationEvent gameCenterOperationEvent3 = new GameCenterOperationEvent();
            je jeVar3 = gameCenterOperationEvent3.f51702g;
            jeVar3.f213270a = 2;
            jeVar3.f213275f = 3;
            jeVar3.f213272c = q1Var.f407899m.f404578d;
            jeVar3.f213271b = jVar.getContext();
            gameCenterOperationEvent3.e();
            qo4.q1 q1VarAa5 = ((ur.d) ((v1) n0.c(v1.class))).aa();
            Activity context7 = jVar.getContext();
            m1 m1Var7 = q1Var.f407899m;
            ((f7) q1VarAa5).ma(context7, m1Var7.f404578d, strDa, timeLineObject.UserName, i16, 19, 6, m1Var7.f404579e, 0L, timeLineObject.Id);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleGameMoreUIC$initGameMoreButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC$initGameMoreButton$1");
    }
}
