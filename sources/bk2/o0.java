package bk2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import tw4.h4;
import tw4.t4;

/* loaded from: classes.dex */
public final class o0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f16758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f16759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f16760f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f16761g;

    public o0(q0 q0Var, qo4.w1 w1Var, Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f16758d = q0Var;
        this.f16759e = w1Var;
        this.f16760f = context;
        this.f16761g = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderObject finderObject = ((zd2.v0) this.f16758d.S0().a(zd2.v0.class)).f444180m;
        if (finderObject != null) {
            kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
            ((com.tencent.mm.pluginsdk.forward.m) this.f16759e).Fa((h4) menuItem, new n0(this.f16760f, this.f16761g, finderObject, menuItem));
        }
    }
}
