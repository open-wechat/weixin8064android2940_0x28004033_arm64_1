package o24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.io.OutputStream;
import java.util.LinkedList;
import nt0.n8;
import nt0.x7;
import wq4.ih3;
import wq4.wj6;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f316088d;

    /* renamed from: e, reason: collision with root package name */
    public final o f316089e;

    /* renamed from: f, reason: collision with root package name */
    public int f316090f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final e4 f316091g = new e4(new a(this), true);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b() {
        /*
            r9 = this;
            r9.<init>()
            r0 = 0
            r9.f316090f = r0
            com.tencent.mm.sdk.platformtools.e4 r1 = new com.tencent.mm.sdk.platformtools.e4
            o24.a r2 = new o24.a
            r2.<init>(r9)
            r3 = 1
            r1.<init>(r2, r3)
            r9.f316091g = r1
            nt0.e r1 = nt0.n8.b()
            com.tencent.mm.storage.r2 r1 = r1.q()
            r2 = 66052(0x10204, float:9.2559E-41)
            r4 = 0
            java.lang.Object r1 = r1.l(r2, r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = com.tencent.mm.sdk.platformtools.x8.q1(r1)
            nt0.a8 r2 = nt0.x7.b()
            r5 = 66053(0x10205, float:9.256E-41)
            if (r2 == 0) goto L73
            nt0.a8 r2 = nt0.x7.b()
            o24.d r2 = (o24.d) r2
            r2.getClass()
            if (r1 != 0) goto L3f
        L3d:
            r3 = r0
            goto L5f
        L3f:
            r6 = r0
        L40:
            r7 = 32
            if (r6 >= r7) goto L5f
            int r7 = r3 << r6
            r7 = r7 & r1
            java.lang.String r8 = r2.a(r7, r0)
            boolean r8 = com.tencent.mm.vfs.w6.k(r8)
            if (r8 == 0) goto L3d
            java.lang.String r7 = r2.a(r7, r3)
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)
            if (r7 != 0) goto L5c
            goto L3d
        L5c:
            int r6 = r6 + 1
            goto L40
        L5f:
            if (r3 == 0) goto L73
            nt0.e r0 = nt0.n8.b()
            com.tencent.mm.storage.r2 r0 = r0.q()
            java.lang.Object r0 = r0.l(r5, r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = com.tencent.mm.sdk.platformtools.x8.q1(r0)
        L73:
            java.lang.Integer.toBinaryString(r1)
            nt0.e r1 = nt0.n8.b()
            com.tencent.mm.storage.r2 r1 = r1.q()
            java.lang.Object r1 = r1.l(r5, r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            com.tencent.mm.sdk.platformtools.x8.q1(r1)
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            wq4.hh3 r2 = new wq4.hh3
            r2.<init>()
            r1.f66574a = r2
            wq4.ih3 r2 = new wq4.ih3
            r2.<init>()
            r1.f66575b = r2
            java.lang.String r2 = "/cgi-bin/micromsg-bin/getvuserinfo"
            r1.f66576c = r2
            r2 = 167(0xa7, float:2.34E-43)
            r1.f66577d = r2
            r2 = 60
            r1.f66578e = r2
            r2 = 1000000060(0x3b9aca3c, float:0.0047238152)
            r1.f66579f = r2
            com.tencent.mm.modelbase.o r1 = r1.a()
            r9.f316089e = r1
            com.tencent.mm.modelbase.m r1 = r1.f66620a
            com.tencent.mm.protobuf.f r1 = r1.f66594a
            wq4.hh3 r1 = (wq4.hh3) r1
            r1.f400796d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o24.b.<init>():void");
    }

    public static boolean K(b bVar, int i16, boolean z16, byte[] bArr) {
        bVar.getClass();
        boolean z17 = false;
        if (x7.b() != null) {
            OutputStream outputStreamL = null;
            try {
                try {
                    outputStreamL = w6.L(((d) x7.b()).a(i16, z16), false);
                    outputStreamL.write(bArr);
                    outputStreamL.close();
                    try {
                        outputStreamL.close();
                    } catch (Exception unused) {
                    }
                    z17 = true;
                } catch (Exception e16) {
                    m2.n("MicroMsg.NetSceneGetVUserInfo", e16, "", new Object[0]);
                    if (outputStreamL != null) {
                        try {
                            outputStreamL.close();
                        } catch (Exception unused2) {
                        }
                    }
                }
            } catch (Throwable th6) {
                if (outputStreamL != null) {
                    try {
                        outputStreamL.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th6;
            }
        }
        return z17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f316088d = u0Var;
        return dispatch(sVar, this.f316089e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return TPPixelFormat.TP_PIX_FMT_MEDIACODEC;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetVUserInfo", "errType:" + i17 + " errCode:" + i18, null);
            this.f316088d.onSceneEnd(i17, i18, str, this);
            return;
        }
        ih3 ih3Var = (ih3) ((o) v0Var).f66621b.f66604a;
        int i19 = ih3Var.f401582d;
        x8.q1((Integer) n8.b().q().l(66053, null));
        LinkedList linkedList = ih3Var.f401584f;
        linkedList.size();
        n8.b().q().w(66053, Integer.valueOf(ih3Var.f401582d));
        if (linkedList.size() <= 0) {
            this.f316088d.onSceneEnd(i17, i18, str, this);
            return;
        }
        int i26 = 0;
        for (int i27 = 0; i27 < linkedList.size(); i27++) {
            i26 |= ((wj6) linkedList.get(i27)).f413493d;
        }
        n8.b().q().w(66052, Integer.valueOf(i26));
        this.f316088d.onSceneEnd(i17, i18, str, this);
        this.f316090f = linkedList.size() - 1;
        this.f316091g.c(50L, 50L);
    }
}
