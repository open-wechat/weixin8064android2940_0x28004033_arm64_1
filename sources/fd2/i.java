package fd2;

import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f227878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f227879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f227880f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u uVar, String str, n1 n1Var) {
        super(0);
        this.f227878d = uVar;
        this.f227879e = str;
        this.f227880f = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f227878d;
        uVar.getClass();
        uVar.l(new n(this.f227880f, uVar, this.f227879e));
        return f0.f319900a;
    }
}
