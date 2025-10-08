package vz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f387717d;

    /* renamed from: e */
    public final /* synthetic */ i8 f387718e;

    public n1(nx4.c cVar, i8 i8Var) {
        this.f387717d = cVar;
        this.f387718e = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8Var = this.f387718e;
        com.tencent.mm.ui.chatting.viewitems.x1.c(this.f387717d, i8Var, zu4.o.e(i8Var));
    }
}
