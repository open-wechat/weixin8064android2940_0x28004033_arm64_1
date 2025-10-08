package bm1;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.v9;
import kotlin.Result;
import kotlinx.coroutines.q;
import ue.h;
import ue.n;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f16987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f16988e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16989f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f16990g;

    public e(Activity activity, Intent intent, int i16, q qVar) {
        this.f16987d = activity;
        this.f16988e = intent;
        this.f16989f = i16;
        this.f16990g = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.f16987d;
        boolean z16 = activity instanceof MMActivity;
        int i16 = this.f16989f;
        Intent intent = this.f16988e;
        q qVar = this.f16990g;
        if (z16) {
            ((MMActivity) activity).mmStartActivityForResult((v9) new b(qVar), intent, i16);
            return;
        }
        if (activity instanceof MMFragmentActivity) {
            ((MMFragmentActivity) activity).mmStartActivityForResult(new c(qVar), intent, i16);
            return;
        }
        if (activity instanceof n) {
            h.a(activity).j(intent, new d(qVar));
            return;
        }
        m2.e("CarLicensePlateViewUtils", "startForResultSuspended with invalid activity(" + activity + "), return CANCELED", null);
        Result.Companion companion = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(new Instrumentation.ActivityResult(0, null)));
    }
}
