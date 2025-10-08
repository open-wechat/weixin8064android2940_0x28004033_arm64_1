package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Message;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ja0 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f107065d;

    public ja0(za0 za0Var) {
        this.f107065d = za0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        za0 za0Var = this.f107065d;
        if (i16 == za0Var.K) {
            za0Var.H1(8);
            za0Var.t1();
        } else {
            if (i16 == za0Var.f109244J) {
                boolean zB1 = za0Var.B1();
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "has been look for one min ,isFollow" + zB1, null);
                za0Var.F1(zB1, "#3", Boolean.FALSE, Boolean.TRUE);
            } else if (i16 == za0Var.L) {
                Long lValueOf = Long.valueOf(((zd2.x0) za0Var.P0(zd2.x0.class)).f444317q.getLong(0));
                Long l16 = lValueOf.longValue() != 0 ? lValueOf : null;
                if (l16 != null) {
                    qb2.rc.f334874a.a(za0Var.f109245p, l16.longValue(), qb2.qc.f334834h, true);
                }
            }
        }
        return true;
    }
}
