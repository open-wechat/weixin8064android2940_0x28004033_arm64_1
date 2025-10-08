package o44;

import android.content.Intent;
import com.tencent.mm.plugin.teenmode.ui.TeenModePrivatePwdUI;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.rc;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;

/* loaded from: classes.dex */
public final class s implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f316510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f316511b;

    public s(MMFragmentActivity mMFragmentActivity, kotlinx.coroutines.q qVar) {
        this.f316510a = mMFragmentActivity;
        this.f316511b = qVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        kotlinx.coroutines.q qVar = this.f316511b;
        if (i16 != -1) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(l.f316495g));
            return;
        }
        Intent intent2 = new Intent(this.f316510a, (Class<?>) TeenModePrivatePwdUI.class);
        intent2.putExtra("intent_process", 4);
        intent2.addFlags(67108864);
        MMFragmentActivity mMFragmentActivity = this.f316510a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(mMFragmentActivity, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/utils/TeenModeUtil$checkTeenPwd$2$1$2", "onActivityResult", "(ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFragmentActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFragmentActivity, "com/tencent/mm/plugin/teenmode/utils/TeenModeUtil$checkTeenPwd$2$1$2", "onActivityResult", "(ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        Result.Companion companion2 = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(l.f316492d));
    }
}
