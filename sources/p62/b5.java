package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b5 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l8 f324652a;

    public b5(l8 l8Var) {
        this.f324652a = l8Var;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        l8 l8Var = this.f324652a;
        tw4.u7.i(l8Var.getActivity(), l8Var.getActivity().getResources().getString(R.string.e1i), R.raw.icons_filled_done);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        l8 l8Var = this.f324652a;
        tw4.u7.i(l8Var.getActivity(), l8Var.getActivity().getResources().getString(R.string.e1h), R.raw.icons_filled_close);
    }
}
