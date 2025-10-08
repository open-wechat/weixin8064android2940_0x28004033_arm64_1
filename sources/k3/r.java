package k3;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import j1.g1;
import q2.y1;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f285914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2.e f285915f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f285916g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1.s f285917h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f285918i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y1 f285919m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, g1 g1Var, k2.e eVar, di5.l lVar, s1.s sVar, String str, y1 y1Var) {
        super(0);
        this.f285913d = context;
        this.f285914e = g1Var;
        this.f285915f = eVar;
        this.f285916g = lVar;
        this.f285917h = sVar;
        this.f285918i = str;
        this.f285919m = y1Var;
    }

    @Override // di5.a
    public Object invoke() {
        View typedView$ui_release;
        h0 h0Var = new h0(this.f285913d, this.f285914e, this.f285915f);
        h0Var.setFactory(this.f285916g);
        s1.s sVar = this.f285917h;
        Object objC = sVar != null ? sVar.c(this.f285918i) : null;
        SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
        if (sparseArray != null && (typedView$ui_release = h0Var.getTypedView$ui_release()) != null) {
            typedView$ui_release.restoreHierarchyState(sparseArray);
        }
        this.f285919m.f332523a = h0Var;
        return h0Var.getLayoutNode();
    }
}
