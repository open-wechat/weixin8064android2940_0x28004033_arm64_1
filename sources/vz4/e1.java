package vz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f387650e;

    public e1(nx4.c cVar, i8 i8Var) {
        this.f387649d = cVar;
        this.f387650e = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8Var = this.f387650e;
        String strY1 = i8Var.Y1();
        if (strY1 == null) {
            strY1 = i8Var.G0();
        }
        com.tencent.mm.ui.chatting.viewitems.x1.c(this.f387649d, i8Var, strY1);
    }
}
