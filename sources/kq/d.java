package kq;

import java.util.HashMap;
import java.util.HashSet;
import oh5.f0;

/* loaded from: classes10.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f293508d;

    /* renamed from: e */
    public final /* synthetic */ a f293509e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j16, a aVar) {
        super(0);
        this.f293508d = j16;
        this.f293509e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = e.f293511b;
        long j16 = this.f293508d;
        HashSet hashSet = (HashSet) map.get(Long.valueOf(j16));
        if (hashSet != null) {
            hashSet.remove(this.f293509e);
            if (hashSet.isEmpty()) {
                map.remove(Long.valueOf(j16));
            }
        }
        return f0.f319900a;
    }
}
