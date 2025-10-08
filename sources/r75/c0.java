package r75;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f343015a;

    /* renamed from: b, reason: collision with root package name */
    public final List f343016b;

    /* renamed from: c, reason: collision with root package name */
    public final int f343017c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f343018d;

    public c0(String name, List cacheList, int i16, di5.l creator) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(cacheList, "cacheList");
        kotlin.jvm.internal.o.g(creator, "creator");
        this.f343015a = name;
        this.f343016b = cacheList;
        this.f343017c = i16;
        this.f343018d = creator;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c0(String str, List list, int i16, di5.l lVar, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 2) != 0) {
            list = Collections.synchronizedList(new ArrayList());
            kotlin.jvm.internal.o.f(list, "synchronizedList(...)");
        }
        this(str, list, (i17 & 4) != 0 ? 20 : i16, (i17 & 8) != 0 ? b0.f343011d : lVar);
    }
}
