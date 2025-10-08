package r25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import x25.l0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f341722d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(0);
        this.f341722d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        ft4.f stateCenter;
        l0 l0Var;
        AppCompatActivity appCompatActivity = this.f341722d.f341723d;
        BaseMvvmActivity baseMvvmActivity = appCompatActivity instanceof BaseMvvmActivity ? (BaseMvvmActivity) appCompatActivity : null;
        return Boolean.valueOf((baseMvvmActivity == null || (stateCenter = baseMvvmActivity.getStateCenter()) == null || (l0Var = (l0) stateCenter.getState()) == null) ? false : l0Var.f419613r);
    }
}
