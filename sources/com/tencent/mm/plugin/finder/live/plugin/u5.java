package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.hk1;
import wq4.xx2;
import wq4.yx2;

/* loaded from: classes3.dex */
public final class u5 implements aa0.w {

    /* renamed from: a */
    public final /* synthetic */ v5 f108495a;

    public u5(v5 v5Var) {
        this.f108495a = v5Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // aa0.w
    public void a(String action, JSONObject params) {
        LinkedList list;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(params, "params");
        v5 v5Var = this.f108495a;
        com.tencent.mm.sdk.platformtools.m2.j(v5Var.f108639q, "finderLiveCallback action:".concat(action), null);
        switch (action.hashCode()) {
            case -1556964046:
                if (action.equals("beforeLiveToastAction")) {
                    ah0.v.V(new t5(params, v5Var));
                    break;
                }
                break;
            case -1031113918:
                if (action.equals("dynamicCardFirstFrameAction")) {
                    String strOptString = params.optString("frameSetName");
                    String str = v5Var.f108639q;
                    hk1 hk1Var = v5Var.f108640r.f112997j;
                    yx2 yx2Var = hk1Var != null ? (yx2) hk1Var.getCustom(0) : null;
                    if (yx2Var != null && (list = yx2Var.getList(0)) != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (wk5.i0.o(((xx2) it.next()).getString(3), strOptString, false, 2, null)) {
                                com.tencent.mm.sdk.platformtools.m2.j(v5Var.f108639q, "frameFirstRender frameSetName:" + strOptString + " hideLoading!", null);
                                com.tencent.mm.plugin.finder.live.widget.r4 r4Var = v5Var.f108640r;
                                r4Var.getClass();
                                ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.g4(r4Var));
                            }
                        }
                        break;
                    }
                }
                break;
            case -69720490:
                if (action.equals("dynamicCardServerLost")) {
                    ah0.v.V(new s5(v5Var));
                    break;
                }
                break;
            case 125053251:
                if (action.equals("closePlayTogetherActionSheet")) {
                    ah0.v.V(new r5(v5Var, params));
                    break;
                }
                break;
        }
    }
}
