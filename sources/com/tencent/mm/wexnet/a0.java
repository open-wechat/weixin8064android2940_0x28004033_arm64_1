package com.tencent.mm.wexnet;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import rg0.j1;

/* loaded from: classes.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f200969d;

    /* renamed from: e */
    public final /* synthetic */ String f200970e;

    /* renamed from: f */
    public final /* synthetic */ int f200971f;

    /* renamed from: g */
    public final /* synthetic */ int f200972g;

    /* renamed from: h */
    public final /* synthetic */ int f200973h;

    /* renamed from: i */
    public final /* synthetic */ p f200974i;

    public a0(String str, String str2, int i16, int i17, int i18, p pVar) {
        this.f200969d = str;
        this.f200970e = str2;
        this.f200971f = i16;
        this.f200972g = i17;
        this.f200973h = i18;
        this.f200974i = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String filePath = this.f200969d;
        kotlin.jvm.internal.o.g(filePath, "filePath");
        String originalMd5 = this.f200970e;
        kotlin.jvm.internal.o.g(originalMd5, "originalMd5");
        p scene = this.f200974i;
        kotlin.jvm.internal.o.g(scene, "scene");
        m2.j("MicroMsg.XNET.XNetLibResHelper", "[processXnetSoResourceUpdate] from scene:" + scene, filePath);
        if (!j1.a()) {
            m2.e("MicroMsg.XNET.XNetLibResHelper", "account not ready", null);
            return;
        }
        r4 r4VarG = r4.G();
        StringBuilder sb6 = new StringBuilder("isResourceProcessSuccess#");
        int i16 = this.f200972g;
        sb6.append(i16);
        int i17 = this.f200973h;
        sb6.append(i17);
        int i18 = this.f200971f;
        sb6.append(i18);
        if (r4VarG.getBoolean(sb6.toString(), false)) {
            m2.j("MicroMsg.XNET.XNetLibResHelper", "The resource has been processed. resType=" + i16 + " ,subType=" + i17 + ",fileVersion=" + i18, null);
            return;
        }
        z7 z7VarA = z7.a(filePath);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            m2.e("MicroMsg.XNET.XNetLibResHelper", "file not exits :%s", filePath);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strQ = w6.q(filePath);
        m2.j("MicroMsg.XNET.XNetLibResHelper", "getFileMD5String cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
        if (TextUtils.isEmpty(strQ)) {
            m2.e("MicroMsg.XNET.XNetLibResHelper", "current_file_md5 is empty", null);
            return;
        }
        if (!kotlin.jvm.internal.o.b(strQ, originalMd5)) {
            g0.INSTANCE.idkeyStat(1868L, 6L, 1L, true);
            m2.e("MicroMsg.XNET.XNetLibResHelper", "md5 is diff, current md5:%s, original md5:%s", strQ, originalMd5);
            return;
        }
        m2.j("MicroMsg.XNET.XNetLibResHelper", "md5 is same, current md5:%s, original md5:%s", strQ, originalMd5);
        String strC = y.f201002a.c();
        r6 r6Var = new r6(strC);
        if (!r6Var.m()) {
            try {
                r6Var.H();
            } catch (Exception e16) {
                m2.n("MicroMsg.XNET.XNetLibResHelper", e16, "create file:%s", r6Var);
            }
        }
        String str2 = strC + '/' + i18;
        r6 r6Var2 = new r6(str2);
        if (r6Var2.m()) {
            r6Var2.l();
        }
        try {
            r6Var2.H();
        } catch (Exception e17) {
            m2.n("MicroMsg.XNET.XNetLibResHelper", e17, "create file:%s", str2);
        }
        int iR = w6.R(filePath, str2);
        if (iR < 0) {
            g0.INSTANCE.idkeyStat(1868L, 5L, 1L, true);
            m2.e("MicroMsg.XNET.XNetLibResHelper", "unzip fail, ret = " + iR + ", zipFilePath = " + filePath + ", unzipPath = " + str2, null);
            return;
        }
        m2.j("MicroMsg.XNET.XNetLibResHelper", "unzip file success, unzipFolder file :%s to path:%s", filePath, str2);
        ((qw.a) ((rw.r) n0.c(rw.r.class))).sa(i16, i17, i18);
        r4.G().putBoolean("isResourceProcessSuccess#" + i16 + i17 + i18, true);
        g0.INSTANCE.idkeyStat(1868L, 4L, 1L, true);
        m2.j("MicroMsg.XNET.XNetLibResHelper", "recycleOldVersionSo current fileVersion", Integer.valueOf(i18));
        int i19 = i18 + (-2);
        if (i19 < 0) {
            return;
        }
        while (-1 < i19) {
            String str3 = strC + '/' + i19;
            if (w6.k(str3)) {
                w6.f(str3);
                m2.j("MicroMsg.XNET.XNetLibResHelper", "delete versionFolder:%s", str3);
            }
            i19--;
        }
    }
}
