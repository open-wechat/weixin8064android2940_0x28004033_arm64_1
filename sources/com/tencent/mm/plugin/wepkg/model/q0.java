package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.wepkg.event.DownloadBigPkgCompleteNotify;
import com.tencent.mm.plugin.wepkg.event.LiteInfoUpdateCompleteNotify;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.List;

/* loaded from: classes6.dex */
public class q0 extends a {

    /* renamed from: b */
    public final /* synthetic */ boolean f178239b;

    /* renamed from: c */
    public final /* synthetic */ String f178240c;

    /* renamed from: d */
    public final /* synthetic */ p0 f178241d;

    public q0(p0 p0Var, boolean z16, String str) {
        this.f178241d = p0Var;
        this.f178239b = z16;
        this.f178240c = str;
    }

    @Override // com.tencent.mm.plugin.wepkg.model.a
    public void a(BaseWepkgProcessTask baseWepkgProcessTask) {
        Object obj = this.f178178a;
        boolean z16 = obj instanceof String;
        boolean z17 = this.f178239b;
        p0 p0Var = this.f178241d;
        if (!z16) {
            p0Var.f(z17, this.f178240c, 2);
            return;
        }
        final String str = (String) obj;
        boolean z18 = baseWepkgProcessTask.f178117f;
        boolean z19 = !baseWepkgProcessTask.f178118g;
        p0Var.getClass();
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "notifyBigPkgDownloadComplete: " + str, null);
        com.tencent.mm.plugin.wepkg.event.h.a(new DownloadBigPkgCompleteNotify(str, z18, z19), null);
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "updateLiteApp, pkgId : %s, success : %b, haveDownloadAction : %b", str, Boolean.valueOf(z18), Boolean.valueOf(z19));
        if (z18 && z19) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(str), u0.class, new com.tencent.mm.ipcinvoker.r() { // from class: com.tencent.mm.plugin.wepkg.model.p0$$a
                @Override // com.tencent.mm.ipcinvoker.r
                public final void a(Object obj2) {
                    if (((IPCBoolean) obj2).f64400d) {
                        com.tencent.mm.plugin.wepkg.event.h.a(new LiteInfoUpdateCompleteNotify(str), null);
                    }
                }
            });
        }
        p0Var.getClass();
        if (x8.K0(str)) {
            p0Var.f(z17, str, 3);
            return;
        }
        m2.j("MicroMsg.Wepkg.WepkgUpdater", "update preload files. pkgid:%s, isAutoUpdate:%s", str, Boolean.valueOf(z17));
        List listB = o0.b(str);
        if (!x8.L0(listB)) {
            m2.j("MicroMsg.Wepkg.WepkgUpdater", "pkgid:%s, %s preload files need to download", str, Integer.valueOf(listB.size()));
        }
        p0Var.c(str, listB, z17);
    }
}
