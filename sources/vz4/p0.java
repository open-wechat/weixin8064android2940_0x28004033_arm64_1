package vz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f387730d;

    /* renamed from: e */
    public final /* synthetic */ i8 f387731e;

    public p0(nx4.c cVar, i8 i8Var) {
        this.f387730d = cVar;
        this.f387731e = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8Var = this.f387731e;
        com.tencent.mm.ui.chatting.viewitems.x1.c(this.f387730d, i8Var, zu4.o.e(i8Var));
    }
}
