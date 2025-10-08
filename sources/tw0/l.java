package tw0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.o46;

/* loaded from: classes13.dex */
public final class l extends b {

    /* renamed from: e, reason: collision with root package name */
    public final mw0.j f367438e;

    /* renamed from: f, reason: collision with root package name */
    public final List f367439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String username, List templateIds, sw0.a aVar, mw0.j jVar) {
        super(username);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(templateIds, "templateIds");
        ArrayList arrayList = new ArrayList();
        this.f367439f = arrayList;
        this.f367438e = jVar;
        arrayList.addAll(templateIds);
    }

    @Override // tw0.m
    public void run() {
        String username = this.f367406a;
        List templateMsgList = this.f367439f;
        k kVar = new k(this);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(templateMsgList, "templateMsgList");
        nw0.f fVar = new nw0.f(username, 5);
        fVar.f314853f = kVar;
        Iterator it = ((ArrayList) templateMsgList).iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            List list = fVar.f314851d;
            o46 o46Var = new o46();
            o46Var.f406281m = username;
            o46Var.f406275d = (String) lVar.f319907d;
            o46Var.f406293y = ((Number) lVar.f319908e).intValue();
            ((ArrayList) list).add(o46Var);
        }
        c(fVar);
    }
}
