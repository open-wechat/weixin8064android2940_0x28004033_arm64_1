package com.tencent.luggage.sdk.jsapi.component.service;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.appbrand.commonjni.BatchRequestWxaFileDescriptorsResponse;
import com.tencent.mm.appbrand.commonjni.V8ScriptWxaFileDescriptor;
import com.tencent.mm.plugin.appbrand.appcache.x3;
import com.tencent.mm.plugin.appbrand.appcache.y3;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class b implements ek.a {

    /* renamed from: d */
    public final WeakReference f28895d;

    /* renamed from: e */
    public final AtomicBoolean f28896e = new AtomicBoolean(false);

    /* renamed from: f */
    public volatile String f28897f;

    public b(com.tencent.mm.plugin.appbrand.jsapi.m mVar) {
        this.f28895d = new WeakReference(mVar);
    }

    public com.tencent.mm.plugin.appbrand.jsruntime.t b(int i16) {
        return null;
    }

    @Override // ek.a
    public void c(String str) {
        vs4.c.b(Base64.encodeToString(str.getBytes(), 2), "appbrand_commonbinding");
    }

    @Override // ek.a
    public void f(int i16, int i17, int i18) {
        try {
            ql3.f.INSTANCE.t(i16, i17, i18);
        } catch (Exception unused) {
        }
    }

    @Override // ek.a
    public ByteBuffer h(String str) {
        WeakReference weakReference = this.f28895d;
        if (weakReference.get() == null) {
            m2.e("MicroMsg.AbsAppBrandDelegate", "hy: component released when readWeAppFile", null);
            return null;
        }
        ICommLibReader iCommLibReader = (ICommLibReader) ((com.tencent.mm.plugin.appbrand.jsapi.m) weakReference.get()).B(ICommLibReader.class);
        if (iCommLibReader == null) {
            m2.e("MicroMsg.AbsAppBrandDelegate", "commLibReader null", null);
            return null;
        }
        InputStream inputStreamA = iCommLibReader.a(str);
        if (inputStreamA == null) {
            m2.e("MicroMsg.AbsAppBrandDelegate", "commLibReader openRead null", null);
            return null;
        }
        byte[] bArrB = zc1.h.b(inputStreamA);
        if (bArrB.length != 0) {
            return u3.e(bArrB);
        }
        m2.e("MicroMsg.AbsAppBrandDelegate", "commLibReader byteArray null", null);
        return null;
    }

    @Override // ek.a
    public boolean j(String str, String str2) {
        return false;
    }

    @Override // ek.a
    public BatchRequestWxaFileDescriptorsResponse k(String[] strArr, Map map) {
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = (com.tencent.mm.plugin.appbrand.jsapi.m) this.f28895d.get();
        BatchRequestWxaFileDescriptorsResponse batchRequestWxaFileDescriptorsResponse = null;
        if (mVar == null) {
            return null;
        }
        if (mVar instanceof com.tencent.mm.plugin.appbrand.y) {
            com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) mVar;
            if (strArr != null && strArr.length != 0) {
                batchRequestWxaFileDescriptorsResponse = new BatchRequestWxaFileDescriptorsResponse();
                batchRequestWxaFileDescriptorsResponse.keyPath = e3.a();
                ArrayList arrayList = new ArrayList(strArr.length);
                y3 y3VarD0 = yVar.d0();
                Objects.requireNonNull(y3VarD0);
                for (String str : strArr) {
                    x3 x3VarOpenReadPartialInfo = y3VarD0.openReadPartialInfo(str);
                    if (x3VarOpenReadPartialInfo != null) {
                        V8ScriptWxaFileDescriptor v8ScriptWxaFileDescriptor = new V8ScriptWxaFileDescriptor();
                        v8ScriptWxaFileDescriptor.wxaFileName = x3VarOpenReadPartialInfo.f71641f;
                        v8ScriptWxaFileDescriptor.wxaPkgPath = x3VarOpenReadPartialInfo.f71640e;
                        arrayList.add(v8ScriptWxaFileDescriptor);
                    }
                }
                batchRequestWxaFileDescriptorsResponse.fds = (V8ScriptWxaFileDescriptor[]) arrayList.toArray(new V8ScriptWxaFileDescriptor[0]);
            }
        }
        return batchRequestWxaFileDescriptorsResponse;
    }

    @Override // ek.a
    public String[] n() {
        WeakReference weakReference = this.f28895d;
        if (weakReference.get() == null) {
            m2.e("MicroMsg.AbsAppBrandDelegate", "hy: component released when getAsyncableJsApis", null);
            return new String[0];
        }
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = (com.tencent.mm.plugin.appbrand.jsapi.m) weakReference.get();
        mVar.getClass();
        ArrayList arrayList = new ArrayList(500);
        Map map = (Map) mVar.f76746g.a();
        if (map == null) {
            if (mVar.f76753q && mVar.isRunning()) {
                throw null;
            }
            return new String[0];
        }
        for (Map.Entry entry : map.entrySet()) {
            if ((entry.getValue() instanceof com.tencent.mm.plugin.appbrand.jsapi.f) && !((com.tencent.mm.plugin.appbrand.jsapi.f) entry.getValue()).z()) {
                arrayList.add((String) entry.getKey());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // ek.a
    public void reportKV(int i16, String str) {
        try {
            ql3.f.INSTANCE.kvStat(i16, str);
        } catch (Exception unused) {
        }
    }

    @Override // ek.a
    public String u(String str, String str2, String str3, int i16, boolean z16, int i17, int i18) {
        com.tencent.mm.plugin.appbrand.jsruntime.t tVarB;
        if (this.f28895d.get() != null && !this.f28896e.get()) {
            if (i17 > 0) {
                try {
                    tVarB = b(i17);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.AbsAppBrandDelegate", th6, "nativeInvokeHandler", new Object[0]);
                    com.tencent.mm.sdk.platformtools.x3.h(new a(this, th6));
                    return "";
                }
            } else {
                tVarB = null;
            }
            return ((com.tencent.mm.plugin.appbrand.jsapi.m) this.f28895d.get()).Q(str, str2, str3, i16, z16, tVarB, i18);
        }
        m2.e("MicroMsg.AbsAppBrandDelegate", "hy: component released when nativeInvokeHandler: %s, %s, %d, %b", str, str2, Integer.valueOf(i16), Boolean.valueOf(z16));
        String str4 = this.f28897f;
        if (!TextUtils.isEmpty(str4)) {
            try {
                return new JSONObject().put("errMsg", str + ":" + str4).toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // ek.a
    public ByteBuffer w(String str) {
        if (this.f28895d.get() == null) {
            m2.e("MicroMsg.AbsAppBrandDelegate", "hy: component released when readWeAppFile", null);
            return null;
        }
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = ((com.tencent.mm.plugin.appbrand.jsapi.m) this.f28895d.get()).getFileSystem();
        Objects.requireNonNull(fileSystem);
        com.tencent.mm.plugin.appbrand.appstorage.i1 file = fileSystem.readFile(str, e0Var);
        if (file == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            return u3.a((ByteBuffer) e0Var.f443487a);
        }
        m2.e("MicroMsg.AbsAppBrandDelegate", "readFile %s failed: %s", str, file);
        return null;
    }

    @Override // ek.a
    public String x(String str) {
        ICommLibReader iCommLibReader;
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = (com.tencent.mm.plugin.appbrand.jsapi.m) this.f28895d.get();
        if (mVar == null || (iCommLibReader = (ICommLibReader) mVar.B(ICommLibReader.class)) == null) {
            return null;
        }
        return iCommLibReader.n(str);
    }

    @Override // ek.a
    public void z(int i16, String str) {
    }
}
