package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.tools.json.JsonEncoder;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.internal.bn;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayer;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.UrlTileProvider;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class qh {

    /* renamed from: d */
    private static final int f32365d = 256;

    /* renamed from: e */
    private static final String f32366e = "custom-layer";

    /* renamed from: f */
    private static final String f32367f = "layer-infos";

    /* renamed from: a */
    public re f32368a;

    /* renamed from: c */
    public int f32370c;

    /* renamed from: g */
    private Context f32371g;

    /* renamed from: h */
    private SharedPreferences f32372h;

    /* renamed from: b */
    public List<qi> f32369b = new ArrayList();

    /* renamed from: i */
    private Set<a> f32373i = new HashSet();

    /* renamed from: com.tencent.mapsdk.internal.qh$1 */
    public class AnonymousClass1 extends UrlTileProvider {

        /* renamed from: a */
        final /* synthetic */ qi f32374a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(qi qiVar) {
            super(256, 256);
            this.f32374a = qiVar;
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.model.UrlTileProvider
        public final URL getTileUrl(int i16, int i17, int i18) {
            qi qiVar = this.f32374a;
            if (i18 <= qiVar.f32383c && i18 >= qiVar.f32384d) {
                try {
                    return new URL(this.f32374a.a(i16, i17, i18));
                } catch (MalformedURLException unused) {
                }
            }
            return null;
        }
    }

    public class a implements JsonEncoder, JsonParser {

        /* renamed from: b */
        private static final String f32376b = "id";

        /* renamed from: c */
        private static final String f32377c = "version";

        /* renamed from: d */
        private String f32379d;

        /* renamed from: e */
        private String f32380e;

        private a() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f32379d;
            if (str == null ? aVar.f32379d != null : !str.equals(aVar.f32379d)) {
                return false;
            }
            String str2 = this.f32380e;
            String str3 = aVar.f32380e;
            return str2 != null ? str2.equals(str3) : str3 == null;
        }

        public int hashCode() {
            String str = this.f32379d;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f32380e;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // com.tencent.map.tools.json.JsonParser
        public void parse(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f32379d = jSONObject.optString("id");
                this.f32380e = jSONObject.optString("version");
            }
        }

        @Override // com.tencent.map.tools.json.JsonEncoder
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f32379d);
                jSONObject.put("version", this.f32380e);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public /* synthetic */ a(qh qhVar, byte b16) {
            this();
        }
    }

    public qh(Context context, re reVar, bn.b bVar) {
        this.f32371g = context;
        this.f32368a = reVar;
        this.f32370c = reVar.f32588h.N;
        this.f32372h = ku.a(context, "custom-layer." + bVar.c());
        b();
    }

    private CustomLayer a(CustomLayerOptions customLayerOptions) {
        int i16;
        if (this.f32368a == null) {
            return null;
        }
        customLayerOptions.getLayerId();
        lb.b(kx.f31638a, this.f32370c);
        re reVar = this.f32368a;
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        String str = "custom_layer_" + li.a(customLayerOptions.getLayerId());
        tileOverlayOptions.diskCacheDir(str);
        tileOverlayOptions.reuseTile(true);
        tileOverlayOptions.levelOffset(0);
        qi qiVarA = a(customLayerOptions.getLayerId());
        lb.a(kx.f31638a, "cache_dir", (Object) str, this.f32370c);
        if (qiVarA != null) {
            lb.a(kx.f31638a, ProviderConstants.API_COLNAME_FEATURE_VERSION, (Object) qiVarA.f32382b, this.f32370c);
            lb.a(kx.f31638a, "minZoom", Integer.valueOf(qiVarA.f32384d), this.f32370c);
            lb.a(kx.f31638a, "maxZoom", Integer.valueOf(qiVarA.f32383c), this.f32370c);
            lb.a(kx.f31638a, "layerId", (Object) qiVarA.f32381a, this.f32370c);
            tileOverlayOptions.tileProvider(new AnonymousClass1(qiVarA));
            tileOverlayOptions.versionInfo(qiVarA.f32382b);
        }
        qz qzVarA = reVar.a(tileOverlayOptions);
        qi qiVarA2 = a(customLayerOptions.getLayerId());
        if (qzVarA == null || qiVarA2 == null) {
            return null;
        }
        if (qiVarA2.f32385e) {
            qzVarA.a(true);
            qiVarA2.f32385e = false;
        }
        int i17 = qiVarA2.f32384d;
        int i18 = qiVarA2.f32383c;
        re reVar2 = qzVarA.f32566q;
        if (reVar2 != null && (i16 = qzVarA.f32565p) >= 0) {
            reVar2.a(i16, i17, i18);
        }
        qzVarA.a(qiVarA2.f32384d, qiVarA2.f32383c);
        this.f32368a.f32588h.f30440e.c().f31206a++;
        lb.d(kx.f31638a, this.f32370c);
        return new at(qzVarA);
    }

    private void b() {
        SharedPreferences sharedPreferences = this.f32372h;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(f32367f, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    try {
                        this.f32373i.add((a) JsonUtils.parseToModel(jSONArray.getJSONObject(i16), a.class, this));
                    } catch (JSONException unused) {
                    }
                }
            } catch (JSONException unused2) {
            }
        }
    }

    private TileOverlayOptions b(CustomLayerOptions customLayerOptions) {
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        String str = "custom_layer_" + li.a(customLayerOptions.getLayerId());
        tileOverlayOptions.diskCacheDir(str);
        tileOverlayOptions.reuseTile(true);
        tileOverlayOptions.levelOffset(0);
        qi qiVarA = a(customLayerOptions.getLayerId());
        lb.a(kx.f31638a, "cache_dir", (Object) str, this.f32370c);
        if (qiVarA != null) {
            lb.a(kx.f31638a, ProviderConstants.API_COLNAME_FEATURE_VERSION, (Object) qiVarA.f32382b, this.f32370c);
            lb.a(kx.f31638a, "minZoom", Integer.valueOf(qiVarA.f32384d), this.f32370c);
            lb.a(kx.f31638a, "maxZoom", Integer.valueOf(qiVarA.f32383c), this.f32370c);
            lb.a(kx.f31638a, "layerId", (Object) qiVarA.f32381a, this.f32370c);
            tileOverlayOptions.tileProvider(new AnonymousClass1(qiVarA));
            tileOverlayOptions.versionInfo(qiVarA.f32382b);
        }
        return tileOverlayOptions;
    }

    public final qi a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (qi qiVar : this.f32369b) {
            if (qiVar != null && str.equals(qiVar.f32381a)) {
                return qiVar;
            }
        }
        return null;
    }

    public final void a() {
        boolean z16;
        boolean z17;
        if (this.f32373i.isEmpty() && !this.f32369b.isEmpty()) {
            z16 = false;
            for (qi qiVar : this.f32369b) {
                a aVar = new a(this, (byte) 0);
                aVar.f32379d = qiVar.f32381a;
                aVar.f32380e = qiVar.f32382b;
                this.f32373i.add(aVar);
                z16 = true;
            }
        } else {
            z16 = false;
            for (qi qiVar2 : this.f32369b) {
                Iterator<a> it = this.f32373i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z17 = false;
                        break;
                    }
                    a next = it.next();
                    if (next.f32379d.equals(qiVar2.f32381a)) {
                        if (!next.f32380e.equalsIgnoreCase(qiVar2.f32382b)) {
                            qiVar2.f32385e = true;
                            next.f32380e = qiVar2.f32382b;
                        }
                        z17 = true;
                    }
                }
                if (!z17) {
                    a aVar2 = new a(this, (byte) 0);
                    aVar2.f32379d = qiVar2.f32381a;
                    aVar2.f32380e = qiVar2.f32382b;
                    this.f32373i.add(aVar2);
                    z16 = true;
                }
            }
        }
        if (z16) {
            ku.a(this.f32372h).a(f32367f, JsonUtils.collectionToJson(this.f32373i));
        }
    }

    private void a(qg qgVar) {
        if (qgVar == null || !qgVar.f32363a) {
            return;
        }
        this.f32369b.clear();
        this.f32369b.addAll(qgVar.f32364b);
        a();
    }
}
