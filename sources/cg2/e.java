package cg2;

import ah0.v;
import bv4.n0;
import cl2.k;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import dz0.w6;
import g32.w3;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.al2;
import wq4.jp1;
import wq4.nk2;
import wq4.y71;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: b */
    public static boolean f23655b;

    /* renamed from: a */
    public static final e f23654a = new e();

    /* renamed from: c */
    public static final ConcurrentHashMap f23656c = new ConcurrentHashMap();

    /* renamed from: d */
    public static long f23657d = System.currentTimeMillis();

    /* renamed from: e */
    public static final g f23658e = h.a(d.f23653d);

    public static final String a(e eVar, long j16, String str) {
        FinderObject finderObject = (FinderObject) f23656c.get(eVar.f(j16, str));
        if (finderObject == null) {
            return "";
        }
        m2.j("NearbyEnterTargetLiveRoomChecker", "getTargetLiveId return for hit cache.", null);
        jp1 liveInfo = finderObject.getLiveInfo();
        return String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
    }

    public static final void b(e eVar, long j16, FinderObject finderObject) {
        synchronized (eVar.e()) {
            LinkedList linkedList = (LinkedList) f23654a.e().remove(Long.valueOf(j16));
            if (linkedList != null) {
                m2.j("NearbyEnterTargetLiveRoomChecker", "invokeFinderObjectCallback " + j16 + " size:" + linkedList.size(), null);
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    l lVar = (l) ((WeakReference) it.next()).get();
                    if (lVar != null) {
                        lVar.invoke(finderObject);
                    } else {
                        m2.j("NearbyEnterTargetLiveRoomChecker", "invokeFinderObjectCallback callback is null!", null);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v67, types: [com.tencent.mm.protocal.protobuf.FinderObject] */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r1v30, types: [v52.f1] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    /* JADX WARN: Type inference failed for: r1v48, types: [v52.f1] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.tencent.mm.protobuf.e, wq4.zg0] */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.tencent.mm.protobuf.e, wq4.zg0] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v11, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.xz3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(cg2.e r36, android.app.Activity r37, int r38, long r39, java.lang.String r41, java.lang.String r42, java.lang.String r43, long r44, di5.l r46, int r47, java.lang.Object r48) {
        /*
            Method dump skipped, instructions count: 1502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cg2.e.d(cg2.e, android.app.Activity, int, long, java.lang.String, java.lang.String, java.lang.String, long, di5.l, int, java.lang.Object):void");
    }

    public void c(MMActivity mMActivity, long j16, String str, boolean z16, int i16, l lVar) {
        f0 f0Var;
        FinderItem finderItemH;
        String str2 = str;
        if (j16 == -1 || j16 == 0) {
            m2.s("NearbyEnterTargetLiveRoomChecker", "checkEnterTargetLiveRoom return for targetObjectId:" + j16, null);
            return;
        }
        m2.j("NearbyEnterTargetLiveRoomChecker", "checkEnterTargetLiveRoom activity:" + mMActivity + ", checkCache:" + z16 + ", targetObjectId:" + j16 + " targetObjectNonceId:" + str2, null);
        if (z16 && (finderItemH = k.f24702a.h(j16)) != null) {
            if (lVar != null) {
                lVar.invoke(finderItemH.getFeedObject());
                return;
            }
            return;
        }
        al2 al2Var = new al2();
        al2Var.set(7, Integer.valueOf(i16));
        al2Var.set(5, Integer.valueOf(i16));
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        StringBuilder sb6 = new StringBuilder("fetchTargetLiveRoomObject activity:");
        sb6.append(mMActivity);
        sb6.append(", objectId:");
        sb6.append(j16);
        sb6.append(" objectNonceId:");
        sb6.append(str3);
        sb6.append(",onGetFinderObjectCallback is null:");
        sb6.append(lVar == null);
        m2.j("NearbyEnterTargetLiveRoomChecker", sb6.toString(), null);
        f23657d = System.currentTimeMillis();
        FinderObject finderObject = (FinderObject) f23656c.get(f(j16, str3));
        if (finderObject != null) {
            m2.j("NearbyEnterTargetLiveRoomChecker", "fetchTargetLiveRoomObject fetch time:" + (System.currentTimeMillis() - f23657d), null);
            if (lVar != null) {
                lVar.invoke(finderObject);
            }
            m2.j("NearbyEnterTargetLiveRoomChecker", "fetchTargetLiveRoomObject return for hit cache.", null);
            return;
        }
        if (lVar != null) {
            synchronized (e()) {
                e eVar = f23654a;
                LinkedList linkedList = (LinkedList) eVar.e().get(Long.valueOf(j16));
                if (linkedList != null) {
                    linkedList.add(new WeakReference(lVar));
                    m2.j("NearbyEnterTargetLiveRoomChecker", "setFinderObjectCallback add " + j16 + " onGetFinderObjectCallback size:" + linkedList.size(), null);
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    HashMap mapE = eVar.e();
                    Long lValueOf = Long.valueOf(j16);
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(new WeakReference(lVar));
                    mapE.put(lValueOf, linkedList2);
                    m2.j("NearbyEnterTargetLiveRoomChecker", "setFinderObjectCallback put " + j16 + " onGetFinderObjectCallback", null);
                }
            }
        }
        if (f23655b) {
            m2.j("NearbyEnterTargetLiveRoomChecker", "fetchTargetLiveRoomObject return for isFetchTargetFeed:" + f23655b + '.', null);
            return;
        }
        f23655b = true;
        ma5.g gVarJ = new w3(j16, str3, 0, 2, "", true, null, null, 0L, null, false, false, null, al2Var, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67067840, null).j();
        if (mMActivity != null) {
            gVarJ.m(mMActivity);
        }
        gVarJ.s(new c(j16, str3));
    }

    public final HashMap e() {
        return (HashMap) ((n) f23658e).getValue();
    }

    public final String f(long j16, String str) {
        return j16 + '-' + str;
    }

    public final y71 g() {
        nk2 nk2VarS = ((w6) n0.c(w6.class)).ke().S("NearbyLiveTab");
        boolean z16 = nk2VarS != null;
        y71 y71Var = new y71();
        if (nk2VarS != null) {
            y71Var.set(0, Long.valueOf(nk2VarS.getLong(3)));
            y71Var.set(1, nk2VarS.getString(8));
            y71Var.set(2, nk2VarS.getByteString(7));
            if (g12.g.f235098a.b()) {
                y71Var.set(3, "FinderLiveEntrance");
            } else {
                y71Var.set(3, "NearbyEntrance");
            }
        }
        StringBuilder sb6 = new StringBuilder("getRedDotInfo isEnterRequest=");
        sb6.append(z16);
        sb6.append(" tab_tips_path=");
        sb6.append(y71Var.getString(3));
        sb6.append("  tabTipsByPassInfo=");
        sb6.append(y71Var.getByteString(2) != null);
        sb6.append(" objectId=");
        sb6.append(v.t(y71Var.getLong(0)));
        sb6.append(' ');
        m2.j("NearbyEnterTargetLiveRoomChecker", sb6.toString(), null);
        return y71Var;
    }
}
