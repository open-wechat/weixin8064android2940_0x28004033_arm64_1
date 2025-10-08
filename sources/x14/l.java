package x14;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import di5.r;
import ht4.f0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import nt0.kc;
import ph5.c0;
import rg0.j1;
import v14.e0;
import v14.n;
import v14.v;
import v14.w;
import wq4.d26;
import wq4.h26;
import wq4.i26;
import wq4.j16;
import wq4.k16;
import wq4.l16;
import wq4.n16;

/* loaded from: classes4.dex */
public final class l implements u0 {

    /* renamed from: m */
    public static l16 f419427m;

    /* renamed from: n */
    public static a f419428n;

    /* renamed from: d */
    public static final l f419421d = new l();

    /* renamed from: e */
    public static final String f419422e = j1.u().e() + "story/commentCache.proto";

    /* renamed from: f */
    public static final String f419423f = ((p14.e) ((q14.f) n0.c(q14.f.class))).aa() + "commentCache.proto";

    /* renamed from: g */
    public static final int f419424g = Integer.MAX_VALUE;

    /* renamed from: h */
    public static final String f419425h = "MicroMsg.StoryCommentLogic";

    /* renamed from: i */
    public static final j16 f419426i = new j16();

    /* renamed from: o */
    public static int f419429o = -1;

    /* renamed from: p */
    public static final ArrayList f419430p = new ArrayList();

    /* renamed from: q */
    public static final LinkedList f419431q = new LinkedList();

    /* renamed from: r */
    public static final LinkedList f419432r = new LinkedList();

    public static a i(l lVar, long j16, String str, String str2, boolean z16, boolean z17, String str3, String str4, int i16, int i17, int i18, Object obj) throws NoSuchAlgorithmException {
        if ((i18 & 128) != 0) {
            i16 = 0;
        }
        if ((i18 & 256) != 0) {
            i17 = 0;
        }
        lVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        v vVar = w.f377876t;
        sb6.append(vVar.e());
        sb6.append("");
        boolean z18 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        l16 l16Var = new l16();
        l16Var.f403656m = strG;
        l16Var.f403650d = j16;
        l16Var.f403654h = str2;
        l16Var.f403652f = vVar.e();
        l16Var.f403653g = str;
        l16Var.f403651e = kc.e();
        l16Var.f403655i = 1;
        l16Var.f403658o = z16 ? 1 : 0;
        l16Var.f403660q = z17 ? 1 : 0;
        l16Var.f403661r = str3;
        l16Var.f403662s = str4;
        l16Var.f403663t = i16;
        l16Var.f403664u = i17;
        f419426i.f402034d.add(l16Var);
        f419428n = new a(l16Var);
        lVar.m();
        vVar.l().post(new h(l16Var));
        a aVar = f419428n;
        o.d(aVar);
        return aVar;
    }

    public final void a(r listener) {
        o.g(listener, "listener");
        ArrayList arrayList = f419430p;
        if (arrayList.contains(listener)) {
            return;
        }
        arrayList.add(listener);
    }

    public final void b(h26 syncMsg) {
        o.g(syncMsg, "syncMsg");
        m2.j(f419425h, "addSyncComment " + syncMsg.f400487d + ' ' + syncMsg.f400489f.f401296o + ' ' + syncMsg.f400489f.f401295n, null);
        h0 h0Var = new h0();
        v vVar = w.f377876t;
        e24.b bVarG0 = vVar.f().G0(syncMsg.f400489f.f401288d);
        h0Var.f292782d = bVarG0;
        if (bVarG0 == null) {
            e24.b bVar = new e24.b();
            h0Var.f292782d = bVar;
            bVar.field_storyId = syncMsg.f400487d;
        }
        k(syncMsg);
        Object obj = h0Var.f292782d;
        if (((e24.b) obj).field_readCommentTime == 0) {
            ((e24.b) obj).field_readCommentTime = 1;
        }
        e24.b bVar2 = (e24.b) obj;
        String FromUserName = syncMsg.f400489f.f401289e;
        o.f(FromUserName, "FromUserName");
        bVar2.getClass();
        bVar2.f218033x = FromUserName;
        e24.b bVar3 = (e24.b) h0Var.f292782d;
        String UserName = syncMsg.f400489f.f401300s.f396988e;
        o.f(UserName, "UserName");
        bVar3.getClass();
        bVar3.f218034y = UserName;
        Object obj2 = h0Var.f292782d;
        i26 i26Var = syncMsg.f400489f;
        ((e24.b) obj2).field_syncCommentId = i26Var.f401296o;
        ((e24.b) obj2).field_syncCommentTime = i26Var.f401295n;
        vVar.f().replace((f0) h0Var.f292782d);
        ah0.v.V(new b(h0Var));
    }

