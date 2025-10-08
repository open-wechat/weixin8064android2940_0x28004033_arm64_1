package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a40;
import com.tencent.mm.plugin.finder.storage.b40;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m1 {

    /* renamed from: g */
    public static final g1 f281150g = new g1(null);

    /* renamed from: h */
    public static final m1 f281151h = new m1();

    /* renamed from: a */
    public final pj0.o f281152a = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finder_action_like_post_quene"));

    /* renamed from: b */
    public final ConcurrentLinkedQueue f281153b;

    /* renamed from: c */
    public final ConcurrentHashMap f281154c;

    /* renamed from: d */
    public final ConcurrentHashMap f281155d;

    /* renamed from: e */
    public final HashMap f281156e;

    /* renamed from: f */
    public final Runnable f281157f;

    public m1() {
        try {
            Iterator it = ((ArrayList) ((b40) ((oh5.n) ((w6) bv4.n0.c(w6.class)).f217486v).getValue()).x0()).iterator();
            while (it.hasNext()) {
                a40 a40Var = (a40) it.next();
                this.f281156e.put(Long.valueOf(a40Var.field_localId), a40Var);
            }
        } catch (Throwable th6) {
            m2.n("Finder.FinderLikeActionMgr", th6, "restoreLocalLikeFeed", new Object[0]);
        }
        this.f281153b = new ConcurrentLinkedQueue();
        this.f281154c = new ConcurrentHashMap();
        this.f281155d = new ConcurrentHashMap();
        this.f281156e = new HashMap();
        this.f281157f = new l1(this);
    }

    public static void c(m1 m1Var, FinderItem feed, boolean z16, boolean z17, int i16, int i17, h1 h1Var, al2 contextObj, String str, int i18, Object obj) {
        int i19 = (i18 & 16) != 0 ? 0 : i17;
        h1 h1Var2 = (i18 & 32) != 0 ? null : h1Var;
        String str2 = (i18 & 128) != 0 ? "" : str;
        m1Var.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        m2.j("Finder.FinderLikeActionMgr", "dolike " + feed.getUserName() + ' ' + z16, null);
        long j16 = feed.field_id;
        f1 f1Var = new f1(feed, j16, feed.getObjectNonceId(), z16, z17, i16, i19, h1Var2, contextObj);
        if (str2 == null) {
            str2 = "";
        }
        f1Var.f281103l = str2;
        m1Var.f281154c.put(Long.valueOf(j16), f1Var);
        m1Var.f(f1Var);
    }

    public final void a(LinkedList newList) {
        Object next;
        kotlin.jvm.internal.o.g(newList, "newList");
        synchronized (newList) {
            Iterator it = newList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((FinderCommentInfo) next).getUsername(), nt0.w1.s())) {
                        break;
                    }
                }
            }
            if (((FinderCommentInfo) next) == null) {
                FinderCommentInfo finderCommentInfo = new FinderCommentInfo();
                finderCommentInfo.setUsername(nt0.w1.s());
                finderCommentInfo.setNickname(nt0.w1.m());
                finderCommentInfo.setHeadUrl("");
                newList.add(0, finderCommentInfo);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(long r6, com.tencent.mm.plugin.finder.storage.ld0 r8, int r9) {
        /*
            r5 = this;
            java.lang.String r0 = "commentObj"
            kotlin.jvm.internal.o.g(r8, r0)
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L10
            int r6 = r8.getLikeCount()
            return r6
        L10:
            int r0 = r8.getLikeFlag()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1a
            r0 = r2
            goto L1b
        L1a:
            r0 = r1
        L1b:
            com.tencent.mm.plugin.finder.storage.a20 r3 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r3 = r3.j()
            java.lang.Object r3 = r3.p()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.util.concurrent.ConcurrentHashMap r4 = r5.f281155d
            if (r3 == r2) goto L58
            int r3 = com.tencent.mm.plugin.finder.storage.a20.I
            if (r3 != r2) goto L58
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.Object r6 = r4.get(r6)
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6
            if (r6 == 0) goto L7c
            jm2.i1 r7 = new jm2.i1
            long r3 = r8.y0()
            r7.<init>(r3, r2, r2)
            java.lang.Object r6 = r6.get(r7)
            jm2.v1 r6 = (jm2.v1) r6
            if (r6 == 0) goto L7c
            jm2.w1 r7 = jm2.w1.f281224d
            jm2.w1 r6 = r6.f281213g
            if (r6 != r7) goto L7d
        L56:
            r1 = r2
            goto L7d
        L58:
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.Object r6 = r4.get(r6)
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6
            if (r6 == 0) goto L7c
            jm2.i1 r7 = new jm2.i1
            long r3 = r8.y0()
            r7.<init>(r3, r9, r2)
            java.lang.Object r6 = r6.get(r7)
            jm2.v1 r6 = (jm2.v1) r6
            if (r6 == 0) goto L7c
            jm2.w1 r7 = jm2.w1.f281224d
            jm2.w1 r6 = r6.f281213g
            if (r6 != r7) goto L7d
            goto L56
        L7c:
            r1 = r0
        L7d:
            if (r0 == 0) goto L87
            if (r0 == r1) goto L87
            int r6 = r8.getLikeCount()
            int r6 = r6 - r2
            return r6
        L87:
            if (r0 != 0) goto L91
            if (r0 == r1) goto L91
            int r6 = r8.getLikeCount()
            int r6 = r6 + r2
            return r6
        L91:
            int r6 = r8.getLikeCount()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.m1.b(long, com.tencent.mm.plugin.finder.storage.ld0, int):int");
    }

    public final void d(long j16, String objectNonceId, ld0 comment, w1 likeType, int i16, h1 h1Var, al2 contextObj, boolean z16, com.tencent.mm.protobuf.g gVar, int i17, String str) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(comment, "comment");
        kotlin.jvm.internal.o.g(likeType, "likeType");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        m2.j("Finder.FinderLikeActionMgr", "doLikeBullet " + j16 + " comment:" + comment + " likeType:" + likeType + " scene " + i16, null);
        e(j16, objectNonceId, comment, likeType, i16, h1Var, contextObj, z16, gVar, i17, str);
    }

    public final void e(long j16, String objectNonceId, ld0 comment, w1 likeType, int i16, h1 h1Var, al2 contextObj, boolean z16, com.tencent.mm.protobuf.g gVar, int i17, String str) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(comment, "comment");
        kotlin.jvm.internal.o.g(likeType, "likeType");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        m2.j("Finder.FinderLikeActionMgr", "doLikeComment " + j16 + " comment:" + comment + " likeType:" + likeType + " scene " + i16, null);
        v1 v1Var = new v1(j16, objectNonceId, comment, likeType, i16, h1Var, contextObj, z16, gVar, i17, str);
        ConcurrentHashMap concurrentHashMap = this.f281155d;
        Long lValueOf = Long.valueOf(j16);
        Object concurrentHashMap2 = concurrentHashMap.get(lValueOf);
        if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
            concurrentHashMap2 = objPutIfAbsent;
        }
        ((ConcurrentHashMap) concurrentHashMap2).put(new i1(comment.y0(), i16, q1.a(likeType)), v1Var);
        f(v1Var);
    }

    public final void f(r rVar) {
        this.f281152a.b(new p1(rVar), new j1(this, rVar));
    }

    public final int g(FinderObject feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (!((Boolean) a20.f118939a.O0().p()).booleanValue() && feed.getId() != 0) {
            boolean z16 = false;
            boolean z17 = feed.getLikeFlag() == 1;
            f1 f1Var = (f1) this.f281154c.get(Long.valueOf(feed.getId()));
            if (f1Var == null) {
                z16 = z17;
            } else if (f1Var.f281098g && !f1Var.f281099h) {
                z16 = true;
            }
            return (!z17 || z17 == z16) ? (z17 || z17 == z16) ? feed.getFriendLikeCount() : feed.getFriendLikeCount() + 1 : feed.getFriendLikeCount() - 1;
        }
        return feed.getFriendLikeCount();
    }

    public final LinkedList h(FinderObject feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (((Boolean) a20.f118939a.O0().p()).booleanValue()) {
            LinkedList<FinderCommentInfo> likeList = feed.getLikeList();
            kotlin.jvm.internal.o.f(likeList, "getLikeList(...)");
            return likeList;
        }
        if (feed.getId() == 0) {
            LinkedList<FinderCommentInfo> likeList2 = feed.getLikeList();
            kotlin.jvm.internal.o.f(likeList2, "getLikeList(...)");
            return likeList2;
        }
        boolean z16 = false;
        boolean z17 = feed.getLikeFlag() == 1;
        f1 f1Var = (f1) this.f281154c.get(Long.valueOf(feed.getId()));
        if (f1Var == null) {
            z16 = z17;
        } else if (f1Var.f281098g && !f1Var.f281099h) {
            z16 = true;
        }
        if (z17 && z17 != z16) {
            LinkedList<FinderCommentInfo> likeList3 = feed.getLikeList();
            kotlin.jvm.internal.o.f(likeList3, "getLikeList(...)");
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(likeList3);
            o(linkedList);
            return linkedList;
        }
        if (z17 || z17 == z16) {
            LinkedList<FinderCommentInfo> likeList4 = feed.getLikeList();
            kotlin.jvm.internal.o.f(likeList4, "getLikeList(...)");
            return likeList4;
        }
        LinkedList<FinderCommentInfo> likeList5 = feed.getLikeList();
        kotlin.jvm.internal.o.f(likeList5, "getLikeList(...)");
        LinkedList linkedList2 = new LinkedList();
        linkedList2.addAll(likeList5);
        a(linkedList2);
        return linkedList2;
    }

    public final boolean i(long j16, ld0 commentObj, int i16) {
        v1 v1Var;
        boolean z16;
        v1 v1Var2;
        kotlin.jvm.internal.o.g(commentObj, "commentObj");
        if (j16 == 0) {
            return commentObj.getLikeFlag() == 1;
        }
        boolean z17 = commentObj.getLikeFlag() == 1;
        int iIntValue = ((Number) a20.f118939a.j().p()).intValue();
        ConcurrentHashMap concurrentHashMap = this.f281155d;
        if (iIntValue == 1 || a20.I != 1) {
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j16));
            if (concurrentHashMap2 != null && (v1Var = (v1) concurrentHashMap2.get(new i1(commentObj.y0(), i16, 1))) != null) {
                w1 w1Var = w1.f281224d;
                w1 w1Var2 = v1Var.f281213g;
                z16 = w1Var2 == w1Var;
                StringBuilder sb6 = new StringBuilder(" get from cache ");
                sb6.append(w1Var2);
                sb6.append(' ');
                z17 = z16;
            }
        } else {
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j16));
            if (concurrentHashMap3 != null && (v1Var2 = (v1) concurrentHashMap3.get(new i1(commentObj.y0(), 1, 1))) != null) {
                w1 w1Var3 = w1.f281224d;
                w1 w1Var4 = v1Var2.f281213g;
                z16 = w1Var4 == w1Var3;
                StringBuilder sb7 = new StringBuilder(" get from cache ");
                sb7.append(w1Var4);
                sb7.append(' ');
                z17 = z16;
            }
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return z17;
    }

    public final boolean j(long j16, ld0 commentObj) {
        v1 v1Var;
        kotlin.jvm.internal.o.g(commentObj, "commentObj");
        if (j16 == 0) {
            return commentObj.D0().getRecommend_flag() == 1;
        }
        boolean z16 = commentObj.D0().getRecommend_flag() == 1;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f281155d.get(Long.valueOf(j16));
        if (concurrentHashMap != null && (v1Var = (v1) concurrentHashMap.get(new i1(commentObj.y0(), 2, 9))) != null) {
            w1 w1Var = w1.f281227g;
            w1 w1Var2 = v1Var.f281213g;
            boolean z17 = w1Var2 == w1Var;
            Objects.toString(w1Var2);
            z16 = z17;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return z16;
    }

    public final oh5.l k(FinderObject feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (((Boolean) a20.f118939a.O0().p()).booleanValue()) {
            return new oh5.l(Boolean.valueOf(feed.getLikeFlag() != 0), Boolean.valueOf(feed.getLikeFlag() == 2));
        }
        if (feed.getId() == 0) {
            return new oh5.l(Boolean.valueOf(feed.getLikeFlag() != 0), Boolean.valueOf(feed.getLikeFlag() == 2));
        }
        boolean z16 = feed.getLikeFlag() != 0;
        boolean z17 = feed.getLikeFlag() == 2;
        f1 f1Var = (f1) this.f281154c.get(Long.valueOf(feed.getId()));
        if (f1Var != null) {
            z16 = f1Var.f281098g;
            z17 = f1Var.f281099h;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return new oh5.l(Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    public final int l(FinderObject f16) {
        FinderItem finderItemH;
        FinderObject feedObject;
        kotlin.jvm.internal.o.g(f16, "f");
        a20 a20Var = a20.f118939a;
        if (!((Boolean) a20Var.O0().p()).booleanValue() && f16.getId() != 0) {
            if ((((Number) a20Var.K().p()).intValue() == 1) && (finderItemH = cl2.k.f24702a.h(f16.getId())) != null && (feedObject = finderItemH.getFeedObject()) != null) {
                f16 = feedObject;
            }
            boolean z16 = f16.getLikeFlag() != 0;
            f1 f1Var = (f1) this.f281154c.get(Long.valueOf(f16.getId()));
            boolean z17 = f1Var != null ? f1Var.f281098g : z16;
            return (!z16 || z16 == z17) ? (z16 || z16 == z17) ? f16.getLikeCount() : f16.getLikeCount() + 1 : f16.getLikeCount() - 1;
        }
        return f16.getLikeCount();
    }

    public final void m(f1 action) {
        kotlin.jvm.internal.o.g(action, "action");
        ConcurrentHashMap concurrentHashMap = this.f281154c;
        long j16 = action.f281096e;
        f1 f1Var = (f1) concurrentHashMap.get(Long.valueOf(j16));
        if (f1Var != null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (action.f281177c >= f1Var.f281177c) {
                concurrentHashMap.remove(Long.valueOf(j16));
            }
        }
    }

    public final void n(v1 action, int i16) {
        kotlin.jvm.internal.o.g(action, "action");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f281155d.get(Long.valueOf(action.f281210d));
        if (concurrentHashMap != null) {
            i1 i1Var = new i1(action.f281212f.y0(), action.f281214h, i16);
            v1 v1Var = (v1) concurrentHashMap.get(i1Var);
            if (v1Var != null) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (action.f281177c >= v1Var.f281177c) {
                    concurrentHashMap.remove(i1Var);
                }
            }
        }
    }

    public final void o(LinkedList newList) {
        kotlin.jvm.internal.o.g(newList, "newList");
        ah0.v.c0(newList, k1.f281123d);
    }

    public final void p() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f281153b;
        r rVar = (r) concurrentLinkedQueue.poll();
        if (rVar == null) {
            return;
        }
        boolean zB = rVar.b();
        m2.j("Finder.FinderLikeActionMgr", "tryNext isValid:" + zB + " action:" + rVar + " size:" + concurrentLinkedQueue.size(), null);
        if (zB) {
            f(rVar);
        } else {
            p();
        }
    }
}
