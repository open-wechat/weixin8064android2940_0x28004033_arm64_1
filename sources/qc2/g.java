package qc2;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f335477a;

    /* renamed from: b, reason: collision with root package name */
    public long f335478b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f335479c;

    public g(int i16, long j16, LinkedList productList) {
        kotlin.jvm.internal.o.g(productList, "productList");
        this.f335477a = i16;
        this.f335478b = j16;
        this.f335479c = productList;
    }

    public String toString() {
        String str = "FinderLiveGiftPkgChooseResult: level=" + this.f335477a + ", coin=" + this.f335478b + " \n";
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f335479c.iterator();
        while (it.hasNext()) {
            sb6.append(((f) it.next()).toString());
            sb6.append("\n");
        }
        return str + ((Object) sb6);
    }
}
