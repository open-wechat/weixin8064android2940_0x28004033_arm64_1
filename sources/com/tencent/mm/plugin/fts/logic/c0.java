package com.tencent.mm.plugin.fts.logic;

import java.util.HashMap;

/* loaded from: classes9.dex */
public class c0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public boolean f129267n;

    /* renamed from: o, reason: collision with root package name */
    public final String f129268o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f129269p;

    public c0(v0 v0Var, String str) {
        this.f129269p = v0Var;
        this.f129268o = str;
    }

    @Override // fs2.c
    public String getName() {
        return "MarkContactTimestampTask";
    }

    @Override // fs2.c
    public boolean i() {
        v0 v0Var = this.f129269p;
        HashMap map = v0Var.f129465m;
        String str = this.f129268o;
        if (map.containsKey(str)) {
            this.f129267n = true;
            return true;
        }
        if (!v0Var.f129464i.add(str)) {
            this.f129267n = true;
            return true;
        }
        if (!v0Var.n(((com.tencent.mm.plugin.fts.p) v0Var.f129463h).a(str))) {
            this.f129267n = true;
            return true;
        }
        ls2.b bVar = v0Var.f129462g;
        bVar.f223643o.bindLong(1, 2L);
        bVar.f223643o.bindString(2, str);
        bVar.f223643o.bindLong(3, 0L);
        bVar.f223643o.execute();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{username: %s isSkipped: %b}", this.f129268o, Boolean.valueOf(this.f129267n));
    }
}
