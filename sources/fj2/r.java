package fj2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f229769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f229770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f229771f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(g0 g0Var, long j16, String str) {
        super(0);
        this.f229769d = g0Var;
        this.f229770e = j16;
        this.f229771f = str;
    }

    @Override // di5.a
    public Object invoke() {
        long j16;
        g0 g0Var = this.f229769d;
        HashMap map = g0Var.f229739d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j16 = this.f229770e;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((dj2.m) entry.getValue()).W1 == j16) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it5 = linkedHashMap.values().iterator();
        while (it5.hasNext()) {
            String field_mediaId = ((dj2.m) it5.next()).field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            g0Var.a(field_mediaId, false, this.f229771f);
        }
        return Boolean.valueOf(ah0.v.c0(g0Var.f229740e, new q(j16, g0Var)));
    }
}
