package com.tencent.mm.modelavatar;

import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;

/* loaded from: classes8.dex */
public class l implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f66362d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f66363e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f66364f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f66365g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f66366h;

    public l(r rVar, q0 q0Var, byte[] bArr, boolean z16) {
        this.f66366h = rVar;
        this.f66362d = q0Var;
        this.f66363e = bArr;
        this.f66364f = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        boolean z16 = this.f66364f;
        byte[] bArrDecryptAvatar = this.f66363e;
        if (z16) {
            m2.j("MicroMsg.AvatarService", "DecryptAvatar: decrypt", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(138, 51);
            bArrDecryptAvatar = UtilsJni.DecryptAvatar(bArrDecryptAvatar);
            if (x8.M0(bArrDecryptAvatar)) {
                g0Var.y(138, 52);
                m2.j("MicroMsg.AvatarService", "DecryptAvatar: decrypt output empty", null);
                return false;
            }
        }
        if (!y1.h(bArrDecryptAvatar)) {
            this.f66365g = bArrDecryptAvatar;
            return true;
        }
        m2.j("MicroMsg.AvatarService", "DecryptAvatar: hevc to pic", null);
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.y(138, 53);
        byte[] bArrFa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Fa(bArrDecryptAvatar, 3);
        this.f66365g = bArrFa;
        if (!x8.M0(bArrFa)) {
            return true;
        }
        g0Var2.y(138, 54);
        m2.j("MicroMsg.AvatarService", "DecryptAvatar: output is empty", null);
        return false;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        if (x8.M0(this.f66365g)) {
            m2.j("MicroMsg.AvatarService", "DecryptAvatar: onPostExecute output is empty", null);
            return false;
        }
        m2.j("MicroMsg.AvatarService", "DecryptAvatar: post to save length is %s", Integer.valueOf(this.f66365g.length));
        q0 q0Var = this.f66362d;
        byte[] bArr = this.f66365g;
        r rVar = this.f66366h;
        p pVar = new p(rVar, q0Var, bArr);
        int i16 = r.f66419o;
        rVar.h(pVar);
        return true;
    }
}
