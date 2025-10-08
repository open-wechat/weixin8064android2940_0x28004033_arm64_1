package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.HashMap;
import java.util.Map;
import wq4.jp1;
import wq4.qu1;

/* loaded from: classes9.dex */
public final class e2 implements s00.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f162700a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f162701b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f162702c;

    public e2(o2 o2Var, HashMap map, HashMap map2) {
        this.f162700a = o2Var;
        this.f162701b = map;
        this.f162702c = map2;
    }

    public void a(Map map, int i16) {
        a2 a2Var;
        byte[] byteArray;
        FinderObject finderObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(map, "map");
        o2 o2Var = this.f162700a;
        if (i16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "new interval:" + i16, null);
            o2Var.f162768r = i16;
        }
        boolean z16 = false;
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).intValue() == 2) {
                qu1 qu1Var = (qu1) this.f162701b.get(entry.getKey());
                if (qu1Var != null && (finderObject = (FinderObject) qu1Var.getCustom(7)) != null && (liveInfo = finderObject.getLiveInfo()) != null) {
                    liveInfo.set(2, 2);
                }
                MultiTaskInfo multiTaskInfo = (MultiTaskInfo) this.f162702c.get(entry.getKey());
                if (multiTaskInfo != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "live end: " + multiTaskInfo.E0().getString(0), null);
                    if (qu1Var == null || (byteArray = qu1Var.toByteArray()) == null) {
                        byteArray = multiTaskInfo.field_data;
                    }
                    multiTaskInfo.field_data = byteArray;
                    ((x34.e0) ((x34.s) bv4.n0.c(x34.s.class))).ya(multiTaskInfo.field_id, true, 2);
                    z16 = true;
                }
            }
        }
        if (!z16 || (a2Var = o2Var.f162751a) == null) {
            return;
        }
        TaskBarView taskBarView = (TaskBarView) a2Var;
        taskBarView.post(new p1(taskBarView));
    }
}
