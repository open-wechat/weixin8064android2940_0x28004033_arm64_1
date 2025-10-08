package com.tencent.mapsdk.internal;

import android.content.Context;
import com.tencent.mapsdk.core.components.protocol.jce.conf.CSFileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class qf {

    /* renamed from: e */
    public static volatile Map<String, List<WeakReference<bg>>> f32349e = new HashMap();

    /* renamed from: a */
    public volatile boolean f32350a = false;

    /* renamed from: b */
    String f32351b;

    /* renamed from: c */
    mv f32352c;

    /* renamed from: d */
    mz f32353d;

    /* renamed from: f */
    public WeakReference<bg> f32354f;

    /* renamed from: g */
    String f32355g;

    /* renamed from: h */
    String f32356h;

    /* renamed from: i */
    String f32357i;

    /* renamed from: j */
    String f32358j;

    /* renamed from: k */
    String f32359k;

    public static class a implements Runnable {

        /* renamed from: a */
        private final WeakReference<qf> f32360a;

        /* renamed from: b */
        private final String f32361b;

        /* renamed from: c */
        private final fx f32362c;

        public a(qf qfVar, String str, fx fxVar) {
            this.f32360a = new WeakReference<>(qfVar);
            this.f32361b = str;
            this.f32362c = fxVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<qf> weakReference = this.f32360a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            qf qfVar = this.f32360a.get();
            String str = this.f32361b;
            fx fxVar = this.f32362c;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new FileUpdateReq(ep.f30802i, qfVar.f32352c.b(er.f30820a), qfVar.f32352c.a(er.f30839t)));
            arrayList.add(new FileUpdateReq("poi_icon", qfVar.f32352c.b(er.f30822c), qfVar.f32352c.a(er.f30840u)));
            arrayList.add(new FileUpdateReq(ep.f30803j, qfVar.f32352c.b(er.f30823d), qfVar.f32352c.a(er.f30841v)));
            arrayList.add(new FileUpdateReq(ep.f30809p, qfVar.f32352c.b("escalator_night_version"), qfVar.f32352c.a("escalator_night_md5")));
            if (fxVar != null && fxVar.a()) {
                arrayList.add(new FileUpdateReq(ep.f30805l, qfVar.f32352c.b("indoormap_style_version"), qfVar.f32352c.a("indoormap_style_md5")));
                arrayList.add(new FileUpdateReq(ep.f30806m, qfVar.f32352c.b("indoormap_style_night_version"), qfVar.f32352c.a("indoormap_style_night_md5")));
                arrayList.add(new FileUpdateReq(ep.f30807n, qfVar.f32352c.b(er.f30838s), qfVar.f32352c.a(er.f30844y)));
                arrayList.add(new FileUpdateReq(ep.f30808o, qfVar.f32352c.b("indoorpoi_icon_3d_night_version"), qfVar.f32352c.a("indoorpoi_icon_3d_night_md5")));
            }
            String strA = qfVar.a();
            CSFileUpdateReq cSFileUpdateReq = new CSFileUpdateReq(arrayList, strA, hn.n(), null, qfVar.f32351b, str);
            qfVar.f32356h = qfVar.f32353d.a(qfVar.f32355g);
            qfVar.f32357i = qfVar.f32353d.b(qfVar.f32355g);
            qfVar.f32358j = qfVar.f32353d.c(qfVar.f32355g) + "config/";
            qfVar.f32359k = qfVar.f32353d.c(qfVar.f32355g) + "assets/";
            kt.a(qfVar.f32358j);
            kt.a(qfVar.f32359k);
            List<FileUpdateRsp> listA = new qd().a(qfVar.f32353d.c(qfVar.f32355g) + "config/", qfVar.f32353d.c(qfVar.f32355g) + "assets/", strA, cSFileUpdateReq, qfVar);
            if (listA == null) {
                qfVar.f32350a = false;
                qf.a(qfVar, false);
                return;
            }
            if (qfVar.f32350a) {
                if (!qfVar.a(qfVar.f32358j, qfVar.f32356h) || !qfVar.a(qfVar.f32359k, qfVar.f32357i)) {
                    qfVar.f32350a = false;
                    qf.a(qfVar, false);
                    return;
                } else {
                    for (int i16 = 0; i16 < listA.size(); i16++) {
                        qf.a(qfVar, listA.get(i16));
                    }
                }
            }
            qf.a(qfVar, true);
        }
    }

    public qf(Context context, bg bgVar, String str) {
        this.f32353d = mz.a(context, (TencentMapOptions) null);
        this.f32351b = "";
        if (bgVar != null && bgVar.f30343b != null && bgVar.f30343b.e_ != 0) {
            this.f32351b = ((VectorMap) bgVar.f30343b.e_).z();
        }
        this.f32354f = new WeakReference<>(bgVar);
        this.f32355g = str;
        mv mvVarA = mx.a(context, str);
        this.f32352c = mvVarA;
        if (mvVarA != null) {
            mvVarA.a(new String[]{"mapPoiIconIndoorVersion", "poiIconIndoorMd5"});
        }
    }

    private List<FileUpdateRsp> b(String str, fx fxVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FileUpdateReq(ep.f30802i, this.f32352c.b(er.f30820a), this.f32352c.a(er.f30839t)));
        arrayList.add(new FileUpdateReq("poi_icon", this.f32352c.b(er.f30822c), this.f32352c.a(er.f30840u)));
        arrayList.add(new FileUpdateReq(ep.f30803j, this.f32352c.b(er.f30823d), this.f32352c.a(er.f30841v)));
        arrayList.add(new FileUpdateReq(ep.f30809p, this.f32352c.b("escalator_night_version"), this.f32352c.a("escalator_night_md5")));
        if (fxVar != null && fxVar.a()) {
            arrayList.add(new FileUpdateReq(ep.f30805l, this.f32352c.b("indoormap_style_version"), this.f32352c.a("indoormap_style_md5")));
            arrayList.add(new FileUpdateReq(ep.f30806m, this.f32352c.b("indoormap_style_night_version"), this.f32352c.a("indoormap_style_night_md5")));
            arrayList.add(new FileUpdateReq(ep.f30807n, this.f32352c.b(er.f30838s), this.f32352c.a(er.f30844y)));
            arrayList.add(new FileUpdateReq(ep.f30808o, this.f32352c.b("indoorpoi_icon_3d_night_version"), this.f32352c.a("indoorpoi_icon_3d_night_md5")));
        }
        String strA = a();
        CSFileUpdateReq cSFileUpdateReq = new CSFileUpdateReq(arrayList, strA, hn.n(), null, this.f32351b, str);
        this.f32356h = this.f32353d.a(this.f32355g);
        this.f32357i = this.f32353d.b(this.f32355g);
        this.f32358j = this.f32353d.c(this.f32355g) + "config/";
        this.f32359k = this.f32353d.c(this.f32355g) + "assets/";
        kt.a(this.f32358j);
        kt.a(this.f32359k);
        return new qd().a(this.f32353d.c(this.f32355g) + "config/", this.f32353d.c(this.f32355g) + "assets/", strA, cSFileUpdateReq, this);
    }

    private void c() {
        mv mvVar = this.f32352c;
        if (mvVar == null) {
            return;
        }
        mvVar.a(new String[]{"mapPoiIconIndoorVersion", "poiIconIndoorMd5"});
    }

    private void a(String str, fx fxVar) throws SecurityException {
        String strA = a();
        if (f32349e.containsKey(strA)) {
            a(strA, this.f32354f);
            return;
        }
        a(strA, this.f32354f);
        WeakReference<bg> weakReference = this.f32354f;
        if (weakReference != null && weakReference.get() != null && this.f32354f.get().f30343b != null) {
            int i16 = this.f32354f.get().f30343b.f30456f;
            LogUtil.a(i16).b(la.a.f31702e, "map config check update, styleIds: " + str + ", indoorAuth: " + fxVar);
            lb.a(la.Z, i16);
        }
        ko.b(new a(this, str, fxVar));
    }

    public boolean a(String str, String str2) throws Throwable {
        bg bgVar;
        FileInputStream fileInputStream;
        oq oqVar;
        boolean zA;
        oq oqVar2;
        WeakReference<bg> weakReference = this.f32354f;
        if (weakReference != null && (bgVar = weakReference.get()) != null && bgVar.f30343b != null && bgVar.f30343b.e_ != 0) {
            int i16 = bgVar.f30343b.f30456f;
            VectorMap vectorMap = (VectorMap) bgVar.f30343b.e_;
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    LogUtil.a(i16).e(la.a.f31702e, "moveConfigFile, tmpDirPath: " + str + ", targetDirPath: " + str2 + " tmp list files null");
                    return false;
                }
                boolean z16 = true;
                FileInputStream fileInputStream2 = null;
                for (File file2 : fileArrListFiles) {
                    try {
                        fileInputStream = new FileInputStream(file2);
                    } catch (FileNotFoundException | IOException unused) {
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        int length = (int) file2.length();
                        byte[] bArr = new byte[length];
                        fileInputStream.read(bArr, 0, length);
                        if (str2.equals(this.f32356h)) {
                            String name = file2.getName();
                            w wVar = vectorMap.f33928o.f31959u;
                            zA = (wVar == null || (oqVar2 = wVar.f33871b) == null) ? false : w.a(new File(oqVar2.c()), name, bArr, wVar.f33873d);
                            z16 &= zA;
                            kt.a((Closeable) fileInputStream);
                            fileInputStream2 = fileInputStream;
                        } else {
                            if (str2.equals(this.f32357i)) {
                                String name2 = file2.getName();
                                w wVar2 = vectorMap.f33928o.f31959u;
                                if (wVar2 != null && (oqVar = wVar2.f33871b) != null) {
                                    zA = w.a(new File(oqVar.e()), name2, bArr, wVar2.f33874e);
                                    z16 &= zA;
                                }
                                z16 &= zA;
                            }
                            kt.a((Closeable) fileInputStream);
                            fileInputStream2 = fileInputStream;
                        }
                    } catch (FileNotFoundException | IOException unused2) {
                        fileInputStream2 = fileInputStream;
                        kt.a((Closeable) fileInputStream2);
                    } catch (Throwable th7) {
                        th = th7;
                        fileInputStream2 = fileInputStream;
                        kt.a((Closeable) fileInputStream2);
                        throw th;
                    }
                }
                return z16;
            }
            LogUtil.d("Config temp dir not exists:".concat(String.valueOf(str)));
            LogUtil.a(i16).e(la.a.f31702e, "moveConfigFile, tmpDirPath: " + str + ", targetDirPath: " + str2 + " temp dir not exists");
        }
        return false;
    }

    public final WeakReference<bg>[] b() {
        List<WeakReference<bg>> list = f32349e.get(a());
        if (list == null) {
            return null;
        }
        return (WeakReference[]) list.toArray(new WeakReference[list.size()]);
    }

    private void a(boolean z16) {
        bg bgVar;
        tr trVar;
        M m16;
        ne neVar;
        rq rqVarA;
        this.f32352c.a(er.f30821b, System.currentTimeMillis());
        kt.c(this.f32358j);
        kt.c(this.f32359k);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z16) {
            jCurrentTimeMillis = 0;
        }
        List<WeakReference<bg>> list = f32349e.get(a());
        if (list == null) {
            return;
        }
        int size = list.size();
        WeakReference[] weakReferenceArr = (WeakReference[]) list.toArray(new WeakReference[size]);
        for (int i16 = 0; i16 < size; i16++) {
            WeakReference weakReference = weakReferenceArr[i16];
            if (weakReference != null && (bgVar = (bg) weakReference.get()) != null && (trVar = bgVar.f30343b) != null && (m16 = trVar.e_) != 0) {
                VectorMap vectorMap = (VectorMap) m16;
                hg hgVar = trVar.f33689as.f30440e;
                if (this.f32350a) {
                    vectorMap.u();
                    rr rrVar = bgVar.f30346e;
                    if (rrVar != null && (neVar = (ne) trVar.d_) != null && (rqVarA = rrVar.a(rrVar.f32691f)) != null) {
                        neVar.f31949k.b(rqVarA.f32682a);
                    }
                    vectorMap.f33928o.f31963y = true;
                    ne neVar2 = trVar.f33689as;
                    if (neVar2 != null) {
                        neVar2.R();
                    }
                    trVar.f33693aw = true;
                    if (hgVar != null) {
                        hgVar.a().a(false, jCurrentTimeMillis);
                        hgVar.a().b(z16, jCurrentTimeMillis);
                    }
                } else if (!z16 && hgVar != null) {
                    hgVar.a().b(z16, jCurrentTimeMillis);
                }
                vectorMap.f33927n = true;
            }
        }
        WeakReference<bg> weakReference2 = this.f32354f;
        int i17 = (weakReference2 == null || weakReference2.get() == null || this.f32354f.get().f30343b == null) ? -1 : this.f32354f.get().f30343b.f30456f;
        f32349e.clear();
        mx.b();
        lb.c(la.Z, i17);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp r5) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.qf.a(com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp):void");
    }

    public final String a() {
        String str = this.f32355g;
        return hr.a(str) ? hn.a() : str;
    }

    public final synchronized void a(String str, WeakReference<bg> weakReference) {
        if (f32349e.containsKey(str)) {
            List<WeakReference<bg>> list = f32349e.get(str);
            if (list != null) {
                list.add(weakReference);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(weakReference);
            f32349e.put(str, arrayList);
        }
    }

    public static /* synthetic */ void a(qf qfVar, boolean z16) {
        bg bgVar;
        tr trVar;
        M m16;
        ne neVar;
        rq rqVarA;
        qfVar.f32352c.a(er.f30821b, System.currentTimeMillis());
        kt.c(qfVar.f32358j);
        kt.c(qfVar.f32359k);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z16) {
            jCurrentTimeMillis = 0;
        }
        List<WeakReference<bg>> list = f32349e.get(qfVar.a());
        if (list != null) {
            int size = list.size();
            WeakReference[] weakReferenceArr = (WeakReference[]) list.toArray(new WeakReference[size]);
            for (int i16 = 0; i16 < size; i16++) {
                WeakReference weakReference = weakReferenceArr[i16];
                if (weakReference != null && (bgVar = (bg) weakReference.get()) != null && (trVar = bgVar.f30343b) != null && (m16 = trVar.e_) != 0) {
                    VectorMap vectorMap = (VectorMap) m16;
                    hg hgVar = trVar.f33689as.f30440e;
                    if (qfVar.f32350a) {
                        vectorMap.u();
                        rr rrVar = bgVar.f30346e;
                        if (rrVar != null && (neVar = (ne) trVar.d_) != null && (rqVarA = rrVar.a(rrVar.f32691f)) != null) {
                            neVar.f31949k.b(rqVarA.f32682a);
                        }
                        vectorMap.f33928o.f31963y = true;
                        ne neVar2 = trVar.f33689as;
                        if (neVar2 != null) {
                            neVar2.R();
                        }
                        trVar.f33693aw = true;
                        if (hgVar != null) {
                            hgVar.a().a(false, jCurrentTimeMillis);
                            hgVar.a().b(z16, jCurrentTimeMillis);
                        }
                    } else if (!z16 && hgVar != null) {
                        hgVar.a().b(z16, jCurrentTimeMillis);
                    }
                    vectorMap.f33927n = true;
                }
            }
            WeakReference<bg> weakReference2 = qfVar.f32354f;
            int i17 = (weakReference2 == null || weakReference2.get() == null || qfVar.f32354f.get().f30343b == null) ? -1 : qfVar.f32354f.get().f30343b.f30456f;
            f32349e.clear();
            mx.b();
            lb.c(la.Z, i17);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(com.tencent.mapsdk.internal.qf r4, com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp r5) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.qf.a(com.tencent.mapsdk.internal.qf, com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp):void");
    }
}
