package cj5;

import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f24315d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var) {
        super(0);
        this.f24315d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        List listB = ph5.b0.b();
        n0 n0Var = this.f24315d;
        qh5.e eVar = (qh5.e) listB;
        eVar.add(n0Var.f24317a.f24373d);
        w0 w0Var = n0Var.f24318b;
        if (w0Var != null) {
            eVar.add("under-migration:" + w0Var.f24373d);
        }
        for (Map.Entry entry : n0Var.f24319c.entrySet()) {
            eVar.add("@" + entry.getKey() + ':' + ((w0) entry.getValue()).f24373d);
        }
        return (String[]) ((qh5.e) ph5.b0.a(listB)).toArray(new String[0]);
    }
}