    public final void c(h26 syncMsg) {
        o.g(syncMsg, "syncMsg");
        Integer numValueOf = null;
        m2.j(f419425h, "addSyncVisit " + syncMsg.f400487d + ' ' + syncMsg.f400489f.f401296o + ' ' + syncMsg.f400489f.f401295n + " enableVisit:" + s14.f.f351463b.f(), null);
        k(syncMsg);
        h0 h0Var = new h0();
        v vVar = w.f377876t;
        e24.b bVarG0 = vVar.f().G0(syncMsg.f400489f.f401288d);
        h0Var.f292782d = bVarG0;
        if (bVarG0 == null) {
            e24.b bVar = new e24.b();
            h0Var.f292782d = bVar;
            bVar.field_storyId = syncMsg.f400487d;
        }
        if (((e24.b) h0Var.f292782d).field_readCommentTime == 0) {
            if (x8.K0(syncMsg.f400489f.f401293i)) {
                LinkedList linkedList = syncMsg.f400489f.f401300s.f396996p;
                o.d(linkedList);
                k16 k16Var = (k16) ph5.n0.Y(linkedList, linkedList.size() - 2);
                if (k16Var != null) {
                    numValueOf = Integer.valueOf(k16Var.f402808i);
                }
            } else {
                LinkedList linkedList2 = syncMsg.f400489f.f401300s.f396994n;
                o.d(linkedList2);
                k16 k16Var2 = (k16) ph5.n0.Y(linkedList2, linkedList2.size() - 2);
                if (k16Var2 != null) {
                    numValueOf = Integer.valueOf(k16Var2.f402808i);
                }
            }
            ((e24.b) h0Var.f292782d).field_readCommentTime = numValueOf != null ? numValueOf.intValue() : 1;
        }
        e24.b bVar2 = (e24.b) h0Var.f292782d;
        String FromUserName = syncMsg.f400489f.f401289e;
        o.f(FromUserName, "FromUserName");
        bVar2.getClass();
        bVar2.f218033x = FromUserName;
        e24.b bVar3 = (e24.b) h0Var.f292782d;
        String UserName = syncMsg.f400489f.f401300s.f396988e;
        o.f(UserName, "UserName");
        bVar3.getClass();
        bVar3.f218034y = UserName;
        Object obj = h0Var.f292782d;
        i26 i26Var = syncMsg.f400489f;
        ((e24.b) obj).field_syncCommentId = i26Var.f401296o;
        ((e24.b) obj).field_syncCommentTime = i26Var.f401295n;
        vVar.f().replace((f0) h0Var.f292782d);
        ah0.v.V(new c(h0Var));
    }

