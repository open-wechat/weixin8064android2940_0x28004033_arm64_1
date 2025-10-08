package fk2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m2 f230456d;

    /* renamed from: e */
    public final /* synthetic */ String f230457e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var, String str) {
        super(0);
        this.f230456d = m2Var;
        this.f230457e = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map;
        String str;
        m2 m2Var = this.f230456d;
        Iterator it = m2Var.f230473v.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = m2Var.f230472u;
            str = this.f230457e;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (!kotlin.jvm.internal.o.b(str, "onRelease")) {
                m2Var.B0((t4) entry.getValue(), false);
            } else if (((t4) map.get(entry.getKey())) == null) {
                m2Var.B0((t4) entry.getValue(), false);
            }
        }
        if (kotlin.jvm.internal.o.b(str, "onInvisible")) {
            map.putAll(m2Var.f230473v);
        }
        m2Var.f230473v = new HashMap();
        return oh5.f0.f319900a;
    }
}
