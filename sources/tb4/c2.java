package tb4;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d2 f363058d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var) {
        super(0);
        this.f363058d = d2Var;
    }

    @Override // di5.a
    public Object invoke() {
        d2 d2Var = this.f363058d;
        o9.i iVar = new o9.i(d2Var.f363065g, 0);
        d2.z(d2Var).findViewById(R.id.gzs).setOnClickListener(new b2(iVar));
        iVar.setContentView(d2.z(d2Var));
        return iVar;
    }
}
