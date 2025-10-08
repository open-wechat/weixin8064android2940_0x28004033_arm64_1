package l52;

import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class v extends b75.c {

    /* renamed from: c, reason: collision with root package name */
    public int f295999c;

    /* renamed from: g, reason: collision with root package name */
    public ib2.f f296003g;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f295998b = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f296000d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public String f296001e = "";

    /* renamed from: f, reason: collision with root package name */
    public be2.a f296002f = be2.a.f14702f;

    public v(int i16) {
    }

    @Override // b75.c
    public int a() {
        return this.f295998b.size();
    }

    @Override // b75.c
    public Object b(int i16) {
        Object obj = this.f295998b.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (l92.a) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    @Override // b75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View c(int r9, java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.v.c(int, java.lang.Object):android.view.View");
    }

    @Override // b75.c
    public b75.b e(int i16) {
        return ((l92.a) this.f295998b.get(i16)).f296807b;
    }
}
