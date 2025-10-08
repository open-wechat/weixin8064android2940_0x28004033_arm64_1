package fd2;

import android.app.Activity;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f227890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f227891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f227892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(n1 n1Var, u uVar, String str) {
        super(0);
        this.f227890d = n1Var;
        this.f227891e = uVar;
        this.f227892f = str;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f227892f;
        u uVar = this.f227891e;
        n1 n1Var = this.f227890d;
        m mVar = new m(uVar, n1Var, str);
        if (n1Var.f177270q && uVar.n()) {
            Activity activity = uVar.f227904d;
            MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity != null) {
                mMActivity.addOnConfigurationChangedListener(new k(uVar, mVar));
            }
            MMActivity mMActivity2 = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity2 != null) {
                mMActivity2.setRequestedOrientation(1);
            }
        } else {
            mVar.run();
        }
        return f0.f319900a;
    }
}
