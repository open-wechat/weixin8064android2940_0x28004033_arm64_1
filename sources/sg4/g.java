package sg4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class g implements bq2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f356064a;

    public g(i iVar) {
        this.f356064a = iVar;
    }

    @Override // bq2.a
    public void onAuthCancel() {
        m2.j("MicroMsg.PluginWalletLock", "face id auth cancel", null);
    }

    @Override // bq2.a
    public void onAuthFail(int i16) {
        m2.j("MicroMsg.PluginWalletLock", "face id auth fail: %s", Integer.valueOf(i16));
        i iVar = this.f356064a;
        if (i16 == -2) {
            m2.j("MicroMsg.PluginWalletLock", "RESULT_FACEID_NO_ENROLLED", null);
            iVar.fa(i16, a3.f181960a.getString(R.string.n2x));
        }
        if (i16 == 2005) {
            m2.j("MicroMsg.PluginWalletLock", "RESULT_SENSOR_ERROR", null);
            iVar.fa(i16, a3.f181960a.getString(R.string.n2u));
            return;
        }
        if (i16 == 2007) {
            m2.j("MicroMsg.PluginWalletLock", "RESULT_KEY_INVALID", null);
            iVar.fa(i16, a3.f181960a.getString(R.string.n2w));
            return;
        }
        if (i16 == 10308) {
            m2.j("MicroMsg.PluginWalletLock", "RESULT_TOO_MANY_TRIAL", null);
            iVar.fa(i16, a3.f181960a.getString(R.string.n2v));
            return;
        }
        switch (i16) {
            case 2000:
                m2.j("MicroMsg.PluginWalletLock", "RESULT_USER_CANCEL", null);
                break;
            case 2001:
                m2.j("MicroMsg.PluginWalletLock", "RESULT_TIMEOUT", null);
                iVar.fa(i16, a3.f181960a.getString(R.string.n2w));
                break;
            case 2002:
                m2.j("MicroMsg.PluginWalletLock", "RESULT_NO_MATCH", null);
                iVar.fa(i16, a3.f181960a.getString(R.string.n2w));
                break;
        }
    }

    @Override // bq2.a
    public void onAuthSuccess(int i16, int i17) {
        m2.j("MicroMsg.PluginWalletLock", "face id auth success", null);
        this.f356064a.ga();
    }
}
