package kx2;

import android.content.Intent;
import android.os.RemoteException;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f294479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f294480e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f294481f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f294482g;

    public f(i iVar, String str, q3 q3Var, h hVar) {
        this.f294482g = iVar;
        this.f294479d = str;
        this.f294480e = q3Var;
        this.f294481f = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = new j(0, "Inventory refresh successful.");
        Intent intent = new Intent();
        try {
            int iB = i.b(this.f294482g, intent, this.f294479d);
            if (iB != 0) {
                jVar = new j(iB, "Error refreshing inventory (querying owned items).");
            }
        } catch (RemoteException e16) {
            m2.n("MicroMsg.IabHelper", e16, "", new Object[0]);
            jVar = new j(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "Remote exception while refreshing inventory.");
        } catch (JSONException e17) {
            m2.n("MicroMsg.IabHelper", e17, "", new Object[0]);
            jVar = new j(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR, "Error parsing JSON response while refreshing inventory.");
        }
        intent.putExtra("RESPONSE_CODE", jVar.a());
        this.f294480e.post(new e(this, jVar, intent));
    }
}
