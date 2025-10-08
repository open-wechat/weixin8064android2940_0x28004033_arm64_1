package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.jp1;
import wq4.mx3;
import wq4.qu1;
import wq4.zg0;

/* loaded from: classes9.dex */
public final class n8 implements y34.j {
    @Override // y34.j
    public void I5(Context context, MultiTaskInfo multiTaskInfo) {
        String string;
        String nickname;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        if (rg0.j1.a()) {
            qu1 qu1Var = new qu1();
            try {
                qu1Var.parseFrom(multiTaskInfo.field_data);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveMultiTaskHelper", "MegaVideoFloatBallInfo parse fail", th6);
            }
            qu1Var.set(0, multiTaskInfo.field_id);
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.o.f(qu1Var.getList(9), "getAllHistoryFinderObjectList(...)");
            if (!r4.isEmpty()) {
                arrayList.addAll(qu1Var.getList(9));
            } else {
                FinderObject finderObject = (FinderObject) qu1Var.getCustom(7);
                if (finderObject == null) {
                    finderObject = new FinderObject();
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveMultiTaskHelper", "data.finderObject null", null);
                    finderObject.setObjectNonceId(qu1Var.getString(2));
                    finderObject.setId(qu1Var.getLong(3));
                }
                arrayList.add(finderObject);
            }
            int iB = qu1Var.getList(9).size() > 0 ? a4.a.b(qu1Var.getInteger(8), 0, qu1Var.getList(9).size() - 1) : 0;
            FinderObject finderObject2 = (FinderObject) qu1Var.getCustom(7);
            int integer = (finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? 0 : liveInfo.getInteger(1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            FinderObject finderObject3 = (FinderObject) qu1Var.getCustom(7);
            long id6 = finderObject3 != null ? finderObject3.getId() : qu1Var.getLong(3);
            long j16 = qu1Var.getLong(1);
            FinderObject finderObject4 = (FinderObject) qu1Var.getCustom(7);
            if (finderObject4 == null || (string = finderObject4.getUsername()) == null) {
                string = qu1Var.getString(4);
            }
            yc2.u1 u1Var = yc2.u1.f434591n;
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.Le(qaVar, id6, j16, string, qu1Var.getInteger(8), integer, u1Var, "temp_15", null, 0, (FinderObject) qu1Var.getCustom(7), 384, null);
            Intent intent = new Intent();
            intent.putExtra("KEY_MULTI_TASK_INFO", qu1Var.toByteArray());
            zg0 zg0Var = new zg0();
            String str = "";
            zg0Var.set(0, "");
            zg0Var.set(1, "");
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, 1010);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            mx3 mx3Var = new mx3();
            FinderObject finderObject5 = (FinderObject) qu1Var.getCustom(7);
            if (finderObject5 != null && (nickname = finderObject5.getNickname()) != null) {
                str = nickname;
            }
            mx3Var.set(2, str);
            zg0Var.set(6, mx3Var);
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((v52.f1) e0Var).ma(context2, intent, arrayList, iB, zg0Var, null);
        }
    }

    @Override // y34.j
    public void b0(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        rg0.j1.a();
    }

    @Override // y34.j
    public void h0(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        rg0.j1.a();
    }
}
