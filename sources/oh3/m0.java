package oh3;

/* loaded from: classes7.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f319768d;

    public m0(l0 l0Var) {
        this.f319768d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l0 l0Var = this.f319768d;
        com.tencent.mm.modelbase.v0 v0Var = l0Var.f319737f;
        if (v0Var != null) {
            com.tencent.mm.pluginsdk.model.app.d dVar = l0Var.f319738g;
            v0Var.S(dVar.field_offset, dVar.field_totalLen, l0Var);
        }
    }
}
