package uo0;

import com.tencent.mm.R;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes.dex */
public final class t implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f374612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f374613e;

    public t(boolean z16, boolean z17) {
        this.f374612d = z16;
        this.f374613e = z17;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        ((h4) g4Var.a(1, R.string.mtt)).f367662r = !this.f374612d;
        ((h4) g4Var.a(2, R.string.mts)).f367662r = !this.f374613e;
    }
}
