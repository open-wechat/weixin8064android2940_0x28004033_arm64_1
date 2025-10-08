package hk1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import pb3.n0;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f262370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f262369d = oVar;
        this.f262370e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        jk1.g gVar = this.f262369d.f262378e;
        AppCompatActivity appCompatActivity = this.f262370e;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
        n0 n0Var = new n0();
        n0Var.f326459a = false;
        return new MvvmList(gVar, n0Var, (BizPCRecentReadUI) appCompatActivity, null, null, 24, null);
    }
}
