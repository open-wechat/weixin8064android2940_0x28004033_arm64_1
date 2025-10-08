package jx2;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.gwallet.GWalletQueryProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v3;
import java.util.ArrayList;
import java.util.Iterator;
import kx2.i;
import kx2.j;

/* loaded from: classes11.dex */
public class a implements v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f284476a;

    public a(b bVar) {
        this.f284476a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        GWalletQueryProvider gWalletQueryProvider = this.f284476a.f284477a;
        i iVar = gWalletQueryProvider.f133772d;
        if (iVar == null) {
            return true;
        }
        ArrayList<String> arrayList = gWalletQueryProvider.f133777i;
        c cVar = new c(gWalletQueryProvider);
        iVar.c("query details");
        Intent intent = new Intent();
        if (arrayList == null || arrayList.size() == 0) {
            m2.e("MicroMsg.IabHelper", "query list is empty!", null);
            j jVar = new j(5, "no query list or is empty");
            intent.putExtra("RESPONSE_CODE", 5);
            intent.putExtra("QUERY_DETAIL_INFO", new ArrayList());
            cVar.a(jVar, intent);
            return true;
        }
        try {
            arrayList.size();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Bundle bundleE = ((b7.a) iVar.f294484b).e(3, iVar.f294483a.getPackageName(), "inapp", bundle);
            int iE = iVar.e(bundleE);
            String.valueOf(iE);
            if (iE != 0) {
                j jVar2 = new j(iE, "cannot query details");
                intent.putExtra("RESPONSE_CODE", iE);
                cVar.a(jVar2, intent);
                return true;
            }
            j jVar3 = new j(iE, "query list ok!");
            intent.putExtra("RESPONSE_CODE", iE);
            intent.putExtra("RESPONSE_QUERY_DETAIL_INFO", bundleE.getStringArrayList("DETAILS_LIST"));
            cVar.a(jVar3, intent);
            Iterator<String> it = bundleE.getStringArrayList("DETAILS_LIST").iterator();
            while (it.hasNext()) {
                it.next();
            }
            return true;
        } catch (RemoteException e16) {
            iVar.g("RemoteException while launching query details ");
            m2.n("MicroMsg.IabHelper", e16, "", new Object[0]);
            j jVar4 = new j(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "Remote exception while starting purchase flow");
            intent.putExtra("RESPONSE_CODE", 6);
            intent.putExtra("QUERY_DETAIL_INFO", new ArrayList());
            cVar.a(jVar4, intent);
            return true;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        b bVar = this.f284476a;
        i iVar = bVar.f284477a.f133772d;
        if (iVar != null) {
            iVar.d();
        }
        bVar.f284477a.f133772d = null;
        return true;
    }

    public String toString() {
        return super.toString() + "|onIabSetupFinished";
    }
}
