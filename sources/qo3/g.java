package qo3;

import java.util.HashMap;

/* loaded from: classes4.dex */
public class g implements n {

    /* renamed from: a */
    public final int f338441a;

    /* renamed from: b */
    public final oh5.g f338442b = oh5.h.a(f.f338440d);

    public g(int i16) {
        this.f338441a = i16;
    }

    public void a(String fromKey, String toKey) {
        kotlin.jvm.internal.o.g(fromKey, "fromKey");
        kotlin.jvm.internal.o.g(toKey, "toKey");
        oh5.g gVar = this.f338442b;
        com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) ((HashMap) ((oh5.n) gVar).getValue()).get(fromKey);
        if (fVar != null) {
            ((HashMap) ((oh5.n) gVar).getValue()).put(toKey, fVar);
        }
    }

    public void b(String key, com.tencent.mm.protobuf.f value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        ((HashMap) ((oh5.n) this.f338442b).getValue()).put(key, value);
    }
}
