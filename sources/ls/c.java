package ls;

import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs4.c f299394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, zs4.c cVar) {
        super(0);
        this.f299393d = str;
        this.f299394e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.g gVar = gs.e.f255544m;
        HashMap map = (HashMap) ((oh5.n) gs.e.f255544m).getValue();
        String str = this.f299393d;
        Object hashSet = map.get(str);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(str, hashSet);
        }
        HashSet hashSet2 = (HashSet) hashSet;
        zs4.c cVar = this.f299394e;
        hashSet2.remove(cVar);
        hashSet2.add(cVar);
        return f0.f319900a;
    }
}
