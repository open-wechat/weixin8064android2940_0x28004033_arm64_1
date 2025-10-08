package n22;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.finder.POIFlutterAPI;
import com.tencent.pigeon.finder.POIFlutterDataReport;
import com.tencent.pigeon.finder.POIStreamUpdateData;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import wq4.ah2;
import wq4.bh2;
import wq4.fx4;
import wq4.hx4;
import wq4.kw5;
import wq4.yw4;
import wq4.zg2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class j0 implements BaseFinderFeedLoader.IFetchDoneListener {

    /* renamed from: a */
    public final /* synthetic */ l0 f308291a;

    /* renamed from: b */
    public final /* synthetic */ kw5 f308292b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f308293c;

    /* renamed from: d */
    public final /* synthetic */ int f308294d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f308295e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f308296f;

    public j0(l0 l0Var, kw5 kw5Var, kotlin.jvm.internal.h0 h0Var, int i16, di5.p pVar, di5.a aVar) {
        this.f308291a = l0Var;
        this.f308292b = kw5Var;
        this.f308293c = h0Var;
        this.f308294d = i16;
        this.f308295e = pVar;
        this.f308296f = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader.IFetchDoneListener
    public void onFetchDone(IResponse response) {
        zw5 zw5Var;
        fx4 fx4Var;
        yw4 yw4Var;
        int i16;
        bh2 bh2Var;
        LinkedList list;
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.h0 h0Var = this.f308293c;
        FinderPoiFeedLoader finderPoiFeedLoader = (FinderPoiFeedLoader) h0Var.f292782d;
        l0 l0Var = this.f308291a;
        l0Var.getClass();
        if (response.getErrCode() == 0 && response.getErrType() == 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - l0Var.f308310o;
            l0Var.f308310o = jElapsedRealtime;
            POIFlutterDataReport pOIFlutterDataReport = l0Var.f308305g;
            if (pOIFlutterDataReport != null) {
                pOIFlutterDataReport.setFeedLoadingTime(jElapsedRealtime, o0.a("setFeedLoadingTime"));
            }
            if (finderPoiFeedLoader.f101686u != null) {
                int i17 = finderPoiFeedLoader.f101687v;
                FinderPoiFeedLoader finderPoiFeedLoader2 = l0Var.f308309n;
                if (finderPoiFeedLoader2 != null && (bh2Var = finderPoiFeedLoader2.f101686u) != null && (list = bh2Var.getList(0)) != null) {
                    Iterator it = list.iterator();
                    i16 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i16 = -1;
                            break;
                        } else {
                            if (((ah2) it.next()).getInteger(0) == i17) {
                                break;
                            } else {
                                i16++;
                            }
                        }
                    }
                } else {
                    i16 = 0;
                }
                bh2 bh2Var2 = finderPoiFeedLoader.f101686u;
                byte[] bArrInitialProtobufBytes = bh2Var2 != null ? bh2Var2.initialProtobufBytes() : null;
                if (bArrInitialProtobufBytes == null) {
                    bArrInitialProtobufBytes = new byte[0];
                }
                byte[] bArr = bArrInitialProtobufBytes;
                int i18 = this.f308294d;
                POIStreamUpdateData pOIStreamUpdateDataB = l0Var.b(i16, i18, response, true);
                POIFlutterAPI pOIFlutterAPI = l0Var.f308304f;
                if (pOIFlutterAPI != null) {
                    pOIFlutterAPI.updateInitPage(bArr, i16, i18, pOIStreamUpdateDataB, o0.a("updateInitPage"));
                }
            } else {
                m2.e("FinderPOIPlugin", "finderpoistream response tabList should not be null!", null);
            }
            Object response2 = response.getResponse();
            zg2 zg2Var = response2 instanceof zg2 ? (zg2) response2 : null;
            hx4 hx4Var = (zg2Var == null || (zw5Var = (zw5) zg2Var.getCustom(4)) == null || (fx4Var = zw5Var.f416444d) == null || (yw4Var = fx4Var.f399475d) == null) ? null : yw4Var.f415577f;
            kw5 kw5Var = this.f308292b;
            this.f308295e.invoke(Float.valueOf(hx4Var != null ? hx4Var.f401130e : kw5Var.getFloat(1)), Float.valueOf(hx4Var != null ? hx4Var.f401129d : kw5Var.getFloat(0)));
        } else {
            m2.e("FinderPOIPlugin", "requestPoiStream failed. error code: " + Integer.valueOf(response.getErrCode()) + ", error message: " + response.getErrMsg(), null);
            this.f308296f.invoke();
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new i0(h0Var, this, l0Var, null), 3, null);
        m2.j("FinderPOIPlugin", "requestPoiStream end", null);
    }
}
