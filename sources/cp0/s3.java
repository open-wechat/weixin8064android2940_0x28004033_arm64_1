package cp0;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f205027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f205028e;

    public s3(boolean z16, boolean z17) {
        this.f205027d = z16;
        this.f205028e = z17;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        ((tw4.h4) g4Var.a(1, R.string.lkt)).f367662r = !this.f205027d;
        ((tw4.h4) g4Var.a(2, R.string.lku)).f367662r = true ^ this.f205028e;
        g4Var.a(3, R.string.lks);
    }
}
