package w45;

import com.tencent.mm.storage.d3;
import nt0.n8;
import p53.q1;

/* loaded from: classes7.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f388939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f388940e;

    public o(u uVar, String str) {
        this.f388940e = uVar;
        this.f388939d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f388940e;
        if (!uVar.f388955s.x2()) {
            uVar.f388955s.V2();
            return;
        }
        d3 d3Var = uVar.f388955s;
        d3Var.setType(d3Var.getType() & (-33));
        if (uVar.f388959w) {
            n8.e().g(new q1(this.f388939d, 3));
            uVar.B = true;
        }
    }
}
