package db3;

import c75.s0;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.List;

/* loaded from: classes9.dex */
public final class t implements CommentDrawerContract.CloseDrawerCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f209807a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f209808b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s0 f209809c;

    public t(e eVar, b0 b0Var, s0 s0Var) {
        this.f209807a = eVar;
        this.f209808b = b0Var;
        this.f209809c = s0Var;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback
    public void a(int i16, List data, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        e eVar = this.f209807a;
        eVar.f209781d.f421976m = i16;
        this.f209808b.q(this.f209809c, eVar);
    }
}
