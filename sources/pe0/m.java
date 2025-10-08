package pe0;

import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f326721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs4.c f326722e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, zs4.c cVar) {
        super(0);
        this.f326721d = str;
        this.f326722e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        n0.O0.getClass();
        HashMap map = (HashMap) ((oh5.n) m0.f326724b).getValue();
        String str = this.f326721d;
        Object hashSet = map.get(str);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(str, hashSet);
        }
        HashSet hashSet2 = (HashSet) hashSet;
        zs4.c cVar = this.f326722e;
        hashSet2.remove(cVar);
        hashSet2.add(cVar);
        return oh5.f0.f319900a;
    }
}
