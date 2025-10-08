package r93;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.ui.minusscreen.MinusScreenGridLayoutManager;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f343638e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(e0 e0Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f343637d = e0Var;
        this.f343638e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.multitask.ui.minusscreen.e eVar = (com.tencent.mm.plugin.multitask.ui.minusscreen.e) this.f343637d.f343575s;
        eVar.getClass();
        AppCompatActivity context = this.f343638e;
        kotlin.jvm.internal.o.g(context, "context");
        MinusScreenGridLayoutManager minusScreenGridLayoutManager = new MinusScreenGridLayoutManager(context, eVar.f141749b);
        minusScreenGridLayoutManager.B = new com.tencent.mm.plugin.multitask.ui.minusscreen.d();
        minusScreenGridLayoutManager.setItemPrefetchEnabled(true);
        return minusScreenGridLayoutManager;
    }
}
