package com.tencent.mapsdk.internal;

import android.util.Log;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.components.protocol.jce.conf.CSFileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp;
import com.tencent.mapsdk.core.components.protocol.jce.conf.SCFileUpdateRsp;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.hb;
import com.tencent.mapsdk.internal.la;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes11.dex */
public final class qd {

    /* renamed from: a, reason: collision with root package name */
    private static final String f32339a = "UTF-8";

    /* renamed from: b, reason: collision with root package name */
    private WeakReference<qf> f32340b;

    /* renamed from: c, reason: collision with root package name */
    private List<FileUpdateReq> f32341c;

    /* renamed from: d, reason: collision with root package name */
    private String f32342d;

    /* renamed from: e, reason: collision with root package name */
    private String f32343e;

    /* renamed from: f, reason: collision with root package name */
    private String f32344f;

    /* renamed from: g, reason: collision with root package name */
    private int f32345g;

    private FileUpdateReq b(String str) {
        List<FileUpdateReq> list = this.f32341c;
        if (list != null && !list.isEmpty()) {
            for (FileUpdateReq fileUpdateReq : this.f32341c) {
                if (hr.a(fileUpdateReq.sName, str)) {
                    return fileUpdateReq;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp> a(java.lang.String r15, java.lang.String r16, java.lang.String r17, com.tencent.mapsdk.core.components.protocol.jce.conf.CSFileUpdateReq r18, com.tencent.mapsdk.internal.qf r19) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.qd.a(java.lang.String, java.lang.String, java.lang.String, com.tencent.mapsdk.core.components.protocol.jce.conf.CSFileUpdateReq, com.tencent.mapsdk.internal.qf):java.util.List");
    }

    private void a(int i16, String str, Throwable th6, boolean z16, boolean z17, boolean z18, String str2, String str3, Object obj) {
        qf qfVar;
        WeakReference<bg>[] weakReferenceArrB;
        bg bgVar;
        WeakReference<qf> weakReference = this.f32340b;
        if (weakReference == null || (qfVar = weakReference.get()) == null || (weakReferenceArrB = qfVar.b()) == null) {
            return;
        }
        for (WeakReference<bg> weakReference2 : weakReferenceArrB) {
            if (weakReference2 != null && (bgVar = weakReference2.get()) != null && bgVar.f30343b != null && bgVar.f30343b.f33689as != null) {
                int i17 = bgVar.f30343b.f33689as.N;
                if (i16 == 2) {
                    LogUtil.a(i17).a(la.a.f31702e, str, th6);
                } else if (i16 == 3) {
                    LogUtil.a(i17).b(la.a.f31702e, str, th6);
                } else if (i16 == 4) {
                    LogUtil.a(i17).c(la.a.f31702e, str, th6);
                } else if (i16 == 5) {
                    LogUtil.a(i17).d(la.a.f31702e, str, th6);
                } else if (i16 == 6) {
                    LogUtil.a(i17).e(la.a.f31702e, str, th6);
                }
                if (z16) {
                    lb.a(kx.f31643f, str2, i17);
                }
                if (z17) {
                    lb.a(kx.f31643f, str2, str3, obj, i17);
                }
                if (z18) {
                    lb.f(kx.f31643f, str2, i17);
                }
            }
        }
    }

    private List<FileUpdateRsp> a(CSFileUpdateReq cSFileUpdateReq) {
        byte[] bArr;
        try {
            NetResponse netResponseConfigFileUpdate = ((dc) ((dr) cp.a(dr.class)).i()).configFileUpdate(hn.i(), hn.d(), hn.m(), hn.g(), this.f32344f, cSFileUpdateReq.toByteArray("UTF-8"));
            if (netResponseConfigFileUpdate != null && (bArr = netResponseConfigFileUpdate.data) != null) {
                m mVar = new m(bArr);
                mVar.a("UTF-8");
                SCFileUpdateRsp sCFileUpdateRsp = new SCFileUpdateRsp();
                try {
                    sCFileUpdateRsp.readFrom(mVar);
                } catch (Exception e16) {
                    LogUtil.e(kx.f31643f, "MapConfigUpdate read field exception:" + e16.fillInStackTrace());
                }
                LogUtil.c("net", "scrsp.iRet = " + sCFileUpdateRsp.iRet);
                if (sCFileUpdateRsp.iRet == 0) {
                    return sCFileUpdateRsp.vItems;
                }
                return null;
            }
            StringBuilder sb6 = new StringBuilder("rsp = ");
            sb6.append(netResponseConfigFileUpdate != null ? Integer.valueOf(netResponseConfigFileUpdate.statusCode) : "null");
            LogUtil.c("net", sb6.toString());
            return null;
        } catch (Exception e17) {
            LogUtil.d(Log.getStackTraceString(e17));
            return null;
        }
    }

    private hb.c a(FileUpdateRsp fileUpdateRsp) {
        if (fileUpdateRsp == null || fileUpdateRsp.iRet != 0) {
            return null;
        }
        String str = fileUpdateRsp.sName;
        str.getClass();
        switch (str) {
            case "indoorpoi_icon_3d":
            case "indoormap_style_night":
            case "escalator_night":
            case "indoormap_style":
            case "mapconfig":
            case "indoorpoi_icon_3d_night":
                return a(fileUpdateRsp, this.f32342d, false);
            case "map_icon":
                return a(fileUpdateRsp, this.f32343e, true);
            case "poi_icon":
                return a(fileUpdateRsp, this.f32342d, true);
            default:
                return null;
        }
    }

    private hb.c a(FileUpdateRsp fileUpdateRsp, String str, boolean z16) throws Throwable {
        if (fileUpdateRsp.iFileUpdated != 1) {
            return null;
        }
        String str2 = fileUpdateRsp.sName;
        if (str2.equals(ep.f30802i)) {
            str2 = ep.f30794a;
        } else if (str2.equals(ep.f30805l)) {
            str2 = ep.f30795b;
        } else if (str2.equals(ep.f30806m)) {
            str2 = ep.f30796c;
        } else if (str2.equals(ep.f30807n)) {
            str2 = ep.f30798e;
        } else if (str2.equals(ep.f30808o)) {
            str2 = ep.f30799f;
        } else if (str2.equals(ep.f30809p)) {
            str2 = ep.f30801h;
        }
        File file = new File(str + str2);
        hb.c cVarA = a(str2, fileUpdateRsp.sUpdateUrl, file);
        LogUtil.c("net", "fileUpdateRsp.sName = " + fileUpdateRsp.sName);
        if (cVarA != null) {
            cVarA.f31163a = fileUpdateRsp.sName;
            return cVarA;
        }
        try {
            String strA = lh.a(file);
            LogUtil.c("net", "fileMd5 = ".concat(String.valueOf(strA)));
            if (!fileUpdateRsp.sMd5.equals(strA)) {
                hb.c cVar = new hb.c();
                cVar.f31163a = fileUpdateRsp.sName;
                cVar.f31165c = fileUpdateRsp.sMd5;
                cVar.f31166d = strA;
                LogUtil.c("net", "error md5 1");
                a(5, "md5 not equal, file md5: " + strA + ", server md5: " + fileUpdateRsp.sMd5, null, false, false, false, "", "", null);
                return cVar;
            }
            if (z16) {
                try {
                    kv.b(file, file.getParent());
                    file.delete();
                } catch (Throwable th6) {
                    LogUtil.d(th6.getMessage());
                    hb.c cVar2 = new hb.c();
                    cVar2.f31163a = fileUpdateRsp.sName;
                    LogUtil.c("net", "error unzip");
                    a(6, "unzip tmp file: " + fileUpdateRsp.sName + ", exception appear", th6, false, false, false, "", "", null);
                    return cVar2;
                }
            }
            WeakReference<qf> weakReference = this.f32340b;
            if (weakReference != null && weakReference.get() != null) {
                this.f32340b.get().f32350a = true;
            }
            return null;
        } catch (Exception e16) {
            LogUtil.d(e16.getMessage());
            hb.c cVar3 = new hb.c();
            cVar3.f31163a = fileUpdateRsp.sName;
            LogUtil.c("net", "error md5 2 " + e16.getMessage());
            a(6, "get tmp file md5 exception", e16, false, false, false, "", "", null);
            return cVar3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.tencent.mapsdk.internal.hb.c a(java.lang.String r22, java.lang.String r23, java.io.File r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.qd.a(java.lang.String, java.lang.String, java.io.File):com.tencent.mapsdk.internal.hb$c");
    }

    private static String a(String str) {
        return str.equals(ep.f30802i) ? ep.f30794a : str.equals(ep.f30805l) ? ep.f30795b : str.equals(ep.f30806m) ? ep.f30796c : str.equals(ep.f30807n) ? ep.f30798e : str.equals(ep.f30808o) ? ep.f30799f : str.equals(ep.f30809p) ? ep.f30801h : str;
    }

    private void a(hb.c cVar) {
        qf qfVar;
        WeakReference<bg>[] weakReferenceArrB;
        bg bgVar;
        WeakReference<qf> weakReference = this.f32340b;
        if (weakReference == null || (qfVar = weakReference.get()) == null || (weakReferenceArrB = qfVar.b()) == null) {
            return;
        }
        for (WeakReference<bg> weakReference2 : weakReferenceArrB) {
            if (weakReference2 != null && (bgVar = weakReference2.get()) != null && bgVar.f30343b != null && bgVar.f30343b.f33689as != null) {
                hg hgVar = bgVar.f30343b.f33689as.f30440e;
                if (hgVar == null) {
                    return;
                }
                cVar.f31164b -= hgVar.t();
                hgVar.a().a(cVar);
            }
        }
    }
}
