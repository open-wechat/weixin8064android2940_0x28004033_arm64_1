package n22;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.finder.POIFlutterAPI;
import com.tencent.pigeon.finder.POIStreamUpdateData;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class h0 implements BaseFinderFeedLoader.IFetchDoneListener {

    /* renamed from: a */
    public final WeakReference f308284a;

    /* renamed from: b */
    public final /* synthetic */ l0 f308285b;

    public h0(l0 l0Var) {
        this.f308285b = l0Var;
        this.f308284a = new WeakReference(l0Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader.IFetchDoneListener
    public void onFetchDone(IResponse response) {
        POIFlutterAPI pOIFlutterAPI;
        POIFlutterAPI pOIFlutterAPI2;
        kotlin.jvm.internal.o.g(response, "response");
        Object request = response.getRequest();
        FinderPoiFeedLoader finderPoiFeedLoader = request instanceof FinderPoiFeedLoader ? (FinderPoiFeedLoader) request : null;
        if (finderPoiFeedLoader == null) {
            return;
        }
        if (response.getErrCode() != 0) {
            m2.j("FinderPOIPlugin", "finderPOIFlutterInvalidWithErrorCode:" + response.getErrCode() + " tabIndex:" + finderPoiFeedLoader.f101678m, null);
            return;
        }
        boolean z16 = true;
        if (response.getPullType() != 1 && response.getPullType() != 0) {
            z16 = false;
        }
        WeakReference weakReference = this.f308284a;
        if (!z16 && !response.getHasMore()) {
            m2.j("FinderPOIPlugin", "poistream has no more data", null);
            l0 l0Var = (l0) weakReference.get();
            if (l0Var != null && (pOIFlutterAPI2 = l0Var.f308304f) != null) {
                pOIFlutterAPI2.noMorePoiStream(finderPoiFeedLoader.f101678m, finderPoiFeedLoader.f101680o, o0.a("noMorePoiStream"));
            }
        }
        POIStreamUpdateData pOIStreamUpdateDataB = this.f308285b.b(finderPoiFeedLoader.f101678m, finderPoiFeedLoader.f101680o, response, z16);
        l0 l0Var2 = (l0) weakReference.get();
        if (l0Var2 == null || (pOIFlutterAPI = l0Var2.f308304f) == null) {
            return;
        }
        pOIFlutterAPI.appendPoiStream(finderPoiFeedLoader.f101678m, finderPoiFeedLoader.f101680o, pOIStreamUpdateDataB, o0.a("appendPoiStream"));
    }
}
