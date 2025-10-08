package vh2;

import android.app.Activity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import g32.i4;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import qb2.xc;
import qp2.j;
import wq4.cr2;
import wq4.dr2;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f381757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381758e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f381759f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f381760g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, int i17, boolean z16, h hVar) {
        super(0);
        this.f381757d = i16;
        this.f381758e = i17;
        this.f381759f = z16;
        this.f381760g = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        dr2 dr2Var;
        cr2 cr2Var = new cr2();
        rq0 rq0VarA = i4.f235504a.a(10200);
        h hVar = this.f381760g;
        Activity activity = hVar.f381776a;
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        rq0VarA.set(1, Integer.valueOf(((MMFinderUI) activity).getA()));
        cr2Var.f396687d = rq0VarA;
        cr2Var.f396693m = this.f381757d;
        cr2Var.f396703w = this.f381758e;
        cr2Var.f396688e = (this.f381759f || (dr2Var = hVar.f381779d) == null) ? null : dr2Var.f397529i;
        cr2Var.f396705y = new LinkedList();
        cr2Var.A = null;
        cr2Var.B = hVar.f381782g;
        xc xcVar = hVar.f381781f;
        cr2Var.D = xcVar != null ? xcVar.f335138e : null;
        cr2Var.E = xcVar != null ? xcVar.f335140g : 0;
        return (j) cr2Var.b();
    }
}
