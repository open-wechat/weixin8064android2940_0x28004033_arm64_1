package r44;

import android.content.ContentValues;
import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.textstatus.ui.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import ht4.o0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import lt4.c1;
import nt0.kc;
import rg0.j1;
import s44.r1;

/* loaded from: classes10.dex */
public final class l0 implements b {

    /* renamed from: a */
    public final b0 f342006a;

    /* renamed from: b */
    public long f342007b;

    /* renamed from: c */
    public final oh5.g f342008c = oh5.h.a(j0.f342002d);

    /* renamed from: d */
    public final oh5.g f342009d = oh5.h.a(k0.f342004d);

    /* renamed from: e */
    public final oh5.g f342010e = oh5.h.a(h0.f341996d);

    public l0(b0 b0Var) {
        this.f342006a = b0Var;
        StringBuilder sb6 = new StringBuilder("initManager: ");
        sb6.append(P().hashCode());
        sb6.append(", affLogicManager=");
        sb6.append(b0Var != null ? Integer.valueOf(b0Var.hashCode()) : null);
        m2.j("MicroMsg.StatusNativeLogicManager", sb6.toString(), null);
    }

    @Override // r44.b
    public b64.g A(String hashUserName, String statusId) {
        b64.g gVar;
        kotlin.jvm.internal.o.g(hashUserName, "hashUserName");
        kotlin.jvm.internal.o.g(statusId, "statusId");
        k54.d dVar = (k54.d) R();
        dVar.getClass();
        b64.i iVarY = dVar.y();
        iVarY.getClass();
        x8.n(statusId);
        x8.n(hashUserName);
        Cursor cursorJ = iVarY.f12825d.j("select rowid, * from TextStatusLike where TextStatusId = ? and HashUserName = ? ", new String[]{statusId, hashUserName});
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        if (cursorJ.moveToFirst()) {
            gVar = new b64.g();
            gVar.convertFrom(cursorJ);
        } else {
            gVar = null;
        }
        cursorJ.close();
        return gVar;
    }

