package e84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes14.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f219772d;

    public g(h hVar) {
        this.f219772d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = new LinkedList();
        h hVar = this.f219772d;
        synchronized (hVar.f219778e) {
            m2.j("MicroMsg.TingTPResourceLoader", "processPendingRequests mRequestQueue size " + hVar.f219788o.size(), null);
            if (hVar.f219788o.isEmpty()) {
                return;
            }
            for (ITPAssetResourceLoadingRequest iTPAssetResourceLoadingRequest : hVar.f219788o) {
                o.d(iTPAssetResourceLoadingRequest);
                if (h.a(hVar, iTPAssetResourceLoadingRequest)) {
                    iTPAssetResourceLoadingRequest.finishLoading();
                    linkedList.add(iTPAssetResourceLoadingRequest);
                }
            }
            h hVar2 = this.f219772d;
            hVar2.getClass();
            if (linkedList.isEmpty()) {
                return;
            }
            synchronized (hVar2.f219778e) {
                int size = hVar2.f219788o.size();
                hVar2.f219788o.removeAll(n0.V0(linkedList));
                m2.j("MicroMsg.TingTPResourceLoader", "removeRequestList before:" + size + ", after:" + hVar2.f219788o.size(), null);
                if (!hVar2.f219788o.isEmpty()) {
                    hVar2.e();
                }
            }
        }
    }
}
