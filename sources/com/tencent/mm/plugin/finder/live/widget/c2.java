package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f2 f111389d;

    /* renamed from: e */
    public final /* synthetic */ zo1 f111390e;

    public c2(f2 f2Var, zo1 zo1Var) {
        this.f111389d = f2Var;
        this.f111390e = zo1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setFollowState$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f2 f2Var = this.f111389d;
        f2Var.getClass();
        zo1 infoItem = this.f111390e;
        kotlin.jvm.internal.o.g(infoItem, "infoItem");
        b32.s1 s1Var = new b32.s1();
        s1Var.field_nickname = String.valueOf(infoItem.getString(1));
        s1Var.field_username = String.valueOf(infoItem.getString(0));
        int integer = infoItem.getInteger(5);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = f2Var.f111742b;
        if (integer == 2) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Wc(yc2.x1.f434683g, true);
            md2.k4.f304092a.S(f2Var.f111741a, iVar.S0(), s1Var.O0(), true, 5, new v1(f2Var));
        } else {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Wc(yc2.x1.f434683g, false);
            boolean zF = j42.r.f(s1Var);
            String strO0 = s1Var.O0();
            Context context = f2Var.f111741a;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            long j16 = ((zd2.x0) iVar.P0(zd2.x0.class)).f444313m;
            qb2.dd ddVarV0 = iVar.V0();
            dz0.pa.O8(paVar, al2VarJ3, strO0, 1, j16, zF, null, ddVarV0 != null ? ((qb2.e4) ddVarV0).H(((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0)) : null, 10, 11, null, null, 1568, null);
        }
        boolean zA = j42.r.a(s1Var);
        com.tencent.mm.sdk.platformtools.m2.j(f2Var.f111743c, "followBtn click, nickName:" + s1Var.G0() + ", isBlock" + zA, null);
        if (zA) {
            za0 za0Var = iVar instanceof za0 ? (za0) iVar : null;
            if (za0Var != null) {
                za0Var.u1(s1Var.O0());
            }
        }
        FollowUserEvent followUserEvent = new FollowUserEvent();
        String strO02 = s1Var.O0();
        dl.yd ydVar = followUserEvent.f51691g;
        ydVar.f214635a = strO02;
        ydVar.f214636b = 4;
        ydVar.f214637c = true;
        followUserEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAdGuideWidget$setFollowState$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
