package s72;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static long f352761b;

    /* renamed from: a, reason: collision with root package name */
    public static final a f352760a = new a();

    /* renamed from: c, reason: collision with root package name */
    public static final List f352762c = Collections.synchronizedList(new LinkedList());

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f352763d = {1, 20002, 1000066, 10001, 10018};

    public final List a(long j16) {
        ArrayList arrayList = new ArrayList();
        long j17 = f352761b;
        List list = f352762c;
        if (j17 == j16) {
            arrayList.addAll(list);
        }
        list.clear();
        f352761b = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDataTransfer", "getCache liveId:" + ah0.v.t(j16) + ", cache size:" + arrayList.size(), null);
        return arrayList;
    }
}
