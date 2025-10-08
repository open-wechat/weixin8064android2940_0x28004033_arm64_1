package com.tencent.mm.minigame;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.y6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes8.dex */
public final class k0 implements wv4.h {

    /* renamed from: e */
    public static final h0 f65038e = new h0(null);

    /* renamed from: d */
    public boolean f65039d;

    public final void b(WxUdrResource wxUdrResource) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ZipInputStream zipInputStream;
        m2.j("MicroMsg.WVAFrameworkUDRConfig", "processing wva-framework start. ".concat(wxUdrResource.getPath()), null);
        r6 r6Var = new r6(z7.a(wxUdrResource.getPath()));
        if (!r6Var.m()) {
            f0 f0Var = f0.f65021a;
            if (f0.f65022b) {
                throw new IllegalStateException("UDR resource path not exist (crash if Debug)");
            }
            m2.e("MicroMsg.WVAFrameworkUDRConfig", "postProcess: fromPath not exist: " + r6Var, null);
            return;
        }
        m2.j("MicroMsg.WVAFrameworkUDRConfig", "start to copying... prepare dir", null);
        String str = wxUdrResource.postPath;
        kotlin.jvm.internal.o.d(str);
        r6 r6Var2 = new r6(str.concat("/unziptmp"));
        String str2 = wxUdrResource.postPath;
        kotlin.jvm.internal.o.d(str2);
        r6 r6Var3 = new r6(str2.concat("/unzip"));
        if (r6Var2.m()) {
            if (r6Var2.w()) {
                w6.f(r6Var2.t());
            } else {
                r6Var2.l();
            }
        }
        r6Var2.H();
        try {
            m2.j("MicroMsg.WVAFrameworkUDRConfig", "prepare dir done, process stream " + r6Var2, null);
            zipInputStream = new ZipInputStream(new u6(r6Var));
        } catch (IOException e16) {
            m2.n("MicroMsg.WVAFrameworkUDRConfig", e16, "process stream " + r6Var2, new Object[0]);
        }
        try {
            vk5.f fVar = new vk5.f((vk5.g) vk5.d0.i(vk5.v.d(new i0(zipInputStream)), j0.f65036d));
            while (fVar.hasNext()) {
                ZipEntry zipEntry = (ZipEntry) fVar.next();
                y6 y6Var = new y6(new r6(r6Var2, zipEntry.getName()));
                try {
                    m2.j("MicroMsg.WVAFrameworkUDRConfig", "entry: " + zipEntry.getName() + ", copying", null);
                    ai5.a.b(zipInputStream, y6Var, 0, 2, null);
                    m2.j("MicroMsg.WVAFrameworkUDRConfig", "entry: " + zipEntry.getName() + ", copied", null);
                    ai5.b.a(y6Var, null);
                } finally {
                }
            }
            ai5.b.a(zipInputStream, null);
            m2.j("MicroMsg.WVAFrameworkUDRConfig", "process stream done, moving dir", null);
            if (r6Var3.m() && r6Var3.w()) {
                w6.f(r6Var3.t());
            }
            r6Var2.I(r6Var3);
            m2.j("MicroMsg.WVAFrameworkUDRConfig", "moving dir done, postProcess done : " + r6Var3, null);
        } finally {
        }
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_c411ffeb";
    }

    @Override // wv4.h
    public void haveSpecifiedResource(String projectId, String name, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        String str = i17 == 1002 || (i17 == 0 && i18 == 0 && this.f65039d) ? "\u6210\u529f" : "\u5931\u8d25";
        f0.f65021a.c("WVA \u8d44\u6e90\u51c6\u5907" + str + ':' + i16 + '(' + i17 + ':' + i18 + ':' + this.f65039d + ')', c0.f64985e);
    }

    @Override // wv4.h
    public void onCallBackFail(int i16, int i17, String projectId, String str, int i18, UDRConstants$UDRResourceScene type) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(type, "type");
        StringBuilder sb6 = new StringBuilder("WVA \u8d44\u6e90\u51c6\u5907");
        sb6.append(i16 == 1002 ? "\u6210\u529f" : "\u5931\u8d25");
        sb6.append(": onCallBackFail ");
        sb6.append(i18);
        sb6.append(' ');
        sb6.append(type.name());
        sb6.append(" -> postProcessSuccess:");
        sb6.append(this.f65039d);
        sb6.append(", type:");
        sb6.append(type);
        sb6.append(", (");
        sb6.append(i16);
        sb6.append(':');
        sb6.append(i17);
        sb6.append(')');
        m2.j("MicroMsg.WVAFrameworkUDRConfig", sb6.toString(), null);
    }

    @Override // wv4.h
    public void onCallBackSuccess(String projectId, String name, int i16, UDRConstants$UDRResourceScene type) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(type, "type");
        m2.j("MicroMsg.WVAFrameworkUDRConfig", "WVA \u8d44\u6e90\u51c6\u5907\u6210\u529f: onCallBackSuccess " + i16 + ' ' + type.name() + " -> postProcessSuccess:" + this.f65039d + ", type:" + type, null);
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        kotlin.jvm.internal.o.g(resource, "resource");
        try {
            this.f65039d = false;
            b(resource);
            this.f65039d = true;
        } catch (Throwable th6) {
            m2.n("MicroMsg.WVAFrameworkUDRConfig", th6, "WVA: wva-framework.zip postProcess failed", new Object[0]);
            this.f65039d = false;
            throw th6;
        }
    }
}
