package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class q9 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f325090a;

    public q9(gb gbVar) {
        this.f325090a = gbVar;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        gb gbVar = this.f325090a;
        tw4.u7.i(gbVar.getActivity(), gbVar.getActivity().getResources().getString(R.string.e1i), R.raw.icons_filled_done);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        gb gbVar = this.f325090a;
        tw4.u7.i(gbVar.getActivity(), gbVar.getActivity().getResources().getString(R.string.e1h), R.raw.icons_filled_close);
    }
}
