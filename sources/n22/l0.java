package n22;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ShowPhoneMenuEvent;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.fav.ui.z9;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.repairer.config.location.RepairerConfigPOIEnablePrefetchList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.pigeon.finder.FlutterError;
import com.tencent.pigeon.finder.POIFlutterAPI;
import com.tencent.pigeon.finder.POIFlutterDataReport;
import com.tencent.pigeon.finder.POINativeAPI;
import com.tencent.pigeon.finder.POINativeParamKey;
import com.tencent.pigeon.finder.POIUserLocationInfo;
import dl.qu;
import dl.x3;
import dz0.a8;
import dz0.na;
import dz0.w6;
import fk2.f3;
import fk2.t4;
import i90.u0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import md2.j4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.i9;
import pp2.l8;
import pp2.qa;
import q40.b1;
import q40.e1;
import q40.v0;
import q40.w0;
import q40.x0;
import q40.y0;
import q40.z0;
import qo4.w1;
import sf2.c3;
import sf2.i4;
import sf2.j5;
import tw4.u7;
import v52.f1;
import vz1.b4;
import vz1.d4;
import wq4.ah2;
import wq4.al2;
import wq4.bh2;
import wq4.bm0;
import wq4.eo;
import wq4.jp1;
import wq4.kw5;
import wq4.mx3;
import wq4.tl0;
import wq4.w74;
import wq4.wg2;
import wq4.zg0;
import x52.nl;
import yc2.u1;

/* loaded from: classes2.dex */
public final class l0 implements FlutterPlugin, POINativeAPI {

    /* renamed from: d, reason: collision with root package name */
    public final int f308302d;

    /* renamed from: e, reason: collision with root package name */
    public final int f308303e;

    /* renamed from: f, reason: collision with root package name */
    public POIFlutterAPI f308304f;

    /* renamed from: g, reason: collision with root package name */
    public POIFlutterDataReport f308305g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f308306h;

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f308307i;

    /* renamed from: m, reason: collision with root package name */
    public final WeakReference f308308m;

    /* renamed from: n, reason: collision with root package name */
    public FinderPoiFeedLoader f308309n;

    /* renamed from: o, reason: collision with root package name */
    public long f308310o;

    /* renamed from: p, reason: collision with root package name */
    public final Map f308311p;

    /* renamed from: q, reason: collision with root package name */
    public final Map f308312q;

    /* renamed from: r, reason: collision with root package name */
    public final h0 f308313r;

