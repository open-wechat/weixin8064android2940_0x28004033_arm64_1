package f74;

import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f226606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kb0 f226607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx f226608f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nb0 f226609g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x74.e f226610h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k8 f226611i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(List list, kb0 kb0Var, jx jxVar, nb0 nb0Var, x74.e eVar, k8 k8Var) {
        super(0);
        this.f226606d = list;
        this.f226607e = kb0Var;
        this.f226608f = jxVar;
        this.f226609g = nb0Var;
        this.f226610h = eVar;
        this.f226611i = k8Var;
    }

    @Override // di5.a
    public Object invoke() {
        o74.r rVar = o74.r.f317237d;
        List listC = this.f226606d;
        if (listC == null) {
            kb0 kb0Var = this.f226607e;
            listC = kb0Var != null ? ph5.b0.c(kb0Var) : new LinkedList();
        }
        jx jxVar = this.f226608f;
        nb0 nb0Var = this.f226609g;
        x74.e eVar = this.f226610h;
        this.f226611i.aa((b94.p2) rVar.g0(listC, jxVar, nb0Var, eVar), eVar.f421296b);
        return oh5.f0.f319900a;
    }
}
