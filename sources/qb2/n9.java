package qb2;

import java.util.Iterator;

/* loaded from: classes13.dex */
public final class n9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f334676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p9 f334677f;

    public n9(int i16, com.tencent.mm.protobuf.f fVar, p9 p9Var) {
        this.f334675d = i16;
        this.f334676e = fVar;
        this.f334677f = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        StringBuilder sb6 = new StringBuilder("update req for ");
        int i16 = this.f334675d;
        sb6.append(i16);
        sb6.append(' ');
        com.tencent.mm.protobuf.f fVar = this.f334676e;
        sb6.append(fVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", sb6.toString(), null);
        p9 p9Var = this.f334677f;
        Iterator it = p9Var.f334786a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((x8) next).f335114d == i16) {
                    break;
                }
            }
        }
        x8 x8Var = next instanceof x8 ? (x8) next : null;
        if (x8Var != null) {
            kotlin.jvm.internal.o.g(fVar, "<set-?>");
            x8Var.f335115e = fVar;
        }
        Object obj = p9Var.f334787b.get(Integer.valueOf(i16));
        x8 x8Var2 = obj instanceof x8 ? (x8) obj : null;
        if (x8Var2 == null) {
            return;
        }
        kotlin.jvm.internal.o.g(fVar, "<set-?>");
        x8Var2.f335115e = fVar;
    }
}
