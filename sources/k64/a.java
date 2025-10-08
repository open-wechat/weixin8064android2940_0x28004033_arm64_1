package k64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.status.StatusCgiManager;
import gf5.d80;
import gf5.na0;
import kotlin.Result;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

/* loaded from: classes3.dex */
public final class a implements StatusCgiManager.GetCustomIconRecommendDataCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f286611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f286612b;

    public a(d dVar, q qVar) {
        this.f286611a = dVar;
        this.f286612b = qVar;
    }

    @Override // com.tencent.wechat.aff.status.StatusCgiManager.GetCustomIconRecommendDataCallback
    public final void complete(d80 d80Var, na0 na0Var) {
        String str = this.f286611a.f286620d;
        StringBuilder sb6 = new StringBuilder("requestRecommendIconData complete: ");
        sb6.append(d80Var != null ? Integer.valueOf(d80Var.f239251f) : null);
        sb6.append(", ");
        sb6.append(d80Var != null ? Integer.valueOf(d80Var.f239250e) : null);
        sb6.append(", ");
        sb6.append(na0Var.getText());
        m2.j(str, sb6.toString(), null);
        boolean z16 = false;
        if (d80Var != null && d80Var.f239251f == 0) {
            z16 = true;
        }
        q qVar = this.f286612b;
        if (z16 && d80Var.f239250e == 0) {
            ((r) qVar).resumeWith(Result.m311constructorimpl(na0Var));
        } else {
            ((r) qVar).resumeWith(Result.m311constructorimpl(null));
        }
    }
}
