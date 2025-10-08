package r44;

import android.database.Cursor;
import android.os.Handler;
import bv4.n0;
import com.tencent.mm.plugin.textstatus.ui.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.wechat.aff.status.StatusLogicCommentManager;
import gf5.c70;
import gf5.g3;
import gf5.h80;
import gf5.j80;
import gf5.k80;
import ht4.o0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import p64.f1;
import ph5.p0;
import rg0.j1;
import s44.r1;

/* loaded from: classes10.dex */
public final class b0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f341970a;

    /* renamed from: b, reason: collision with root package name */
    public long f341971b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f341972c = oh5.h.a(a0.f341969d);

    /* renamed from: d, reason: collision with root package name */
    public final Map f341973d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Map f341974e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f341975f = oh5.h.a(w.f342030d);

    public b0(l0 l0Var) {
        this.f341970a = l0Var;
        StringBuilder sb6 = new StringBuilder("initManager: ");
        sb6.append(Q().hashCode());
        sb6.append(", nativeLogicManager=");
        sb6.append(l0Var != null ? Integer.valueOf(l0Var.hashCode()) : null);
        m2.j("MicroMsg.StatusAffLogicManager", sb6.toString(), null);
    }

    public static List R(b0 b0Var, j80 j80Var, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        b0Var.getClass();
        k80 likeMessage = StatusLogicCommentManager.getInstance().getLikeMessage(j80Var);
        LinkedList<h80> linkedList = likeMessage != null ? likeMessage.f241566g : null;
        ArrayList arrayList = new ArrayList();
        if (linkedList != null) {
            for (h80 h80Var : linkedList) {
                f fVar = f.f341984a;
                kotlin.jvm.internal.o.d(h80Var);
                b64.g gVarJ = fVar.j(h80Var);
                String userName = gVarJ.getUserName();
                if ((z16 && kotlin.jvm.internal.o.b(userName, f1.a())) ? false : userName.length() > 0) {
                    arrayList.add(gVarJ);
                }
            }
        }
        return arrayList;
    }

    @Override // r44.b
    public b64.g A(String hashUserName, String statusId) {
        kotlin.jvm.internal.o.g(hashUserName, "hashUserName");
        kotlin.jvm.internal.o.g(statusId, "statusId");
        if (!kotlin.jvm.internal.o.b(hashUserName, f1.a())) {
            d3 d3VarAa = ((vx2.q) ((wx2.e) n0.c(wx2.e.class))).aa(hashUserName, 1);
            hashUserName = d3VarAa != null ? d3VarAa.h1() : null;
        }
        if (hashUserName == null || hashUserName.length() == 0) {
            return null;
        }
        if (statusId.length() == 0) {
            return null;
        }
        k80 likeDataByUserNameAndId = StatusLogicCommentManager.getInstance().getLikeDataByUserNameAndId(statusId, hashUserName);
        List list = likeDataByUserNameAndId != null ? likeDataByUserNameAndId.f241566g : null;
        if (list == null) {
            list = p0.f327427d;
        }
        m2.j("MicroMsg.StatusAffLogicManager", "getLike size = " + list.size() + ", userName=" + hashUserName + ", statusId=" + statusId, null);
        if (!(!list.isEmpty())) {
            return null;
        }
        f fVar = f.f341984a;
        Object obj = list.get(0);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return fVar.j((h80) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    @Override // r44.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B(java.util.Map r21) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.b0.B(java.util.Map):void");
    }

    @Override // r44.b
    public List C() {
        j80 j80Var = new j80();
        j80Var.b(c70.NotUseReadType);
        return R(this, j80Var, false, 2, null);
    }

    @Override // r44.b
    public List D() {
        j80 j80Var = new j80();
        j80Var.b(c70.Unread);
        return R(this, j80Var, false, 2, null);
    }

    @Override // r44.b
    public b64.f E() {
        return Q().c(f1.a());
    }

    @Override // r44.b
    public void F(int i16) {
        m2.j("MicroMsg.StatusAffLogicManager", "[markLikeTabShown]", null);
        j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_LIKE_TAB_SHOWN_INT, Integer.valueOf(i16));
    }

    @Override // r44.b
    public boolean G(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        l0 l0Var = this.f341970a;
        Boolean boolValueOf = l0Var != null ? Boolean.valueOf(l0Var.G(item)) : null;
        k80 k80VarInsertOrReplaceLikeData = StatusLogicCommentManager.getInstance().insertOrReplaceLikeData(f.f341984a.g(item, ""));
        boolean z16 = k80VarInsertOrReplaceLikeData != null ? k80VarInsertOrReplaceLikeData.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "insertLike: " + boolValueOf + ", " + z16 + ", " + item.field_TextStatusId + ", " + item.getUserName() + ", " + item.field_LikeId, null);
        P(item.getUserName(), item.field_TextStatusId);
        return z16;
    }

    @Override // r44.b
    public j54.a H() {
        return Q();
    }

    @Override // r44.b
    public boolean I(int i16, String str, int i17) {
        b64.f fVarJ = Q().j(str, i17);
        if (fVarJ == null) {
            return false;
        }
        m2.j("MicroMsg.StatusAffLogicManager", "updateState: " + i16 + ", " + str + ", " + i17, null);
        fVarJ.field_state = i16;
        Q().f(fVarJ);
        return true;
    }

    @Override // r44.b
    public void J(String str) {
        oh5.f0 f0Var;
        if (str == null || str.length() == 0) {
            return;
        }
        l0 l0Var = this.f341970a;
        if (l0Var != null) {
            l0Var.J(str);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        k80 k80VarDeleteComment = StatusLogicCommentManager.getInstance().deleteComment(str, 0L);
        m2.j("MicroMsg.StatusAffLogicManager", "markCommentServerDelete: " + str + ", " + f0Var + ", " + (k80VarDeleteComment != null ? k80VarDeleteComment.f241563d : false), null);
    }

    @Override // r44.b
    public void K(h54.b bVar, h54.b bVar2) {
        StringBuilder sb6 = new StringBuilder("unObserveLikeAndCommentStorage: ");
        sb6.append(bVar != null ? Integer.valueOf(bVar.hashCode()) : null);
        sb6.append(", ");
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.hashCode()) : null);
        m2.j("MicroMsg.StatusAffLogicManager", sb6.toString(), null);
        if (bVar != null) {
        }
        if (bVar2 != null) {
        }
    }

    @Override // r44.b
    public List L() {
        ArrayList arrayList = new ArrayList(3);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        k80 messageByCondition = StatusLogicCommentManager.getInstance().getMessageByCondition(3, true, System.currentTimeMillis());
        Iterable<h80> iterable = messageByCondition != null ? messageByCondition.f241566g : null;
        if (iterable == null) {
            iterable = p0.f327427d;
        }
        for (h80 h80Var : iterable) {
            h54.o oVar = h54.o.f259209a;
            int i16 = (int) (h80Var.f240607g / 1000);
            String strC = h80Var.c();
            kotlin.jvm.internal.o.f(strC, "getCommenterUsername(...)");
            arrayList2.add(new v(i16, strC));
        }
        for (v vVar : ph5.n0.D0(arrayList2, new z())) {
            if (arrayList.size() < 3 && !hashSet.contains(vVar.f342029b)) {
                String str = vVar.f342029b;
                arrayList.add(str);
                hashSet.add(str);
            }
        }
        m2.j("MicroMsg.StatusAffLogicManager", "getUnreadNotifyUserNameList: ", null);
        return arrayList;
    }

    @Override // r44.b
    public b64.f M(String str) {
        if (str == null || wk5.n0.K(str)) {
            m2.j("MicroMsg.StatusAffLogicManager", "[getStatus] userName null or blank", null);
            return null;
        }
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("xlab");
        return d3.x4(str) ? b54.l0.f12707a.a(str) : Q().c(str);
    }

    @Override // r44.b
    public List N() {
        return Q().n(f1.a());
    }

    public final void O(String str, String str2) {
        Iterator it = ((LinkedHashMap) this.f341974e).values().iterator();
        while (it.hasNext()) {
            ((Handler) ((oh5.n) this.f341975f).getValue()).post(new x((o0) it.next(), str, str2));
        }
    }

    public final void P(String str, String str2) {
        Iterator it = ((LinkedHashMap) this.f341973d).values().iterator();
        while (it.hasNext()) {
            ((Handler) ((oh5.n) this.f341975f).getValue()).post(new y((o0) it.next(), str, str2));
        }
    }

    public final j54.a Q() {
        return (j54.a) this.f341972c.getValue();
    }

    @Override // r44.b
    public xu4.a0 a() {
        return h54.o.f259209a.c();
    }

    @Override // r44.b
    public void b() {
        m2.j("MicroMsg.StatusAffLogicManager", "[markNotifyShown]", null);
        int iE = kc.e();
        j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_SHOWN_INT, Integer.valueOf(iE));
        F(iE);
    }

    @Override // r44.b
    public int c() {
        j80 j80Var = new j80();
        j80Var.f241254e = g3.NotUseCommentType;
        j80Var.f241264r[2] = true;
        j80Var.b(c70.Unread);
        return StatusLogicCommentManager.getInstance().getMessageCount(j80Var);
    }

    @Override // r44.b
    public boolean d(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        l0 l0Var = this.f341970a;
        Boolean boolValueOf = l0Var != null ? Boolean.valueOf(l0Var.d(item)) : null;
        String str = item.field_LikeId;
        if (str == null) {
            str = "";
        }
        k80 k80VarDeleteLikeData = StatusLogicCommentManager.getInstance().deleteLikeData(str, item.field_Version);
        boolean z16 = k80VarDeleteLikeData != null ? k80VarDeleteLikeData.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "deleteLike: " + boolValueOf + ", " + z16 + ", " + item.field_TextStatusId + ", " + str, null);
        P(item.getUserName(), item.field_TextStatusId);
        return z16;
    }

    @Override // r44.b
    public List e() {
        j80 j80Var = new j80();
        j80Var.b(c70.Unread);
        k80 commentMessage = StatusLogicCommentManager.getInstance().getCommentMessage(j80Var);
        ArrayList arrayList = null;
        LinkedList<h80> linkedList = commentMessage != null ? commentMessage.f241566g : null;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (h80 h80Var : linkedList) {
                f fVar = f.f341984a;
                kotlin.jvm.internal.o.d(h80Var);
                arrayList.add(fVar.i(h80Var));
            }
        }
        return arrayList == null ? p0.f327427d : arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e5  */
    @Override // r44.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(java.lang.String r20, java.lang.String r21, e64.b0 r22, int r23, java.lang.String r24, long r25, float r27, e64.s r28, e64.r r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.b0.f(java.lang.String, java.lang.String, e64.b0, int, java.lang.String, long, float, e64.s, e64.r, boolean):long");
    }

    @Override // r44.b
    public boolean g(b64.g item) {
        Boolean boolValueOf;
        kotlin.jvm.internal.o.g(item, "item");
        l0 l0Var = this.f341970a;
        if (l0Var != null) {
            String field_LikeId = item.field_LikeId;
            kotlin.jvm.internal.o.f(field_LikeId, "field_LikeId");
            String field_TextStatusId = item.field_TextStatusId;
            kotlin.jvm.internal.o.f(field_TextStatusId, "field_TextStatusId");
            k54.d dVar = (k54.d) l0Var.R();
            dVar.getClass();
            b64.i iVarY = dVar.y();
            iVarY.getClass();
            lt4.i0 i0Var = g64.e.f236350v;
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            lt4.i iVarD = g64.e.f236351w.j(field_TextStatusId).d(g64.e.A.j(field_LikeId));
            lt4.d0 d0VarG = g64.e.f236350v.g(linkedList);
            d0VarG.f300465d = iVarD;
            d0VarG.d(linkedList2);
            d0VarG.b(linkedList3);
            b64.g gVar = (b64.g) d0VarG.a().o(iVarY.f12825d, b64.g.class);
            boolValueOf = Boolean.valueOf(gVar == null ? false : l0Var.g(gVar));
        } else {
            boolValueOf = null;
        }
        k80 k80VarInsertOrReplaceLikeData = StatusLogicCommentManager.getInstance().insertOrReplaceLikeData(f.f341984a.g(item, ""));
        boolean z16 = k80VarInsertOrReplaceLikeData != null ? k80VarInsertOrReplaceLikeData.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "updateLike: " + boolValueOf + ", " + z16 + ", " + item.field_TextStatusId + ", " + item.field_LikeId, null);
        P(item.getUserName(), item.field_TextStatusId);
        return z16;
    }

    @Override // r44.b
    public void h() {
        long jT = j1.u().d().t(y2.USERINFO_TEXT_STATUS_LAST_MARK_READ_TIME_LONG_SYNC, 0L);
        boolean z16 = false;
        boolean z17 = z1.f164476d > 0;
        long jAbs = Math.abs(System.currentTimeMillis() - jT);
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        if (jAbs > 0 && !z17) {
            z16 = true;
        }
        if (z16) {
            ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
            ke0.a.g().p(352280, true);
        }
        m2.j("MicroMsg.StatusAffLogicManager", "updateRed: " + z16 + ", " + jT + ", " + z17, null);
    }

    @Override // r44.b
    public void i() {
        l0 l0Var = this.f341970a;
        if (l0Var != null) {
            l0Var.i();
        }
        k80 k80VarClearAllMessage = StatusLogicCommentManager.getInstance().clearAllMessage();
        m2.j("MicroMsg.StatusAffLogicManager", "deleteAllInMsgList: affResult=" + (k80VarClearAllMessage != null ? k80VarClearAllMessage.f241563d : false), null);
    }

    @Override // r44.b
    public int j(int i16) {
        j80 j80Var = new j80();
        j80Var.f241254e = g3.Comment;
        boolean[] zArr = j80Var.f241264r;
        zArr[2] = true;
        j80Var.b(c70.Unread);
        h54.o oVar = h54.o.f259209a;
        j80Var.f241257h = i16 * 1000;
        zArr[5] = true;
        return StatusLogicCommentManager.getInstance().getMessageCount(j80Var);
    }

    @Override // r44.b
    public w54.b k() {
        w54.b bVar = new w54.b(null, 0, null, 7, null);
        j80 j80Var = new j80();
        j80Var.b(c70.Unread);
        h54.o oVar = h54.o.f259209a;
        j80Var.f241257h = 0 * 1000;
        j80Var.f241264r[5] = true;
        int messageCount = StatusLogicCommentManager.getInstance().getMessageCount(j80Var);
        bVar.f389063b = messageCount;
        if (messageCount > 0) {
            LinkedList linkedList = StatusLogicCommentManager.getInstance().getMessageByCondition(1, true, System.currentTimeMillis()).f241566g;
            h80 h80Var = linkedList != null ? (h80) ph5.n0.Y(linkedList, 0) : null;
            if (h80Var != null) {
                h80Var.c();
            }
            bVar.f389064c = h80Var != null ? h80Var.c() : null;
        }
        return bVar;
    }

    @Override // r44.b
    public int l() {
        j80 j80Var = new j80();
        j80Var.f241254e = g3.Like;
        j80Var.f241264r[2] = true;
        j80Var.b(c70.Unread);
        return StatusLogicCommentManager.getInstance().getMessageCount(j80Var);
    }

    @Override // r44.b
    public List m() {
        j80 j80Var = new j80();
        j80Var.b(c70.Read);
        return R(this, j80Var, false, 2, null);
    }

    @Override // r44.b
    public List n() {
        j80 j80Var = new j80();
        j80Var.b(c70.Read);
        k80 commentMessage = StatusLogicCommentManager.getInstance().getCommentMessage(j80Var);
        ArrayList arrayList = null;
        LinkedList<h80> linkedList = commentMessage != null ? commentMessage.f241566g : null;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (h80 h80Var : linkedList) {
                f fVar = f.f341984a;
                kotlin.jvm.internal.o.d(h80Var);
                arrayList.add(fVar.i(h80Var));
            }
        }
        return arrayList == null ? p0.f327427d : arrayList;
    }

    @Override // r44.b
    public void q(boolean z16) {
        long jC = kc.c();
        if (z16 || Math.abs(jC - this.f341971b) > 600000) {
            b64.f fVarM = M(f1.a());
            String str = fVarM != null ? fVarM.field_StatusID : null;
            m2.j("MicroMsg.StatusAffLogicManager", "[reqGetSelfInfo] forceRequest = " + z16 + " selfStatusId = " + str, null);
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            j1.d().g(new t54.h(str));
            this.f341971b = jC;
        }
    }

    @Override // r44.b
    public void r(h54.b bVar, h54.b bVar2) {
        StringBuilder sb6 = new StringBuilder("observeLikeAndCommentStorage: ");
        sb6.append(bVar != null ? Integer.valueOf(bVar.hashCode()) : null);
        sb6.append(", ");
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.hashCode()) : null);
        m2.j("MicroMsg.StatusAffLogicManager", sb6.toString(), null);
        if (bVar != null) {
            this.f341973d.put(bVar, new c(bVar));
        }
        if (bVar2 != null) {
            this.f341974e.put(bVar2, new c(bVar2));
        }
    }

    @Override // r44.b
    public boolean s(b64.d dVar) {
        if (dVar == null) {
            return false;
        }
        l0 l0Var = this.f341970a;
        Boolean boolValueOf = l0Var != null ? Boolean.valueOf(l0Var.s(dVar)) : null;
        j54.a aVarD = h54.o.f259209a.d(u.f342024d);
        String field_TextStatusId = dVar.field_TextStatusId;
        kotlin.jvm.internal.o.f(field_TextStatusId, "field_TextStatusId");
        b64.f fVarR = aVarD.r(field_TextStatusId);
        if (fVarR != null) {
            dVar.field_TopicInfo = fVarR.field_TopicInfo;
        }
        k80 k80VarInsertOrReplaceComment = StatusLogicCommentManager.getInstance().insertOrReplaceComment(f.f341984a.f(dVar));
        boolean z16 = k80VarInsertOrReplaceComment != null ? k80VarInsertOrReplaceComment.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "insertComment: " + dVar.field_CommentId + ", " + boolValueOf + ", " + z16, null);
        O(dVar.field_FromUserName, dVar.field_TextStatusId);
        return z16;
    }

    @Override // r44.b
    public void t() {
        m2.j("MicroMsg.StatusAffLogicManager", "[markNotifyRedDotClick]", null);
        int iE = kc.e();
        j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_RED_DOT_CLICK_INT, Integer.valueOf(iE));
        F(iE);
    }

    @Override // r44.b
    public boolean u(String str) {
        k80 k80VarIsLikeTextStatus = StatusLogicCommentManager.getInstance().isLikeTextStatus(str);
        if (k80VarIsLikeTextStatus != null) {
            return k80VarIsLikeTextStatus.f241563d;
        }
        return false;
    }

    @Override // r44.b
    public boolean v() {
        Boolean bool;
        l0 l0Var = this.f341970a;
        if (l0Var != null) {
            l0Var.v();
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        k80 k80VarMarkAllMessageRead = StatusLogicCommentManager.getInstance().markAllMessageRead();
        boolean z16 = k80VarMarkAllMessageRead != null ? k80VarMarkAllMessageRead.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "markAllMsgRead: " + bool + ", " + z16, null);
        return z16;
    }

    @Override // r44.b
    public boolean w(b64.d dVar) {
        Boolean boolValueOf;
        b64.d dVar2;
        if (dVar == null) {
            return false;
        }
        l0 l0Var = this.f341970a;
        if (l0Var != null) {
            String field_CommentId = dVar.field_CommentId;
            kotlin.jvm.internal.o.f(field_CommentId, "field_CommentId");
            String field_FromUserName = dVar.field_FromUserName;
            kotlin.jvm.internal.o.f(field_FromUserName, "field_FromUserName");
            i54.d dVar3 = (i54.d) l0Var.O();
            dVar3.getClass();
            b64.e eVarX = dVar3.x();
            eVarX.getClass();
            x8.n(field_CommentId);
            x8.n(field_FromUserName);
            Cursor cursorJ = eVarX.f12812d.j("select rowid, * from TextStatusComment where CommentId = ? and FromUserName = ? ", new String[]{field_CommentId, field_FromUserName});
            kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
            if (cursorJ.moveToFirst()) {
                dVar2 = new b64.d();
                dVar2.convertFrom(cursorJ);
            } else {
                dVar2 = null;
            }
            cursorJ.close();
            boolValueOf = Boolean.valueOf(l0Var.w(dVar2));
        } else {
            boolValueOf = null;
        }
        k80 k80VarInsertOrReplaceComment = StatusLogicCommentManager.getInstance().insertOrReplaceComment(f.f341984a.f(dVar));
        boolean z16 = k80VarInsertOrReplaceComment != null ? k80VarInsertOrReplaceComment.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "updateComment: " + dVar.field_CommentId + ", " + boolValueOf + ", " + z16, null);
        O(dVar.field_FromUserName, dVar.field_TextStatusId);
        return z16;
    }

    @Override // r44.b
    public boolean x(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        l0 l0Var = this.f341970a;
        Boolean boolValueOf = l0Var != null ? Boolean.valueOf(l0Var.x(str, z16)) : null;
        k80 k80VarPerformSelfDoLike = StatusLogicCommentManager.getInstance().performSelfDoLike(str, z16);
        boolean z17 = k80VarPerformSelfDoLike != null ? k80VarPerformSelfDoLike.f241563d : false;
        m2.j("MicroMsg.StatusAffLogicManager", "doLikeFriend: " + boolValueOf + ", " + z17 + ", statusId=" + str + ", isLike=" + z16, null);
        P("", "");
        return z17;
    }

    @Override // r44.b
    public List y() {
        j80 j80Var = new j80();
        j80Var.b(c70.NotUseReadType);
        k80 commentMessage = StatusLogicCommentManager.getInstance().getCommentMessage(j80Var);
        LinkedList<h80> linkedList = commentMessage != null ? commentMessage.f241566g : null;
        ArrayList arrayList = new ArrayList();
        if (linkedList != null) {
            for (h80 h80Var : linkedList) {
                f fVar = f.f341984a;
                kotlin.jvm.internal.o.d(h80Var);
                arrayList.add(fVar.i(h80Var));
            }
        }
        return arrayList;
    }

    @Override // r44.b
    public boolean z() {
        Object objM = j1.u().d().m(y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_RED_DOT_CLICK_INT, null);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        int iIntValue = num != null ? num.intValue() : 0;
        j80 j80Var = new j80();
        j80Var.b(c70.Unread);
        h54.o oVar = h54.o.f259209a;
        j80Var.f241257h = iIntValue * 1000;
        j80Var.f241264r[5] = true;
        return StatusLogicCommentManager.getInstance().getMessageCount(j80Var) > 0;
    }
}
