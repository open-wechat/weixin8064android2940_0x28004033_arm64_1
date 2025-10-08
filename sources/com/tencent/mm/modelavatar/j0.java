package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class j0 extends i0 {

    /* renamed from: e */
    public final q0 f66348e;

    /* renamed from: f */
    public final String f66349f;

    /* renamed from: g */
    public final String f66350g;

    /* renamed from: h */
    public boolean f66351h;

    /* renamed from: i */
    public boolean f66352i;

    /* renamed from: m */
    public final /* synthetic */ l0 f66353m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, q0 q0Var, String str, String str2, boolean z16) {
        super(l0Var.f66372i);
        this.f66353m = l0Var;
        this.f66351h = true;
        this.f66352i = false;
        this.f66348e = q0Var;
        this.f66349f = str;
        this.f66350g = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        String str = this.f66350g;
        if (y1.g(str)) {
            this.f66352i = true;
            m2.j("MicroMsg.GetHDHeadImgHelper", "DecryptAvatar: hevc to pic start", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(138, 63);
            String str2 = str + "_hevc";
            boolean zY = w6.y(str, str2, true);
            boolean zE = w6.e(str);
            String strI = w6.i(str, true);
            String strI2 = w6.i(str2, false);
            if (strI == null || strI2 == null) {
                m2.j("MicroMsg.GetHDHeadImgHelper", "DecryptAvatar: uri is null %s, %s; path %s, %s; result %s, %s", strI, strI2, this.f66350g, str2, Boolean.valueOf(zY), Boolean.valueOf(zE));
                g0Var.y(138, 65);
                return true;
            }
            int iCa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ca(strI2, strI, 3);
            w6.h(str2);
            if (iCa != 0) {
                g0Var.y(138, 64);
                m2.j("MicroMsg.GetHDHeadImgHelper", "DecryptAvatar: hevc to pic failed", null);
                return true;
            }
        }
        this.f66351h = false;
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        l0 l0Var = this.f66353m;
        l0Var.getClass();
        boolean z16 = this.f66351h;
        q0 q0Var = this.f66348e;
        if (!z16) {
            String str = this.f66349f;
            w6.h(str);
            w6.x(this.f66350g, str);
            t0.L(str, q0Var.e());
            l0Var.f66368e.a(0, 0);
            return true;
        }
        if (this.f66352i && l0Var.f66370g) {
            m2.j("MicroMsg.GetHDHeadImgHelper", "onPostExecute: first request hevc failed", null);
            l0Var.f66370g = false;
            l0Var.f66371h = false;
            ((rd5.t0) rd5.t0.f344539d).q(new k0(l0Var, q0Var), "get-hd-headimg");
        } else {
            l0Var.f66368e.a(3, -1);
        }
        return false;
    }
}
