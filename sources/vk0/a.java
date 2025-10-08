package vk0;

import j23.k0;
import j23.m0;
import java.util.Map;
import kotlin.jvm.internal.o;
import l23.b;
import l23.c;
import l23.p;
import oh5.g;
import v33.q;

/* loaded from: classes8.dex */
public final class a extends p {

    /* renamed from: i, reason: collision with root package name */
    public final String f383676i;

    /* renamed from: m, reason: collision with root package name */
    public final String f383677m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String bizName, String instanceName) {
        super(instanceName);
        o.g(bizName, "bizName");
        o.g(instanceName, "instanceName");
        this.f383676i = bizName;
        this.f383677m = "mbpkgs/" + bizName + ".wspkg";
    }

    @Override // j23.t
    public String g() {
        return this.f383676i;
    }

    @Override // l23.o
    public l23.a k() {
        Map map = q.f378041a;
        Object obj = q.f378041a.get(this.f383676i);
        o.d(obj);
        v33.a aVar = (v33.a) obj;
        return new l23.a(this.f383677m, aVar.b(), aVar.getMd5(), 0L, 8, null);
    }

    @Override // l23.o
    public c n() {
        return new c(this.f383677m, b.f295316d);
    }

    @Override // l23.o
    public String s() {
        return "/index.js";
    }

    @Override // l23.o
    public String u() {
        g gVar = m0.f276238a;
        String bizName = this.f383676i;
        o.g(bizName, "bizName");
        String str = (String) k0.f276235j.get(bizName);
        return str == null ? bizName : str;
    }

    @Override // l23.o
    public String w() {
        return this.f383676i;
    }
}
