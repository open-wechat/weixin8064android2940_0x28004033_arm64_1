package r30;

import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.q;
import o30.w;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f341763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs4.c f341764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, zs4.c cVar) {
        super(0);
        this.f341763d = str;
        this.f341764e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap mapA = w.f316269m.a();
        String str = this.f341763d;
        Object hashSet = mapA.get(str);
        if (hashSet == null) {
            hashSet = new HashSet();
            mapA.put(str, hashSet);
        }
        HashSet hashSet2 = (HashSet) hashSet;
        zs4.c cVar = this.f341764e;
        hashSet2.remove(cVar);
        hashSet2.add(cVar);
        return f0.f319900a;
    }
}
