package ot1;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f322326d;

    public z(a0 a0Var) {
        this.f322326d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f322326d.f322221a;
        if (c0Var != null) {
            c0Var.notifyDataSetChanged();
        }
    }
}
