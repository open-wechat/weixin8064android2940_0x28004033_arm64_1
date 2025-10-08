package cc2;

import android.content.Context;
import com.tencent.mm.R;
import org.json.JSONException;
import wq4.rz3;

/* loaded from: classes.dex */
public final class r8 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22609h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22610i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22609h = helper.f22545p;
        this.f22610i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22610i;
    }

    @Override // dc2.e
    public boolean l() {
        vh0.g gVar;
        rz3 rz3Var;
        p8 p8Var = this.f209953a;
        if (ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).G1, 2048) && ((zd2.v0) p8Var.c(zd2.v0.class)).P) {
            vh0.i iVar = ((zd2.x0) p8Var.c(zd2.x0.class)).f444319s;
            if (!com.tencent.mm.sdk.platformtools.x8.K0((iVar == null || (gVar = iVar.f381704b) == null || (rz3Var = gVar.f381695o) == null) ? null : rz3Var.f409457z) && !p8Var.h() && !md2.k4.f304092a.p2(((zd2.x0) p8Var.c(zd2.x0.class)).f444318r)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(cc2.p8 r12, tw4.g4 r13) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "prepareVisitorMenuItems liveInfo:"
            r0.<init>(r1)
            qd2.a r1 = qd2.a.f335566a
            java.lang.Class<zd2.x0> r2 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r12.c(r2)
            zd2.x0 r2 = (zd2.x0) r2
            wq4.jp1 r2 = r2.f444317q
            java.lang.String r1 = r1.y(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r12.f22515a
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r12.c(r0)
            zd2.v0 r1 = (zd2.v0) r1
            xd2.m0 r1 = r1.f444230u4
            if (r1 == 0) goto L68
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131763275(0x7f10204b, float:1.915765E38)
            java.lang.String r3 = r3.getString(r4)
            r1.append(r3)
            r3 = 10
            r1.append(r3)
            androidx.lifecycle.c1 r3 = r12.c(r0)
            zd2.v0 r3 = (zd2.v0) r3
            xd2.m0 r3 = r3.f444230u4
            if (r3 == 0) goto L60
            java.lang.String r2 = r3.f422701a
        L60:
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            goto L78
        L68:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131764958(0x7f1026de, float:1.9161064E38)
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.o.d(r1)
        L78:
            r4 = r1
            int r3 = r11.f22609h
            r5 = 2131690353(0x7f0f0371, float:1.9009747E38)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131099789(0x7f06008d, float:1.7811941E38)
            int r6 = r1.getColor(r2)
            androidx.lifecycle.c1 r1 = r12.c(r0)
            zd2.v0 r1 = (zd2.v0) r1
            com.tencent.mm.protocal.protobuf.FinderObject r1 = r1.f444180m
            r2 = 1
            if (r1 == 0) goto Lb3
            androidx.lifecycle.c1 r12 = r12.c(r0)
            zd2.v0 r12 = (zd2.v0) r12
            com.tencent.mm.protocal.protobuf.FinderObject r12 = r12.f444180m
            r0 = 0
            if (r12 == 0) goto Lad
            long r7 = r12.getId()
            r9 = 0
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 != 0) goto Lad
            r12 = r2
            goto Lae
        Lad:
            r12 = r0
        Lae:
            if (r12 == 0) goto Lb1
            goto Lb3
        Lb1:
            r7 = r0
            goto Lb4
        Lb3:
            r7 = r2
        Lb4:
            r2 = r13
            r2.j(r3, r4, r5, r6, r7)
            java.lang.Class<yc2.p0> r12 = yc2.p0.class
            bv4.m r12 = bv4.n0.c(r12)
            yc2.p0 r12 = (yc2.p0) r12
            yc2.j1 r13 = yc2.j1.f434038e
            r0 = 2
            r12.Db(r13, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.r8.s(cc2.p8, tw4.g4):void");
    }

    @Override // dc2.g
    public int u() {
        return this.f22609h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).we(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q)) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            tw4.u7.m(context, context.getResources().getString(R.string.d8h));
        } else {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434039f, 2);
            p8Var.j(aj0.b.Q3, null);
        }
    }
}