    @Override // r44.b
    public void B(Map values) {
        kotlin.jvm.internal.o.g(values, "values");
        String str = (String) values.get(".sysmsg.textstatuslike.HashUserName");
        String str2 = (String) values.get(".sysmsg.textstatuslike.TextStatusID");
        String str3 = (String) values.get(".sysmsg.textstatuslike.LikeID");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) values.get(".sysmsg.textstatuslike.Version");
        int i16 = str4 != null ? Integer.parseInt(str4) : 0;
        String str5 = (String) values.get(".sysmsg.textstatuslike.LikeCountVersion");
        int i17 = str5 != null ? Integer.parseInt(str5) : 0;
        m2.j("MicroMsg.StatusNativeLogicManager", "dealTextStatusLike:textStatusId:%s version:%s likeCountVersion:%s likeId:%s hashUserName:%s", Integer.valueOf(i16), Integer.valueOf(i17), str2, str3, str);
        boolean z16 = true;
        if (!(str2 == null || str2.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                String str6 = (String) values.get(".sysmsg.textstatuslike.DeleteFlag");
                int i18 = str6 != null ? Integer.parseInt(str6) : 0;
                b64.g gVarA = A(str, str2);
                b64.f fVarR = P().r(str2);
                if (i18 != 1 || gVarA == null) {
                    if (i18 != 1 && fVarR != null) {
                        if (gVarA == null) {
                            gVarA = new b64.g();
                        }
                        gVarA.field_HashUserName = str;
                        gVarA.field_TextStatusId = str2;
                        String str7 = (String) values.get(".sysmsg.textstatuslike.Type");
                        gVarA.field_Type = str7 != null ? Integer.parseInt(str7) : 0;
                        gVarA.field_LikeId = str3;
                        String str8 = (String) values.get(".sysmsg.textstatuslike.Notify");
                        gVarA.field_Notify = str8 != null ? Integer.parseInt(str8) : 0;
                        String str9 = (String) values.get(".sysmsg.textstatuslike.CreateTime");
                        gVarA.field_CreateTime = str9 != null ? Integer.parseInt(str9) : 0;
                        gVarA.field_DisplayName = (String) values.get(".sysmsg.textstatuslike.NickName");
                        gVarA.field_HeadImgUrl = (String) values.get(".sysmsg.textstatuslike.HeadImgUrl");
                        gVarA.field_Description = fVarR.field_Description;
                        gVarA.field_thumbUrl = fVarR.field_MediaThumbUrl;
                        Long field_option = fVarR.field_option;
                        kotlin.jvm.internal.o.f(field_option, "field_option");
                        gVarA.field_Option = field_option.longValue();
                        gVarA.field_TopicInfo = fVarR.field_TopicInfo;
                        if (((int) gVarA.systemRowid) == -1) {
                            G(gVarA);
                            if (gVarA.field_Notify == 1) {
                                h();
                            }
                        } else if (i16 == 0 || i16 > gVarA.field_Version) {
                            gVarA.field_Version = i16;
                            g(gVarA);
                            if (gVarA.field_Notify == 1) {
                                h();
                            }
                        } else {
                            m2.s("MicroMsg.StatusNativeLogicManager", "doReceiveLikeMsg: update. version:%s field_Version:%s", Integer.valueOf(i16), Integer.valueOf(gVarA.field_Version));
                        }
                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                        f64.o.f(f64.o.f226133a, ke0.a.g().l(352280) ? 5L : 6L, null, null, 0L, null, 0L, 62, null);
                    }
                } else if (i16 == 0 || i16 > gVarA.field_Version) {
                    gVarA.field_Version = i16;
                    d(gVarA);
                } else {
                    m2.s("MicroMsg.StatusNativeLogicManager", "dealTextStatusLike: likeMsg delete. version:%s field_Version:%s", Integer.valueOf(i16), Integer.valueOf(gVarA.field_Version));
                }
                if (fVarR != null) {
                    if (i17 != 0 && i17 <= fVarR.field_LikeCountVersion) {
                        z16 = false;
                    }
                    if (z16) {
                        fVarR.field_LikeCount = x8.O((String) values.get(".sysmsg.textstatuslike.LikeCount"), 0);
                        fVarR.field_LikeCountVersion = i17;
                        P().f(fVarR);
                    }
                }
            }
        }
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.B(values);
        }
    }

    @Override // r44.b
    public List C() {
        return ((k54.d) R()).w();
    }

    @Override // r44.b
    public List D() {
        b64.i iVarY = ((k54.d) R()).y();
        iVarY.getClass();
        LinkedList<b64.g> linkedList = new LinkedList();
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        Cursor cursorJ = iVarY.f12825d.j("select rowid, * from TextStatusLike where Read != 1 and HashUserName != ? and DeleteInMsgList != 1 order by CreateTime DESC ", new String[]{strA});
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.g gVar = new b64.g();
            gVar.convertFrom(cursorJ);
            linkedList.add(gVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getUnreadInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (b64.g gVar2 : linkedList) {
                arrayList.add(gVar2.field_TextStatusId + '_' + gVar2.field_CreateTime + '_' + gVar2.field_DisplayName);
            }
            arrayList.toString();
        }
        return linkedList;
    }

    @Override // r44.b
    public b64.f E() {
        return P().c(tf1.a.a());
    }

    @Override // r44.b
    public void F(int i16) {
        m2.j("MicroMsg.StatusNativeLogicManager", "[markLikeTabShown]", null);
        j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_LIKE_TAB_SHOWN_INT, Integer.valueOf(i16));
    }

    @Override // r44.b
    public boolean G(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.G(item);
        }
        k54.d dVar = (k54.d) R();
        dVar.getClass();
        return dVar.y().insert(item);
    }

    @Override // r44.b
    public j54.a H() {
        return P();
    }

    @Override // r44.b
    public boolean I(int i16, String str, int i17) {
        b64.f fVarJ = P().j(str, i17);
        if (fVarJ == null) {
            return false;
        }
        fVarJ.field_state = i16;
        P().f(fVarJ);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x002c  */
    @Override // r44.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            if (r5 == 0) goto Ld
            int r2 = r5.length()
            if (r2 != 0) goto Lb
            goto Ld
        Lb:
            r2 = r0
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 != 0) goto L6e
            r44.b0 r2 = r4.f342006a
            if (r2 == 0) goto L17
            r2.J(r5)
        L17:
            i54.a r2 = r4.O()
            i54.d r2 = (i54.d) r2
            b64.e r2 = r2.x()
            if (r5 == 0) goto L2c
            r2.getClass()
            boolean r3 = wk5.n0.K(r5)
            if (r3 == 0) goto L2d
        L2c:
            r0 = r1
        L2d:
            ht4.i0 r1 = r2.f12812d
            java.lang.String r2 = "TextStatusComment"
            if (r0 == 0) goto L3a
            java.lang.String r0 = "update TextStatusComment set HasBeenDeleted = 1 where HasBeenDeleted != 1 "
            r1.i(r2, r0)
            goto L59
        L3a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "update TextStatusComment set HasBeenDeleted = 1 where HasBeenDeleted != 1 and (CommentId = '"
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r3 = "' or RootCommentId = '"
            r0.append(r3)
            r0.append(r5)
            java.lang.String r3 = "' )"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1.i(r2, r0)
        L59:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "markDelete: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.TextStatus.TextStatusCommentStorage"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r0)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.l0.J(java.lang.String):void");
    }

    @Override // r44.b
    public void K(h54.b bVar, h54.b bVar2) {
        if (bVar != null) {
            k54.d dVar = (k54.d) R();
            dVar.getClass();
            HashMap map = dVar.f286402c;
            o0 o0Var = (o0) map.get(bVar);
            if (o0Var != null) {
                map.remove(bVar);
                dVar.y().remove(o0Var);
            }
        }
        if (bVar2 != null) {
            i54.d dVar2 = (i54.d) O();
            dVar2.getClass();
            HashMap map2 = dVar2.f267133c;
            o0 o0Var2 = (o0) map2.get(bVar2);
            m2.j("MicroMsg.TextStatus.StatusCommentNativeStorage", "unObserve: " + bVar2.hashCode(), null);
            if (o0Var2 != null) {
                map2.remove(bVar2);
                dVar2.x().remove(o0Var2);
            }
        }
    }

    @Override // r44.b
    public List L() {
        ArrayList arrayList = new ArrayList(3);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        b64.i iVarY = ((k54.d) R()).y();
        iVarY.getClass();
        LinkedList<b64.g> linkedList = new LinkedList();
        Cursor cursorJ = iVarY.f12825d.j("select rowid,* from TextStatusLike where Read != 1 and DeleteInMsgList != 1", null);
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.g gVar = new b64.g();
            gVar.convertFrom(cursorJ);
            linkedList.add(gVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getAllUnreadInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (b64.g gVar2 : linkedList) {
                arrayList3.add(gVar2.field_TextStatusId + '_' + gVar2.field_DisplayName + '_' + gVar2.field_CreateTime + '_' + gVar2.field_LikeId);
            }
            arrayList3.toString();
        }
        for (b64.g gVar3 : linkedList) {
            arrayList2.add(new g0(gVar3.field_CreateTime, gVar3.getUserName()));
        }
        for (b64.d dVar : ((i54.d) O()).y()) {
            int i16 = dVar.field_CreateTime;
            String field_FromUserName = dVar.field_FromUserName;
            kotlin.jvm.internal.o.f(field_FromUserName, "field_FromUserName");
            arrayList2.add(new g0(i16, field_FromUserName));
        }
        for (g0 g0Var : ph5.n0.D0(arrayList2, new i0())) {
            if (arrayList.size() < 3 && !hashSet.contains(g0Var.f341989b)) {
                String str = g0Var.f341989b;
                arrayList.add(str);
                hashSet.add(str);
            }
        }
        return arrayList;
    }

    @Override // r44.b
    public b64.f M(String str) {
        if (str == null || wk5.n0.K(str)) {
            m2.j("MicroMsg.StatusNativeLogicManager", "[getStatus] userName null or blank", null);
            return null;
        }
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("xlab");
        return d3.x4(str) ? b54.l0.f12707a.a(str) : P().c(str);
    }

    @Override // r44.b
    public List N() {
        return P().n(tf1.a.a());
    }

    public final i54.a O() {
        return (i54.a) ((oh5.n) this.f342010e).getValue();
    }

    public final j54.a P() {
        return (j54.a) this.f342008c.getValue();
    }

    public final int Q() {
        Object objM = j1.u().d().m(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_SHOWN_INT, null);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final k54.a R() {
        return (k54.a) ((oh5.n) this.f342009d).getValue();
    }

    public final int S(int i16) {
        int iZ = ((k54.d) R()).z(i16);
        int iZ2 = ((i54.d) O()).z(i16);
        int i17 = iZ + iZ2;
        m2.j("MicroMsg.StatusNativeLogicManager", "[getUnreadCnt] handleNotify, afterTime:" + i16 + " unreadCnt:" + i17 + " likeUnreadCnt:" + iZ + " commentUnreadCnt:" + iZ2, null);
        return i17;
    }

    @Override // r44.b
    public xu4.a0 a() {
        return h54.o.f259209a.c();
    }

    @Override // r44.b
    public void b() {
        m2.j("MicroMsg.StatusNativeLogicManager", "[markNotifyShown]", null);
        int iE = kc.e();
        j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_SHOWN_INT, Integer.valueOf(iE));
        F(iE);
    }

    @Override // r44.b
    public int c() {
        return S(-1);
    }

    @Override // r44.b
    public boolean d(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.d(item);
        }
        k54.d dVar = (k54.d) R();
        dVar.getClass();
        return dVar.y().delete(item, new String[0]);
    }

    @Override // r44.b
    public List e() {
        return ((i54.d) O()).y();
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f5  */
    @Override // r44.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(java.lang.String r18, java.lang.String r19, e64.b0 r20, int r21, java.lang.String r22, long r23, float r25, e64.s r26, e64.r r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.l0.f(java.lang.String, java.lang.String, e64.b0, int, java.lang.String, long, float, e64.s, e64.r, boolean):long");
    }

    @Override // r44.b
    public boolean g(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.g(item);
        }
        k54.d dVar = (k54.d) R();
        dVar.getClass();
        return dVar.y().update(item, new String[0]);
    }

    @Override // r44.b
    public void h() {
        long jT = j1.u().d().t(y2.USERINFO_TEXT_STATUS_LAST_MARK_READ_TIME_LONG_SYNC, 0L);
        boolean z16 = z1.f164476d > 0;
        long jAbs = Math.abs(System.currentTimeMillis() - jT);
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        if (jAbs <= 0 || z16) {
            return;
        }
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        ke0.a.g().p(352280, true);
    }

    @Override // r44.b
    public void i() {
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.i();
        }
        ((i54.d) O()).x().f12812d.i("TextStatusComment", "update TextStatusComment set DeleteInMsgList = 1 where DeleteInMsgList != 1");
        m2.j("MicroMsg.TextStatus.TextStatusCommentStorage", "markDeleteInMsgList: ", null);
        ((k54.d) R()).y().f12825d.i("TextStatusLike", "update TextStatusLike set DeleteInMsgList = 1 where DeleteInMsgList != 1");
    }

    @Override // r44.b
    public int j(int i16) {
        return ((i54.d) O()).z(i16);
    }

    @Override // r44.b
    public w54.b k() {
        int iQ = Q();
        w54.b bVar = new w54.b(null, 0, null, 7, null);
        int iS = S(iQ);
        bVar.f389063b = iS;
        if (iS > 0) {
            Cursor cursorJ = ((k54.d) R()).y().f12825d.j("select rowid, * from TextStatusLike order by CreateTime DESC LIMIT 1", null);
            kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
            b64.g gVar = new b64.g();
            if (cursorJ.moveToNext()) {
                gVar.convertFrom(cursorJ);
            }
            cursorJ.close();
            bVar.f389064c = gVar.getUserName();
        }
        return bVar;
    }

    @Override // r44.b
    public int l() {
        return ((k54.d) R()).z(Q());
    }

    @Override // r44.b
    public List m() {
        b64.i iVarY = ((k54.d) R()).y();
        iVarY.getClass();
        LinkedList<b64.g> linkedList = new LinkedList();
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        Cursor cursorJ = iVarY.f12825d.j("select rowid, * from TextStatusLike where Read = 1 and HashUserName != ? and DeleteInMsgList != 1 order by CreateTime DESC ", new String[]{strA});
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.g gVar = new b64.g();
            gVar.convertFrom(cursorJ);
            linkedList.add(gVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getReadInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (b64.g gVar2 : linkedList) {
                arrayList.add(gVar2.field_TextStatusId + '_' + gVar2.field_DisplayName);
            }
            arrayList.toString();
        }
        return linkedList;
    }

    @Override // r44.b
    public List n() {
        b64.e eVarX = ((i54.d) O()).x();
        eVarX.getClass();
        LinkedList<b64.d> linkedList = new LinkedList();
        Cursor cursorJ = eVarX.f12812d.j("select rowid, * from TextStatusComment where Read = 1 and DeleteInMsgList != 1 order by CreateTime DESC ", null);
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.d dVar = new b64.d();
            dVar.convertFrom(cursorJ);
            linkedList.add(dVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusCommentStorage", "getReadInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (b64.d dVar2 : linkedList) {
                arrayList.add(dVar2.field_CommentId + '_' + dVar2.field_CommentContent);
            }
            arrayList.toString();
        }
        return linkedList;
    }

    @Override // r44.b
    public void q(boolean z16) {
        long jC = kc.c();
        if (z16 || Math.abs(jC - this.f342007b) > 600000) {
            b64.f fVarM = M(tf1.a.a());
            String str = fVarM != null ? fVarM.field_StatusID : null;
            m2.j("MicroMsg.StatusNativeLogicManager", "[reqGetSelfInfo] forceRequest = " + z16 + " selfStatusId = " + str, null);
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            j1.d().g(new t54.h(str));
            this.f342007b = jC;
        }
    }

    @Override // r44.b
    public void r(h54.b bVar, h54.b bVar2) {
        if (bVar != null) {
            ((k54.d) R()).a(bVar);
        }
        if (bVar2 != null) {
            ((i54.d) O()).a(bVar2);
        }
    }

    @Override // r44.b
    public boolean s(b64.d dVar) {
        if (dVar == null) {
            return false;
        }
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.s(dVar);
        }
        i54.d dVar2 = (i54.d) O();
        dVar2.getClass();
        return dVar2.x().insert(dVar);
    }

    @Override // r44.b
    public void t() {
        m2.j("MicroMsg.StatusNativeLogicManager", "[markNotifyRedDotClick]", null);
        int iE = kc.e();
        j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_RED_DOT_CLICK_INT, Integer.valueOf(iE));
        F(iE);
    }

    @Override // r44.b
    public boolean u(String str) {
        b64.i iVarY = ((k54.d) R()).y();
        iVarY.getClass();
        if (str == null || wk5.n0.K(str)) {
            return false;
        }
        Cursor cursorJ = iVarY.f12825d.j("select count(rowid) from TextStatusLike where TextStatusId = ? and HashUserName = ?", new String[]{str, tf1.a.a()});
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        int i16 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "[getIsLikeOther]statusId:%s result:%s", str, Integer.valueOf(i16));
        return i16 > 0;
    }

    @Override // r44.b
    public boolean v() {
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.v();
        }
        List listD = D();
        List<b64.d> listE = e();
        Iterator it = listD.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b64.g gVar = (b64.g) it.next();
            String str = gVar.field_TextStatusId;
            if (!(str == null || str.length() == 0)) {
                String str2 = gVar.field_HashUserName;
                if (!(str2 == null || str2.length() == 0)) {
                    k54.a aVarR = R();
                    String field_TextStatusId = gVar.field_TextStatusId;
                    kotlin.jvm.internal.o.f(field_TextStatusId, "field_TextStatusId");
                    String field_HashUserName = gVar.field_HashUserName;
                    kotlin.jvm.internal.o.f(field_HashUserName, "field_HashUserName");
                    k54.d dVar = (k54.d) aVarR;
                    dVar.getClass();
                    b64.i iVarY = dVar.y();
                    iVarY.getClass();
                    m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "markRead() called with: statusId = " + field_TextStatusId + ", hashUserName:" + field_HashUserName + ' ', null);
                    lt4.i0 i0Var = g64.e.f236350v;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("Read", (Integer) 1);
                    lt4.i iVarD = g64.e.f236351w.j(field_TextStatusId).d(g64.e.f236352x.j(field_HashUserName));
                    c1 c1VarJ = g64.e.f236350v.j(contentValues);
                    c1VarJ.b(iVarD);
                    c1VarJ.a().f(iVarY.f12825d);
                }
            }
        }
        for (b64.d dVar2 : listE) {
            String str3 = dVar2.field_CommentId;
            if (!(str3 == null || str3.length() == 0)) {
                i54.a aVarO = O();
                String field_CommentId = dVar2.field_CommentId;
                kotlin.jvm.internal.o.f(field_CommentId, "field_CommentId");
                kotlin.jvm.internal.o.f(tf1.a.a(), "username(...)");
                i54.d dVar3 = (i54.d) aVarO;
                dVar3.getClass();
                b64.e eVarX = dVar3.x();
                eVarX.getClass();
                boolean zK = wk5.n0.K(field_CommentId);
                ht4.i0 i0Var2 = eVarX.f12812d;
                if (zK) {
                    i0Var2.i("TextStatusComment", "update TextStatusComment set Read = 1 where Read != 1 ");
                } else {
                    i0Var2.i("TextStatusComment", "update TextStatusComment set Read = 1 where Read != 1 and CommentId = '" + field_CommentId + '\'');
                }
            }
        }
        return true;
    }

    @Override // r44.b
    public boolean w(b64.d dVar) {
        if (dVar == null) {
            return false;
        }
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.w(dVar);
        }
        i54.d dVar2 = (i54.d) O();
        dVar2.getClass();
        return dVar2.x().update(dVar, new String[0]);
    }

    @Override // r44.b
    public boolean x(String str, boolean z16) {
        boolean zG = false;
        if (str == null) {
            return false;
        }
        b0 b0Var = this.f342006a;
        if (b0Var != null) {
            b0Var.x(str, z16);
        }
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        b64.g gVarA = A(strA, str);
        if (!z16 && gVarA != null) {
            zG = d(gVarA);
        } else if (z16) {
            if (gVarA == null) {
                gVarA = new b64.g();
            }
            gVarA.field_HashUserName = tf1.a.a();
            gVarA.field_TextStatusId = str;
            gVarA.field_Read = 1;
            gVarA.field_CreateTime = kc.e();
            gVarA.field_LikeId = b64.h.a(gVarA);
            zG = ((int) gVarA.systemRowid) == -1 ? G(gVarA) : g(gVarA);
        }
        m2.j("MicroMsg.StatusNativeLogicManager", "doLikeFriend: " + zG + ", statusId=" + str + " isLike=" + z16, null);
        return zG;
    }

    @Override // r44.b
    public List y() {
        return ((i54.d) O()).w();
    }

    @Override // r44.b
    public boolean z() {
        Object objM = j1.u().d().m(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_RED_DOT_CLICK_INT, null);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        return S(num != null ? num.intValue() : 0) > 0;
    }
}
