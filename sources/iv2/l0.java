package iv2;

import com.tencent.mm.sdk.platformtools.m2;
import hx.w1;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class l0 implements w1 {

    /* renamed from: a */
    public final /* synthetic */ m0 f272665a;

    public l0(m0 m0Var) {
        this.f272665a = m0Var;
    }

    @Override // hx.w1
    public void a(String str) throws JSONException {
        m2.e("LiteAppJsApiShowCloudGameUI", str, null);
        this.f272665a.f134947f.a(str);
    }

    @Override // hx.w1
    public void onDismiss() throws JSONException {
        this.f272665a.f134947f.a("onDismiss");
    }
}
