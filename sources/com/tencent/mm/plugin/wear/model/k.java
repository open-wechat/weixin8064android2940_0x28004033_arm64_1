package com.tencent.mm.plugin.wear.model;

import ht4.x0;
import ht4.y0;

/* loaded from: classes10.dex */
public class k implements x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f171402d;

    public k(o oVar) {
        this.f171402d = oVar;
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj != null && (obj instanceof String) && ((String) obj).equals("gh_43f2581f6fd6")) {
            o oVar = this.f171402d;
            if (!oVar.b() && oVar.f171407d) {
                oVar.f171407d = false;
            } else {
                if (!oVar.b() || oVar.f171407d) {
                    return;
                }
                oVar.a();
            }
        }
    }
}
