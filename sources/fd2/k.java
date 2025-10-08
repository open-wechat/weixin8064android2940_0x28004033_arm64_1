package fd2;

import android.app.Activity;
import android.content.res.Configuration;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.x9;

/* loaded from: classes6.dex */
public final class k implements x9 {

    /* renamed from: d */
    public final /* synthetic */ u f227884d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f227885e;

    public k(u uVar, Runnable runnable) {
        this.f227884d = uVar;
        this.f227885e = runnable;
    }

    @Override // com.tencent.mm.ui.x9
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        int i16 = newConfig.orientation;
        u uVar = this.f227884d;
        if (i16 == 1) {
            ((MMActivity) uVar.f227904d).getWindow().getDecorView().postDelayed(this.f227885e, 1000L);
        }
        Activity activity = uVar.f227904d;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.removeOnConfigurationChangedListener(this);
        }
    }
}
