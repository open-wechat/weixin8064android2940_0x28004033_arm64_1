package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public class d5 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174945f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f174946g;

    public d5(y0 y0Var, gj4.y2 y2Var, String str, int i16) {
        this.f174946g = y0Var;
        this.f174943d = y2Var;
        this.f174944e = str;
        this.f174945f = i16;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        boolean z16 = obj instanceof e80.g1;
        gj4.y2 y2Var = this.f174943d;
        y0 y0Var = this.f174946g;
        if (z16) {
            e80.g1 g1Var = (e80.g1) obj;
            if (g1Var.f219659b == -1 && g1Var.f219660c == 0) {
                String str = g1Var.a().f219648b;
                if (str == null || str.equals("")) {
                    y0Var.j5(y2Var, "doOpenCamera:fail", null);
                    return;
                }
                try {
                    boolean zEquals = "imageSearch".equals(this.f174944e);
                    int i16 = this.f174945f;
                    if (zEquals) {
                        HashMap map = new HashMap();
                        map.put("imgPath", str);
                        map.put("searchScene", Integer.valueOf(i16));
                        ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).da(y0Var.f175432d, 11, 6, map);
                        y0Var.j5(y2Var, "doOpenCamera:success", null);
                        return;
                    }
                    mh4.c1 c1Var = new mh4.c1();
                    c1Var.f305043b = y0Var.f175432d;
                    c1Var.f305048g = str;
                    c1Var.f305050i = i16;
                    c1Var.f305045d = 17;
                    ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ma(c1Var);
                    y0Var.j5(y2Var, "doOpenCamera:success", null);
                    return;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenCamera fail, ex = ", e16);
                    y0Var.j5(y2Var, "doOpenCamera:fail", null);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenCamera fail 2", null);
        y0Var.j5(y2Var, "doOpenCamera:fail", null);
    }
}