    public final void d(h26 syncMsg) {
        Object objPrevious;
        Object objPrevious2;
        k16 k16Var;
        Object objPrevious3;
        String str;
        o.g(syncMsg, "syncMsg");
        String str2 = "delSyncComment " + syncMsg.f400487d + ' ' + syncMsg.f400489f.f401296o;
        String str3 = f419425h;
        Object obj = null;
        m2.j(str3, str2, null);
        i26 i26Var = syncMsg.f400489f;
        f(i26Var.f401288d, i26Var.f401296o, i26Var.f401293i);
        long j16 = syncMsg.f400489f.f401288d;
        v vVar = w.f377876t;
        e24.j jVarS0 = vVar.i().S0(j16);
        h0 h0Var = new h0();
        e24.b bVarG0 = vVar.f().G0(j16);
        if (bVarG0 == null) {
            return;
        }
        h0Var.f292782d = bVarG0;
        String str4 = "";
        if (jVarS0 == null) {
            m2.j(str3, "updateLastCommentSync will reset to 0 0", null);
            e24.b bVar = (e24.b) h0Var.f292782d;
            bVar.field_readCommentTime = 0;
            bVar.field_readCommentId = 0;
            bVar.field_syncCommentTime = 0;
            bVar.field_syncCommentId = 0;
            bVar.getClass();
            bVar.f218033x = "";
        } else {
            d26 d26Var = new d26();
            try {
                d26Var.parseFrom(jVarS0.field_attrBuf);
            } catch (Exception unused) {
            }
            LinkedList CommentList = d26Var.f396994n;
            o.f(CommentList, "CommentList");
            ListIterator listIterator = CommentList.listIterator(CommentList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                k16 k16Var2 = (k16) objPrevious;
                if (k16Var2.f402813q != 0 && k16Var2.f402808i <= ((e24.b) h0Var.f292782d).field_readCommentTime) {
                    break;
                }
            }
            k16 k16Var3 = (k16) objPrevious;
            if (k16Var3 == null) {
                if (s14.f.f351463b.f()) {
                    LinkedList VisitorList = d26Var.f397006z;
                    o.f(VisitorList, "VisitorList");
                    ListIterator listIterator2 = VisitorList.listIterator(VisitorList.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            objPrevious3 = null;
                            break;
                        }
                        objPrevious3 = listIterator2.previous();
                        k16 k16Var4 = (k16) objPrevious3;
                        if (k16Var4.f402813q != 0 && k16Var4.f402808i <= ((e24.b) h0Var.f292782d).field_readCommentTime) {
                            break;
                        }
                    }
                    k16Var = (k16) objPrevious3;
                } else {
                    LinkedList BubbleList = d26Var.f396996p;
                    o.f(BubbleList, "BubbleList");
                    ListIterator listIterator3 = BubbleList.listIterator(BubbleList.size());
                    while (true) {
                        if (!listIterator3.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator3.previous();
                        k16 k16Var5 = (k16) objPrevious2;
                        if (k16Var5.f402813q != 0 && k16Var5.f402808i <= ((e24.b) h0Var.f292782d).field_readCommentTime) {
                            break;
                        }
                    }
                    k16Var = (k16) objPrevious2;
                }
                k16Var3 = k16Var;
            }
            StringBuilder sb6 = new StringBuilder("updateLastCommentSync will reset to ");
            sb6.append(k16Var3 != null ? Integer.valueOf(k16Var3.f402808i) : null);
            sb6.append(' ');
            sb6.append(k16Var3 != null ? Integer.valueOf(k16Var3.f402813q) : null);
            m2.j(str3, sb6.toString(), null);
            e24.b bVar2 = (e24.b) h0Var.f292782d;
            bVar2.field_readCommentTime = k16Var3 != null ? k16Var3.f402808i : 0;
            bVar2.field_readCommentId = k16Var3 != null ? k16Var3.f402813q : 0;
            bVar2.field_syncCommentTime = k16Var3 != null ? k16Var3.f402808i : 0;
            bVar2.field_syncCommentId = k16Var3 != null ? k16Var3.f402813q : 0;
            String str5 = k16Var3 != null ? k16Var3.f402804e : null;
            if (str5 == null) {
                str5 = "";
            }
            bVar2.getClass();
            bVar2.f218033x = str5;
            Iterator it = CommentList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                k16 k16Var6 = (k16) next;
                if (k16Var6.f402813q != 0 && k16Var6.f402808i > ((e24.b) h0Var.f292782d).field_readCommentTime) {
                    obj = next;
                    break;
                }
            }
            if (((k16) obj) == null) {
                jVarS0.L0(false);
                long j17 = jVarS0.field_storyID;
                int i16 = jVarS0.field_localFlag;
                w.f377876t.i().f218065h.i("MMStoryInfo", "UPDATE MMStoryInfo SET localFlag = " + i16 + " Where storyID = '" + j17 + '\'');
            }
        }
        e24.b bVar3 = (e24.b) h0Var.f292782d;
        if (jVarS0 != null && (str = jVarS0.field_userName) != null) {
            str4 = str;
        }
        bVar3.getClass();
        bVar3.f218034y = str4;
        w.f377876t.f().replace((f0) h0Var.f292782d);
        ah0.v.V(new k(h0Var));
    }

    public final void e(long j16, int i16, String str, String content) throws NoSuchAlgorithmException {
        o.g(content, "content");
        m2.j(f419425h, "deleteComment storyId:" + j16 + " commentId:" + i16 + " sessionId:" + str + " content:" + content, null);
        if (i16 != 0) {
            StringBuilder sb6 = new StringBuilder();
            v vVar = w.f377876t;
            sb6.append(vVar.e());
            sb6.append("");
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime());
            byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            l16 l16Var = new l16();
            l16Var.f403650d = j16;
            l16Var.f403656m = strG;
            l16Var.f403657n = i16;
            l16Var.f403651e = kc.e();
            l16Var.f403655i = 3;
            l16Var.f403661r = str;
            l16Var.f403652f = vVar.e();
            l16Var.f403653g = "";
            f419426i.f402034d.add(l16Var);
            m();
        }
        w.f377876t.l().post(new d(j16, i16, content));
    }

    public final void f(long j16, int i16, String str) {
        int i17;
        e24.j jVarS0 = w.f377876t.i().S0(j16);
        if (jVarS0 == null) {
            return;
        }
        d26 d26Var = new d26();
        try {
            d26Var.parseFrom(jVarS0.field_attrBuf);
        } catch (Exception unused) {
        }
        int i18 = 0;
        LinkedList CommentList = d26Var.f396994n;
        if (i16 != 0) {
            o.f(CommentList, "CommentList");
            Iterator it = CommentList.iterator();
            i17 = 0;
            while (it.hasNext()) {
                if (((k16) it.next()).f402813q == i16) {
                    break;
                } else {
                    i17++;
                }
            }
            i17 = -1;
        } else {
            o.f(CommentList, "CommentList");
            Iterator it5 = CommentList.iterator();
            while (it5.hasNext()) {
                if (x8.D0(((k16) it5.next()).f402809m, str)) {
                    i17 = i18;
                    break;
                }
                i18++;
            }
            i17 = -1;
        }
        if (i17 != -1) {
            CommentList.remove(i17);
            d26Var.f396993m = CommentList.size();
            try {
                jVarS0.field_attrBuf = d26Var.toByteArray();
            } catch (Exception unused2) {
            }
            w.f377876t.i().update(j16, jVarS0);
        }
    }

    public final k16 g(l16 l16Var) {
        k16 k16Var = new k16();
        k16Var.f402803d = l16Var.f403650d;
        k16Var.f402813q = l16Var.f403657n;
        k16Var.f402804e = l16Var.f403652f;
        k16Var.f402805f = l16Var.f403653g;
        k16Var.f402809m = l16Var.f403654h;
        k16Var.f402808i = l16Var.f403651e;
        k16Var.f402816t = l16Var.f403658o;
        k16Var.f402817u = l16Var.f403660q;
        k16Var.f402812p = l16Var.f403663t;
        k16Var.f402811o = l16Var.f403664u;
        return k16Var;
    }

    public final a h(long j16, String content, String toUsername, String str, String storyOwner, int i16) {
        o.g(content, "content");
        o.g(toUsername, "toUsername");
        o.g(storyOwner, "storyOwner");
        m2.j(f419425h, "postComment: " + j16 + ' ' + content + ' ' + toUsername, null);
        return i(this, j16, toUsername, content, false, false, str, storyOwner, i16, 0, 256, null);
    }

    public final void j(r listener) {
        o.g(listener, "listener");
        f419430p.remove(listener);
    }

    public final void k(h26 h26Var) {
        Object next;
        Object next2;
        boolean z16;
        Object obj;
        Object next3;
        k16 k16Var = new k16();
        long j16 = h26Var.f400487d;
        k16Var.f402803d = j16;
        i26 i26Var = h26Var.f400489f;
        k16Var.f402813q = i26Var.f401296o;
        k16Var.f402804e = i26Var.f401289e;
        k16Var.f402805f = i26Var.f401290f;
        k16Var.f402809m = i26Var.f401293i;
        k16Var.f402808i = i26Var.f401295n;
        k16Var.f402816t = i26Var.f401301t;
        k16Var.f402812p = i26Var.f401297p;
        if (i26Var.f401294m == 7) {
            k16Var.f402811o = 4;
        }
        e24.j jVarS0 = w.f377876t.i().S0(j16);
        if (jVarS0 == null) {
            o(h26Var.f400489f.f401300s);
            return;
        }
        d26 d26Var = new d26();
        try {
            d26Var.parseFrom(jVarS0.field_attrBuf);
        } catch (Exception unused) {
        }
        boolean zK0 = x8.K0(k16Var.f402809m);
        LinkedList BubbleList = d26Var.f396996p;
        LinkedList CommentList = d26Var.f396994n;
        LinkedList VisitorList = d26Var.f397006z;
        if (zK0 && k16Var.f402811o == 4) {
            o.f(VisitorList, "VisitorList");
            Iterator it = VisitorList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
                k16 k16Var2 = (k16) next3;
                if (k16Var2.f402813q == k16Var.f402813q || x8.D0(k16Var2.f402804e, k16Var.f402804e)) {
                    break;
                }
            }
            if (((k16) next3) == null) {
                VisitorList.add(k16Var);
                z16 = true;
            }
            z16 = false;
        } else if (x8.K0(k16Var.f402809m)) {
            if (k16Var.f402813q != 0) {
                o.f(BubbleList, "BubbleList");
                Iterator it5 = BubbleList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it5.next();
                        if (((k16) next2).f402813q == k16Var.f402813q) {
                            break;
                        }
                    }
                }
                if (((k16) next2) == null) {
                    BubbleList.add(k16Var);
                }
                z16 = false;
            } else {
                BubbleList.add(k16Var);
            }
            z16 = true;
        } else {
            if (k16Var.f402813q != 0) {
                o.f(CommentList, "CommentList");
                Iterator it6 = CommentList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it6.next();
                        if (((k16) next).f402813q == k16Var.f402813q) {
                            break;
                        }
                    }
                }
                if (((k16) next) == null) {
                    CommentList.add(k16Var);
                }
                z16 = false;
            } else {
                CommentList.add(k16Var);
            }
            z16 = true;
        }
        o.f(VisitorList, "VisitorList");
        Iterator it7 = VisitorList.iterator();
        while (true) {
            if (!it7.hasNext()) {
                obj = null;
                break;
            }
            Object next4 = it7.next();
            if (x8.D0(((k16) next4).f402804e, k16Var.f402804e)) {
                obj = next4;
                break;
            }
        }
        if (((k16) obj) == null) {
            VisitorList.add(k16Var);
        }
        if (z16) {
            d26Var.f396993m = CommentList.size();
            d26Var.f396995o = BubbleList.size();
            d26Var.f397005y = VisitorList.size();
            try {
                jVarS0.field_attrBuf = d26Var.toByteArray();
            } catch (Exception unused2) {
            }
            v vVar = w.f377876t;
            if (x8.D0(vVar.e(), jVarS0.field_userName)) {
                jVarS0.L0(true);
            }
            vVar.i().update(j16, jVarS0);
        }
    }

    public final boolean l(long j16, a commentDetail) {
        o.g(commentDetail, "commentDetail");
        h0 h0Var = new h0();
        v vVar = w.f377876t;
        e24.b bVarG0 = vVar.f().G0(j16);
        h0Var.f292782d = bVarG0;
        if (bVarG0 == null) {
            e24.b bVar = new e24.b();
            h0Var.f292782d = bVar;
            bVar.field_storyId = j16;
        }
        e24.b bVar2 = (e24.b) h0Var.f292782d;
        int i16 = bVar2.field_readCommentId;
        int i17 = commentDetail.f419401e;
        if (i16 != i17) {
            int i18 = bVar2.field_readCommentTime;
            int i19 = commentDetail.f419399c;
            if (i18 < i19) {
                bVar2.field_readCommentId = i17;
                bVar2.field_readCommentTime = i19;
                bVar2.getClass();
                String str = commentDetail.f419397a;
                o.g(str, "<set-?>");
                bVar2.f218033x = str;
                e24.b bVar3 = (e24.b) h0Var.f292782d;
                String str2 = commentDetail.f419407k;
                bVar3.getClass();
                o.g(str2, "<set-?>");
                bVar3.f218034y = str2;
                vVar.f().update((f0) h0Var.f292782d, new String[0]);
                ah0.v.V(new i(h0Var));
                return true;
            }
        }
        return false;
    }

    public final void m() {
        ArrayList arrayList = new ArrayList();
        j16 j16Var = f419426i;
        int size = j16Var.f402034d.size();
        for (int i16 = 0; i16 < size; i16++) {
            l16 l16Var = (l16) j16Var.f402034d.get(i16);
            int i17 = l16Var.f403655i;
            if (i17 == 1 || i17 == 3) {
                int i18 = l16Var.f403651e;
                int iE = kc.e();
                n.f377868a.a();
                if (i18 > iE - 86400) {
                    arrayList.add(l16Var);
                }
            }
        }
        j16Var.f402034d.clear();
        j16Var.f402034d.addAll(arrayList);
        f419429o++;
        if (arrayList.size() == 0) {
            f419429o = -1;
            return;
        }
        f419429o %= arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        int i19 = 0;
        for (Object obj : arrayList) {
            int i26 = i19 + 1;
            if (i19 < 0) {
                c0.p();
                throw null;
            }
            if (i19 >= f419429o && ((l16) obj).f403659p < f419424g) {
                arrayList2.add(obj);
            }
            i19 = i26;
        }
        l16 l16Var2 = (l16) ph5.n0.X(arrayList2);
        String str = f419425h;
        if (l16Var2 == null || l16Var2.f403655i != 1) {
            if (l16Var2 == null || l16Var2.f403655i != 3) {
                return;
            }
            m2.j(str, "deleteCommentToRemote " + l16Var2.f403653g + ' ' + l16Var2.f403650d + ' ' + l16Var2.f403657n + ' ' + l16Var2.f403651e, null);
            f419427m = l16Var2;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new w14.n(l16Var2.f403650d, 2, l16Var2.f403657n));
            j1.n().f345592b.g(new w14.e(arrayList3, new ArrayList()));
            return;
        }
        m2.j(str, "postCommentToRemote " + l16Var2.f403653g + ' ' + l16Var2.f403650d + ' ' + l16Var2.f403658o + ' ' + l16Var2.f403651e, null);
        f419427m = l16Var2;
        k16 k16VarG = g(l16Var2);
        String str2 = k16VarG.f402809m;
        if (str2 == null || str2.length() == 0) {
            g0.INSTANCE.B(994L, 2L, 1L);
        } else {
            g0.INSTANCE.B(994L, 1L, 1L);
        }
        s1 s1Var = j1.n().f345592b;
        String clientId = l16Var2.f403656m;
        o.f(clientId, "clientId");
        s1Var.g(new w14.b(clientId, k16VarG, l16Var2.f403661r, f419428n));
    }

    public final void n(boolean z16, boolean z17) {
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        boolean zE = ke0.a.g().e(352279, 266241);
        m2.j(f419425h, "updateCommentRead: " + zE + ", " + z16, null);
        if (zE != z16 || z17) {
            ah0.v.V(new j(z16));
        }
    }

    public final void o(d26 d26Var) {
        if (d26Var != null) {
            v vVar = w.f377876t;
            e24.j jVarS0 = vVar.i().S0(d26Var.f396987d);
            if (jVarS0 == null) {
                jVarS0 = new e24.j();
            }
            if (x8.D0(vVar.e(), jVarS0.field_userName)) {
                jVarS0.L0(true);
            }
            e0.f377849a.c(jVarS0, d26Var, x8.D0(vVar.e(), d26Var.f396988e) ? 4 : 8);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        int i18;
        o.g(scene, "scene");
        int type = scene.getType();
        String str2 = f419425h;
        m2.j(str2, "onSceneEnd " + i16 + ", " + i17 + ", " + str + ", " + type, null);
        long j16 = 100;
        int i19 = f419424g;
        if (type != 354) {
            if (type == 764 && (((w14.e) scene).K() instanceof w14.n)) {
                if (i16 == 0 && i17 == 0) {
                    StringBuilder sb6 = new StringBuilder("delete comment success ");
                    l16 l16Var = f419427m;
                    sb6.append(l16Var != null ? l16Var.f403654h : null);
                    m2.j(str2, sb6.toString(), null);
                    l16 l16Var2 = f419427m;
                    if (l16Var2 != null) {
                        l16Var2.f403655i = 4;
                    }
                    f419427m = null;
                } else {
                    StringBuilder sb7 = new StringBuilder("delete comment fail ");
                    l16 l16Var3 = f419427m;
                    sb7.append(l16Var3 != null ? l16Var3.f403654h : null);
                    m2.j(str2, sb7.toString(), null);
                    l16 l16Var4 = f419427m;
                    i18 = l16Var4 != null ? l16Var4.f403659p : 0;
                    if (i16 == 4) {
                        if (l16Var4 != null) {
                            l16Var4.f403659p = i19;
                        }
                    } else if (l16Var4 != null) {
                        l16Var4.f403659p = i18 + 1;
                    }
                    f419427m = null;
                    j16 = 60000;
                }
                w.f377876t.l().postDelayed(g.f419416d, j16);
                return;
            }
            return;
        }
        w14.b bVar = (w14.b) scene;
        com.tencent.mm.protobuf.f fVar = bVar.f388408f.f66621b.f66604a;
        o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryCommentResponse");
        n16 n16Var = (n16) fVar;
        LinkedList linkedList = f419432r;
        a aVar = bVar.f388407e;
        if (i16 == 0 && i17 == 0) {
            StringBuilder sb8 = new StringBuilder("post comment success ");
            l16 l16Var5 = f419427m;
            sb8.append(l16Var5 != null ? l16Var5.f403654h : null);
            sb8.append(' ');
            sb8.append(n16Var.f405316e);
            m2.j(str2, sb8.toString(), null);
            w.f377876t.l().post(new e(n16Var));
            if (aVar != null) {
                aVar.f419401e = n16Var.f405316e;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((p) it.next()).invoke(Boolean.TRUE, Long.valueOf(aVar != null ? aVar.f419400d : 0L));
            }
            l16 l16Var6 = f419427m;
            if (l16Var6 != null) {
                l16Var6.f403657n = n16Var.f405316e;
            }
            if (l16Var6 != null) {
                l16Var6.f403655i = 2;
            }
            f419427m = null;
        } else {
            StringBuilder sb9 = new StringBuilder("post comment fail ");
            l16 l16Var7 = f419427m;
            sb9.append(l16Var7 != null ? l16Var7.f403654h : null);
            m2.j(str2, sb9.toString(), null);
            l16 l16Var8 = f419427m;
            i18 = l16Var8 != null ? l16Var8.f403659p : 0;
            if (i16 == 4) {
                if (l16Var8 != null) {
                    l16Var8.f403659p = i19;
                }
            } else if (l16Var8 != null) {
                l16Var8.f403659p = i18 + 1;
            }
            f419427m = null;
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((p) it5.next()).invoke(Boolean.FALSE, Long.valueOf(aVar != null ? aVar.f419400d : 0L));
            }
            j16 = 300000;
        }
        w.f377876t.l().postDelayed(f.f419415d, j16);
    }
}
