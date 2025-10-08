package s72;

import java.util.LinkedList;
import wq4.g21;

/* loaded from: classes3.dex */
public final class e2 extends u42.c implements u42.h {

    /* renamed from: e */
    public final String f352899e;

    /* renamed from: f */
    public x6 f352900f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352899e = "Finder.LiveConvertPollingServiceController";
    }

    @Override // u42.c
    public void I3() {
        O3();
    }

    @Override // u42.c
    public void L3() {
        O3();
    }

    public final void M3(int i16, com.tencent.mm.protobuf.f req, g6 callback) {
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(callback, "callback");
        x6 x6Var = this.f352900f;
        if (x6Var != null) {
            x6Var.d().post(new s6(x6Var, i16, req, callback));
        }
    }

    public final void N3(int i16) {
        x6 x6Var = this.f352900f;
        if (x6Var != null) {
            x6Var.d().post(new u6(i16, x6Var));
        }
    }

    public final void O3() {
        x6 x6Var = this.f352900f;
        if (x6Var != null) {
            x6Var.f353486g = true;
            x6Var.d().post(new q6(x6Var));
        }
        this.f352900f = null;
    }

    @Override // u42.h
    public void c2(g21 resp) {
        x6 x6Var;
        x6 x6Var2;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList list = resp.getList(24);
        if (list != null && (x6Var2 = this.f352900f) != null) {
            x6Var2.d().post(new n6(list, x6Var2));
        }
        LinkedList list2 = resp.getList(23);
        if (list2 == null || (x6Var = this.f352900f) == null) {
            return;
        }
        x6Var.d().post(new k6(list2, x6Var));
    }

    @Override // u42.h
    public void onLiveEnd() {
        O3();
    }
}
