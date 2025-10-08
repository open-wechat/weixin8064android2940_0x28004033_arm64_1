package r75;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f343007a;

    public a1(List cacheList, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            cacheList = Collections.synchronizedList(new ArrayList());
            kotlin.jvm.internal.o.f(cacheList, "synchronizedList(...)");
        }
        kotlin.jvm.internal.o.g(cacheList, "cacheList");
        this.f343007a = cacheList;
    }
}
