package com.tencent.mapsdk.internal;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.qc;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaSource;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class so {

    /* renamed from: g */
    public sw f32921g;

    /* renamed from: h */
    boolean f32922h;

    /* renamed from: k */
    public OverSeaTileProvider f32925k;

    /* renamed from: a */
    public int f32915a = sv.f32967a;

    /* renamed from: b */
    public int f32916b = 1000;

    /* renamed from: c */
    public int f32917c = sv.f32969c;

    /* renamed from: d */
    public int f32918d = 0;

    /* renamed from: e */
    public volatile boolean f32919e = false;

    /* renamed from: f */
    public int f32920f = 0;

    /* renamed from: l */
    private String f32926l = null;

    /* renamed from: i */
    public OverSeaSource f32923i = OverSeaSource.DEFAULT;

    /* renamed from: j */
    public Language f32924j = Language.zh;

    /* renamed from: com.tencent.mapsdk.internal.so$1 */
    public class AnonymousClass1 extends ko.a<Boolean> {

        /* renamed from: a */
        final /* synthetic */ Callback f32927a;

        public AnonymousClass1(Callback callback) {
            callback = callback;
        }

        private void a(Boolean bool) {
            callback.callback(bool);
        }

        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
        public final /* bridge */ /* synthetic */ void callback(Object obj) {
            callback.callback((Boolean) obj);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.so$2 */
    public class AnonymousClass2 extends ko.g<Boolean> {

        /* renamed from: a */
        final /* synthetic */ Context f32929a;

        /* renamed from: b */
        final /* synthetic */ OverSeaSource f32930b;

        public AnonymousClass2(Context context, OverSeaSource overSeaSource) {
            this.f32929a = context;
            this.f32930b = overSeaSource;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            LogUtil.c(kx.f31646i, "\u5f00\u59cb\u521d\u59cb\u5316\u914d\u7f6e");
            Context context = this.f32929a;
            OverSeaSource overSeaSource = this.f32930b;
            my myVarA = my.a(context);
            int i16 = AnonymousClass3.f32932a[overSeaSource.ordinal()];
            String strA = i16 != 1 ? i16 != 2 ? null : myVarA.a("worldMapConfig_BING") : myVarA.a(er.f30826g);
            LogUtil.c(kx.f31646i, "\u672c\u5730\u914d\u7f6e\u6570\u636e\uff1a".concat(String.valueOf(strA)));
            if (!hr.a(strA)) {
                try {
                    so.this.f32921g = (sw) JsonUtils.parseToModel(new JSONObject(strA), sw.class, new Object[0]);
                } catch (JSONException e16) {
                    LogUtil.c(kx.f31646i, e16);
                }
                so soVar = so.this;
                soVar.a(soVar.f32921g);
            } else if (kk.a("5.8.3", "4.3.1")) {
                so.this.a(this.f32929a);
            }
            LogUtil.c(kx.f31646i, "\u5b8c\u6210\u521d\u59cb\u5316\u914d\u7f6e");
            return null;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.so$3 */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32932a;

        static {
            int[] iArr = new int[OverSeaSource.values().length];
            f32932a = iArr;
            try {
                iArr[OverSeaSource.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32932a[OverSeaSource.SPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private int e() {
        return this.f32918d;
    }

    private boolean f() {
        return this.f32919e;
    }

    private int g() {
        return this.f32920f;
    }

    private su h() {
        sv svVar;
        sw swVar = this.f32921g;
        if (swVar == null || (svVar = swVar.f32978b) == null) {
            return null;
        }
        return svVar.f32974h;
    }

    private boolean i() {
        return this.f32922h;
    }

    private OverSeaSource j() {
        return this.f32923i;
    }

    private int k() {
        int i16 = AnonymousClass3.f32932a[this.f32923i.ordinal()];
        if (i16 != 1) {
            return i16 != 2 ? 0 : 1;
        }
        return 2;
    }

    private Language l() {
        return this.f32924j;
    }

    private OverSeaTileProvider m() {
        return this.f32925k;
    }

    public final List<ss> c() {
        sw swVar = this.f32921g;
        if (swVar == null) {
            return null;
        }
        if (this.f32925k == null) {
            return c(swVar.f32978b);
        }
        ArrayList arrayList = new ArrayList(c(this.f32921g.f32978b));
        ss ssVar = new ss();
        ssVar.f32951a = new int[]{0, 18};
        ArrayList arrayList2 = new ArrayList();
        st stVar = new st();
        stVar.f32957b = sm.f32894a;
        stVar.f32963h = true;
        stVar.f32956a = 1;
        stVar.f32958c = this.f32925k.getProviderName();
        stVar.f32961f = this.f32925k.getLogo(true);
        stVar.f32962g = this.f32925k.getLogo(false);
        arrayList2.add(stVar);
        ssVar.f32952b = arrayList2;
        arrayList.add(0, ssVar);
        return arrayList;
    }

    public final String d() {
        if (this.f32925k != null) {
            return this.f32925k.getProviderVersion() + File.separator + this.f32924j.name();
        }
        sx sxVarB = b();
        if (sxVarB == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(sxVarB.f32981c);
        String str = File.separator;
        sb6.append(str);
        sb6.append(sxVarB.f32980b);
        sb6.append(str);
        sb6.append(sxVarB.f32982d);
        sb6.append(str);
        sb6.append(this.f32924j.name());
        return sb6.toString();
    }

    private File b(Context context) {
        return new File(mz.a(context, (TencentMapOptions) null).b(), a());
    }

    private qc.b a(Context context, String str) {
        sv svVar;
        boolean z16;
        LogUtil.c(kx.f31646i, "\u5f00\u59cb\u66f4\u65b0\u914d\u7f6e\uff1a".concat(String.valueOf(str)));
        sw swVar = (sw) JsonUtils.parseToModel(str, sw.class, new Object[0]);
        if (swVar != null && (svVar = swVar.f32978b) != null) {
            if (swVar.f32977a != 0) {
                z16 = this.f32919e;
                this.f32919e = false;
            } else {
                z16 = !this.f32919e;
                this.f32919e = true;
            }
            LogUtil.c(kx.f31646i, "\u6743\u9650\u662f\u5426\u66f4\u65b0\uff1a".concat(String.valueOf(z16)));
            boolean z17 = svVar.f32973g != this.f32918d;
            LogUtil.c(kx.f31646i, "\u534f\u8bae\u7248\u672c\u662f\u5426\u66f4\u65b0\uff1a".concat(String.valueOf(z17)));
            if (!(z17 | z16)) {
                return qc.b.SUCCESS_NO_UPDATE;
            }
            sr srVarA = a(svVar);
            if (srVarA != null) {
                int i16 = srVarA.f32949d;
                sx sxVar = srVarA.f32950e;
                if (sxVar != null) {
                    int i17 = sxVar.f32982d;
                    int i18 = sxVar.f32980b;
                    LogUtil.c(kx.f31646i, "\u7248\u672c\u5bf9\u6bd4: old[" + this.f32917c + "]-new[" + i17 + "]");
                    LogUtil.c(kx.f31646i, "\u6837\u5f0f\u5bf9\u6bd4: old[" + this.f32916b + "]-new[" + i18 + "]");
                    if (i17 != this.f32917c || i18 != this.f32916b || i16 != this.f32915a) {
                        File file = new File(mz.a(context, (TencentMapOptions) null).b(), a());
                        if (file.exists()) {
                            ks.b(file);
                            LogUtil.c(kx.f31646i, "\u5220\u9664\u6d77\u5916\u56fe\u7f13\u5b58\u76ee\u5f55: ".concat(String.valueOf(file)));
                        }
                    }
                }
            }
            su suVar = svVar.f32974h;
            if (suVar != null) {
                String str2 = suVar.f32966b;
                LogUtil.c(kx.f31646i, "\u914d\u7f6e\u8fb9\u754c\u7ebf: ".concat(String.valueOf(str2)));
                a(str2);
                suVar.f32965a = this.f32920f;
            }
            this.f32921g = swVar;
            OverSeaSource overSeaSource = this.f32923i;
            my myVarA = my.a(context);
            int i19 = AnonymousClass3.f32932a[overSeaSource.ordinal()];
            if (i19 == 1) {
                myVarA.a(er.f30826g, str);
            } else if (i19 == 2) {
                myVarA.a("worldMapConfig_BING", str);
            }
            a(this.f32921g);
            LogUtil.c(kx.f31646i, "\u914d\u7f6e\u66f4\u65b0\u5b8c\u6210");
            return qc.b.SUCCESS_UPGRADED;
        }
        LogUtil.c(kx.f31646i, "\u914d\u7f6e\u66f4\u65b0\u6570\u636e\u89e3\u6790\u5931\u8d25\uff0c\u4f7f\u7528\u4e0a\u6b21\u7684\u914d\u7f6e");
        return qc.b.FAIL_DATA_EMPTY;
    }

    public final sx b() {
        sw swVar = this.f32921g;
        if (swVar == null) {
            return null;
        }
        return b(swVar.f32978b);
    }

    private sx b(sv svVar) {
        sr srVarA;
        if (svVar == null || (srVarA = a(svVar)) == null) {
            return null;
        }
        return srVarA.f32950e;
    }

    private static /* synthetic */ String b(Context context, OverSeaSource overSeaSource) {
        my myVarA = my.a(context);
        int i16 = AnonymousClass3.f32932a[overSeaSource.ordinal()];
        if (i16 == 1) {
            return myVarA.a(er.f30826g);
        }
        if (i16 != 2) {
            return null;
        }
        return myVarA.a("worldMapConfig_BING");
    }

    private static List<ss> c(sv svVar) {
        if (svVar != null) {
            return svVar.f32976j;
        }
        return null;
    }

    public final void a(String str) {
        byte[] bArrB;
        if (str == null || str.length() == 0) {
            return;
        }
        LogUtil.c(kx.f31646i, "\u4e0b\u8f7d\u65b0\u8fb9\u754c\u6570\u636e\uff1a".concat(str));
        try {
            NetResponse netResponseDoStream = NetManager.getInstance().builder().gzip().url(str).doStream();
            InputStream inputStream = netResponseDoStream.getInputStream();
            if (netResponseDoStream.statusCode == 200) {
                String str2 = TextUtils.isEmpty(netResponseDoStream.contentEncoding) ? "gzip" : netResponseDoStream.contentEncoding;
                if (str2 != null && str2.length() > 0 && str2.toLowerCase().contains("gzip")) {
                    bArrB = kv.a(inputStream);
                } else {
                    bArrB = kt.b(inputStream);
                }
                if (bArrB == null || bArrB.length <= 0) {
                    return;
                }
                String str3 = new String(bArrB);
                sm.a();
                this.f32920f = sm.b(str3);
                LogUtil.c(kx.f31646i, "\u65b0\u8fb9\u754c\u6570\u636e\u7248\u672c\u53f7\uff1a" + this.f32920f);
                sm.a().a(str3);
            }
        } catch (Throwable th6) {
            LogUtil.c(kx.f31646i, th6);
        }
    }

    public final String a() {
        boolean zOnDayNightChange;
        String str;
        OverSeaTileProvider overSeaTileProvider = this.f32925k;
        if (overSeaTileProvider != null) {
            zOnDayNightChange = overSeaTileProvider.onDayNightChange(this.f32922h);
            str = "rastermap/customoversea/" + this.f32925k.getProviderName();
        } else if (AnonymousClass3.f32932a[this.f32923i.ordinal()] != 2) {
            zOnDayNightChange = true;
            str = "rastermap/world";
        } else {
            zOnDayNightChange = false;
            str = "rastermap/bingworld";
        }
        return str + ((this.f32922h && zOnDayNightChange) ? "/dark" : "");
    }

    private void a(Context context, OverSeaSource overSeaSource, Callback<Boolean> callback) {
        if (context == null) {
            return;
        }
        this.f32923i = overSeaSource;
        ko.a((ko.g) new AnonymousClass2(context, overSeaSource)).a((ko.b.a) Boolean.FALSE, (ko.a<ko.b.a>) (callback != null ? new ko.a<Boolean>() { // from class: com.tencent.mapsdk.internal.so.1

            /* renamed from: a */
            final /* synthetic */ Callback f32927a;

            public AnonymousClass1(Callback callback2) {
                callback = callback2;
            }

            private void a(Boolean bool) {
                callback.callback(bool);
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* bridge */ /* synthetic */ void callback(Object obj) {
                callback.callback((Boolean) obj);
            }
        } : null));
    }

    private static String a(Context context, OverSeaSource overSeaSource) {
        my myVarA = my.a(context);
        int i16 = AnonymousClass3.f32932a[overSeaSource.ordinal()];
        if (i16 == 1) {
            return myVarA.a(er.f30826g);
        }
        if (i16 != 2) {
            return null;
        }
        return myVarA.a("worldMapConfig_BING");
    }

    private static void a(Context context, OverSeaSource overSeaSource, String str) {
        my myVarA = my.a(context);
        int i16 = AnonymousClass3.f32932a[overSeaSource.ordinal()];
        if (i16 == 1) {
            myVarA.a(er.f30826g, str);
        } else {
            if (i16 != 2) {
                return;
            }
            myVarA.a("worldMapConfig_BING", str);
        }
    }

    public final void a(Context context) {
        my myVarA = my.a(context);
        LogUtil.c(kx.f31646i, "\u517c\u5bb9\u8001\u6570\u636e");
        int iB = myVarA.b(er.f30828i, 1000);
        int iB2 = myVarA.b(er.f30829j, sv.f32967a);
        int iB3 = myVarA.b(er.f30830k, sv.f32969c);
        int iB4 = myVarA.b(er.f30832m, 0);
        boolean zC = myVarA.c(er.f30827h);
        String strA = myVarA.a(er.f30833n);
        int[] iArr = new int[0];
        try {
            String strA2 = myVarA.a(er.f30834o);
            if (!hr.a(strA2)) {
                JSONArray jSONArray = new JSONArray(strA2);
                int length = jSONArray.length();
                iArr = new int[length];
                for (int i16 = 0; i16 < length; i16++) {
                    iArr[i16] = jSONArray.getInt(i16);
                }
            }
        } catch (Exception e16) {
            LogUtil.c(kx.f31646i, e16);
        }
        String strA3 = myVarA.a(er.f30835p);
        int iB5 = myVarA.b(er.f30831l, 0);
        sr srVar = new sr();
        srVar.f32949d = 1;
        sx sxVar = new sx();
        sxVar.f32983e = strA;
        sxVar.f32984f = iArr;
        sxVar.f32981c = iB2;
        sxVar.f32980b = iB;
        sxVar.f32982d = iB3;
        srVar.f32950e = sxVar;
        sv svVar = new sv();
        svVar.f32973g = iB4;
        List<ss> toList = null;
        try {
            if (!hr.a(strA3)) {
                toList = JsonUtils.parseToList(new JSONArray(strA3), ss.class, new Object[0]);
            }
        } catch (JSONException e17) {
            LogUtil.c(kx.f31646i, e17);
        }
        svVar.f32976j = toList;
        ArrayList arrayList = new ArrayList();
        arrayList.add(srVar);
        svVar.f32975i = arrayList;
        su suVar = new su();
        suVar.f32965a = iB5;
        svVar.f32974h = suVar;
        sw swVar = new sw();
        this.f32921g = swVar;
        swVar.f32977a = zC ? 0 : -1;
        swVar.f32978b = svVar;
        String string = swVar.toJson().toString();
        LogUtil.c(kx.f31646i, "\u8001\u6570\u636e\uff1a".concat(String.valueOf(string)));
        myVarA.a(er.f30826g, string);
        myVarA.a(new String[]{er.f30828i, er.f30829j, er.f30830k, er.f30832m, er.f30827h, er.f30833n, er.f30834o, er.f30835p, er.f30831l});
        a(this.f32921g);
    }

    public final void a(boolean z16) {
        LogUtil.c(kx.f31646i, "\u4f7f\u7528\u6d77\u5916\u6697\u8272\u6a21\u5f0f\uff1f".concat(String.valueOf(z16)));
        this.f32922h = z16;
    }

    private void a(OverSeaTileProvider overSeaTileProvider) {
        this.f32925k = overSeaTileProvider;
    }

    private void a(Language language) {
        this.f32924j = language;
    }

    public final void a(sw swVar) {
        if (swVar == null) {
            return;
        }
        sv svVar = swVar.f32978b;
        if (svVar != null) {
            this.f32918d = svVar.f32973g;
            LogUtil.c(kx.f31646i, "\u66f4\u65b0\u7248\u672c\uff1a" + this.f32918d);
            su suVar = svVar.f32974h;
            if (suVar != null) {
                this.f32920f = suVar.f32965a;
                LogUtil.c(kx.f31646i, "\u66f4\u65b0\u8fb9\u754c\u7248\u672c\uff1a" + this.f32917c);
            }
        }
        sx sxVarB = b(svVar);
        if (sxVarB != null) {
            this.f32916b = sxVarB.f32980b;
            this.f32915a = sxVarB.f32981c;
            this.f32917c = sxVarB.f32982d;
            this.f32926l = sxVarB.f32983e;
            LogUtil.c(kx.f31646i, "\u66f4\u65b0\u56fe\u6e90\u7248\u672c\uff1a" + this.f32917c);
        }
        this.f32919e = swVar.f32977a == 0;
    }

    public final sr a(sv svVar) {
        List<sr> list;
        if (svVar == null || (list = svVar.f32975i) == null) {
            return null;
        }
        for (sr srVar : list) {
            int i16 = srVar.f32949d;
            if (i16 == 2 && this.f32922h) {
                return srVar;
            }
            if (i16 == 1 && !this.f32922h) {
                return srVar;
            }
        }
        return null;
    }
}
