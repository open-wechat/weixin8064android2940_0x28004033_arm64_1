package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.hk1;
import wq4.xx2;
import wq4.yx2;

/* loaded from: classes3.dex */
public final class kf0 implements aa0.w {

    /* renamed from: a */
    public final /* synthetic */ lf0 f107170a;

    public kf0(lf0 lf0Var) {
        this.f107170a = lf0Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // aa0.w
    public void a(String action, JSONObject params) {
        LinkedList list;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(params, "params");
        lf0 lf0Var = this.f107170a;
        com.tencent.mm.sdk.platformtools.m2.j(lf0Var.f107318q, "finderLiveCallback action:".concat(action), null);
        switch (action.hashCode()) {
            case -1556964046:
                if (action.equals("beforeLiveToastAction")) {
                    ah0.v.V(new jf0(params, lf0Var));
                    break;
                }
                break;
            case -1031113918:
                if (action.equals("dynamicCardFirstFrameAction")) {
                    String strOptString = params.optString("frameSetName");
                    String str = lf0Var.f107318q;
                    hk1 hk1Var = lf0Var.f107319r.f113609r;
                    yx2 yx2Var = hk1Var != null ? (yx2) hk1Var.getCustom(0) : null;
                    if (yx2Var != null && (list = yx2Var.getList(0)) != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (wk5.i0.o(((xx2) it.next()).getString(3), strOptString, false, 2, null)) {
                                com.tencent.mm.sdk.platformtools.m2.j(lf0Var.f107318q, "frameFirstRender frameSetName:" + strOptString + " hideLoading!", null);
                                com.tencent.mm.plugin.finder.live.widget.x20 x20Var = lf0Var.f107319r;
                                x20Var.getClass();
                                ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.r20(x20Var));
                            }
                        }
                        break;
                    }
                }
                break;
            case -69720490:
                if (action.equals("dynamicCardServerLost")) {
                    ah0.v.V(new if0(lf0Var));
                    break;
                }
                break;
            case 125053251:
                if (action.equals("closePlayTogetherActionSheet")) {
                    ah0.v.V(new hf0(lf0Var, params));
                    break;
                }
                break;
        }
    }
}
