package com.tencent.mm.modelavatar;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.i9;
import dz0.k9;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class p implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f66400d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f66401e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f66402f = null;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f66403g;

    public p(r rVar, q0 q0Var, byte[] bArr) {
        this.f66403g = rVar;
        this.f66400d = null;
        this.f66400d = q0Var;
        this.f66401e = bArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws Throwable {
        q0 q0Var = this.f66400d;
        if (q0Var == null || x8.K0(q0Var.e())) {
            m2.e("MicroMsg.AvatarService", "SaveAvatar imgFlag info is null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(138L, 13L, 1L, true);
            return false;
        }
        int i16 = r.f66419o;
        r rVar = this.f66403g;
        y yVarE = rVar.e();
        if (yVarE != null) {
            yVarE.m(q0Var.e(), false);
            yVarE.m(q0Var.e(), true);
            Bitmap bitmapO = yVarE.o(q0Var.e(), this.f66401e);
            this.f66402f = bitmapO;
            if (bitmapO == null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(138L, 14L, 1L, true);
            }
        } else {
            m2.j("MicroMsg.AvatarService", "astg is null!!", null);
        }
        r0 r0VarG = rVar.g();
        if (r0VarG != null) {
            q0 q0VarQ0 = r0VarG.q0(q0Var.e());
            if (q0VarQ0 != null) {
                String strD = q0VarQ0.d();
                if (!x8.K0(strD) && !x8.K0(q0Var.d()) && !strD.equals(q0Var.d())) {
                    if (yVarE != null) {
                        yVarE.m(q0Var.e(), false);
                        yVarE.m(q0Var.e(), true);
                    }
                    m2.j("MicroMsg.AvatarService", "small url is not same, must remove avatar file!! oldSmallUrl: %s, curSmallUrl: %s", q0Var.d(), strD);
                    return false;
                }
            }
            m2.j("MicroMsg.AvatarService", "save avatar username: %s", q0Var.e());
            q0Var.f66411b = 3;
            q0Var.f66418i = -1;
            q0Var.f();
            q0Var.f66417h = 0;
            r0VarG.x0(q0Var);
        } else {
            m2.j("MicroMsg.AvatarService", "istg is null!!", null);
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        if (x8.K0(this.f66400d.e())) {
            return false;
        }
        r rVar = this.f66403g;
        int i16 = r.f66419o;
        y yVarE = rVar.e();
        if (yVarE != null && this.f66402f != null) {
            yVarE.p(this.f66400d.e(), this.f66402f);
        }
        this.f66403g.f66421e.remove(this.f66400d.e());
        try {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_contact_get_check_avatar_expire_sw, 1) == 1) {
                ((on0.f) this.f66403g.f66422f).remove(this.f66400d.e());
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AvatarService", "SaveAvatar %s", e16.getMessage());
        }
        Iterator it = ((HashSet) this.f66403g.f66425i).iterator();
        while (it.hasNext()) {
            rt.d0 d0Var = (rt.d0) it.next();
            String username = this.f66400d.e();
            k9 k9Var = (k9) d0Var;
            k9Var.getClass();
            kotlin.jvm.internal.o.g(username, "username");
            m2.j("MicroMsg.AvatarChangedEventReceiver", "onAvatarChanged: ".concat(username), null);
            ((rd5.t0) rd5.t0.f344539d).B(new i9(k9Var, username));
        }
        return false;
    }
}
