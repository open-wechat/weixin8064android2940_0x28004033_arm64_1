package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.map.lib.models.CommandFunctionModelClass;
import com.tencent.map.lib.models.ReturnInfoModelClass;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.sdk.comps.vis.VisualLayerOptions;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.Condition;
import com.tencent.map.tools.Util;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class si extends bm implements ee {

    /* renamed from: b, reason: collision with root package name */
    private Map<String, sd> f32781b;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, AtomicInteger> f32782c;

    /* renamed from: d, reason: collision with root package name */
    private File f32783d;

    /* renamed from: e, reason: collision with root package name */
    private File f32784e;

    /* renamed from: f, reason: collision with root package name */
    private String f32785f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f32786g;

    /* renamed from: h, reason: collision with root package name */
    private List<ej> f32787h;

    /* renamed from: i, reason: collision with root package name */
    private ek f32788i;

    /* renamed from: j, reason: collision with root package name */
    private b f32789j;

    /* renamed from: k, reason: collision with root package name */
    private Set<String> f32790k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f32791l;

    /* renamed from: com.tencent.mapsdk.internal.si$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32800a;

        static {
            int[] iArr = new int[ef.values().length];
            f32800a = iArr;
            try {
                iArr[ef.Gradient.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32800a[ef.Aggregation.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32800a[ef.ArcLine.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32800a[ef.GLModel.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class a extends mc implements lv {

        /* renamed from: a, reason: collision with root package name */
        final String f32801a;

        /* renamed from: b, reason: collision with root package name */
        Callback<byte[]> f32802b;

        /* renamed from: c, reason: collision with root package name */
        lw f32803c = new lw();

        /* renamed from: e, reason: collision with root package name */
        private final String f32805e;

        /* renamed from: f, reason: collision with root package name */
        private ByteArrayOutputStream f32806f;

        /* renamed from: g, reason: collision with root package name */
        private String f32807g;

        public a(String str, String str2) {
            this.f32805e = str;
            this.f32801a = str2;
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void a(String str, lx lxVar) {
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void b(String str) throws IOException {
            LogUtil.b(kx.f31662y, "#cancel download {" + this.f32805e + "} [" + str + "]");
            kt.a(this.f32806f);
            sd sdVarN = si.this.n(this.f32805e);
            if (sdVarN != null) {
                sdVarN.a(1);
            }
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void c(String str) throws IOException {
            LogUtil.b(kx.f31662y, "#completed download {" + this.f32805e + "} [" + str + "]");
            this.f32803c.b(this);
            if (this.f32802b != null) {
                byte[] byteArray = this.f32806f.toByteArray();
                byte[] bArrA = "gzip".equals(this.f32807g) ? kv.a(new ByteArrayInputStream(byteArray)) : byteArray;
                StringBuilder sb6 = new StringBuilder("\u6570\u636e\u91cf\u5927\u5c0f {");
                sb6.append(this.f32805e);
                sb6.append("} [");
                sb6.append(byteArray != null ? byteArray.length : 0);
                sb6.append(" : ");
                sb6.append(bArrA != null ? bArrA.length : 0);
                sb6.append("]result:");
                sb6.append(new String(bArrA));
                LogUtil.b(kx.f31662y, sb6.toString());
                this.f32802b.callback(bArrA);
            }
            kt.a(this.f32806f);
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void d(String str) throws IOException {
            LogUtil.b(kx.f31662y, "#fail download {" + this.f32805e + "} [" + str + "]");
            kt.a(this.f32806f);
            sd sdVarN = si.this.n(this.f32805e);
            if (sdVarN != null) {
                sdVarN.a(1);
            }
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void a(String str) {
            LogUtil.b(kx.f31662y, "#start download {" + this.f32805e + "} [" + str + "]");
            this.f32806f = new ByteArrayOutputStream();
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void a(String str, byte[] bArr) throws IOException {
            if (bArr != null) {
                try {
                    this.f32806f.write(bArr);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.tencent.mapsdk.internal.mc
        public final void a(NetRequest.NetRequestBuilder netRequestBuilder) {
            super.a(netRequestBuilder);
            LogUtil.b(kx.f31662y, "#onPreConnect gzip {" + this.f32805e + "}");
            netRequestBuilder.gzip();
        }

        @Override // com.tencent.mapsdk.internal.mc
        public final void a(NetResponse netResponse) {
            super.a(netResponse);
            this.f32807g = netResponse.contentEncoding;
        }

        private void a(Callback<byte[]> callback) {
            this.f32803c.a(this);
            this.f32803c.a(this.f32801a, this);
            this.f32802b = callback;
        }
    }

    public static class b extends Handler {

        /* renamed from: a, reason: collision with root package name */
        WeakReference<si> f32808a;

        public b(si siVar) {
            super(Looper.myLooper());
            this.f32808a = new WeakReference<>(siVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            si siVar = this.f32808a.get();
            if (siVar == null || message.what == 0) {
                return;
            }
            String str = (String) message.obj;
            int i16 = message.arg2;
            if (message.arg1 > 0) {
                if (i16 > 0) {
                    LogUtil.b(kx.f31662y, "\u5faa\u73af\u5237\u65b0[" + str + "]\u6b21\u6570[" + i16 + "]");
                    si.a(siVar, str);
                }
                message.arg2 = i16 + 1;
                sendMessageDelayed(Message.obtain(message), r6.arg1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    private String h(String str) {
        CommandFunctionModelClass.BaseCommandFunction baseCommandFunctionA = sh.a(str);
        if (baseCommandFunctionA == null) {
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.jsonparse));
        }
        String str2 = baseCommandFunctionA.commandFunction;
        if (TextUtils.isEmpty(str2)) {
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.unsupported));
        }
        LogUtil.b(kx.f31662y, "executeCommand functionType: [" + str2 + "]");
        CommandFunctionModelClass.BaseCommandFunction baseCommandFunctionA2 = sh.a(str, str2);
        if (getMapContext().f30438c.getMap().getVisualSettings() == null) {
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.internal.bindErrorMsg("visualsettings is null")));
        }
        ReturnInfoModelClass.ReturnStatus returnStatusExecuteVisualLayerSettings = getMapContext().f30438c.getMap().getVisualSettings().executeVisualLayerSettings(baseCommandFunctionA2);
        LogUtil.b(kx.f31662y, "executeCommand returnJson:" + sh.a(returnStatusExecuteVisualLayerSettings));
        return sh.a(returnStatusExecuteVisualLayerSettings);
    }

    private void i(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ks.b(this.f32784e);
        ks.a(this.f32784e, str.getBytes());
    }

    private void j(String str) {
        LogUtil.b(kx.f31662y, "#refreshLayerData[" + str + "]");
        sd sdVar = this.f32781b.get(str);
        if (sdVar != null) {
            sdVar.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File k(String str) {
        return new File(new File(this.f32783d, Util.getMD5String(o(str))), "cache.dat");
    }

    private File l(String str) {
        return new File(this.f32783d, Util.getMD5String(o(str)));
    }

    private ej m(String str) {
        final String strO = o(str);
        return (ej) Util.singleWhere(new ArrayList(this.f32787h), new Condition<ej>() { // from class: com.tencent.mapsdk.internal.si.3
            private boolean a(ej ejVar) {
                return ejVar != null && ejVar.f30719a.equals(strO);
            }

            @Override // com.tencent.map.tools.Condition
            public final /* synthetic */ boolean condition(ej ejVar) {
                ej ejVar2 = ejVar;
                return ejVar2 != null && ejVar2.f30719a.equals(strO);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sd n(final String str) {
        return (sd) Util.singleWhere(this.f32781b.values(), new Condition<sd>() { // from class: com.tencent.mapsdk.internal.si.4
            private boolean a(sd sdVar) {
                return sdVar != null && sdVar.getId().equals(str);
            }

            @Override // com.tencent.map.tools.Condition
            public final /* synthetic */ boolean condition(sd sdVar) {
                sd sdVar2 = sdVar;
                return sdVar2 != null && sdVar2.getId().equals(str);
            }
        });
    }

    private static String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.substring(0, str.lastIndexOf("_") == -1 ? str.length() : str.lastIndexOf("_"));
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final synchronized void a(Context context) {
        super.a(context);
        this.f32781b = new ConcurrentHashMap();
        this.f32782c = new ConcurrentHashMap();
        LogUtil.b(kx.f31662y, "VisualLayerManager onCreate...");
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final synchronized void c_() {
        super.c_();
        Map<String, sd> map = this.f32781b;
        if (map != null) {
            for (sd sdVar : map.values()) {
                if (!sdVar.isRemoved()) {
                    sdVar.remove();
                }
            }
            this.f32781b.clear();
        }
        this.f32782c.clear();
        LogUtil.b(kx.f31662y, "VisualLayerManager onDestroy...");
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void d(bn bnVar) throws Throwable {
        JSONObject json;
        super.d(bnVar);
        LogUtil.b(kx.f31662y, "#restoreLayerJsonToLocal");
        ek ekVar = this.f32788i;
        if (ekVar != null && this.f32786g && (json = ekVar.toJson()) != null) {
            i(json.toString());
        }
        sh.b();
        LogUtil.b(kx.f31662y, "\u9000\u51fa\u6570\u636e\u56fe\u5c42\u6210\u529f");
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final boolean e(String str) {
        sd sdVarN;
        LogUtil.b(kx.f31662y, "#checkLayerStatusById[" + str + "]");
        if (this.f32786g) {
            ej ejVarM = m(str);
            if (ejVarM != null && (sdVarN = n(str)) != null) {
                int i16 = AnonymousClass5.f32800a[ef.a(ejVarM.f30720b).ordinal()];
                if (i16 == 1) {
                    sdVarN.f32751b = new sg();
                } else if (i16 == 2) {
                    sdVarN.f32751b = new sb();
                } else if (i16 == 3) {
                    sdVarN.f32751b = new sc();
                } else if (i16 == 4) {
                    sdVarN.f32751b = new sf();
                }
            }
            if (ejVarM != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void f(String str) {
        LogUtil.d(kx.f31662y, "\u6dfb\u52a0\u5230\u7b49\u5f85\u961f\u5217[" + str + "]");
        this.f32790k.add(str);
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void g(String str) {
        String strO = o(str);
        LogUtil.b(kx.f31662y, "#stopTimeInterval[" + str + "]");
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        this.f32789j.removeMessages(strO.hashCode());
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void b(String str) {
        LogUtil.b(kx.f31662y, "#removeLayer[" + str + "]");
        Map<String, sd> map = this.f32781b;
        if (map != null) {
            map.remove(str);
        }
        g(str);
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void c(String str) {
        LogUtil.b(kx.f31662y, "#clearCache[" + str + "]");
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        File fileL = l(str);
        LogUtil.b(kx.f31662y, "\u6267\u884c\u5220\u9664\u6587\u4ef6[" + fileL + "]");
        ks.f(fileL);
        a(str, 0, 0);
    }

    private void f() throws Throwable {
        JSONObject json;
        LogUtil.b(kx.f31662y, "#restoreLayerJsonToLocal");
        ek ekVar = this.f32788i;
        if (ekVar == null || !this.f32786g || (json = ekVar.toJson()) == null) {
            return;
        }
        i(json.toString());
    }

    private boolean b(JSONObject jSONObject) {
        LogUtil.b(kx.f31662y, "#parseLayerInfoJson:".concat(String.valueOf(jSONObject)));
        ek ekVar = (ek) JsonUtils.parseToModel(jSONObject, ek.class, new Object[0]);
        if (ekVar != null) {
            this.f32786g = ekVar.a();
            this.f32787h.clear();
            List<ej> list = ekVar.f30728a;
            if (list != null && !list.isEmpty()) {
                this.f32787h.addAll(list);
            }
            LogUtil.b(kx.f31662y, "\u89e3\u6790LayerInfo\u6570\u636e\u6210\u529f");
            this.f32788i = ekVar;
            return true;
        }
        LogUtil.d(kx.f31662y, "\u89e3\u6790LayerInfo\u6570\u636e\u5931\u8d25");
        return false;
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void a(bn bnVar) throws Throwable {
        super.a(bnVar);
        this.f32791l = false;
        this.f32789j = new b(this);
        this.f32787h = new CopyOnWriteArrayList();
        this.f32790k = new HashSet();
        this.f32785f = bnVar.F().f30447a;
        if (!TextUtils.isEmpty(bnVar.F().f30449c)) {
            this.f32785f = bnVar.F().f30449c;
        }
        this.f32783d = new File(bnVar.E().b(), "visual/".concat(String.valueOf(bnVar.F().c())));
        this.f32784e = new File(this.f32783d, "layerInfo.json");
        LogUtil.b(kx.f31662y, "#datalayer config file [" + this.f32784e + "]");
        LogUtil.b(kx.f31662y, "#loadLayerJsonFromLocal");
        byte[] bArrC = ks.c(this.f32784e);
        if (bArrC != null && bArrC.length > 0) {
            try {
                b(new JSONObject(new String(bArrC)));
            } catch (JSONException unused) {
            }
        }
        sh.a();
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final String d(String str) {
        return l(o(str)).getAbsolutePath();
    }

    private void e() throws Throwable {
        LogUtil.b(kx.f31662y, "#loadLayerJsonFromLocal");
        byte[] bArrC = ks.c(this.f32784e);
        if (bArrC == null || bArrC.length <= 0) {
            return;
        }
        try {
            b(new JSONObject(new String(bArrC)));
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
    @Override // com.tencent.mapsdk.internal.ee
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r10, com.tencent.map.tools.Callback<byte[]> r11) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.si.b(java.lang.String, com.tencent.map.tools.Callback):void");
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final VisualLayer a(VisualLayerOptions visualLayerOptions) {
        if (visualLayerOptions == null) {
            return null;
        }
        String layerId = visualLayerOptions.getLayerId();
        LogUtil.b(kx.f31662y, "#createLayer layerId [" + layerId + "]");
        String strO = o(layerId);
        LogUtil.b(kx.f31662y, "#createLayer baseLayerId [" + strO + "]");
        sd sdVar = this.f32781b.get(layerId);
        if (sdVar != null) {
            LogUtil.b(kx.f31662y, "#createLayer layerId [" + layerId + "] already exists");
            sdVar.a(visualLayerOptions);
            return sdVar;
        }
        sd sdVar2 = new sd(visualLayerOptions);
        this.f32781b.put(visualLayerOptions.getLayerId(), sdVar2);
        if (this.f32782c.get(strO) != null) {
            this.f32782c.get(strO).incrementAndGet();
        } else {
            this.f32782c.put(strO, new AtomicInteger(1));
        }
        sdVar2.a(this);
        return sdVar2;
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final int a(String str) {
        if (this.f32782c.get(str) != null) {
            LogUtil.b(kx.f31662y, "#getRefCount [" + str + "], refCnt=[" + this.f32782c.get(str).get() + "]");
            return this.f32782c.get(str).get();
        }
        this.f32782c.put(str, new AtomicInteger(1));
        LogUtil.b(kx.f31662y, "#getRefCount [" + str + "], refCnt=[" + this.f32782c.get(str).get() + "]");
        return this.f32782c.get(str).get();
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void a(String str, int i16, int i17) {
        LogUtil.b(kx.f31662y, "#updateLayerVersionInfo[" + str + "], dv=" + i16 + " sv=" + i17);
        ej ejVarM = m(str);
        if (ejVarM != null) {
            if (i17 != ejVarM.f30722d) {
                ejVarM.f30723e = null;
            }
            ejVarM.f30722d = i17;
            if (i16 != ejVarM.f30721c) {
                ejVarM.f30723e = null;
            }
            ejVarM.f30721c = i16;
        }
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final boolean a() {
        return this.f32791l;
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void a(JSONObject jSONObject) throws Throwable {
        boolean zB;
        LogUtil.b(kx.f31662y, "#saveLayerInfosToLocal[" + jSONObject + "]");
        this.f32791l = true;
        if (jSONObject != null) {
            zB = b(jSONObject);
            if (zB) {
                i(jSONObject.toString());
                if (!this.f32790k.isEmpty()) {
                    LogUtil.b(kx.f31662y, "\u521d\u59cb\u5316\u7b49\u5f85\u961f\u5217\u56fe\u5c42[" + this.f32790k.size() + "]");
                    Iterator<String> it = this.f32790k.iterator();
                    while (it.hasNext()) {
                        sd sdVar = this.f32781b.get(it.next());
                        if (sdVar != null) {
                            sdVar.a(this);
                        }
                    }
                    this.f32790k.clear();
                }
            }
        } else {
            zB = false;
            this.f32786g = false;
            this.f32787h.clear();
            this.f32788i = null;
        }
        if (zB && this.f32786g) {
            return;
        }
        Util.foreach(this.f32781b.values(), new Callback<sd>() { // from class: com.tencent.mapsdk.internal.si.1
            private static void a(sd sdVar2) {
                if (sdVar2 != null) {
                    sdVar2.a(2);
                    sdVar2.a();
                }
            }

            @Override // com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(sd sdVar2) {
                sd sdVar3 = sdVar2;
                if (sdVar3 != null) {
                    sdVar3.a(2);
                    sdVar3.a();
                }
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void a(final String str, final Callback<byte[]> callback) throws SecurityException {
        LogUtil.b(kx.f31662y, "#readLayerDataFromCache[" + str + "]");
        if (callback != null) {
            ko.b(new Runnable() { // from class: com.tencent.mapsdk.internal.si.2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    callback.callback(ks.c(si.this.k(str)));
                }
            });
        }
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void a(String str, byte[] bArr) throws Throwable {
        LogUtil.b(kx.f31662y, "#saveLayerData[" + str + "]");
        File fileK = k(str);
        File fileE = ks.e(fileK);
        ks.a(fileE, bArr);
        ks.a(fileE, fileK);
    }

    @Override // com.tencent.mapsdk.internal.ee
    public final void a(String str, int i16) {
        LogUtil.b(kx.f31662y, "#startTimeInterval[" + str + "], hash = " + str.hashCode() + " timeInterval = " + i16);
        if (i16 <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        this.f32789j.removeMessages(str.hashCode());
        Message.obtain(this.f32789j, str.hashCode(), i16 * 1000, 0, str).sendToTarget();
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    @Override // com.tencent.mapsdk.internal.ee
    public final String a(VisualLayer visualLayer, String str) {
        if (visualLayer == null) {
            CommandFunctionModelClass.BaseCommandFunction baseCommandFunctionA = sh.a(str);
            if (baseCommandFunctionA == null) {
                return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.jsonparse));
            }
            String str2 = baseCommandFunctionA.commandFunction;
            if (TextUtils.isEmpty(str2)) {
                return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.unsupported));
            }
            LogUtil.b(kx.f31662y, "executeCommand functionType: [" + str2 + "]");
            CommandFunctionModelClass.BaseCommandFunction baseCommandFunctionA2 = sh.a(str, str2);
            if (getMapContext().f30438c.getMap().getVisualSettings() != null) {
                ReturnInfoModelClass.ReturnStatus returnStatusExecuteVisualLayerSettings = getMapContext().f30438c.getMap().getVisualSettings().executeVisualLayerSettings(baseCommandFunctionA2);
                LogUtil.b(kx.f31662y, "executeCommand returnJson:" + sh.a(returnStatusExecuteVisualLayerSettings));
                return sh.a(returnStatusExecuteVisualLayerSettings);
            }
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.internal.bindErrorMsg("visualsettings is null")));
        }
        if (this.f32781b.containsKey(visualLayer.getId())) {
            return visualLayer.executeCommand(getMapContext().f30438c.getMap(), str);
        }
        return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.internal.bindErrorMsg("layerId[" + visualLayer.getId() + "] doesn't exists")));
    }

    public static /* synthetic */ void a(si siVar, String str) {
        LogUtil.b(kx.f31662y, "#refreshLayerData[" + str + "]");
        sd sdVar = siVar.f32781b.get(str);
        if (sdVar != null) {
            sdVar.b(siVar);
        }
    }
}
