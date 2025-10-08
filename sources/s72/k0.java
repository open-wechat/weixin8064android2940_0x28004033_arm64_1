package s72;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jp1;
import wq4.oj1;
import wq4.tf1;
import wq4.th1;
import wq4.v61;
import x52.nl;

/* loaded from: classes3.dex */
public final class k0 extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public final String f353064e;

    /* renamed from: f, reason: collision with root package name */
    public long f353065f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f353066g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f353067h;

    /* renamed from: i, reason: collision with root package name */
    public oj1 f353068i;

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f353069m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353064e = "Finder.LiveConvertCommonDataController";
    }

    @Override // u42.c
    public void I3() {
        this.f353065f = 0L;
        this.f353066g = false;
        this.f353067h = false;
        O3(null);
        N3(null);
    }

    public final void M3(String str, int i16) {
        this.f353066g = ah0.v.y(i16, TPMediaCodecProfileLevel.HEVCHighTierLevel62);
        com.tencent.mm.sdk.platformtools.m2.j(this.f353064e, str + ", checkMaskNickname flag:" + i16 + ", isVisitorNickNameShowMask:" + this.f353066g, null);
    }

    public final void N3(LinkedList linkedList) {
        String string;
        Object next;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                string = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((tf1) next).getInteger(0) == 4) {
                        break;
                    }
                }
            }
            tf1 tf1Var = (tf1) next;
            if (tf1Var != null) {
                String string2 = tf1Var.getString(4);
                if (string2 == null) {
                    oj1 oj1Var = this.f353068i;
                    if (oj1Var != null) {
                        string = oj1Var.getString(0);
                    }
                } else {
                    string = string2;
                }
                tf1Var.set(4, string);
            }
        }
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.P).getValue()).p()).intValue() == 1 && linkedList != null) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                tf1 tf1Var2 = (tf1) it5.next();
                if (tf1Var2.getInteger(0) == 2) {
                    tf1Var2.set(2, 70);
                }
            }
        }
        zd2.v0.f444116j6.c(this.f353069m, linkedList);
        this.f353069m = linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(wq4.oj1 r5) {
        /*
            r4 = this;
            wq4.oj1 r0 = r4.f353068i
            r1 = 0
            r2 = 0
            if (r5 == 0) goto Lb
            java.lang.String r3 = r5.getString(r1)
            goto Lc
        Lb:
            r3 = r2
        Lc:
            if (r0 == 0) goto L13
            java.lang.String r1 = r0.getString(r1)
            goto L14
        L13:
            r1 = r2
        L14:
            boolean r1 = kotlin.jvm.internal.o.b(r3, r1)
            if (r1 == 0) goto L58
            r1 = 2
            if (r5 == 0) goto L26
            int r3 = r5.getInteger(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L27
        L26:
            r3 = r2
        L27:
            if (r0 == 0) goto L32
            int r1 = r0.getInteger(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L33
        L32:
            r1 = r2
        L33:
            boolean r1 = kotlin.jvm.internal.o.b(r3, r1)
            if (r1 == 0) goto L58
            r1 = 1
            if (r5 == 0) goto L45
            boolean r3 = r5.getBoolean(r1)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L46
        L45:
            r3 = r2
        L46:
            if (r0 == 0) goto L51
            boolean r0 = r0.getBoolean(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L52
        L51:
            r0 = r2
        L52:
            boolean r0 = kotlin.jvm.internal.o.b(r3, r0)
            if (r0 != 0) goto L75
        L58:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "printNewFansClubInfo "
            r0.<init>(r1)
            if (r5 != 0) goto L64
            java.lang.String r1 = ""
            goto L65
        L64:
            r1 = r5
        L65:
            org.json.JSONObject r1 = ah0.b0.g(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "LiveFansClubSlice"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
        L75:
            r4.f353068i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.k0.O3(wq4.oj1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    @Override // u42.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c2(wq4.g21 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.o.g(r6, r0)
            r0 = 3
            com.tencent.mm.protobuf.f r0 = r6.getCustom(r0)
            wq4.jp1 r0 = (wq4.jp1) r0
            if (r0 == 0) goto L59
            r1 = 7
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.fj1 r0 = (wq4.fj1) r0
            if (r0 == 0) goto L59
            r1 = 0
            com.tencent.mm.protobuf.g r0 = r0.getByteString(r1)
            if (r0 == 0) goto L59
            wq4.hx3 r1 = new wq4.hx3
            r1.<init>()
            byte[] r0 = r0.f181696a
            r2 = 0
            if (r0 != 0) goto L29
            goto L39
        L29:
            r1.parseFrom(r0)     // Catch: java.lang.Exception -> L2d
            goto L3a
        L2d:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "safeParser"
            java.lang.String r3 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r1, r3, r0)
        L39:
            r1 = r2
        L3a:
            if (r1 == 0) goto L59
            long r3 = r1.f401123e
            r5.f353065f = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "processLiveMsgResponse anchorStatusFlag:"
            r0.<init>(r3)
            long r3 = r1.f401123e
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r5.f353064e
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
        L59:
            r0 = 19
            java.util.LinkedList r0 = r6.getList(r0)
            r5.N3(r0)
            r0 = 28
            com.tencent.mm.protobuf.f r0 = r6.getCustom(r0)
            wq4.oj1 r0 = (wq4.oj1) r0
            r5.O3(r0)
            r0 = 11
            int r6 = r6.getInteger(r0)
            java.lang.String r0 = "getLiveMsg"
            r5.M3(r0, r6)
            long r0 = r5.f353065f
            int r6 = (int) r0
            r0 = 8192(0x2000, float:1.148E-41)
            boolean r6 = ah0.v.y(r6, r0)
            r5.f353067h = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.k0.c2(wq4.g21):void");
    }

    @Override // u42.h
    public void x3(v61 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        jp1 jp1Var = (jp1) resp.getCustom(3);
        this.f353065f = jp1Var != null ? jp1Var.getLong(32) : 0L;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353064e, "processJoinLiveResponse anchorStatusFlag:" + this.f353065f, null);
        th1 th1Var = (th1) resp.getCustom(7);
        N3(th1Var != null ? th1Var.getList(11) : null);
        O3((oj1) resp.getCustom(36));
        M3("joinLive", resp.getInteger(47));
        this.f353067h = ah0.v.y((int) this.f353065f, 8192);
    }
}
