package mj3;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public c f305620a;

    /* renamed from: b */
    public final LinkedList f305621b;

    /* renamed from: c */
    public long f305622c;

    /* renamed from: d */
    public long f305623d;

    /* renamed from: e */
    public boolean f305624e;

    public c(long j16, int i16, i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        this.f305621b = new LinkedList();
        this.f305623d = j16;
        this.f305624e = true;
    }

    public final long a() {
        if (this.f305624e) {
            c cVar = this.f305620a;
            this.f305623d = (cVar != null ? cVar.a() : 0L) + this.f305622c;
            b(false);
        }
        return this.f305623d;
    }

    public final void b(boolean z16) {
        if (this.f305624e != z16) {
            this.f305624e = z16;
            if (z16) {
                Iterator it = this.f305621b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).b(z16);
                }
            }
        }
    }

    public final void c(long j16) {
        if (this.f305622c != j16) {
            this.f305622c = j16;
            b(true);
        }
    }

    public final void d(c cVar) {
        LinkedList linkedList;
        LinkedList linkedList2;
        if (o.b(this.f305620a, cVar)) {
            return;
        }
        c cVar2 = this.f305620a;
        if (cVar2 != null && (linkedList2 = cVar2.f305621b) != null) {
            linkedList2.remove(this);
        }
        this.f305620a = cVar;
        if (cVar != null && (linkedList = cVar.f305621b) != null) {
            linkedList.add(this);
        }
        b(true);
    }
}
