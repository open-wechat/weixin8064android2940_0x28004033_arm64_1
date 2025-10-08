package com.tencent.mm.plugin.finder.playlist;

import java.util.Map;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class h0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f115414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ss0 f115415b;

    public h0(m0 m0Var, ss0 ss0Var) {
        this.f115414a = m0Var;
        this.f115415b = ss0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        m0 m0Var = this.f115414a;
        Map mapR = m0.r(m0Var, null, 1, null);
        if (mapR == null) {
            return null;
        }
        ss0 ss0Var = this.f115415b;
        mapR.put("collection_type", ss0Var != null ? Integer.valueOf(ss0Var.getInteger(9)) : null);
        mapR.put("feed_id", ah0.v.t(m0Var.f115441d.h().f115389a));
        return mapR;
    }
}
