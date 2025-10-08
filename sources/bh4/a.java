package bh4;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeApi;
import com.google.android.gms.wearable.Wearable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: a */
    public final GoogleApiClient f16172a = new GoogleApiClient.Builder(a3.f181960a).addApi(Wearable.API).build();

    public HashSet a() {
        HashSet hashSet = new HashSet();
        NodeApi.GetConnectedNodesResult getConnectedNodesResult = (NodeApi.GetConnectedNodesResult) Wearable.NodeApi.getConnectedNodes(b()).await();
        if (getConnectedNodesResult != null) {
            Iterator<Node> it = getConnectedNodesResult.getNodes().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getId());
            }
        }
        return hashSet;
    }

    public GoogleApiClient b() {
        GoogleApiClient googleApiClient = this.f16172a;
        if (!googleApiClient.isConnected()) {
            m2.j("MicroMsg.Wear.GlobalConnection", "connect to google api client", null);
            ConnectionResult connectionResultBlockingConnect = googleApiClient.blockingConnect(30L, TimeUnit.SECONDS);
            if (!connectionResultBlockingConnect.isSuccess()) {
                m2.e("MicroMsg.Wear.GlobalConnection", "google api client connect error, code=%d, ", Integer.valueOf(connectionResultBlockingConnect.getErrorCode()));
            }
        }
        return googleApiClient;
    }
}
