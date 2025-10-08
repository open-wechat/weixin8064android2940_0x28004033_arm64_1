package kq;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes10.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f293503d;

    /* renamed from: e */
    public final /* synthetic */ boolean f293504e;

    /* renamed from: f */
    public final /* synthetic */ String f293505f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, boolean z16, String str) {
        super(0);
        this.f293503d = j16;
        this.f293504e = z16;
        this.f293505f = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = e.f293511b;
        long j16 = this.f293503d;
        HashSet hashSet = (HashSet) map.get(Long.valueOf(j16));
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(j16, this.f293504e, this.f293505f);
            }
        }
        return f0.f319900a;
    }
}
