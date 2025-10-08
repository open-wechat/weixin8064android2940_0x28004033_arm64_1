package h45;

import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f259078d;

    /* renamed from: e */
    public final /* synthetic */ j f259079e;

    public i(j jVar, Bundle bundle) {
        this.f259079e = jVar;
        this.f259078d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException, InvalidKeyException, IOException {
        j jVar = this.f259079e;
        if (jVar.f259082c == null) {
            return;
        }
        jVar.d(true);
        String string = this.f259078d.getString("oauth_verifier");
        nn5.i iVarC = null;
        if (string != null) {
            nn5.k kVar = new nn5.k(string);
            try {
                iVarC = ((on5.a) jVar.f259080a).c(jVar.f259082c, kVar);
            } catch (ln5.a unused) {
            }
        }
        if (iVarC == null) {
            new q3(Looper.getMainLooper()).post(new h(this));
            return;
        }
        jVar.f259081b = iVarC;
        jVar.e(iVarC);
        new q3(Looper.getMainLooper()).post(new g(this));
    }

    public String toString() {
        return super.toString() + "|onComplete";
    }
}
