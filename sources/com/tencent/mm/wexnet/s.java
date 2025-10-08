package com.tencent.mm.wexnet;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import iw1.e0;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import ph5.p0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class s implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.c0.clicfg_android_xnet_npu_udr_switch, 0) != 1;
        g0.INSTANCE.idkeyStat(1868L, z16 ? 8L : 7L, 1L, true);
        if (!z16) {
            return v.f201001a.a();
        }
        m2.j("UDRXNetNPULibsFeatureService", " [addToPeriod]: clicfg_android_xnet_npu_udr_switch=false", null);
        return false;
    }

    @Override // wv4.h
    public HashMap getParameter() {
        v vVar = v.f201001a;
        HashMap map = new HashMap();
        String lowerCase = vVar.b("ro.soc.model").toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        map.put("ro_soc_model", lowerCase);
        m2.j("UDRXNetNPULibsFeatureService", " getParameter: ro_soc_model=" + map.get("ro_soc_model"), null);
        g0.INSTANCE.idkeyStat(1868L, !kotlin.jvm.internal.o.b(map.get("ro_soc_model"), "") ? 11L : 12L, 1L, true);
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_57353131";
    }

    @Override // wv4.h
    public List getProjectIdList() {
        return p0.f327427d;
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) throws Throwable {
        kotlin.jvm.internal.o.g(resource, "resource");
        g0.INSTANCE.idkeyStat(1868L, 9L, 1L, true);
        h8 h8Var = new h8(resource.getPath());
        String strO = new r6(resource.postPath, "unpack").o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        if (!h8Var.a()) {
            return;
        }
        w6.v(strO);
        Iterator it = new LinkedList(h8Var.f71183h.keySet()).iterator();
        AtomicBoolean atomicBoolean = null;
        while (true) {
            if (!it.hasNext()) {
                if (atomicBoolean != null && atomicBoolean.get()) {
                    g0.INSTANCE.idkeyStat(1868L, 10L, 1L, true);
                    return;
                }
                return;
            }
            String str = (String) it.next();
            kotlin.jvm.internal.o.d(str);
            if (i0.l(str, ".so", false)) {
                InputStream inputStreamC = h8Var.c(str);
                try {
                    String strO2 = new r6(strO, str).o();
                    kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(strO2);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i16 = inputStreamC.read(bArr);
                                if (i16 == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i16);
                                }
                            }
                            ai5.b.a(fileOutputStream, null);
                            ai5.b.a(inputStreamC, null);
                            m2.j("UDRXNetNPULibsFeatureService", " postProcess unpack wxapkg " + str + " to " + strO2 + " md5=[" + w6.q(strO2) + ']', null);
                            if (atomicBoolean == null) {
                                atomicBoolean = new AtomicBoolean(true);
                            }
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                ai5.b.a(fileOutputStream, th6);
                                throw th7;
                            }
                        }
                    } finally {
                    }
                } catch (IOException e16) {
                    AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                    m2.e("UDRXNetNPULibsFeatureService", " postProcess unpack wxapkg to dir fail: " + e16.getMessage(), null);
                    atomicBoolean = atomicBoolean2;
                }
            }
        }
    }
}