    public l0(int i16, int i17, AppCompatActivity context, m0 delegate) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f308302d = i16;
        this.f308303e = i17;
        this.f308306h = true;
        this.f308311p = new LinkedHashMap();
        this.f308312q = new LinkedHashMap();
        this.f308307i = new WeakReference(context);
        this.f308308m = new WeakReference(delegate);
        this.f308313r = new h0(this);
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ref_commenscene", this.f308303e);
        jSONObject.put("ref_json", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.pigeon.finder.POIStreamUpdateData b(int r9, int r10, com.tencent.mm.plugin.finder.feed.model.internal.IResponse r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n22.l0.b(int, int, com.tencent.mm.plugin.finder.feed.model.internal.IResponse, boolean):com.tencent.pigeon.finder.POIStreamUpdateData");
    }

    public final al2 c() {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f308307i.get();
        if (appCompatActivity == null) {
            return null;
        }
        return ((a8) ((i9) bv4.n0.c(i9.class))).aa(appCompatActivity);
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void callNativeShowMoreMenuPanel() {
        r40.m0 m0Var;
        m0 m0Var2 = (m0) this.f308308m.get();
        if (m0Var2 != null) {
            FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var2;
            r40.i0 i0Var = (r40.i0) bv4.n0.c(r40.i0.class);
            WeakReference weakReference = finderFlutterPOIActivity.f96075r;
            Activity context = weakReference != null ? (FragmentActivity) weakReference.get() : null;
            if (context == null) {
                context = finderFlutterPOIActivity.getContainerActivity();
            }
            e eVar = new e(finderFlutterPOIActivity);
            b1 b1Var = (b1) i0Var;
            b1Var.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            i1 i1Var = new i1((Context) context, 0, false);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Integer num = finderFlutterPOIActivity.f96082u1;
            int iIntValue = num != null ? num.intValue() : 0;
            LocationInfo locationInfo = eVar.f308270a;
            if ((iIntValue == 6 || iIntValue == 8 || iIntValue == 11) && d0.a(locationInfo)) {
                linkedHashSet.add(new r40.p0(r40.o0.f341901e, true));
            } else {
                linkedHashSet.add(new r40.p0(r40.o0.f341900d, FinderFlutterPOIActivity.U6(finderFlutterPOIActivity)));
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Integer num2 = finderFlutterPOIActivity.f96082u1;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            linkedHashSet2.add(new r40.p0(r40.o0.f341902f, false));
            if (iIntValue2 != 4 && !x8.K0(locationInfo.f135918h) && !d0.a(locationInfo)) {
                linkedHashSet2.add(new r40.p0(r40.o0.f341903g, FinderFlutterPOIActivity.U6(finderFlutterPOIActivity)));
            }
            r40.m0 m0Var3 = new r40.m0(linkedHashSet, linkedHashSet2, eVar.f308270a, (FinderFlutterPOIActivity.U6(finderFlutterPOIActivity) || d0.a(locationInfo)) ? false : true, new c(eVar), new d(eVar));
            if (m0Var3.f341896d) {
                ((com.tencent.mm.pluginsdk.forward.m) ((w1) bv4.n0.c(w1.class))).getClass();
                m0Var = m0Var3;
                new com.tencent.mm.pluginsdk.forward.m().ga(context, i1Var, 1, null, new v0(m0Var3.f341895c, context, m0Var3, b1Var));
            } else {
                m0Var = m0Var3;
            }
            i1Var.f198461i = new w0(m0Var, b1Var);
            i1Var.f198469q = new x0(b1Var, context, m0Var);
            i1Var.f198463m = new y0(m0Var, b1Var);
            i1Var.f198475t = new z0(b1Var, context, m0Var);
            i1Var.u();
        }
    }

    public final long d(long j16, long j17, long j18, long j19) {
        FinderPoiFeedLoader finderPoiFeedLoaderF = f((int) j18, (int) j19);
        if (j17 <= 0) {
            return j16;
        }
        Integer num = finderPoiFeedLoaderF.f101682q;
        int iIntValue = num != null ? num.intValue() : 0;
        long j26 = j16 + iIntValue;
        return finderPoiFeedLoaderF.getDataList().get(iIntValue) instanceof i4 ? j26 + 1 : j26;
    }

    public final String e(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        return sb6.toString();
    }

    public final FinderPoiFeedLoader f(int i16, int i17) {
        bh2 bh2Var;
        LinkedList list;
        String strE = e(i16, i17);
        Map map = this.f308311p;
        FinderPoiFeedLoader finderPoiFeedLoader = (FinderPoiFeedLoader) ((LinkedHashMap) map).get(strE);
        if (finderPoiFeedLoader == null) {
            finderPoiFeedLoader = new FinderPoiFeedLoader(c());
            finderPoiFeedLoader.onAlive();
            FinderPoiFeedLoader finderPoiFeedLoader2 = this.f308309n;
            if (finderPoiFeedLoader2 != null) {
                int integer = 0;
                ah2 ah2Var = (finderPoiFeedLoader2 == null || (bh2Var = finderPoiFeedLoader2.f101686u) == null || (list = bh2Var.getList(0)) == null) ? null : (ah2) list.get(i16);
                finderPoiFeedLoader.f101677i = ah2Var != null ? ah2Var.getInteger(0) : 0;
                finderPoiFeedLoader.f101678m = i16;
                finderPoiFeedLoader.setLastBuffer(null);
                FinderPoiFeedLoader finderPoiFeedLoader3 = this.f308309n;
                kotlin.jvm.internal.o.d(finderPoiFeedLoader3);
                finderPoiFeedLoader.f101673e = finderPoiFeedLoader3.f101673e;
                FinderPoiFeedLoader finderPoiFeedLoader4 = this.f308309n;
                kotlin.jvm.internal.o.d(finderPoiFeedLoader4);
                finderPoiFeedLoader.f101681p = finderPoiFeedLoader4.f101681p;
                FinderPoiFeedLoader finderPoiFeedLoader5 = this.f308309n;
                finderPoiFeedLoader.f101674f = finderPoiFeedLoader5 != null ? finderPoiFeedLoader5.f101674f : null;
                finderPoiFeedLoader.f101675g = finderPoiFeedLoader5 != null ? finderPoiFeedLoader5.f101675g : null;
                if (ah2Var != null && i17 < ah2Var.getList(2).size()) {
                    integer = ((wg2) ah2Var.getList(2).get(i17)).getInteger(0);
                }
                finderPoiFeedLoader.f101680o = integer;
            }
            map.put(strE, finderPoiFeedLoader);
        }
        return finderPoiFeedLoader;
    }

    public final void g(kw5 location, l8 fromType, long j16, Integer num, int i16, String bypassBuffer, di5.p onSucceed, di5.a onFailed) {
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(fromType, "fromType");
        kotlin.jvm.internal.o.g(bypassBuffer, "bypassBuffer");
        kotlin.jvm.internal.o.g(onSucceed, "onSucceed");
        kotlin.jvm.internal.o.g(onFailed, "onFailed");
        this.f308310o = SystemClock.elapsedRealtime();
        boolean z16 = fromType != l8.f329501e && new RepairerConfigPOIEnablePrefetchList().o();
        Integer num2 = (num == null || num.intValue() == 0) ? 124 : num;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        FinderPoiFeedLoader finderPoiFeedLoaderA = FinderPoiFeedLoader.A.a(location, j16, fromType, num2, Integer.valueOf(i16), c(), z16, bypassBuffer);
        h0Var.f292782d = finderPoiFeedLoaderA;
        if (finderPoiFeedLoaderA != null) {
            String strE = e(0, i16);
            if (finderPoiFeedLoaderA != null) {
                this.f308311p.put(strE, finderPoiFeedLoaderA);
            }
        } else {
            FinderPoiFeedLoader finderPoiFeedLoaderF = f(0, i16);
            h0Var.f292782d = finderPoiFeedLoaderF;
            finderPoiFeedLoaderF.f101677i = 0;
            finderPoiFeedLoaderF.setLastBuffer(null);
            Object obj = h0Var.f292782d;
            ((FinderPoiFeedLoader) obj).f101673e = location;
            ((FinderPoiFeedLoader) obj).f101681p = j16;
            ((FinderPoiFeedLoader) obj).f101674f = fromType;
            FinderPoiFeedLoader finderPoiFeedLoader = (FinderPoiFeedLoader) obj;
            finderPoiFeedLoader.getClass();
            finderPoiFeedLoader.f101691z = bypassBuffer;
            if (num == null || num.intValue() == 0) {
                ((FinderPoiFeedLoader) h0Var.f292782d).f101675g = 124;
            } else {
                ((FinderPoiFeedLoader) h0Var.f292782d).f101675g = num;
            }
            ((FinderPoiFeedLoader) h0Var.f292782d).f101680o = i16;
        }
        ((FinderPoiFeedLoader) h0Var.f292782d).onAlive();
        this.f308309n = (FinderPoiFeedLoader) h0Var.f292782d;
        m2.j("FinderPOIPlugin", "requestPoiStream start", null);
        ((FinderPoiFeedLoader) h0Var.f292782d).registerFetchDoneListener(new j0(this, location, h0Var, i16, onSucceed, onFailed));
        Object obj2 = h0Var.f292782d;
        if (((FinderPoiFeedLoader) obj2).f101685t) {
            return;
        }
        ((FinderPoiFeedLoader) obj2).requestRefresh();
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public POIUserLocationInfo getUserLocationInfoFromNativeMap() {
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var == null) {
            return null;
        }
        di5.a aVar = ((FinderFlutterPOIActivity) m0Var).N;
        LocationInfo locationInfo = aVar != null ? (LocationInfo) aVar.invoke() : null;
        if (locationInfo == null || !locationInfo.a()) {
            m2.j("MicroMsg.FinderFlutterPOIActivity", "getUserLocationFromMap: not Valid", null);
            return null;
        }
        POIUserLocationInfo pOIUserLocationInfo = new POIUserLocationInfo(locationInfo.f135916f, locationInfo.f135915e, 0.0d, 0.0d);
        pOIUserLocationInfo.getLatitude();
        pOIUserLocationInfo.getLongitude();
        return pOIUserLocationInfo;
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void makePhoneCall(String phoneNumber) {
        kotlin.jvm.internal.o.g(phoneNumber, "phoneNumber");
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f308307i.get();
        if (appCompatActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        ShowPhoneMenuEvent showPhoneMenuEvent = new ShowPhoneMenuEvent();
        qu quVar = showPhoneMenuEvent.f52124g;
        quVar.f213950a = appCompatActivity;
        quVar.f213951b = phoneNumber;
        quVar.f213953d = bundle;
        showPhoneMenuEvent.e();
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onAddressEntranceTap() throws Resources.NotFoundException {
        FinderFlutterPOIActivity finderFlutterPOIActivity;
        bo2.q qVar;
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var == null || (qVar = (finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var).F) == null) {
            return;
        }
        FinderDraggableLayout.b(qVar, true, null, false, new j(finderFlutterPOIActivity), 6, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        POINativeAPI.Companion companion = POINativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        POINativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f308304f = new POIFlutterAPI(binaryMessenger2, null, 2, null);
        BinaryMessenger binaryMessenger3 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger3, "getBinaryMessenger(...)");
        this.f308305g = new POIFlutterDataReport(binaryMessenger3, null, 2, null);
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onChangeFavoriteState(boolean z16) {
        Intent intent;
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var != null) {
            FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var;
            finderFlutterPOIActivity.f96084w = z16;
            finderFlutterPOIActivity.f96085x = ((z9) ((b4) bv4.n0.c(b4.class))).aa(finderFlutterPOIActivity.Y6());
            m2.j("MicroMsg.FinderFlutterPOIActivity", "doFavorite favId=" + finderFlutterPOIActivity.f96085x + ", isFavorite=" + finderFlutterPOIActivity.f96084w, null);
            if (!finderFlutterPOIActivity.f96084w) {
                DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
                int i16 = finderFlutterPOIActivity.f96085x;
                x3 x3Var = deleteFavoriteEvent.f51431g;
                x3Var.f214547b = i16;
                x3Var.f214548c = 9;
                x3Var.f214549d = "";
                deleteFavoriteEvent.e();
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("kfavorite", true);
            kw5 kw5Var = finderFlutterPOIActivity.f96081u;
            if (kw5Var != null) {
                String string = kw5Var.getString(3);
                intent2.putExtra("kPoiName", string != null ? string : "");
                intent2.putExtra("kwebmap_slat", kw5Var.getFloat(1));
                intent2.putExtra("kwebmap_lng", kw5Var.getFloat(0));
                intent2.putExtra("Kwebmap_locaion", kw5Var.getString(4));
                intent2.putExtra("kPoiid", kw5Var.getString(5));
                intent2.putExtra("KIsFromPoiList", kw5Var.getBoolean(16));
                intent2.putExtra("KPoiCategoryTips", kw5Var.getString(17));
                intent2.putExtra("kPoiBusinessHour", kw5Var.getString(18));
                intent2.putExtra("KPoiPhone", kw5Var.getString(19));
                intent2.putExtra("KPoiPriceTips", kw5Var.getFloat(20));
            }
            AppCompatActivity context = finderFlutterPOIActivity.getContext();
            if (context != null && (intent = context.getIntent()) != null) {
                String stringExtra = intent.getStringExtra("kBuildingID");
                if (stringExtra != null) {
                    intent2.putExtra("kBuildingID", stringExtra);
                }
                String stringExtra2 = intent.getStringExtra("kFloorName");
                if (stringExtra2 != null) {
                    intent2.putExtra("kFloorName", stringExtra2);
                }
                String stringExtra3 = intent.getStringExtra("kRemark");
                if (stringExtra3 != null) {
                    intent2.putExtra("kRemark", stringExtra3);
                }
            }
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            ((y1) ((d4) bv4.n0.c(d4.class))).getClass();
            x1.l(doFavoriteEvent, intent2);
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            tl0 tl0Var = d4Var.f212557a;
            bm0 bm0Var = tl0Var != null ? tl0Var.f410836d : null;
            if (bm0Var != null) {
                bm0Var.i(finderFlutterPOIActivity.Y6());
            }
            d4Var.f212565i = finderFlutterPOIActivity.getContext();
            d4Var.f212569m = 42;
            doFavoriteEvent.e();
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onChangeScrollState(boolean z16) {
        this.f308306h = z16;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        POINativeAPI.Companion companion = POINativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        POINativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f308304f = null;
        this.f308305g = null;
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onETATap(String weAppId, String weAppUrl) {
        kotlin.jvm.internal.o.g(weAppId, "weAppId");
        kotlin.jvm.internal.o.g(weAppUrl, "weAppUrl");
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var != null) {
            r40.g0 g0Var = (r40.g0) bv4.n0.c(r40.g0.class);
            AppCompatActivity context = ((FinderFlutterPOIActivity) m0Var).getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q40.o0 o0Var = (q40.o0) g0Var;
            o0Var.getClass();
            b5 b5Var = (b5) bv4.n0.c(b5.class);
            if (b5Var == null) {
                m2.e(o0Var.f332989d, "jumpNavigation: failed", null);
                return;
            }
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = weAppId;
            w0Var.f275954c = 0;
            w0Var.f275960f = weAppUrl;
            w0Var.f275967k = 1146;
            ((oc) b5Var).Ia(context, w0Var);
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onFeedExpose(long j16, long j17, long j18, long j19, boolean z16, double d16, double d17, double d18, double d19) throws JSONException {
        FinderPoiFeedLoader finderPoiFeedLoader;
        BaseFinderFeed baseFinderFeed;
        long j26;
        long jCurrentTimeMillis;
        FinderPoiFeedLoader finderPoiFeedLoaderF = f((int) j18, (int) j19);
        long jD = d(j16, j17, j18, j19);
        if (jD >= finderPoiFeedLoaderF.getDataList().size()) {
            m2.e("FinderPOIPlugin", "onFeedExpose - indexInTotalList:" + jD + " is out of range:" + finderPoiFeedLoaderF.getDataList().size(), null);
            return;
        }
        int i16 = (int) jD;
        Object obj = finderPoiFeedLoaderF.getDataList().get(i16);
        BaseFinderFeed baseFinderFeed2 = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed2 == null) {
            m2.e("FinderPOIPlugin", "cannot get feed at indexInTotalList: " + jD + ", sectionIndex: " + j17 + ", tabIndex: " + j18, null);
            return;
        }
        Map map = this.f308312q;
        if (z16) {
            finderPoiFeedLoader = finderPoiFeedLoaderF;
        } else {
            finderPoiFeedLoader = finderPoiFeedLoaderF;
            map.put(Long.valueOf(baseFinderFeed2.getItemId()), Long.valueOf(System.currentTimeMillis()));
        }
        p0[] p0VarArr = p0.f308320d;
        int i17 = z16 ? 0 : 1;
        m2.j("FinderPOIPlugin", "reportFlowExpose, itemIndex: " + j16 + ", sectionIndex: " + j17 + ", indexInTotalList:" + jD + " tabIndex: " + j18 + ", isEnd: " + z16, null);
        if (z16) {
            Long l16 = (Long) ((LinkedHashMap) map).get(Long.valueOf(baseFinderFeed2.getItemId()));
            if (l16 == null) {
                m2.e("FinderPOIPlugin", "feed at itemIndex: " + j16 + ", sectionIndex: " + j17 + ", indexInTotalList:" + jD + " tabIndex: " + j18 + " has no expose timestamp!", null);
                return;
            }
            long jLongValue = l16.longValue();
            map.remove(Long.valueOf(baseFinderFeed2.getItemId()));
            jCurrentTimeMillis = System.currentTimeMillis();
            j26 = jLongValue;
            baseFinderFeed = null;
        } else {
            baseFinderFeed = null;
            j26 = 0;
            jCurrentTimeMillis = 0;
        }
        al2 al2VarC = c();
        if (al2VarC == null) {
            return;
        }
        t4 t4Var = new t4(baseFinderFeed2.getItemId(), j26, baseFinderFeed2.getFeedObject());
        t4Var.f230650h = jCurrentTimeMillis;
        t4Var.f230648f = new c75.v0((int) d16, (int) d18, (int) d19);
        fk2.o0.f230513q.d(al2VarC, t4Var, baseFinderFeed2.getUdfKv(), !z16);
        w74 w74Var = new w74();
        w74Var.set(0, Long.valueOf(baseFinderFeed2.getItemId()));
        w74Var.set(6, Integer.valueOf(i16));
        w74Var.set(4, ((f3) bv4.n0.c(f3.class)).Md(baseFinderFeed2.getItemId(), al2VarC.getInteger(5)));
        w74Var.set(11, Integer.valueOf(i17));
        w74Var.set(5, Integer.valueOf((int) (jCurrentTimeMillis - j26)));
        c3 c3Var = c3.f355288d;
        c3Var.f(w74Var, al2VarC.getInteger(5), al2VarC.getInteger(7));
        LinkedList linkedList = new LinkedList();
        linkedList.add(w74Var);
        c3Var.d(linkedList);
        Object obj2 = finderPoiFeedLoader.getDataList().get(i16);
        if (obj2 instanceof BaseFinderFeed) {
            baseFinderFeed = (BaseFinderFeed) obj2;
        }
        if (baseFinderFeed == null || !j4.f304079a.C(baseFinderFeed)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.o1((qa) mVarC, baseFinderFeed, u1.f434586f, String.valueOf(this.f308302d), a(), null, 16, null);
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onFeedTap(long j16, long j17, long j18, long j19, String visibleCellsInfoJSON) throws JSONException {
        String str;
        j5 j5Var;
        String str2;
        int i16;
        FinderPoiFeedLoader finderPoiFeedLoader;
        String str3;
        int i17;
        String str4;
        FinderItem feedObject;
        FinderItem feedObject2;
        String nickName;
        kotlin.jvm.internal.o.g(visibleCellsInfoJSON, "visibleCellsInfoJSON");
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f308307i.get();
        if (appCompatActivity == null) {
            return;
        }
        FinderPoiFeedLoader finderPoiFeedLoaderF = f((int) j18, (int) j19);
        long jD = d(j16, j17, j18, j19);
        if (jD >= finderPoiFeedLoaderF.getDataList().size()) {
            m2.e("FinderPOIPlugin", "indexInTotalList:" + jD + " is out of range", null);
            return;
        }
        int i18 = (int) jD;
        j5 j5Var2 = (j5) finderPoiFeedLoaderF.getDataList().get(i18);
        if (!(j5Var2 instanceof BaseFinderFeed)) {
            m2.e("FinderPOIPlugin", "feed is not a BaseFinderFeed", null);
            return;
        }
        m2.j("FinderPOIPlugin", "onFeedTap, itemIndex: " + j16 + ", sectionIndex: " + j17 + ", indexInTotalList:" + jD + ", tabIndex: " + j18, null);
        al2 al2VarC = c();
        fk2.i0 i0Var = fk2.i0.f230361a;
        if (al2VarC != null) {
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            str = "getService(...)";
            str2 = "FinderPOIPlugin";
            i16 = i18;
            finderPoiFeedLoader = finderPoiFeedLoaderF;
            f3.vb((f3) mVarC, al2VarC, ((BaseFinderFeed) j5Var2).getFeedObject().getId(), null, 0, null, 0L, visibleCellsInfoJSON, 60, null);
            j5Var = j5Var2;
            i0Var.b(al2VarC, j5Var, 18);
        } else {
            str = "getService(...)";
            j5Var = j5Var2;
            str2 = "FinderPOIPlugin";
            i16 = i18;
            finderPoiFeedLoader = finderPoiFeedLoaderF;
        }
        boolean z16 = ((Number) nl.f420402a.c().p()).intValue() == 1 && !((w6) ((f5) bv4.n0.c(f5.class))).Oe();
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        boolean zC = j4.f304079a.C(baseFinderFeed);
        int i19 = this.f308302d;
        str3 = "";
        if (!zC || z16) {
            j5 j5Var3 = j5Var;
            Intent intent = new Intent();
            a20 a20Var = a20.f118939a;
            if (!((Boolean) ((o32.g) ((oh5.n) a20.G3).getValue()).p()).booleanValue()) {
                FinderPoiFeedLoader finderPoiFeedLoader2 = finderPoiFeedLoader;
                intent.putExtra("FEED_ID", baseFinderFeed.getFeedObject().getId());
                intent.putExtra("FEED_NONCE_ID", baseFinderFeed.getFeedObject().getObjectNonceId());
                intent.putExtra("TITLE_WORDING", "");
                intent.putExtra("GET_REL_SCENE", 17);
                kw5 kw5Var = finderPoiFeedLoader2.f101673e;
                intent.putExtra("POI_LATITUDE", kw5Var != null ? Float.valueOf(kw5Var.getFloat(1)) : Double.valueOf(0.0d));
                kw5 kw5Var2 = finderPoiFeedLoader2.f101673e;
                intent.putExtra("POI_LONGITUDE", kw5Var2 != null ? Float.valueOf(kw5Var2.getFloat(0)) : Double.valueOf(0.0d));
                BaseFeedLoader.saveCacheToIntent$default(finderPoiFeedLoader2, intent, ph5.b0.c(j5Var3), finderPoiFeedLoader2.getLastBuffer(), 0, null, 16, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Pa(appCompatActivity, intent);
                return;
            }
            FinderPoiFeedLoader finderPoiFeedLoader3 = finderPoiFeedLoader;
            kw5 kw5Var3 = finderPoiFeedLoader3.f101673e;
            intent.putExtra("key_location", kw5Var3 != null ? kw5Var3.toByteArray() : null);
            intent.putExtra("key_from_type", l8.f329501e);
            intent.putExtra("key_from_scene", finderPoiFeedLoader3.f101675g);
            intent.putExtra("key_tab_id", finderPoiFeedLoader3.f101677i);
            intent.putExtra("key_enable_mixed_timeline_with_liveroom", z16);
            String stringExtra = intent.getStringExtra("key_extra_info");
            str3 = stringExtra != null ? stringExtra : "";
            JSONObject jSONObject = str3.length() > 0 ? new JSONObject(str3) : new JSONObject();
            jSONObject.put("ref_commentscene", i19);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            intent.putExtra("key_extra_info", wk5.i0.r(string, ",", ";", false));
            BaseFeedLoader.saveCache$default(finderPoiFeedLoader3, intent, i16, null, 4, null);
            if (!((w6) ((f5) bv4.n0.c(f5.class))).ef()) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).yg(appCompatActivity, intent);
                return;
            }
            u0 u0Var = (u0) bv4.n0.c(u0.class);
            e0 e0Var = new e0(appCompatActivity, intent);
            ((h90.z0) u0Var).getClass();
            yp3.k0.h(appCompatActivity, 34359738368L, null, e0Var, 3);
            return;
        }
        if (x8.D0(baseFinderFeed.getFeedObject().getUserName(), np2.c.e(appCompatActivity))) {
            bv4.m mVarC2 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            String str5 = str;
            kotlin.jvm.internal.o.f(mVarC2, str5);
            na naVar = (na) mVarC2;
            long id6 = baseFinderFeed.getFeedObject().getId();
            String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            if (liveInfo == null) {
                liveInfo = new jp1();
            }
            str4 = str5;
            i17 = i19;
            na.n4(naVar, appCompatActivity, id6, objectNonceId, liveInfo, null, null, null, null, baseFinderFeed.c0(), null, null, 1776, null);
            j5Var = j5Var;
        } else {
            i17 = i19;
            str4 = str;
            ArrayList arrayList = new ArrayList();
            arrayList.add(j5Var);
            Intent intent2 = new Intent();
            oh5.l lVarDa = ((f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).da(arrayList, j5Var);
            List list = (List) lVarDa.f319907d;
            int iIntValue = ((Number) lVarDa.f319908e).intValue();
            zg0 zg0Var = new zg0();
            zg0Var.set(0, "");
            zg0Var.set(1, "");
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            mx3 mx3Var = new mx3();
            mx3Var.set(1, Integer.valueOf(i17));
            boolean z17 = j5Var instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed2 = z17 ? (BaseFinderFeed) j5Var : null;
            if (baseFinderFeed2 != null && (feedObject2 = baseFinderFeed2.getFeedObject()) != null && (nickName = feedObject2.getNickName()) != null) {
                str3 = nickName;
            }
            mx3Var.set(2, str3);
            BaseFinderFeed baseFinderFeed3 = z17 ? (BaseFinderFeed) j5Var : null;
            mx3Var.set(5, (baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null) ? null : feedObject.getFeedObject());
            zg0Var.set(6, mx3Var);
            String strA = a();
            bv4.m mVarC3 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC3, str4);
            qa.E1((qa) mVarC3, (BaseFinderFeed) j5Var, -1L, u1.f434591n, String.valueOf(i17), strA, null, 32, null);
            intent2.putExtra("key_chnl_extra", strA);
            ((f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(appCompatActivity, intent2, list, iIntValue, zg0Var, null);
        }
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(appCompatActivity).a(jz.class)).J3();
        bv4.m mVarC4 = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC4, str4);
        f3.vb((f3) mVarC4, al2VarJ3, j5Var.getItemId(), null, 0, null, 0L, visibleCellsInfoJSON, 60, null);
        i0Var.b(al2VarJ3, j5Var, 18);
        m2.j(str2, "onGridItemClick return for live feed, commentScene:" + i17, null);
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onFlutterUIParamUpdate(long j16, double d16) {
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var != null) {
            FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var;
            m2.j("MicroMsg.FinderFlutterPOIActivity", "onFlutterUIParamUpdate: " + j16 + ", " + d16, null);
            long raw = (long) POINativeParamKey.HEAD_VIEW_HEIGHT_ON_SHRINK.getRaw();
            kotlinx.coroutines.x0 x0Var = finderFlutterPOIActivity.f96086x0;
            if (j16 == raw) {
                if (finderFlutterPOIActivity.f96089z) {
                    return;
                }
                k kVar = new k(finderFlutterPOIActivity, d16);
                q2 q2Var = finderFlutterPOIActivity.f96088y0;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                finderFlutterPOIActivity.f96088y0 = kotlinx.coroutines.l.d(x0Var, null, null, new c0(finderFlutterPOIActivity, d16, kVar, null), 3, null);
                return;
            }
            if (j16 != POINativeParamKey.HEAD_VIEW_HEIGHT_ON_EXPAND.getRaw() || finderFlutterPOIActivity.f96087y) {
                return;
            }
            l lVar = new l(finderFlutterPOIActivity, d16);
            q2 q2Var2 = finderFlutterPOIActivity.f96070l1;
            if (q2Var2 != null) {
                o2.a(q2Var2, null, 1, null);
            }
            finderFlutterPOIActivity.f96070l1 = kotlinx.coroutines.l.d(x0Var, null, null, new b0(finderFlutterPOIActivity, d16, lVar, null), 3, null);
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onForwardButtonTap() {
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var != null) {
            FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var;
            if (finderFlutterPOIActivity.f96081u == null) {
                u7.makeText(finderFlutterPOIActivity.getContext(), R.string.f3u, 0).show();
                return;
            }
            if (finderFlutterPOIActivity.S == null) {
                boolean z16 = finderFlutterPOIActivity.f96089z;
                AppCompatActivity context = finderFlutterPOIActivity.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                finderFlutterPOIActivity.S = new p22.m(z16 ? 1 : 0, context, new m(finderFlutterPOIActivity));
            }
            p22.m mVar = finderFlutterPOIActivity.S;
            if (mVar != null) {
                mVar.s();
            }
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onNavigateButtonTap() {
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var != null) {
            FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var;
            kotlinx.coroutines.l.d(finderFlutterPOIActivity.f96086x0, null, null, new n(finderFlutterPOIActivity, null), 3, null);
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onRequestPOIStream(long j16, long j17, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderPoiFeedLoader finderPoiFeedLoaderF = f((int) j16, (int) j17);
        String str = z16 ? "FirstPage" : "NextPage";
        if (finderPoiFeedLoaderF.f101685t) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError("POIStream" + str + "Error", "isRequesting", null, 4, null)))));
            return;
        }
        m2.j("FinderPOIPlugin", "POIStream - start requesting " + str + ". tabIndex:" + j16 + ", filterIndex:" + j17, null);
        h0 h0Var = this.f308313r;
        finderPoiFeedLoaderF.unregisterFetchDoneListener(h0Var);
        finderPoiFeedLoaderF.registerFetchDoneListener(h0Var);
        finderPoiFeedLoaderF.registerFetchDoneListener(new g0(callback, str, finderPoiFeedLoaderF));
        if (z16) {
            finderPoiFeedLoaderF.requestRefresh();
        } else {
            finderPoiFeedLoaderF.requestLoadMore(true);
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void onTakeCarButtonTap() {
        FinderFlutterPOIActivity finderFlutterPOIActivity;
        kw5 kw5Var;
        m0 m0Var = (m0) this.f308308m.get();
        if (m0Var == null || (kw5Var = (finderFlutterPOIActivity = (FinderFlutterPOIActivity) m0Var).f96081u) == null) {
            return;
        }
        String string = kw5Var.getString(5);
        if (string == null) {
            string = "";
        }
        String string2 = kw5Var.getString(3);
        if (string2 == null) {
            string2 = "";
        }
        boolean z16 = kw5Var.getBoolean(16);
        float f16 = kw5Var.getFloat(0);
        float f17 = kw5Var.getFloat(1);
        boolean z17 = finderFlutterPOIActivity.f96071p0;
        r40.j0 j0Var = (r40.j0) bv4.n0.c(r40.j0.class);
        AppCompatActivity context = finderFlutterPOIActivity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e1 e1Var = (e1) j0Var;
        e1Var.getClass();
        bv4.m mVarC = bv4.n0.c(b5.class);
        String str = e1Var.f332952d;
        if (mVarC == null) {
            m2.e(str, "jumpTakeCar: failed", null);
        } else {
            eo eoVar = new eo();
            eoVar.f398336e = "wx65cc950f42e8fff1";
            eoVar.f398338g = "";
            eoVar.f398335d = "gh_ad64296dc8bd@app";
            eoVar.f398340i = "modules/aggretakecar/pages/tripdetail/tripdetail.html?from=locationnew";
            b5 b5Var = (b5) bv4.n0.c(b5.class);
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = eoVar.f398336e;
            w0Var.f275950a = eoVar.f398335d;
            w0Var.f275954c = 0;
            w0Var.f275956d = eoVar.f398341m;
            w0Var.f275960f = eoVar.f398340i;
            w0Var.f275967k = 1146;
            j11.y0 y0Var = new j11.y0();
            y0Var.f275985d = f17;
            y0Var.f275986e = f16;
            y0Var.f275990i = kc.a();
            y0Var.f275988g = "";
            y0Var.f275989h = "";
            y0Var.f275987f = string2;
            if (!x8.K0(string) && z16 && !z17) {
                y0Var.f275991m = string;
            }
            m2.j(str, "openAppBrand,versionType\uff1a%s extra data: %s. poiId:%s isFromPoiList:%s", 0, y0Var.a(), string, Boolean.valueOf(z16));
            w0Var.f275965i = y0Var;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 20, w0Var.f275952b, "", string);
            ((oc) b5Var).Ia(context, w0Var);
        }
        di5.a aVar = finderFlutterPOIActivity.M;
        if (aVar != null) {
        }
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void showSuccessToast(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f308307i.get();
        if (appCompatActivity == null) {
            return;
        }
        int i16 = c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(appCompatActivity);
        b4Var.f198353c = msg;
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void showTextToast(String message) {
        kotlin.jvm.internal.o.g(message, "message");
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f308307i.get();
        if (appCompatActivity == null) {
            return;
        }
        int i16 = c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(appCompatActivity);
        b4Var.f198353c = message;
        b4Var.c();
    }

    @Override // com.tencent.pigeon.finder.POINativeAPI
    public void showTipsDialog(String message, String btnWording) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(btnWording, "btnWording");
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f308307i.get();
        if (appCompatActivity == null) {
            return;
        }
        r1 r1Var = new r1(appCompatActivity);
        r1Var.g(message);
        r1Var.n(btnWording);
        r1Var.l(k0.f308299a);
        r1Var.o();
    }
}
