package com.tencent.mm.model.gdpr;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import e65.u;
import wq4.a73;
import wq4.b73;
import z30.i;

/* loaded from: classes4.dex */
public class e implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ a f66271a;

    /* renamed from: b */
    public final /* synthetic */ String f66272b;

    /* renamed from: c */
    public final /* synthetic */ b f66273c;

    public e(a aVar, String str, b bVar) {
        this.f66271a = aVar;
        this.f66272b = str;
        this.f66273c = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        a aVar = this.f66271a;
        if (aVar.f66264e == 0) {
            return Boolean.TRUE;
        }
        e65.b bVarC = u.c();
        a73 a73Var = new a73();
        a73Var.f394498d = this.f66272b;
        a73Var.f394499e = aVar.f66264e;
        l lVar = new l();
        lVar.f66577d = 2575;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getgdrpauth";
        lVar.f66574a = a73Var;
        lVar.f66575b = new b73();
        ((i) ((x) n0.c(x.class))).aa(lVar.a(), new d(this, bVarC));
        return null;
    }
}
