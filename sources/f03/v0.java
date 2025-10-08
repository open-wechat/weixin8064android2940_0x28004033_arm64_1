package f03;

import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.android.wechat.TenpaySecureEditText;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class v0 implements TenpaySecureEditText.IPasswdInputChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f224906a;

    public v0(x0 x0Var) {
        this.f224906a = x0Var;
    }

    @Override // com.tenpay.android.wechat.TenpaySecureEditText.IPasswdInputChangeListener
    public final void onInputChanged() throws JSONException, NoSuchAlgorithmException {
        m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "secureEditText input change callback", null);
        this.f224906a.v();
    }
}
