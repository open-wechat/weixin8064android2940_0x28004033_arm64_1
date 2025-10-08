package fd2;

import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f227881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f227882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f227883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(u uVar, String str, n1 n1Var) {
        super(0);
        this.f227881d = uVar;
        this.f227882e = str;
        this.f227883f = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f227881d;
        uVar.getClass();
        uVar.l(new n(this.f227883f, uVar, this.f227882e));
        return f0.f319900a;
    }
}
