package lu2;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class i0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f300654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f300655e;

    public i0(x xVar, boolean z16) {
        this.f300655e = xVar;
        this.f300654d = z16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.f(11, this.f300655e.f300710g.getString(this.f300654d ? R.string.bb7 : R.string.i1p));
    }
}
