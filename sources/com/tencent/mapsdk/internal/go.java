package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetMethod;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.NetUtil;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.bn;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.kp;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.text.DateFormat;
import java.util.Date;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class go {

    /* renamed from: a */
    static volatile boolean f31093a;

    /* renamed from: com.tencent.mapsdk.internal.go$1 */
    public static class AnonymousClass1 extends ko.a<JSONObject> {

        /* renamed from: b */
        final /* synthetic */ Context f31095b;

        /* renamed from: c */
        final /* synthetic */ SharedPreferences f31096c;

        public AnonymousClass1(Context context, SharedPreferences sharedPreferences) {
            context = context;
            sharedPreferences = sharedPreferences;
        }

        private void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                aVar.f31106b = (b) JsonUtils.parseToModel(jSONObject, b.class, new Object[0]);
                go.a(context, sharedPreferences, aVar);
                JSONObject jSONObjectModelToJson = JsonUtils.modelToJson(aVar);
                if (jSONObjectModelToJson != null) {
                    LogUtil.c(kx.f31647j, "\u4fdd\u5b58\u4e0a\u62a5\u6587\u4ef6\u81f3\u672c\u5730");
                    ku.a(sharedPreferences).a("reportFile", jSONObjectModelToJson.toString());
                }
            }
        }

        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null) {
                aVar.f31106b = (b) JsonUtils.parseToModel(jSONObject, b.class, new Object[0]);
                go.a(context, sharedPreferences, aVar);
                JSONObject jSONObjectModelToJson = JsonUtils.modelToJson(aVar);
                if (jSONObjectModelToJson != null) {
                    LogUtil.c(kx.f31647j, "\u4fdd\u5b58\u4e0a\u62a5\u6587\u4ef6\u81f3\u672c\u5730");
                    ku.a(sharedPreferences).a("reportFile", jSONObjectModelToJson.toString());
                }
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.go$2 */
    public static class AnonymousClass2 extends ko.g<JSONObject> {

        /* renamed from: b */
        final /* synthetic */ bn.b f31098b;

        public AnonymousClass2(bn.b bVar) {
            bVar = bVar;
        }

        private JSONObject a() {
            cx cxVar = (cx) ((dk) cp.a(dk.class)).i();
            String strB = aVar.b();
            bn.b bVar = bVar;
            NetResponse netResponseUploadToken = cxVar.uploadToken(strB, bVar.f30447a, bVar.f30448b);
            LogUtil.c(kx.f31647j, "\u54cd\u5e94\u72b6\u6001\uff1a" + netResponseUploadToken.statusCode);
            if (!netResponseUploadToken.available()) {
                return null;
            }
            String strA = hr.a(netResponseUploadToken.data, netResponseUploadToken.charset);
            LogUtil.c(kx.f31647j, "\u83b7\u53d6\u7f51\u7edctoken\u6570\u636e\uff1a".concat(String.valueOf(strA)));
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            return new JSONObject(strA).optJSONObject("detail");
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            cx cxVar = (cx) ((dk) cp.a(dk.class)).i();
            String strB = aVar.b();
            bn.b bVar = bVar;
            NetResponse netResponseUploadToken = cxVar.uploadToken(strB, bVar.f30447a, bVar.f30448b);
            LogUtil.c(kx.f31647j, "\u54cd\u5e94\u72b6\u6001\uff1a" + netResponseUploadToken.statusCode);
            if (!netResponseUploadToken.available()) {
                return null;
            }
            String strA = hr.a(netResponseUploadToken.data, netResponseUploadToken.charset);
            LogUtil.c(kx.f31647j, "\u83b7\u53d6\u7f51\u7edctoken\u6570\u636e\uff1a".concat(String.valueOf(strA)));
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            return new JSONObject(strA).optJSONObject("detail");
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.go$3 */
    public static class AnonymousClass3 implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ Context f31100b;

        /* renamed from: c */
        final /* synthetic */ kp.a f31101c;

        /* renamed from: d */
        final /* synthetic */ SharedPreferences f31102d;

        /* renamed from: com.tencent.mapsdk.internal.go$3$1 */
        public class AnonymousClass1 implements Callback<Boolean> {
            public AnonymousClass1() {
            }

            private void a(Boolean bool) {
                if (!bool.booleanValue()) {
                    LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                    ku.a(sharedPreferences).a("reportFile", "");
                }
                Toast toast = aVar.f31602a;
                if (toast != null) {
                    toast.cancel();
                }
                go.f31093a = false;
            }

            @Override // com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(Boolean bool) {
                if (!bool.booleanValue()) {
                    LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                    ku.a(sharedPreferences).a("reportFile", "");
                }
                Toast toast = aVar.f31602a;
                if (toast != null) {
                    toast.cancel();
                }
                go.f31093a = false;
            }
        }

        public AnonymousClass3(Context context, kp.a aVar, SharedPreferences sharedPreferences) {
            context = context;
            aVar = aVar;
            sharedPreferences = sharedPreferences;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (go.f31093a || !aVar.a(context)) {
                LogUtil.c(kx.f31647j, "\u6b63\u5728\u4e0a\u4f20\u4e2d");
                return;
            }
            aVar.a("\u4e0a\u62a5\u4e2d", (View.OnClickListener) null);
            aVar.a(new Callback<Boolean>() { // from class: com.tencent.mapsdk.internal.go.3.1
                public AnonymousClass1() {
                }

                private void a(Boolean bool) {
                    if (!bool.booleanValue()) {
                        LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                        ku.a(sharedPreferences).a("reportFile", "");
                    }
                    Toast toast = aVar.f31602a;
                    if (toast != null) {
                        toast.cancel();
                    }
                    go.f31093a = false;
                }

                @Override // com.tencent.map.tools.Callback
                public final /* synthetic */ void callback(Boolean bool) {
                    if (!bool.booleanValue()) {
                        LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                        ku.a(sharedPreferences).a("reportFile", "");
                    }
                    Toast toast = aVar.f31602a;
                    if (toast != null) {
                        toast.cancel();
                    }
                    go.f31093a = false;
                }
            });
            go.f31093a = true;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.go$4 */
    public static class AnonymousClass4 implements Callback<Boolean> {

        /* renamed from: a */
        final /* synthetic */ SharedPreferences f31104a;

        public AnonymousClass4(SharedPreferences sharedPreferences) {
            sharedPreferences = sharedPreferences;
        }

        private void a(Boolean bool) {
            if (!bool.booleanValue()) {
                LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                ku.a(sharedPreferences).a("reportFile", "");
            }
            go.f31093a = false;
        }

        @Override // com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(Boolean bool) {
            if (!bool.booleanValue()) {
                LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                ku.a(sharedPreferences).a("reportFile", "");
            }
            go.f31093a = false;
        }
    }

    public static class a extends JsonComposer {

        /* renamed from: a */
        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        String f31105a;

        /* renamed from: b */
        @Json(name = "token")
        b f31106b;

        /* renamed from: c */
        @Json(name = "create_time")
        long f31107c;

        /* renamed from: d */
        @Json(ignore = true)
        bn f31108d;

        /* renamed from: com.tencent.mapsdk.internal.go$a$1 */
        public class AnonymousClass1 extends ko.a<Boolean> {

            /* renamed from: a */
            final /* synthetic */ Callback f31109a;

            public AnonymousClass1(Callback callback) {
                callback = callback;
            }

            private void a(Boolean bool) {
                Callback callback = callback;
                if (callback != null) {
                    callback.callback(bool);
                }
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* bridge */ /* synthetic */ void callback(Object obj) {
                Boolean bool = (Boolean) obj;
                Callback callback = callback;
                if (callback != null) {
                    callback.callback(bool);
                }
            }
        }

        /* renamed from: com.tencent.mapsdk.internal.go$a$2 */
        public class AnonymousClass2 extends ko.g<Boolean> {
            public AnonymousClass2() {
            }

            private Boolean a() {
                return Boolean.valueOf(a.a(a.this));
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return Boolean.valueOf(a.a(a.this));
            }
        }

        public a(bn bnVar) {
            this(bnVar, "");
        }

        private long c() {
            return this.f31107c;
        }

        private long d() {
            b bVar = this.f31106b;
            if (bVar != null) {
                return Long.parseLong(bVar.f31113b);
            }
            return 0L;
        }

        private String e() {
            return "https://" + this.f31106b.f31114c + "/" + b();
        }

        /* JADX WARN: Type inference failed for: r7v13, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
        private boolean f() throws Throwable {
            byte[] bArrC;
            File[] fileArrListFiles;
            if (this.f31108d == null) {
                return false;
            }
            File file = new File(mz.a(this.f31108d.getContext(), (TencentMapOptions) null).a());
            File fileA = ks.a(file, a());
            LogUtil.c(kx.f31647j, "\u521b\u5efa\u4e0a\u4f20\u6587\u4ef6\u76ee\u5f55:".concat(String.valueOf(fileA)));
            File fileB = ks.b(fileA, "base-info.txt");
            StringBuilder sb6 = new StringBuilder();
            bn.b bVarF = this.f31108d.F();
            sb6.append(hn.a(bVarF.f30449c, bVarF.f30450d));
            sb6.append("&engine_draw_version=");
            sb6.append(this.f31108d.G());
            sb6.append("&engine_data_version=");
            sb6.append(this.f31108d.H());
            sb6.append("&camera=");
            sb6.append(this.f31108d.f30438c.getMap().getCameraPosition());
            LogUtil.c(kx.f31647j, "\u65e5\u5fd7\u6570\u636e:".concat(String.valueOf(sb6)));
            ks.a(fileB, sb6.toString().getBytes());
            LogUtil.c(kx.f31647j, "\u6536\u96c6\u65e5\u5fd7\u6570\u636e\u81f3\u6587\u4ef6:".concat(String.valueOf(fileB)));
            ks.b(new File(mz.a(this.f31108d.getContext(), (TencentMapOptions) null).a(this.f31108d.F().f30449c)), new File(fileA, "config"));
            String strA = this.f31108d.J().a();
            if (!TextUtils.isEmpty(strA)) {
                File fileB2 = ks.b(fileA, "engine-crash-info.txt");
                LogUtil.c(kx.f31647j, "\u6536\u96c6\u5f15\u64ceCrash\u81f3\u6587\u4ef6:".concat(String.valueOf(fileB2)));
                ks.a(fileB2, strA.getBytes());
            }
            String strB = this.f31108d.J().b();
            if (!TextUtils.isEmpty(strB)) {
                File fileB3 = ks.b(fileA, "engine-log-info.txt");
                LogUtil.c(kx.f31647j, "\u6536\u96c6\u5f15\u64ce\u65e5\u5fd7\u81f3\u6587\u4ef6:".concat(String.valueOf(fileB3)));
                ks.a(fileB3, strB.getBytes());
            }
            File fileD = u.a().f33712a.d();
            if (fileD != null && fileD.exists() && fileD.isDirectory() && (fileArrListFiles = fileD.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2 != null && file2.exists() && file2.isFile()) {
                        ks.b(file2, new File(fileA, "plugin"));
                    }
                }
            }
            String strA2 = LogUtil.a();
            if (!TextUtils.isEmpty(strA2)) {
                File file3 = new File(strA2);
                if (file3.exists() && file3.isDirectory()) {
                    File[] fileArrE = ks.e(file3, ".*.log.*");
                    if (fileArrE != null) {
                        for (File file4 : fileArrE) {
                            if (file4 != null && file4.exists() && file4.isFile()) {
                                ks.b(file4, new File(fileA, "logs"));
                            }
                        }
                    }
                    File[] fileArrE2 = ks.e(file3, "archive-.*.zip");
                    if (fileArrE2 != null) {
                        for (File file5 : fileArrE2) {
                            if (file5 != null && file5.exists() && file5.isFile()) {
                                ks.b(file5, new File(fileA, "archives"));
                            }
                        }
                    }
                }
            }
            File fileA2 = kv.a(fileA, file.getAbsolutePath());
            LogUtil.c(kx.f31647j, "\u6253\u5305\u6210zip\u6587\u4ef6:".concat(String.valueOf(fileA2)));
            if (fileA2 == null || (bArrC = ks.c(fileA2)) == null) {
                return false;
            }
            LogUtil.c(kx.f31647j, "zip\u6587\u4ef6\u5927\u5c0f:" + bArrC.length);
            if (bArrC.length > 0) {
                LogUtil.c(kx.f31647j, "\u5f00\u59cb\u4e0a\u4f20\u6587\u4ef6\u5230\uff1a" + e());
                String strA3 = li.a(fileA2);
                NetRequest postData = new NetRequest(NetMethod.PUT, e()).setPostData(bArrC);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(bArrC.length);
                NetResponse netResponseDoRequest = NetManager.getInstance().doRequest(postData.setMapHeaders("Content-Length", sb7.toString()).setMapHeaders("Authorization", this.f31106b.f31112a).setMapHeaders("x-cos-content-sha1", strA3).setTimeout(120000));
                LogUtil.c(kx.f31647j, "\u7ed3\u675f\u4e0a\u4f20\u6587\u4ef6");
                ks.b(fileA2);
                ks.b(fileA);
                int i16 = netResponseDoRequest.statusCode;
                LogUtil.c(kx.f31647j, "\u4e0a\u4f20\u72b6\u6001:".concat(String.valueOf(i16)));
                if (i16 == 200) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Type inference failed for: r1v13, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
        private byte[] g() {
            StringBuilder sb6 = new StringBuilder();
            bn.b bVarF = this.f31108d.F();
            sb6.append(hn.a(bVarF.f30449c, bVarF.f30450d));
            sb6.append("&engine_draw_version=");
            sb6.append(this.f31108d.G());
            sb6.append("&engine_data_version=");
            sb6.append(this.f31108d.H());
            sb6.append("&camera=");
            sb6.append(this.f31108d.f30438c.getMap().getCameraPosition());
            LogUtil.c(kx.f31647j, "\u65e5\u5fd7\u6570\u636e:".concat(String.valueOf(sb6)));
            return sb6.toString().getBytes();
        }

        public final String a() {
            return "android-" + this.f31105a + "-" + this.f31107c;
        }

        public final String b() {
            return a() + ".zip";
        }

        public a(bn bnVar, String str) {
            this.f31105a = str;
            this.f31108d = bnVar;
            this.f31107c = System.currentTimeMillis();
        }

        public final boolean a(Context context) {
            b bVar;
            return (!NetUtil.isWifi(context) || (bVar = this.f31106b) == null || bVar.a()) ? false : true;
        }

        public final void a(Callback<Boolean> callback) {
            ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.go.a.2
                public AnonymousClass2() {
                }

                private Boolean a() {
                    return Boolean.valueOf(a.a(a.this));
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return Boolean.valueOf(a.a(a.this));
                }
            }).a((ko.a) new ko.a<Boolean>() { // from class: com.tencent.mapsdk.internal.go.a.1

                /* renamed from: a */
                final /* synthetic */ Callback f31109a;

                public AnonymousClass1(Callback callback2) {
                    callback = callback2;
                }

                private void a(Boolean bool) {
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.callback(bool);
                    }
                }

                @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
                public final /* bridge */ /* synthetic */ void callback(Object obj) {
                    Boolean bool = (Boolean) obj;
                    Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.callback(bool);
                    }
                }
            });
        }

        /* JADX WARN: Type inference failed for: r7v13, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
        public static /* synthetic */ boolean a(a aVar) throws Throwable {
            byte[] bArrC;
            File[] fileArrListFiles;
            if (aVar.f31108d != null) {
                File file = new File(mz.a(aVar.f31108d.getContext(), (TencentMapOptions) null).a());
                File fileA = ks.a(file, aVar.a());
                LogUtil.c(kx.f31647j, "\u521b\u5efa\u4e0a\u4f20\u6587\u4ef6\u76ee\u5f55:".concat(String.valueOf(fileA)));
                File fileB = ks.b(fileA, "base-info.txt");
                StringBuilder sb6 = new StringBuilder();
                bn.b bVarF = aVar.f31108d.F();
                sb6.append(hn.a(bVarF.f30449c, bVarF.f30450d));
                sb6.append("&engine_draw_version=");
                sb6.append(aVar.f31108d.G());
                sb6.append("&engine_data_version=");
                sb6.append(aVar.f31108d.H());
                sb6.append("&camera=");
                sb6.append(aVar.f31108d.f30438c.getMap().getCameraPosition());
                LogUtil.c(kx.f31647j, "\u65e5\u5fd7\u6570\u636e:".concat(String.valueOf(sb6)));
                ks.a(fileB, sb6.toString().getBytes());
                LogUtil.c(kx.f31647j, "\u6536\u96c6\u65e5\u5fd7\u6570\u636e\u81f3\u6587\u4ef6:".concat(String.valueOf(fileB)));
                ks.b(new File(mz.a(aVar.f31108d.getContext(), (TencentMapOptions) null).a(aVar.f31108d.F().f30449c)), new File(fileA, "config"));
                String strA = aVar.f31108d.J().a();
                if (!TextUtils.isEmpty(strA)) {
                    File fileB2 = ks.b(fileA, "engine-crash-info.txt");
                    LogUtil.c(kx.f31647j, "\u6536\u96c6\u5f15\u64ceCrash\u81f3\u6587\u4ef6:".concat(String.valueOf(fileB2)));
                    ks.a(fileB2, strA.getBytes());
                }
                String strB = aVar.f31108d.J().b();
                if (!TextUtils.isEmpty(strB)) {
                    File fileB3 = ks.b(fileA, "engine-log-info.txt");
                    LogUtil.c(kx.f31647j, "\u6536\u96c6\u5f15\u64ce\u65e5\u5fd7\u81f3\u6587\u4ef6:".concat(String.valueOf(fileB3)));
                    ks.a(fileB3, strB.getBytes());
                }
                File fileD = u.a().f33712a.d();
                if (fileD != null && fileD.exists() && fileD.isDirectory() && (fileArrListFiles = fileD.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null && file2.exists() && file2.isFile()) {
                            ks.b(file2, new File(fileA, "plugin"));
                        }
                    }
                }
                String strA2 = LogUtil.a();
                if (!TextUtils.isEmpty(strA2)) {
                    File file3 = new File(strA2);
                    if (file3.exists() && file3.isDirectory()) {
                        File[] fileArrE = ks.e(file3, ".*.log.*");
                        if (fileArrE != null) {
                            for (File file4 : fileArrE) {
                                if (file4 != null && file4.exists() && file4.isFile()) {
                                    ks.b(file4, new File(fileA, "logs"));
                                }
                            }
                        }
                        File[] fileArrE2 = ks.e(file3, "archive-.*.zip");
                        if (fileArrE2 != null) {
                            for (File file5 : fileArrE2) {
                                if (file5 != null && file5.exists() && file5.isFile()) {
                                    ks.b(file5, new File(fileA, "archives"));
                                }
                            }
                        }
                    }
                }
                File fileA2 = kv.a(fileA, file.getAbsolutePath());
                LogUtil.c(kx.f31647j, "\u6253\u5305\u6210zip\u6587\u4ef6:".concat(String.valueOf(fileA2)));
                if (fileA2 != null && (bArrC = ks.c(fileA2)) != null) {
                    LogUtil.c(kx.f31647j, "zip\u6587\u4ef6\u5927\u5c0f:" + bArrC.length);
                    if (bArrC.length > 0) {
                        LogUtil.c(kx.f31647j, "\u5f00\u59cb\u4e0a\u4f20\u6587\u4ef6\u5230\uff1a" + aVar.e());
                        String strA3 = li.a(fileA2);
                        NetRequest postData = new NetRequest(NetMethod.PUT, aVar.e()).setPostData(bArrC);
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(bArrC.length);
                        NetResponse netResponseDoRequest = NetManager.getInstance().doRequest(postData.setMapHeaders("Content-Length", sb7.toString()).setMapHeaders("Authorization", aVar.f31106b.f31112a).setMapHeaders("x-cos-content-sha1", strA3).setTimeout(120000));
                        LogUtil.c(kx.f31647j, "\u7ed3\u675f\u4e0a\u4f20\u6587\u4ef6");
                        ks.b(fileA2);
                        ks.b(fileA);
                        int i16 = netResponseDoRequest.statusCode;
                        LogUtil.c(kx.f31647j, "\u4e0a\u4f20\u72b6\u6001:".concat(String.valueOf(i16)));
                        if (i16 == 200) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    public static class b extends JsonComposer {

        /* renamed from: a */
        @Json(name = "token")
        String f31112a;

        /* renamed from: b */
        @Json(name = "expire")
        String f31113b;

        /* renamed from: c */
        @Json(name = "host")
        String f31114c;

        public final boolean a() {
            try {
                return Long.parseLong(this.f31113b) < SystemClock.uptimeMillis() / 1000;
            } catch (Exception unused) {
                return true;
            }
        }
    }

    public static boolean a(Context context, SharedPreferences sharedPreferences, a aVar) {
        if (aVar != null && context != null) {
            if (LogUtil.e(kx.f31647j) && Build.VERSION.SDK_INT < 30) {
                try {
                    StringBuilder sb6 = new StringBuilder("\u65e5\u5fd7\u540d\u79f0:\n");
                    sb6.append(aVar.a());
                    sb6.append("\n\u521b\u5efa\u65f6\u95f4:\n");
                    sb6.append(DateFormat.getInstance().format(new Date(aVar.f31107c)));
                    sb6.append("\n\u8fc7\u671f\u65f6\u95f4:\n");
                    DateFormat dateFormat = DateFormat.getInstance();
                    b bVar = aVar.f31106b;
                    sb6.append(dateFormat.format(new Date((bVar != null ? Long.parseLong(bVar.f31113b) : 0L) * 1000)));
                    sb6.append("\n");
                    kp.a aVarA = kp.a(context, "\u8c03\u8bd5\u6a21\u5f0f", sb6.toString(), 1);
                    return aVarA.a().a("\u4e0a\u62a5(\u4ec5WIFI)", new View.OnClickListener() { // from class: com.tencent.mapsdk.internal.go.3

                        /* renamed from: b */
                        final /* synthetic */ Context f31100b;

                        /* renamed from: c */
                        final /* synthetic */ kp.a f31101c;

                        /* renamed from: d */
                        final /* synthetic */ SharedPreferences f31102d;

                        /* renamed from: com.tencent.mapsdk.internal.go$3$1 */
                        public class AnonymousClass1 implements Callback<Boolean> {
                            public AnonymousClass1() {
                            }

                            private void a(Boolean bool) {
                                if (!bool.booleanValue()) {
                                    LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                                    ku.a(sharedPreferences).a("reportFile", "");
                                }
                                Toast toast = aVar.f31602a;
                                if (toast != null) {
                                    toast.cancel();
                                }
                                go.f31093a = false;
                            }

                            @Override // com.tencent.map.tools.Callback
                            public final /* synthetic */ void callback(Boolean bool) {
                                if (!bool.booleanValue()) {
                                    LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                                    ku.a(sharedPreferences).a("reportFile", "");
                                }
                                Toast toast = aVar.f31602a;
                                if (toast != null) {
                                    toast.cancel();
                                }
                                go.f31093a = false;
                            }
                        }

                        public AnonymousClass3(Context context2, kp.a aVarA2, SharedPreferences sharedPreferences2) {
                            context = context2;
                            aVar = aVarA2;
                            sharedPreferences = sharedPreferences2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (go.f31093a || !aVar.a(context)) {
                                LogUtil.c(kx.f31647j, "\u6b63\u5728\u4e0a\u4f20\u4e2d");
                                return;
                            }
                            aVar.a("\u4e0a\u62a5\u4e2d", (View.OnClickListener) null);
                            aVar.a(new Callback<Boolean>() { // from class: com.tencent.mapsdk.internal.go.3.1
                                public AnonymousClass1() {
                                }

                                private void a(Boolean bool) {
                                    if (!bool.booleanValue()) {
                                        LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                                        ku.a(sharedPreferences).a("reportFile", "");
                                    }
                                    Toast toast = aVar.f31602a;
                                    if (toast != null) {
                                        toast.cancel();
                                    }
                                    go.f31093a = false;
                                }

                                @Override // com.tencent.map.tools.Callback
                                public final /* synthetic */ void callback(Boolean bool) {
                                    if (!bool.booleanValue()) {
                                        LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                                        ku.a(sharedPreferences).a("reportFile", "");
                                    }
                                    Toast toast = aVar.f31602a;
                                    if (toast != null) {
                                        toast.cancel();
                                    }
                                    go.f31093a = false;
                                }
                            });
                            go.f31093a = true;
                        }
                    }).b();
                } catch (Exception unused) {
                }
            } else if (!f31093a && aVar.a(context2)) {
                aVar.a(new Callback<Boolean>() { // from class: com.tencent.mapsdk.internal.go.4

                    /* renamed from: a */
                    final /* synthetic */ SharedPreferences f31104a;

                    public AnonymousClass4(SharedPreferences sharedPreferences2) {
                        sharedPreferences = sharedPreferences2;
                    }

                    private void a(Boolean bool) {
                        if (!bool.booleanValue()) {
                            LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                            ku.a(sharedPreferences).a("reportFile", "");
                        }
                        go.f31093a = false;
                    }

                    @Override // com.tencent.map.tools.Callback
                    public final /* synthetic */ void callback(Boolean bool) {
                        if (!bool.booleanValue()) {
                            LogUtil.c(kx.f31647j, "\u6e05\u7406\u672c\u5730\u7f13\u5b58");
                            ku.a(sharedPreferences).a("reportFile", "");
                        }
                        go.f31093a = false;
                    }
                });
                f31093a = true;
            }
        }
        return false;
    }

    public static boolean a(bn bnVar) {
        if (bnVar == null || bnVar.f30442g || bnVar.w().a()) {
            return false;
        }
        Context context = bnVar.getContext();
        bn.b bVarF = bnVar.F();
        String strA = bVarF.a();
        SharedPreferences sharedPreferencesA = ku.a(context, "uploadConfig." + bVarF.c());
        a aVar = null;
        String string = sharedPreferencesA.getString("reportFile", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                LogUtil.c(kx.f31647j, "\u83b7\u53d6\u672c\u5730\u4e0a\u62a5\u6587\u4ef6\uff1a".concat(String.valueOf(string)));
                aVar = (a) JsonUtils.parseToModel(new JSONObject(string), a.class, bnVar);
            } catch (Exception unused) {
            }
        }
        if (aVar == null || !strA.equals(aVar.f31105a)) {
            LogUtil.c(kx.f31647j, "\u91cd\u65b0\u521b\u5efa\u4e0a\u62a5\u6587\u4ef6");
            aVar = new a(bnVar, strA);
        }
        b bVar = aVar.f31106b;
        if (bVar != null && !bVar.a()) {
            LogUtil.c(kx.f31647j, "\u4f7f\u7528\u672c\u5730\u4e0a\u62a5\u6587\u4ef6");
            return a(context, sharedPreferencesA, aVar);
        }
        LogUtil.c(kx.f31647j, "\u8bf7\u6c42token");
        ko.a((ko.g) new ko.g<JSONObject>() { // from class: com.tencent.mapsdk.internal.go.2

            /* renamed from: b */
            final /* synthetic */ bn.b f31098b;

            public AnonymousClass2(bn.b bVarF2) {
                bVar = bVarF2;
            }

            private JSONObject a() {
                cx cxVar = (cx) ((dk) cp.a(dk.class)).i();
                String strB = aVar.b();
                bn.b bVar2 = bVar;
                NetResponse netResponseUploadToken = cxVar.uploadToken(strB, bVar2.f30447a, bVar2.f30448b);
                LogUtil.c(kx.f31647j, "\u54cd\u5e94\u72b6\u6001\uff1a" + netResponseUploadToken.statusCode);
                if (!netResponseUploadToken.available()) {
                    return null;
                }
                String strA2 = hr.a(netResponseUploadToken.data, netResponseUploadToken.charset);
                LogUtil.c(kx.f31647j, "\u83b7\u53d6\u7f51\u7edctoken\u6570\u636e\uff1a".concat(String.valueOf(strA2)));
                if (TextUtils.isEmpty(strA2)) {
                    return null;
                }
                return new JSONObject(strA2).optJSONObject("detail");
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                cx cxVar = (cx) ((dk) cp.a(dk.class)).i();
                String strB = aVar.b();
                bn.b bVar2 = bVar;
                NetResponse netResponseUploadToken = cxVar.uploadToken(strB, bVar2.f30447a, bVar2.f30448b);
                LogUtil.c(kx.f31647j, "\u54cd\u5e94\u72b6\u6001\uff1a" + netResponseUploadToken.statusCode);
                if (!netResponseUploadToken.available()) {
                    return null;
                }
                String strA2 = hr.a(netResponseUploadToken.data, netResponseUploadToken.charset);
                LogUtil.c(kx.f31647j, "\u83b7\u53d6\u7f51\u7edctoken\u6570\u636e\uff1a".concat(String.valueOf(strA2)));
                if (TextUtils.isEmpty(strA2)) {
                    return null;
                }
                return new JSONObject(strA2).optJSONObject("detail");
            }
        }).a((ko.a) new ko.a<JSONObject>() { // from class: com.tencent.mapsdk.internal.go.1

            /* renamed from: b */
            final /* synthetic */ Context f31095b;

            /* renamed from: c */
            final /* synthetic */ SharedPreferences f31096c;

            public AnonymousClass1(Context context2, SharedPreferences sharedPreferencesA2) {
                context = context2;
                sharedPreferences = sharedPreferencesA2;
            }

            private void a(JSONObject jSONObject) {
                if (jSONObject != null) {
                    aVar.f31106b = (b) JsonUtils.parseToModel(jSONObject, b.class, new Object[0]);
                    go.a(context, sharedPreferences, aVar);
                    JSONObject jSONObjectModelToJson = JsonUtils.modelToJson(aVar);
                    if (jSONObjectModelToJson != null) {
                        LogUtil.c(kx.f31647j, "\u4fdd\u5b58\u4e0a\u62a5\u6587\u4ef6\u81f3\u672c\u5730");
                        ku.a(sharedPreferences).a("reportFile", jSONObjectModelToJson.toString());
                    }
                }
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(Object obj) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    aVar.f31106b = (b) JsonUtils.parseToModel(jSONObject, b.class, new Object[0]);
                    go.a(context, sharedPreferences, aVar);
                    JSONObject jSONObjectModelToJson = JsonUtils.modelToJson(aVar);
                    if (jSONObjectModelToJson != null) {
                        LogUtil.c(kx.f31647j, "\u4fdd\u5b58\u4e0a\u62a5\u6587\u4ef6\u81f3\u672c\u5730");
                        ku.a(sharedPreferences).a("reportFile", jSONObjectModelToJson.toString());
                    }
                }
            }
        });
        return false;
    }
}
