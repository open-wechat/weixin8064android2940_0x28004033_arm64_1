package sg4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class h implements com.tencent.mm.plugin.walletlock.model.f {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f356065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f356066b;

    public h(i iVar, i iVar2) {
        this.f356066b = iVar;
        this.f356065a = null;
        this.f356065a = new WeakReference(iVar2);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.f
    public void a() {
    }

    @Override // com.tencent.mm.plugin.walletlock.model.f
    public void onResult(int i16, String str) {
        if (this.f356066b.f356072i) {
            m2.j("MicroMsg.PluginWalletLock", "is cancel ignore onResult", null);
            return;
        }
        WeakReference weakReference = this.f356065a;
        if (i16 == 0) {
            m2.j("MicroMsg.PluginWalletLock", "RESULT_OK", null);
            ((i) weakReference.get()).ga();
            return;
        }
        if (i16 == 1) {
            m2.j("MicroMsg.PluginWalletLock", "ERR_NOT_MATCH", null);
            ((i) weakReference.get()).fa(i16, a3.f181960a.getString(R.string.knx));
            return;
        }
        if (i16 == 2) {
            m2.j("MicroMsg.PluginWalletLock", "ERR_SYSTEM_ERROR", null);
            ((i) weakReference.get()).fa(i16, a3.f181960a.getString(R.string.knq));
            return;
        }
        if (i16 == 3) {
            m2.j("MicroMsg.PluginWalletLock", "ERR_TOO_MANY_TRIAL", null);
            ((i) weakReference.get()).fa(i16, a3.f181960a.getString(R.string.knw));
            return;
        }
        if (i16 == 4) {
            m2.j("MicroMsg.PluginWalletLock", "ERR_USER_CANCEL", null);
            return;
        }
        if (i16 == 5) {
            m2.j("MicroMsg.PluginWalletLock", "ERR_TIMEOUT", null);
            ((i) weakReference.get()).fa(i16, a3.f181960a.getString(R.string.knx));
        } else {
            if (i16 != 8) {
                return;
            }
            m2.j("MicroMsg.PluginWalletLock", "ERR_NO_FINGERPRINT", null);
            ((i) weakReference.get()).fa(i16, a3.f181960a.getString(R.string.ko5));
        }
    }
}
