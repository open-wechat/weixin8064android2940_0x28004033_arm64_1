package o80;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import sn0.g0;
import wk5.n0;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RevokeChattingLandingPageUIC f317292d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f317293e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(RevokeChattingLandingPageUIC revokeChattingLandingPageUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f317292d = revokeChattingLandingPageUIC;
        this.f317293e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        RevokeChattingLandingPageUIC revokeChattingLandingPageUIC = this.f317292d;
        String str = (String) ((n) revokeChattingLandingPageUIC.f63849g).getValue();
        if (!(str == null || n0.K(str))) {
            Intent intent = new Intent();
            AppCompatActivity appCompatActivity = this.f317293e;
            Intent intentPutExtra = intent.setClassName(appCompatActivity, str).addFlags(67108864).addFlags(536870912).addFlags(268435456).putExtra("KEY_START_FROM_LANDING_UIC", true);
            o.f(intentPutExtra, "putExtra(...)");
            intentPutExtra.getFlags();
            AppCompatActivity appCompatActivity2 = this.f317293e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(appCompatActivity2, arrayList.toArray(), "com/tencent/mm/feature/revoke/RevokeChattingLandingPageUIC$goToChattingHomePage$2", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            appCompatActivity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(appCompatActivity2, "com/tencent/mm/feature/revoke/RevokeChattingLandingPageUIC$goToChattingHomePage$2", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            appCompatActivity.overridePendingTransition(0, 0);
            try {
                i8 i8VarN = revokeChattingLandingPageUIC.J3() != 0 ? g0.U0.n((String) ((n) revokeChattingLandingPageUIC.f63847e).getValue(), revokeChattingLandingPageUIC.J3()) : null;
                if (i8VarN != null) {
                    long j16 = rn0.q.u(i8VarN.X1()) != null ? r1.f347435i : 0L;
                    int iC = t0.c(i8VarN.getType());
                    ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
                    errorMsgInfoStruct.f53339e = 30L;
                    errorMsgInfoStruct.f53338d = j16;
                    errorMsgInfoStruct.f53341g = iC;
                    errorMsgInfoStruct.k();
                }
            } catch (Throwable th6) {
                m2.n("MRevokeChat.LandingPageUIC", th6, "report err", new Object[0]);
            }
        }
        return f0.f319900a;
    }
}
