package aw2;

import android.text.TextUtils;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f10110e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f10111f;

    public j(String str, String str2, String str3) {
        this.f10109d = str;
        this.f10110e = str2;
        this.f10111f = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgVersion wepkgVersionD = o0.d(this.f10109d);
        if (wepkgVersionD == null || x8.K0(wepkgVersionD.f178161g)) {
            m2.e("MicroMsg.GameCenterUtil", "wepkgVersion not exists or pkgPath is empty", null);
            return;
        }
        r6 r6Var = new r6(wepkgVersionD.f178161g);
        if (!r6Var.m()) {
            m2.e("MicroMsg.GameCenterUtil", "wepkg file not exists", null);
            return;
        }
        com.tencent.mm.plugin.wepkg.model.o oVar = new com.tencent.mm.plugin.wepkg.model.o(r6Var);
        if (oVar.f178231b) {
            Iterator it = oVar.c().iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.wepkg.model.k kVar = (com.tencent.mm.plugin.wepkg.model.k) it.next();
                if (kVar.f178215a.equals(this.f10110e)) {
                    String str = this.f10111f;
                    if (str == null) {
                        m2.j("MicroMsg.GameCenterUtil", "patchId is null", null);
                        com.tencent.mm.plugin.wepkg.model.j.a(kVar);
                    } else if (!TextUtils.equals(str, kVar.f178217c)) {
                        m2.j("MicroMsg.GameCenterUtil", "patchId does not match", null);
                        com.tencent.mm.plugin.wepkg.model.j.a(kVar);
                    }
                }
            }
        }
    }
}
