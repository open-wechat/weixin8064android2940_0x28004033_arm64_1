package lb2;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f297360d;

    /* renamed from: e */
    public final /* synthetic */ k f297361e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f297362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View view, k kVar, di5.l lVar) {
        super(0);
        this.f297360d = view;
        this.f297361e = kVar;
        this.f297362f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f297360d;
        i1 i1Var = new i1(view.getContext(), 1, true);
        i1Var.s(true);
        k kVar = this.f297361e;
        i1Var.f198461i = new g(i1Var, kVar, view);
        i1Var.M1 = true;
        i1Var.f198469q = new h(kVar, this.f297362f);
        return i1Var;
    }
}
