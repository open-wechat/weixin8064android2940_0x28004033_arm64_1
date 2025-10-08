package md2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import wq4.d24;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d24 f304001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f304003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d24 f304004g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f304005h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ us4.n f304006i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(d24 d24Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, LifecycleScope lifecycleScope, d24 d24Var2, AppCompatActivity appCompatActivity, us4.n nVar) {
        super(1);
        this.f304001d = d24Var;
        this.f304002e = i1Var;
        this.f304003f = lifecycleScope;
        this.f304004g = d24Var2;
        this.f304005h = appCompatActivity;
        this.f304006i = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f304001d.set(14, (String) obj);
        this.f304002e.t();
        us4.i.c(this.f304003f, null, new d0(this.f304004g, this.f304005h, this.f304001d, this.f304006i, null), 1, null);
        return oh5.f0.f319900a;
    }
}
