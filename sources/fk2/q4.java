package fk2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r4 f230569d;

    /* renamed from: e */
    public final /* synthetic */ String f230570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(r4 r4Var, String str) {
        super(0);
        this.f230569d = r4Var;
        this.f230570e = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map;
        String str;
        r4 r4Var = this.f230569d;
        Iterator it = r4Var.f230591v.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = r4Var.f230590u;
            str = this.f230570e;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (!kotlin.jvm.internal.o.b(str, "onRelease")) {
                r4Var.E0((t4) entry.getValue(), false);
            } else if (((t4) map.get(entry.getKey())) == null) {
                r4Var.E0((t4) entry.getValue(), false);
            }
        }
        if (kotlin.jvm.internal.o.b(str, "onInvisible")) {
            map.putAll(r4Var.f230591v);
        }
        r4Var.f230591v = new HashMap();
        return oh5.f0.f319900a;
    }
}
