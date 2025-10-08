package g32;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.a7;
import wq4.al2;
import wq4.dw1;
import wq4.ed2;
import wq4.jp1;
import wq4.rq0;
import wq4.s26;
import wq4.vz0;
import wq4.ws3;
import wq4.wz0;
import wq4.xm2;

/* loaded from: classes2.dex */
public final class w3 extends qp2.o {
    public final String A;
    public final boolean B;
    public final boolean C;
    public final String D;
    public final int E;
    public final dw1 F;
    public final boolean G;
    public final s26 H;
    public final com.tencent.mm.protobuf.g I;

    /* renamed from: J */
    public final String f235771J;
    public final ws3 K;
    public final String L;
    public final int M;
    public final String N;
    public final xm2 P;
    public final long Q;
    public String R;
    public long S;
    public sp2.f T;

    /* renamed from: t */
    public final long f235772t;

    /* renamed from: u */
    public final int f235773u;

    /* renamed from: v */
    public final int f235774v;

    /* renamed from: w */
    public final String f235775w;

    /* renamed from: x */
    public final boolean f235776x;

    /* renamed from: y */
    public final ld0 f235777y;

    /* renamed from: z */
    public final long f235778z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:314:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public w3(long r26, java.lang.String r28, int r29, int r30, java.lang.String r31, boolean r32, com.tencent.mm.protobuf.g r33, com.tencent.mm.plugin.finder.storage.ld0 r34, long r35, java.lang.String r37, boolean r38, boolean r39, java.lang.String r40, wq4.al2 r41, int r42, wq4.dw1 r43, boolean r44, wq4.s26 r45, com.tencent.mm.protobuf.g r46, java.lang.String r47, wq4.ws3 r48, java.lang.String r49, int r50, int r51, java.lang.String r52, wq4.xm2 r53, int r54, kotlin.jvm.internal.i r55) {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.w3.<init>(long, java.lang.String, int, int, java.lang.String, boolean, com.tencent.mm.protobuf.g, com.tencent.mm.plugin.finder.storage.ld0, long, java.lang.String, boolean, boolean, java.lang.String, wq4.al2, int, wq4.dw1, boolean, wq4.s26, com.tencent.mm.protobuf.g, java.lang.String, wq4.ws3, java.lang.String, int, int, java.lang.String, wq4.xm2, int, kotlin.jvm.internal.i):void");
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        wz0 resp = (wz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderObject finderObject = (FinderObject) resp.getCustom(2);
        return finderObject != null ? ph5.b0.c(FinderItem.Companion.a(finderObject, 0)) : ph5.p0.f327427d;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var;
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        kotlin.jvm.internal.o.f(oVar, "getReqResp(...)");
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        vz0 vz0Var = fVar instanceof vz0 ? (vz0) fVar : null;
        if (vz0Var == null || (rq0Var = (rq0) vz0Var.getCustom(12)) == null) {
            return 0L;
        }
        return rq0Var.getLong(5);
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public ma5.g j() {
        this.S = SystemClock.elapsedRealtime();
        return super.j();
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return this.T;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        FinderContact contact;
        Object next;
        oh5.f0 f0Var;
        jp1 liveInfo;
        String string;
        ap.i iVar;
        wz0 resp = (wz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" resp=");
        sb6.append(resp);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        sb6.append(" isNeedLoadJumperInfo: ");
        boolean z16 = this.G;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCgi", sb6.toString(), null);
        if (i16 >= 4) {
            this.T = sp2.f.f357890d;
        }
        if (((i16 == 0 && i17 == 0) || j42.o.b(i16, i17)) && this.f235776x) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCgi", "need fetch object", null);
            FinderObject finderObject = (FinderObject) resp.getCustom(2);
            if (finderObject != null) {
                al2 al2Var = this.f338750n;
                if (al2Var != null) {
                    String str2 = this.R;
                    if (str2 == null || str2.length() == 0) {
                        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        ((fk2.f3) mVarC).se(finderObject, al2Var.getInteger(5), null);
                    } else {
                        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        fk2.f3 f3Var = (fk2.f3) mVarC2;
                        int integer = al2Var.getInteger(5);
                        String str3 = this.R;
                        if (str3 == null) {
                            str3 = "";
                        }
                        f3Var.Fe(finderObject);
                        long id6 = finderObject.getId();
                        String sessionBuffer = finderObject.getSessionBuffer();
                        if (!(true ^ (sessionBuffer == null || sessionBuffer.length() == 0))) {
                            sessionBuffer = null;
                        }
                        String str4 = sessionBuffer == null ? str3 : sessionBuffer;
                        ed2 client_local_buffer = finderObject.getClient_local_buffer();
                        f3Var.pe(id6, integer, str4, client_local_buffer != null ? client_local_buffer.getLong(0) : 0L, null);
                        ((ap.i) bv4.n0.c(ap.i.class)).sa(finderObject, integer);
                    }
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    ((fk2.f3) bv4.n0.c(fk2.f3.class)).Fe(finderObject);
                }
                String str5 = this.D;
                if (!(str5.length() > 0)) {
                    str5 = null;
                }
                if (str5 != null && (iVar = (ap.i) bv4.n0.c(ap.i.class)) != null) {
                    iVar.f8371e.d(str5, Long.valueOf(finderObject.getId()));
                }
                StringBuilder sb7 = new StringBuilder("contextObj.extraInfo: ");
                sb7.append(al2Var != null ? al2Var.getString(11) : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCgi", sb7.toString(), null);
                if (z16) {
                    androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    y42.i0.P3((y42.i0) c1VarA, finderObject, al2Var != null ? al2Var.getInteger(5) : 0, this.f338750n, 0, resp.getByteString(14), 8, null);
                }
                if (j42.i0.i(finderObject) == 9) {
                    jp1 liveInfo2 = finderObject.getLiveInfo();
                    String string2 = liveInfo2 != null ? liveInfo2.getString(3) : null;
                    if (!(string2 == null || string2.length() == 0) && this.S > 0 && (liveInfo = finderObject.getLiveInfo()) != null) {
                        a7 a7Var = (a7) bv4.n0.c(a7.class);
                        jp1 liveInfo3 = finderObject.getLiveInfo();
                        if (liveInfo3 == null || (string = liveInfo3.getString(3)) == null) {
                            string = "";
                        }
                        liveInfo.set(3, ((f12.s1) a7Var).da("FinderGetCommentDetail", string, this.S));
                    }
                }
            }
        }
        if (i16 == 0 && i17 == 0) {
            LinkedList<FinderCommentInfo> list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getCommentInfo(...)");
            LinkedList linkedList = new LinkedList();
            for (FinderCommentInfo finderCommentInfo : list) {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((FinderCommentInfo) next).getCommentId() == finderCommentInfo.getCommentId()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next == null) {
                    linkedList.add(finderCommentInfo);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("FinderFeedCgi", "filterDuplicate " + finderCommentInfo.getCommentId() + " content " + finderCommentInfo.getContent() + " username " + finderCommentInfo.getUsername(), null);
                }
            }
            resp.set(1, linkedList);
            ld0 ld0Var = this.f235777y;
            if (ld0Var != null) {
                ld0Var.D0().setLastBuffer(resp.getByteString(3));
                if (this.B) {
                    ld0Var.D0().setContinueFlag(resp.getInteger(6));
                } else {
                    ld0Var.D0().setUpContinueFlag(resp.getInteger(5));
                }
            }
            FinderObject finderObject2 = (FinderObject) resp.getCustom(2);
            if (finderObject2 != null && (contact = finderObject2.getContact()) != null) {
                b32.g.m(b32.h.f11556a, contact, false, 2, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCgi", "[onCgiBack] feedId=" + this.f235772t + "  size=" + resp.getList(1).size() + " commentCount=" + resp.getInteger(4), null);
        }
    }
}
