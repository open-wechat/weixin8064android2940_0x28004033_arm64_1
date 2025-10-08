package to2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class d2 extends d05.o0 {

    /* renamed from: g, reason: collision with root package name */
    public static final c2 f366195g = new c2(null);

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f366196e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f366197f = new ConcurrentHashMap();

    public final b2 A3(String key, boolean z16) {
        kotlin.jvm.internal.o.g(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f366197f;
        b2 b2Var = (b2) concurrentHashMap.get(key);
        if (b2Var == null) {
            b2Var = new b2(key);
            concurrentHashMap.put(key, new b2(key));
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedCacheVM", "[get] key:" + key + " size:" + b2Var.f366173b.size(), null);
        }
        return b2Var;
    }

    public final void B3(String key, List lastDataList, vr2 vr2Var) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(lastDataList, "lastDataList");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedCacheVM", "[store] key:" + key + " size:" + lastDataList.size(), null);
        b2 b2VarA3 = A3(key, true);
        b2VarA3.f366173b = lastDataList;
        b2VarA3.f366174c = vr2Var;
        this.f366197f.put(key, b2VarA3);
    }
}
