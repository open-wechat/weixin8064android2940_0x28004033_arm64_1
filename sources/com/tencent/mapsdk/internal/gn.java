package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.Util;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.gl;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class gn {

    /* renamed from: i */
    private static final String f31053i = "stData";

    /* renamed from: a */
    public int f31054a;

    /* renamed from: b */
    final f f31055b;

    /* renamed from: c */
    public final String f31056c;

    /* renamed from: d */
    public String f31057d;

    /* renamed from: e */
    public String f31058e;

    /* renamed from: f */
    final File f31059f;

    /* renamed from: g */
    final File f31060g;

    /* renamed from: h */
    volatile boolean f31061h;

    /* renamed from: j */
    private final String f31062j;

    /* renamed from: k */
    private final boolean f31063k;

    /* renamed from: l */
    private d f31064l;

    /* renamed from: com.tencent.mapsdk.internal.gn$1 */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ a f31065a;

        public AnonymousClass1(a aVar) {
            this.f31065a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            c cVar = c.READ;
            e eVarA = e.a(cVar);
            eVarA.f31085a = b.START;
            File file = gn.this.f31059f;
            eVarA.f31089e = file;
            byte[] bArrC = ks.c(file);
            if (!gn.this.f31059f.exists() || bArrC == null || bArrC.length == 0) {
                e eVarA2 = e.a(cVar);
                eVarA2.f31085a = b.END;
                eVarA2.f31089e = gn.this.f31059f;
                eVarA2.f31087c = false;
                a aVar = this.f31065a;
                if (aVar != null) {
                    aVar.a(null);
                    return;
                }
                return;
            }
            e eVarA3 = e.a(cVar);
            eVarA3.f31085a = b.PROCESSING;
            eVarA3.f31089e = gn.this.f31059f;
            f fVar = (f) JsonUtils.parseToModel(new String(bArrC), f.class, new Object[0]);
            e eVarA4 = e.a(cVar);
            eVarA4.f31085a = b.END;
            eVarA4.f31089e = gn.this.f31059f;
            eVarA4.f31087c = true;
            a aVar2 = this.f31065a;
            if (aVar2 != null) {
                aVar2.a(fVar);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.gn$2 */
    public class AnonymousClass2 implements a<f> {
        public AnonymousClass2() {
        }

        @Override // com.tencent.mapsdk.internal.gn.a
        public final /* synthetic */ void a(f fVar) {
            f fVar2 = fVar;
            if (fVar2 == null || fVar2.a()) {
                return;
            }
            gn.this.a(fVar2, new AnonymousClass1());
        }

        /* renamed from: com.tencent.mapsdk.internal.gn$2$1 */
        public class AnonymousClass1 implements a<Boolean> {
            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.gn.a
            public final /* synthetic */ void a(Boolean bool) throws Throwable {
                gn.a(gn.this, bool.booleanValue());
            }

            /* renamed from: a */
            private void a2(Boolean bool) throws Throwable {
                gn.a(gn.this, bool.booleanValue());
            }
        }

        /* renamed from: a */
        private void a2(f fVar) {
            if (fVar == null || fVar.a()) {
                return;
            }
            gn.this.a(fVar, new AnonymousClass1());
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.gn$3 */
    public class AnonymousClass3 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ f f31069a;

        /* renamed from: b */
        final /* synthetic */ a f31070b;

        public AnonymousClass3(f fVar, a aVar) {
            fVar = fVar;
            aVar = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            NetResponse netResponseReportBehavior;
            c cVar = c.UPLOAD;
            e eVarA = e.a(cVar);
            f fVar = fVar;
            eVarA.f31089e = fVar;
            eVarA.f31085a = b.START;
            if (fVar == null || fVar.a()) {
                a aVar = aVar;
                if (aVar != null) {
                    aVar.a(Boolean.FALSE);
                }
                e eVarA2 = e.a(cVar);
                eVarA2.f31087c = false;
                eVarA2.f31085a = b.END;
                return;
            }
            boolean z16 = true;
            gn.this.f31061h = true;
            try {
                e.a(cVar).f31085a = b.PROCESSING;
                byte[] bArrB = fVar.b();
                if (bArrB != null && bArrB.length > 0) {
                    di diVar = (di) ((dx) cp.a(dx.class)).i();
                    gn gnVar = gn.this;
                    NetResponse netResponseReport = diVar.report(gnVar.f31056c, gnVar.f31057d, hn.m(), gn.this.f31058e, hn.h(), hn.d(), hn.j(), hn.k(), hn.n(), hn.c(), hn.g(), bArrB);
                    if (netResponseReport != null) {
                        LogUtil.c(kx.f31647j, "Post statistic data with response:".concat(new String(netResponseReport.data, netResponseReport.charset)));
                    }
                }
                byte[] bArrC = fVar.c();
                if (bArrC != null && bArrC.length > 0 && (netResponseReportBehavior = ((cz) ((Cdo) cp.a(Cdo.class)).i()).reportBehavior(bArrC)) != null) {
                    LogUtil.c(kx.f31647j, "Post cls data with response:".concat(new String(netResponseReportBehavior.data, netResponseReportBehavior.charset)));
                }
            } catch (Exception e16) {
                LogUtil.e(kx.f31647j, "err:" + e16.getMessage());
                ks.c(gn.this.f31060g, JsonUtils.modelToJson(fVar).toString());
                z16 = false;
            }
            e eVarA3 = e.a(c.UPLOAD);
            eVarA3.f31089e = fVar;
            eVarA3.f31085a = b.END;
            eVarA3.f31087c = z16;
            a aVar2 = aVar;
            if (aVar2 != null) {
                aVar2.a(Boolean.valueOf(z16));
            }
            gn.this.f31061h = false;
        }
    }

    public interface a<T> {
        void a(T t16);
    }

    public enum b {
        START,
        PROCESSING,
        END,
        CANCEL
    }

    public enum c {
        CREATE,
        READ,
        UPLOAD,
        UPLOAD_END,
        WRITE,
        TRANSLATE_BYTE
    }

    public interface d {
        void a();
    }

    public static class e {

        /* renamed from: a */
        b f31085a;

        /* renamed from: b */
        e f31086b;

        /* renamed from: c */
        boolean f31087c;

        /* renamed from: d */
        byte[] f31088d;

        /* renamed from: e */
        public Object f31089e;

        /* renamed from: f */
        private c f31090f;

        private e a() {
            return this;
        }

        private c b() {
            return this.f31090f;
        }

        private byte[] c() {
            return this.f31088d;
        }

        private boolean d() {
            return this.f31087c;
        }

        private Object e() {
            return this.f31089e;
        }

        private b f() {
            return this.f31085a;
        }

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("StatisticState{mState=");
            stringBuffer.append(this.f31090f);
            stringBuffer.append(", mStage=");
            stringBuffer.append(this.f31085a);
            stringBuffer.append(", mParentState=");
            stringBuffer.append(this.f31086b);
            stringBuffer.append(", mResult=");
            stringBuffer.append(this.f31087c);
            stringBuffer.append(", mData=");
            if (this.f31088d == null) {
                stringBuffer.append("null");
            } else {
                stringBuffer.append('[');
                int i16 = 0;
                while (i16 < this.f31088d.length) {
                    stringBuffer.append(i16 == 0 ? "" : ", ");
                    stringBuffer.append((int) this.f31088d[i16]);
                    i16++;
                }
                stringBuffer.append(']');
            }
            stringBuffer.append(", mTag=");
            stringBuffer.append(this.f31089e);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }

        public static e a(c cVar) {
            e eVar = new e();
            eVar.f31090f = cVar;
            return eVar;
        }

        private boolean b(c cVar) {
            return cVar == this.f31090f;
        }

        private boolean c(c cVar) {
            e eVar = this.f31086b;
            return eVar != null && cVar == eVar.f31090f;
        }

        private boolean b(c cVar, b bVar) {
            e eVar = this.f31086b;
            return eVar != null && bVar == eVar.f31085a && cVar == eVar.f31090f;
        }

        private e a(e eVar) {
            this.f31086b = eVar;
            return this;
        }

        private e a(b bVar) {
            this.f31085a = bVar;
            return this;
        }

        private e a(byte[] bArr) {
            this.f31088d = bArr;
            return this;
        }

        private e a(boolean z16) {
            this.f31087c = z16;
            return this;
        }

        private e a(Object obj) {
            this.f31089e = obj;
            return this;
        }

        private boolean a(c cVar, b bVar) {
            return bVar == this.f31085a && cVar == this.f31090f;
        }
    }

    public static class f extends JsonComposer {

        /* renamed from: a */
        @Json(name = gn.f31053i)
        List<hg> f31091a = new ArrayList();

        /* renamed from: b */
        @Json(name = "clsData")
        List<gl.b> f31092b = new ArrayList();

        private void d() {
            this.f31091a.clear();
            this.f31092b.clear();
        }

        public final boolean a() {
            return this.f31091a.isEmpty() && this.f31092b.isEmpty();
        }

        public final void a(f fVar) {
            if (fVar == null) {
                return;
            }
            this.f31091a.addAll(fVar.f31091a);
            this.f31092b.addAll(fVar.f31092b);
        }

        public final byte[] b() {
            List<hg> list = this.f31091a;
            if (list == null || list.isEmpty()) {
                return new byte[0];
            }
            String strCollectionToJson = JsonUtils.collectionToJson(new ArrayList(this.f31091a));
            try {
                LogUtil.b(kx.f31647j, "Post statistic data: ".concat(String.valueOf(strCollectionToJson)));
                return strCollectionToJson.getBytes(rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                return new byte[0];
            }
        }

        public final byte[] c() {
            List<gl.b> list = this.f31092b;
            if (list == null || list.isEmpty()) {
                return new byte[0];
            }
            gl glVar = new gl();
            glVar.a(this.f31092b);
            String strModelToJsonString = JsonUtils.modelToJsonString(glVar);
            LogUtil.b(kx.f31647j, "Post cls data: ".concat(String.valueOf(strModelToJsonString)));
            try {
                return strModelToJsonString.getBytes(rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                return new byte[0];
            }
        }
    }

    public gn(bn bnVar) {
        this(bnVar, (byte) 0);
    }

    private gn(bn bnVar, byte b16) {
        this.f31063k = true;
        String str = bnVar.F().f30447a;
        this.f31056c = str;
        this.f31057d = "";
        this.f31058e = "";
        this.f31055b = new f();
        TencentMapOptions tencentMapOptions = bnVar.f30437b;
        if (tencentMapOptions != null) {
            this.f31057d = tencentMapOptions.getSubKey();
            this.f31058e = bnVar.f30437b.getSubId();
        }
        String str2 = bnVar.getContext().getFilesDir().getAbsolutePath() + File.separator + "stData_" + Util.getMD5String(str);
        this.f31062j = str2;
        ks.a(str2);
        this.f31059f = new File(str2);
        this.f31060g = new File(str2 + ".temp");
    }

    private void c() {
        if (this.f31054a == 0) {
            a(new AnonymousClass1(new AnonymousClass2()));
        }
        this.f31054a++;
    }

    private static hg d() {
        return a(System.currentTimeMillis());
    }

    private gm e() {
        String str = this.f31056c;
        String str2 = this.f31057d;
        String strM = hn.m();
        String str3 = this.f31058e;
        String strH = hn.h();
        String strD = hn.d();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hn.j());
        return new gm(new gl.b(str, str2, strM, str3, strH, strD, sb6.toString(), hn.k(), hn.n(), hn.c(), hn.g()));
    }

    private String a() {
        return this.f31062j;
    }

    private void b() {
        a(new AnonymousClass1(new AnonymousClass2()));
    }

    private void a(d dVar) {
        this.f31064l = dVar;
    }

    public final void a(Runnable runnable) {
        if (this.f31061h) {
            return;
        }
        if (this.f31063k) {
            new Thread(runnable).start();
        } else {
            runnable.run();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.gn$4 */
    public class AnonymousClass4 implements a<Boolean> {
        public AnonymousClass4() {
        }

        @Override // com.tencent.mapsdk.internal.gn.a
        public final /* synthetic */ void a(Boolean bool) throws Throwable {
            Boolean bool2 = bool;
            gn.a(gn.this, bool2.booleanValue());
            if (bool2.booleanValue()) {
                f fVar = gn.this.f31055b;
                fVar.f31091a.clear();
                fVar.f31092b.clear();
            }
        }

        /* renamed from: a */
        private void a2(Boolean bool) throws Throwable {
            gn.a(gn.this, bool.booleanValue());
            if (bool.booleanValue()) {
                f fVar = gn.this.f31055b;
                fVar.f31091a.clear();
                fVar.f31092b.clear();
            }
        }
    }

    private void a(a<f> aVar) {
        a(new AnonymousClass1(aVar));
    }

    private static f a(File file) throws Throwable {
        f fVar;
        f fVar2 = new f();
        byte[] bArrC = ks.c(file);
        if (bArrC != null && bArrC.length > 0 && (fVar = (f) JsonUtils.parseToModel(new String(bArrC), f.class, new Object[0])) != null) {
            fVar2.a(fVar);
        }
        return fVar2;
    }

    private static byte[] a(f fVar, e eVar) throws UnsupportedEncodingException {
        c cVar = c.TRANSLATE_BYTE;
        e eVarA = e.a(cVar);
        eVarA.f31085a = b.START;
        eVarA.f31086b = eVar;
        byte[] bytes = null;
        if (fVar.a()) {
            e eVarA2 = e.a(cVar);
            eVarA2.f31085a = b.END;
            eVarA2.f31086b = eVar;
            eVarA2.f31087c = false;
            return null;
        }
        e eVarA3 = e.a(cVar);
        eVarA3.f31085a = b.PROCESSING;
        eVarA3.f31089e = fVar;
        eVarA3.f31086b = eVar;
        String strModelToJsonString = JsonUtils.modelToJsonString(fVar);
        if (!TextUtils.isEmpty(strModelToJsonString)) {
            try {
                bytes = strModelToJsonString.getBytes(rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                bytes = strModelToJsonString.getBytes();
            }
        }
        e eVarA4 = e.a(c.TRANSLATE_BYTE);
        eVarA4.f31085a = b.END;
        eVarA4.f31088d = bytes;
        eVarA4.f31089e = strModelToJsonString;
        eVarA4.f31086b = eVar;
        eVarA4.f31087c = bytes != null;
        return bytes;
    }

    public final void a(f fVar, a<Boolean> aVar) {
        a(new Runnable() { // from class: com.tencent.mapsdk.internal.gn.3

            /* renamed from: a */
            final /* synthetic */ f f31069a;

            /* renamed from: b */
            final /* synthetic */ a f31070b;

            public AnonymousClass3(f fVar2, a aVar2) {
                fVar = fVar2;
                aVar = aVar2;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                NetResponse netResponseReportBehavior;
                c cVar = c.UPLOAD;
                e eVarA = e.a(cVar);
                f fVar2 = fVar;
                eVarA.f31089e = fVar2;
                eVarA.f31085a = b.START;
                if (fVar2 == null || fVar2.a()) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(Boolean.FALSE);
                    }
                    e eVarA2 = e.a(cVar);
                    eVarA2.f31087c = false;
                    eVarA2.f31085a = b.END;
                    return;
                }
                boolean z16 = true;
                gn.this.f31061h = true;
                try {
                    e.a(cVar).f31085a = b.PROCESSING;
                    byte[] bArrB = fVar.b();
                    if (bArrB != null && bArrB.length > 0) {
                        di diVar = (di) ((dx) cp.a(dx.class)).i();
                        gn gnVar = gn.this;
                        NetResponse netResponseReport = diVar.report(gnVar.f31056c, gnVar.f31057d, hn.m(), gn.this.f31058e, hn.h(), hn.d(), hn.j(), hn.k(), hn.n(), hn.c(), hn.g(), bArrB);
                        if (netResponseReport != null) {
                            LogUtil.c(kx.f31647j, "Post statistic data with response:".concat(new String(netResponseReport.data, netResponseReport.charset)));
                        }
                    }
                    byte[] bArrC = fVar.c();
                    if (bArrC != null && bArrC.length > 0 && (netResponseReportBehavior = ((cz) ((Cdo) cp.a(Cdo.class)).i()).reportBehavior(bArrC)) != null) {
                        LogUtil.c(kx.f31647j, "Post cls data with response:".concat(new String(netResponseReportBehavior.data, netResponseReportBehavior.charset)));
                    }
                } catch (Exception e16) {
                    LogUtil.e(kx.f31647j, "err:" + e16.getMessage());
                    ks.c(gn.this.f31060g, JsonUtils.modelToJson(fVar).toString());
                    z16 = false;
                }
                e eVarA3 = e.a(c.UPLOAD);
                eVarA3.f31089e = fVar;
                eVarA3.f31085a = b.END;
                eVarA3.f31087c = z16;
                a aVar22 = aVar;
                if (aVar22 != null) {
                    aVar22.a(Boolean.valueOf(z16));
                }
                gn.this.f31061h = false;
            }
        });
    }

    private void a(boolean z16) throws Throwable {
        c cVar = c.UPLOAD_END;
        e eVarA = e.a(cVar);
        b bVar = b.START;
        eVarA.f31085a = bVar;
        byte[] bArrC = ks.c(this.f31060g);
        e eVarA2 = e.a(cVar);
        eVarA2.f31085a = b.PROCESSING;
        eVarA2.f31087c = z16;
        eVarA2.f31088d = bArrC;
        eVarA2.f31089e = this.f31060g;
        if (z16) {
            ks.b(this.f31059f);
            if (bArrC != null && bArrC.length > 0) {
                ks.a(this.f31060g, this.f31059f);
            }
        } else if (bArrC != null && bArrC.length > 0) {
            f fVar = new f();
            f fVarA = a(this.f31059f);
            f fVarA2 = a(this.f31060g);
            fVar.a(fVarA);
            fVar.a(fVarA2);
            ks.b(this.f31059f);
            ks.b(this.f31060g);
            byte[] bArrA = a(fVar, eVarA2);
            c cVar2 = c.WRITE;
            e eVarA3 = e.a(cVar2);
            eVarA3.f31085a = bVar;
            eVarA3.f31086b = eVarA2;
            eVarA3.f31088d = bArrA;
            File file = this.f31059f;
            eVarA3.f31089e = file;
            boolean zA = ks.a(file, bArrA);
            e eVarA4 = e.a(cVar2);
            eVarA4.f31085a = b.END;
            eVarA4.f31086b = eVarA2;
            eVarA4.f31087c = zA;
        }
        e.a(cVar).f31085a = b.END;
    }

    public final void a(hg hgVar, gm gmVar) {
        this.f31054a--;
        if (hgVar != null) {
            synchronized (this) {
                this.f31055b.f31091a.add(hgVar);
                if (gmVar != null && gmVar.f31052b.f31030a != null) {
                    this.f31055b.f31092b.addAll(gmVar.f31052b.f31030a);
                }
            }
        }
        if (this.f31054a == 0 && !this.f31055b.a()) {
            a(this.f31055b, new a<Boolean>() { // from class: com.tencent.mapsdk.internal.gn.4
                public AnonymousClass4() {
                }

                @Override // com.tencent.mapsdk.internal.gn.a
                public final /* synthetic */ void a(Boolean bool) throws Throwable {
                    Boolean bool2 = bool;
                    gn.a(gn.this, bool2.booleanValue());
                    if (bool2.booleanValue()) {
                        f fVar = gn.this.f31055b;
                        fVar.f31091a.clear();
                        fVar.f31092b.clear();
                    }
                }

                /* renamed from: a */
                private void a2(Boolean bool) throws Throwable {
                    gn.a(gn.this, bool.booleanValue());
                    if (bool.booleanValue()) {
                        f fVar = gn.this.f31055b;
                        fVar.f31091a.clear();
                        fVar.f31092b.clear();
                    }
                }
            });
        }
    }

    public static hg a(long j16) {
        e.a(c.CREATE).f31089e = Long.valueOf(j16);
        return new hg(j16);
    }

    public static /* synthetic */ void a(gn gnVar, boolean z16) throws Throwable {
        c cVar = c.UPLOAD_END;
        e eVarA = e.a(cVar);
        b bVar = b.START;
        eVarA.f31085a = bVar;
        byte[] bArrC = ks.c(gnVar.f31060g);
        e eVarA2 = e.a(cVar);
        eVarA2.f31085a = b.PROCESSING;
        eVarA2.f31087c = z16;
        eVarA2.f31088d = bArrC;
        eVarA2.f31089e = gnVar.f31060g;
        if (z16) {
            ks.b(gnVar.f31059f);
            if (bArrC != null && bArrC.length > 0) {
                ks.a(gnVar.f31060g, gnVar.f31059f);
            }
        } else if (bArrC != null && bArrC.length > 0) {
            f fVar = new f();
            f fVarA = a(gnVar.f31059f);
            f fVarA2 = a(gnVar.f31060g);
            fVar.a(fVarA);
            fVar.a(fVarA2);
            ks.b(gnVar.f31059f);
            ks.b(gnVar.f31060g);
            byte[] bArrA = a(fVar, eVarA2);
            c cVar2 = c.WRITE;
            e eVarA3 = e.a(cVar2);
            eVarA3.f31085a = bVar;
            eVarA3.f31086b = eVarA2;
            eVarA3.f31088d = bArrA;
            File file = gnVar.f31059f;
            eVarA3.f31089e = file;
            boolean zA = ks.a(file, bArrA);
            e eVarA4 = e.a(cVar2);
            eVarA4.f31085a = b.END;
            eVarA4.f31086b = eVarA2;
            eVarA4.f31087c = zA;
        }
        e.a(cVar).f31085a = b.END;
    }
}
