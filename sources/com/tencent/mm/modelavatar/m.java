package com.tencent.mm.modelavatar;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import nt0.c8;
import nt0.w6;
import nt0.x7;
import r53.i3;
import rg0.j1;

/* loaded from: classes8.dex */
public class m implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f66373d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f66374e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f66375f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f66376g = false;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f66377h;

    public m(r rVar, q0 q0Var) {
        this.f66377h = rVar;
        this.f66373d = null;
        this.f66373d = q0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0699 A[Catch: Exception -> 0x0694, TryCatch #29 {Exception -> 0x0694, blocks: (B:256:0x0690, B:260:0x0699, B:261:0x069c), top: B:272:0x0690 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0690 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.sdk.platformtools.k6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelavatar.m.a():boolean");
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        d3 d3VarN;
        q0 q0Var = this.f66373d;
        if (q0Var != null && !x8.K0(q0Var.e())) {
            boolean zM0 = x8.M0(this.f66374e);
            r rVar = this.f66377h;
            if (zM0) {
                rVar.f66421e.remove(q0Var.e());
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(138L, 10L, 1L, true);
                if (this.f66376g && (d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(q0Var.e(), true)) != null && d3VarN.J4()) {
                    m2.j("MicroMsg.HttpGetAvatar", "try getContact to fetch new avatar imgUrl, username: %s", d3VarN.h1());
                    ((w6) x7.a()).f(d3VarN.h1(), "");
                    ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN.h1());
                }
                return false;
            }
            c8 c8Var = x7.f314543a;
            if (c8Var != null) {
                ((com.tencent.mm.modelstat.v0) c8Var).a(this.f66374e.length, 0, 0);
            }
            rVar.h(new l(rVar, q0Var, this.f66374e, this.f66375f));
        }
        return false;
    }
}
