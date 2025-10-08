package ah1;

import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.Result;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f3306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yg1.o f3307e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f3308f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(r3 r3Var, yg1.o oVar, di5.l lVar) {
        super(0);
        this.f3306d = r3Var;
        this.f3307e = oVar;
        this.f3308f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f3306d.dismiss();
        int iOrdinal = this.f3307e.ordinal();
        this.f3308f.invoke(Result.m310boximpl(Result.m311constructorimpl(iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "error_path_not_support" : "error_permission_denied" : "error_meta_corrupted" : "error_path_error" : oa.b.SUCCESS)));
        return oh5.f0.f319900a;
    }
}
