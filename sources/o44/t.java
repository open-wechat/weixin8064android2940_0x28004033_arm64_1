package o44;

import android.content.Intent;
import com.tencent.mm.plugin.teenmode.ui.TeenModeGuardianInfoUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.rc;
import com.tencent.mm.ui.tc;
import kotlin.Result;

/* loaded from: classes.dex */
public final class t implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f316512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f316513b;

    public t(kotlinx.coroutines.q qVar, MMFragmentActivity mMFragmentActivity) {
        this.f316512a = qVar;
        this.f316513b = mMFragmentActivity;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        kotlinx.coroutines.q qVar = this.f316512a;
        if (i16 == -1) {
            m2.j("MicroMsg.TeenModeUtil", "[checkTeenPwd] Success", null);
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(l.f316492d));
            return;
        }
        if (intent != null && intent.getBooleanExtra("IntentResult_GoVerifyPwd", false)) {
            m2.j("MicroMsg.TeenModeUtil", "[checkTeenPwd] GoVerifyPwd", null);
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(l.f316493e));
            return;
        }
        if (!(intent != null && intent.getBooleanExtra("IntentResult_GoTeenModeGuardianInfoUI", false))) {
            m2.j("MicroMsg.TeenModeUtil", "[checkTeenPwd] Cancel", null);
            Result.Companion companion3 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(l.f316495g));
            return;
        }
        m2.j("MicroMsg.TeenModeUtil", "[checkTeenPwd] GoTeenModeGuardianInfoUI", null);
        MMFragmentActivity mMFragmentActivity = this.f316513b;
        Intent intent2 = new Intent(mMFragmentActivity, (Class<?>) TeenModeGuardianInfoUI.class);
        intent2.putExtras(intent);
        ((tc) mMFragmentActivity.startActivityForResult(intent2)).f196675a = new s(mMFragmentActivity, qVar);
        Result.Companion companion4 = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(l.f316494f));
    }
}
