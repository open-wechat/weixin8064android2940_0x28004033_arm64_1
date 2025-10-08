package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class x0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f148995a = new x0();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66521b == 0 && fVar.f66520a == 0) {
            StringBuilder sb6 = new StringBuilder("upload succ. size:");
            c1 c1Var = c1.f148820a;
            sb6.append(c1Var.d().f415139d.size());
            m2.j("MicroMsg.UserDataOperationReporter", sb6.toString(), null);
            c1Var.d().f415139d = new LinkedList();
            c1Var.f();
        } else {
            m2.e("MicroMsg.UserDataOperationReporter", "upload err.", null);
        }
        return oh5.f0.f319900a;
    }
}
