package rg2;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$feedUpdateEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$finderNearbyInsertEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$finderNearbyRefreshEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$liveScrollSquareEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$liveSquareStatusEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$uninterestEventListener$1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.NewEntranceItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.LiveVerticalStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.refreshloader.FinderLiveSquareRefreshHeader;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.b3;
import sf2.j5;
import wq4.a02;
import wq4.ac2;
import wq4.al2;
import wq4.d22;
import wq4.i14;
import wq4.o22;
import wq4.p22;
import wq4.r22;
import wq4.y71;
import wq4.yb2;

/* loaded from: classes9.dex */
public final class z1 {
    public final yc2.d A;
    public final sg2.e B;
    public yf2.e C;
    public final List D;
    public final oh5.g E;
    public String F;
    public String G;
    public long H;
    public long I;

    /* renamed from: J */
    public long f345862J;
    public boolean K;
    public long L;
    public int M;
    public final com.tencent.mm.protobuf.g N;
    public final oh5.g O;
    public final boolean P;
    public final int Q;
    public final String R;
    public final oh5.g S;
    public final oh5.g T;
    public com.tencent.mm.protobuf.g U;
    public final LiveEntranceFragmentViewCallback$finderNearbyRefreshEventListener$1 V;
    public long W;
    public int X;
    public y71 Y;
    public a02 Z;

    /* renamed from: a */
    public final MMActivity f345863a;

    /* renamed from: a0 */
    public long f345864a0;

    /* renamed from: b */
    public final Fragment f345865b;

    /* renamed from: b0 */
    public boolean f345866b0;

    /* renamed from: c */
    public final View f345867c;

    /* renamed from: c0 */
    public boolean f345868c0;

    /* renamed from: d */
    public final al2 f345869d;

    /* renamed from: d0 */
    public final LiveEntranceFragmentViewCallback$liveSquareStatusEventListener$1 f345870d0;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f345871e;

    /* renamed from: e0 */
    public final LiveEntranceFragmentViewCallback$liveScrollSquareEventListener$1 f345872e0;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f345873f;

    /* renamed from: f0 */
    public ac2 f345874f0;

    /* renamed from: g */
    public boolean f345875g;

    /* renamed from: g0 */
    public boolean f345876g0;

    /* renamed from: h */
    public boolean f345877h;

    /* renamed from: h0 */
    public final LiveEntranceFragmentViewCallback$finderNearbyInsertEventListener$1 f345878h0;

    /* renamed from: i */
    public boolean f345879i;

    /* renamed from: i0 */
    public final LiveEntranceFragmentViewCallback$uninterestEventListener$1 f345880i0;

    /* renamed from: j */
    public FinderParentRecyclerView f345881j;

    /* renamed from: j0 */
    public final LiveEntranceFragmentViewCallback$feedUpdateEventListener$1 f345882j0;

    /* renamed from: k */
    public FinderLiveSquareRefreshHeader f345883k;

    /* renamed from: k0 */
    public int f345884k0;

    /* renamed from: l */
    public LiveVerticalStaggeredGridLayoutManager f345885l;

    /* renamed from: l0 */
    public int f345886l0;

    /* renamed from: m */
    public final ArrayList f345887m;

    /* renamed from: m0 */
    public long f345888m0;

    /* renamed from: n */
    public tg2.h f345889n;

    /* renamed from: n0 */
    public String f345890n0;

    /* renamed from: o */
    public NewEntranceItemConvertFactory f345891o;

    /* renamed from: p */
    public WxRefreshLayout f345892p;

    /* renamed from: q */
    public ViewGroup f345893q;

    /* renamed from: r */
    public View f345894r;

    /* renamed from: s */
    public final y2 f345895s;

    /* renamed from: t */
    public tg2.m f345896t;

    /* renamed from: u */
    public int f345897u;

    /* renamed from: v */
    public fg2.i0 f345898v;

    /* renamed from: w */
    public long f345899w;

    /* renamed from: x */
    public boolean f345900x;

    /* renamed from: y */
    public ac2 f345901y;

    /* renamed from: z */
    public boolean f345902z;

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Type inference failed for: r11v14, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$liveSquareStatusEventListener$1] */
    /* JADX WARN: Type inference failed for: r11v15, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$liveScrollSquareEventListener$1] */
    /* JADX WARN: Type inference failed for: r11v16, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$finderNearbyInsertEventListener$1] */
    /* JADX WARN: Type inference failed for: r11v17, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$uninterestEventListener$1] */
    /* JADX WARN: Type inference failed for: r11v18, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$feedUpdateEventListener$1] */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragmentViewCallback$finderNearbyRefreshEventListener$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public z1(final com.tencent.mm.ui.MMActivity r9, androidx.fragment.app.Fragment r10, rg2.k r11, android.view.View r12, wq4.al2 r13) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.<init>(com.tencent.mm.ui.MMActivity, androidx.fragment.app.Fragment, rg2.k, android.view.View, wq4.al2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0027 A[PHI: r2
  0x0027: PHI (r2v13 com.tencent.mm.plugin.finder.storage.FinderItem) = (r2v6 com.tencent.mm.plugin.finder.storage.FinderItem), (r2v16 com.tencent.mm.plugin.finder.storage.FinderItem) binds: [B:56:0x0025, B:48:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(rg2.z1 r7, sf2.j5 r8, android.os.Bundle r9) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof sf2.f1
            r1 = 0
            if (r0 == 0) goto Lc
            r2 = r8
            sf2.f1 r2 = (sf2.f1) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L16
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r2.getFeedObject()
            if (r2 == 0) goto L16
            goto L27
        L16:
            boolean r2 = r8 instanceof ug2.n
            if (r2 == 0) goto L1e
            r2 = r8
            ug2.n r2 = (ug2.n) r2
            goto L1f
        L1e:
            r2 = r1
        L1f:
            if (r2 == 0) goto L30
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r2.getFeedObject()
            if (r2 == 0) goto L30
        L27:
            long r2 = r2.getId()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L31
        L30:
            r2 = r1
        L31:
            long r3 = r7.f345888m0
            if (r2 != 0) goto L36
            goto L7b
        L36:
            long r5 = r2.longValue()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto L7b
            if (r0 == 0) goto L4b
            r0 = r8
            sf2.f1 r0 = (sf2.f1) r0
            int r0 = r0.hashCode()
            int r2 = r7.f345884k0
            if (r0 == r2) goto L5a
        L4b:
            boolean r0 = r8 instanceof ug2.n
            if (r0 == 0) goto L7b
            ug2.n r8 = (ug2.n) r8
            long r2 = r8.getItemId()
            int r8 = (int) r2
            int r0 = r7.f345886l0
            if (r8 != r0) goto L7b
        L5a:
            java.lang.String r8 = r7.f345890n0
            if (r8 != 0) goto L60
            java.lang.String r8 = ""
        L60:
            java.lang.String r0 = "reddotshowinfoext"
            r9.putString(r0, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "appendReddotExtInfoForReddotFeed 21084, reddotShowExtInfo:"
            r8.<init>(r9)
            java.lang.String r7 = r7.f345890n0
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "Finder.LiveEntranceFragmentViewCallback"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r1)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.a(rg2.z1, sf2.j5, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(rg2.z1 r10) {
        /*
            com.tencent.mm.ui.MMActivity r0 = r10.f345863a
            boolean r1 = r0 instanceof com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI
            r2 = 0
            if (r1 == 0) goto Lb
            r1 = r0
            com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI r1 = (com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI) r1
            goto Lc
        Lb:
            r1 = r2
        Lc:
            if (r1 == 0) goto L14
            boolean r1 = r1.f114632u
            r3 = 1
            if (r1 != r3) goto L14
            goto L15
        L14:
            r3 = 0
        L15:
            if (r3 == 0) goto L2a
            kotlinx.coroutines.x0 r4 = us4.m.b(r0)
            kotlinx.coroutines.o0 r0 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r5 = kotlinx.coroutines.internal.b0.f293133a
            r6 = 0
            rg2.e1 r7 = new rg2.e1
            r7.<init>(r10, r2)
            r8 = 2
            r9 = 0
            kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.b(rg2.z1):void");
    }

    public static final void c(z1 z1Var, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#startToScrollWhereRedDotHere-scrollNow position=" + i16, null);
        FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
        if (finderParentRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(finderParentRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentViewCallback", "startToScrollWhereRedDotHere$scrollNow", "(Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentViewCallback;I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        finderParentRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(finderParentRecyclerView, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentViewCallback", "startToScrollWhereRedDotHere$scrollNow", "(Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentViewCallback;I)V", "Undefined", "smoothScrollToPosition", "(I)V");
    }

    public static void t(z1 z1Var, boolean z16, int i16, int i17, long j16, di5.l lVar, di5.l lVar2, com.tencent.mm.protobuf.g gVar, di5.a aVar, int i18, Object obj) {
        long j17 = (i18 & 8) != 0 ? 0L : j16;
        di5.l lVar3 = (i18 & 16) != 0 ? null : lVar;
        di5.l lVar4 = (i18 & 32) != 0 ? null : lVar2;
        com.tencent.mm.protobuf.g gVar2 = (i18 & 64) != 0 ? null : gVar;
        di5.a aVar2 = (i18 & 128) != 0 ? null : aVar;
        z1Var.getClass();
        qh2.d dVar = qh2.d.f337028a;
        MMActivity mMActivity = z1Var.f345863a;
        kotlin.jvm.internal.o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        dVar.k(i17, 10000, "", ((MMFinderUI) mMActivity).getA(), 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#loadData fromHead=" + z16 + " containerId=" + i16 + ", pullType=" + i17, null);
        ((b3) kotlinx.coroutines.l.d(z1Var.f345873f, null, null, new c1(z1Var, z16, i17, gVar2, i16, j17, aVar2, lVar3, lVar4, null), 3, null)).N(new x0(z1Var));
    }

    public final void A() {
        long j16 = this.f345899w;
        if (j16 == 0) {
            return;
        }
        if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ke()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#startToScrollWhereRedDotHere ready to scroll", null);
            kotlinx.coroutines.l.d(this.f345871e, null, null, new r1(this, j16, null), 3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#startToScrollWhereRedDotHere isNewLiveEntranceRedDotAutoScrollEnable=false, return", null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#disposeRedDotInCache", null);
            ((w6) bv4.n0.c(w6.class)).ke().o0("NearbyLiveTab", "LiveEntranceFragmentViewCallback");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.B(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:1041:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:1044:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:1150:0x0a8d A[LOOP:26: B:1148:0x0a87->B:1150:0x0a8d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1153:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:1154:0x0ad7  */
    /* JADX WARN: Removed duplicated region for block: B:1157:0x0ae3  */
    /* JADX WARN: Removed duplicated region for block: B:1160:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:1164:0x0af8  */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x0b14  */
    /* JADX WARN: Removed duplicated region for block: B:1179:0x0b4a  */
    /* JADX WARN: Removed duplicated region for block: B:1345:0x06d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1377:0x0b11 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:915:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:974:0x065e  */
    /* JADX WARN: Type inference failed for: r1v45, types: [ug2.m] */
    /* JADX WARN: Type inference failed for: r41v0, types: [java.lang.Object, rg2.z1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(wq4.ac2 r42, boolean r43, long r44, boolean r46) {
        /*
            Method dump skipped, instructions count: 3287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.C(wq4.ac2, boolean, long, boolean):void");
    }

    public final void D(String key) {
        Object next;
        Object next2;
        LinkedList linkedList;
        ArrayList arrayList;
        yf2.e eVar = this.C;
        int i16 = eVar != null ? eVar.f435360b : 0;
        int i17 = eVar != null ? eVar.f435361c : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "updateCacheData: exit update, key=" + key + ", position=" + i16 + " offset=" + i17 + " firstCgiLastBuffer=" + this.U, null);
        b bVar = b.f345652a;
        ac2 ac2Var = this.f345901y;
        kotlin.jvm.internal.o.g(key, "key");
        HashMap map = b.f345654c;
        Object aVar = map.get(key);
        if (aVar == null) {
            aVar = new a();
            map.put(key, aVar);
        }
        ((a) aVar).f345635b = ac2Var;
        if (this.f345901y != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object aVar2 = map.get(key);
            if (aVar2 == null) {
                aVar2 = new a();
                map.put(key, aVar2);
            }
            ((a) aVar2).f345637d = jCurrentTimeMillis;
        }
        ArrayList arrayList2 = this.f345887m;
        List<j5> listQ0 = ph5.n0.Q0(arrayList2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "prepareForStoreEntranceDatas:" + listQ0.size(), null);
        for (j5 j5Var : listQ0) {
            if (j5Var instanceof ug2.j0) {
                ((ug2.j0) j5Var).f372857f = null;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "SpecialColumnListConvertData feed release expandCallback", null);
            }
        }
        b bVar2 = b.f345652a;
        HashMap map2 = b.f345654c;
        Object aVar3 = map2.get(key);
        if (aVar3 == null) {
            aVar3 = new a();
            map2.put(key, aVar3);
        }
        ArrayList arrayList3 = (ArrayList) ((a) aVar3).f345636c;
        arrayList3.clear();
        arrayList3.addAll(listQ0);
        com.tencent.mm.protobuf.g gVar = this.U;
        Object aVar4 = map2.get(key);
        if (aVar4 == null) {
            aVar4 = new a();
            map2.put(key, aVar4);
        }
        ((a) aVar4).f345641h = gVar;
        Object aVar5 = map2.get(key);
        if (aVar5 == null) {
            aVar5 = new a();
            map2.put(key, aVar5);
        }
        ((a) aVar5).f345639f = i16;
        Object aVar6 = map2.get(key);
        if (aVar6 == null) {
            aVar6 = new a();
            map2.put(key, aVar6);
        }
        ((a) aVar6).f345638e = i17;
        if (kotlin.jvm.internal.o.b(this.R, "default")) {
            i14 i14Var = new i14();
            Iterator it = arrayList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((j5) next) instanceof ug2.o) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            i14Var.set(0, Boolean.valueOf(next != null));
            Iterator it5 = arrayList2.iterator();
            while (true) {
                if (it5.hasNext()) {
                    next2 = it5.next();
                    if (((j5) next2) instanceof gh2.c) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            gh2.c cVar = next2 instanceof gh2.c ? (gh2.c) next2 : null;
            if (cVar == null || (arrayList = cVar.f247118e) == null) {
                linkedList = new LinkedList();
            } else {
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    arrayList4.add(((gh2.a) it6.next()).f247113d.getString(1));
                }
                linkedList = new LinkedList(arrayList4);
            }
            i14Var.set(1, linkedList);
            ac2 ac2Var2 = this.f345901y;
            i14Var.set(2, ac2Var2 != null ? (d22) ac2Var2.getCustom(12) : null);
            b bVar3 = b.f345652a;
            b.f345653b = i14Var;
            StringBuilder sb6 = new StringBuilder("lastSquareStatus: update, lastHasHeadList=");
            sb6.append(i14Var.getBoolean(0));
            sb6.append(", tagNameSize=");
            sb6.append(i14Var.getList(1).size());
            sb6.append(", card_aspect_ratio=");
            d22 d22Var = (d22) i14Var.getCustom(2);
            sb6.append(d22Var != null ? Integer.valueOf(d22Var.getInteger(0)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("CacheUtils", sb6.toString(), null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_NEARBY_LAST_SQUARE_STATUS_STRING_SYNC, x8.l(i14Var.toByteArray()));
        }
    }

    public final void d(int i16, j5 j5Var) {
        ArrayList arrayList = this.f345887m;
        if (i16 >= 0) {
            arrayList.add(i16, j5Var);
            tg2.h hVar = this.f345889n;
            if (hVar != null) {
                hVar.notifyItemInserted(i16);
                return;
            }
            return;
        }
        arrayList.add(j5Var);
        tg2.h hVar2 = this.f345889n;
        if (hVar2 != null) {
            hVar2.notifyItemInserted(arrayList.size() - 1);
        }
    }

    public final void e(String str, int i16) {
        NewEntranceItemConvertFactory newEntranceItemConvertFactory;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "adjustSquareStyle: source=" + str + " ratioStyleInfo=" + i16, null);
        if (i16 != 0) {
            if (i16 == 1 && (newEntranceItemConvertFactory = this.f345891o) != null) {
                newEntranceItemConvertFactory.setAspectRatio(1.3333334f);
                return;
            }
            return;
        }
        NewEntranceItemConvertFactory newEntranceItemConvertFactory2 = this.f345891o;
        if (newEntranceItemConvertFactory2 == null) {
            return;
        }
        newEntranceItemConvertFactory2.setAspectRatio(1.7777778f);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x008f A[PHI: r1
  0x008f: PHI (r1v19 com.tencent.mm.plugin.finder.storage.FinderItem) = (r1v14 com.tencent.mm.plugin.finder.storage.FinderItem), (r1v21 com.tencent.mm.plugin.finder.storage.FinderItem) binds: [B:85:0x00a7, B:77:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(org.json.JSONObject r9, sf2.j5 r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.f(org.json.JSONObject, sf2.j5):void");
    }

    public final void g(List list, List list2) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            o22 o22Var = (o22) it.next();
            FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
            if (list.contains(Long.valueOf(finderObject != null ? finderObject.getId() : 0L))) {
                StringBuilder sb7 = new StringBuilder("id=");
                FinderObject finderObject2 = (FinderObject) o22Var.getCustom(2);
                sb7.append(finderObject2 != null ? Long.valueOf(finderObject2.getId()) : null);
                sb7.append(" name=");
                FinderObject finderObject3 = (FinderObject) o22Var.getCustom(2);
                sb7.append(finderObject3 != null ? finderObject3.getNickname() : null);
                sb6.append(sb7.toString() + '\n');
                it.remove();
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(string);
        if (!(string.length() > 0)) {
            string = null;
        }
        if (string != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#checkAndRemoveDuplicateData remove: ".concat(string), null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    public final void h() {
        if (s()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "checkNeedChangeToVerticalSquareMode: is in vertical square", null);
            dead();
            dead();
            WxRefreshLayout wxRefreshLayout = this.f345892p;
            if (wxRefreshLayout == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout.setEnableLoadMode(false);
            LiveVerticalStaggeredGridLayoutManager liveVerticalStaggeredGridLayoutManager = this.f345885l;
            if (liveVerticalStaggeredGridLayoutManager == null) {
                kotlin.jvm.internal.o.o("recyclerViewLayoutManager");
                throw null;
            }
            liveVerticalStaggeredGridLayoutManager.G = true;
            com.tencent.mm.sdk.platformtools.m2.e("LiveVerticalStaggeredGridLayoutManager", "setIsNeedNestScroll: " + liveVerticalStaggeredGridLayoutManager.G, null);
            this.f345876g0 = true;
        }
    }

    public final void i(int i16, ArrayList arrayList, int i17, int i18, di5.l lVar) {
        if (i17 <= 0 || arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "checkPreloadCover: return, containerType=" + i16 + ", quota=" + i17, null);
            return;
        }
        int size = arrayList.size();
        if (i18 > 0) {
            if (i18 <= size) {
                size = i18;
            }
        } else if (i17 <= size) {
            size = i17;
        }
        List listSubList = arrayList.subList(0, size);
        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "checkPreloadCover: containerType=" + i16 + ", quota=" + i17 + ", preloadListSize=" + listSubList.size() + ", maxPreloadCnt=" + i18, null);
        lVar.invoke(listSubList);
    }

    public final void j() {
        yb2 yb2Var;
        ac2 ac2Var = this.f345901y;
        int integer = (ac2Var == null || (yb2Var = (yb2) ac2Var.getCustom(16)) == null) ? 0 : yb2Var.getInteger(0);
        ac2 ac2Var2 = this.f345901y;
        if (ac2Var2 != null) {
            if ((ac2Var2 != null ? (yb2) ac2Var2.getCustom(16) : null) != null && integer > 0 && this.M == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "checkShowFakeLoading fakeLoadingTime: " + integer, null);
                y(true);
                kotlinx.coroutines.l.d(us4.m.b(this.f345863a), null, null, new b0(integer, this, null), 3, null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "checkShowFakeLoading fail return, enterFlag: " + this.M, null);
        y(false);
    }

    public final boolean k() {
        if (((Boolean) ((oh5.n) this.E).getValue()).booleanValue()) {
            dc5.j[] jVarArr = dc5.j.f210113d;
            if (this.Q == 1) {
                return true;
            }
        }
        return false;
    }

    public final int l(int i16, c75.c feedData) {
        kotlin.jvm.internal.o.g(feedData, "feedData");
        if (!((feedData instanceof ug2.u) || (feedData instanceof ug2.v) || (feedData instanceof ug2.x) || (feedData instanceof ug2.y) || (feedData instanceof ug2.w))) {
            return i16;
        }
        Integer numValueOf = Integer.valueOf(this.f345897u);
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        Integer numValueOf2 = Integer.valueOf(i16 - (numValueOf != null ? numValueOf.intValue() : 0));
        Integer num = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void m() {
        Iterator it = this.f345887m.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            j5 feedData = (j5) it.next();
            kotlin.jvm.internal.o.g(feedData, "feedData");
            if ((feedData instanceof ug2.u) || (feedData instanceof ug2.v) || (feedData instanceof ug2.x) || (feedData instanceof ug2.y) || (feedData instanceof ug2.w)) {
                break;
            } else {
                i16++;
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.f345897u = numValueOf.intValue();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#getFirstRecommendIndex: recommendFirstIndex=" + this.f345897u, null);
        }
    }

    public final List n() {
        ArrayList arrayList = new ArrayList();
        for (j5 j5Var : this.f345887m) {
            if (j5Var instanceof ug2.o) {
                arrayList.addAll(((ug2.o) j5Var).g());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int o() {
        /*
            r8 = this;
            java.util.ArrayList r0 = r8.f345887m
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        La:
            boolean r1 = r0.hasPrevious()
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.previous()
            r5 = r1
            sf2.j5 r5 = (sf2.j5) r5
            boolean r6 = r5 instanceof vg2.b
            if (r6 != 0) goto L2d
            boolean r6 = r5 instanceof ug2.z
            if (r6 != 0) goto L2d
            boolean r6 = r5 instanceof ug2.c
            if (r6 != 0) goto L2d
            boolean r5 = r5 instanceof ug2.f0
            if (r5 == 0) goto L2b
            goto L2d
        L2b:
            r5 = r4
            goto L2e
        L2d:
            r5 = r2
        L2e:
            if (r5 == 0) goto La
            goto L32
        L31:
            r1 = r3
        L32:
            sf2.j5 r1 = (sf2.j5) r1
            if (r1 == 0) goto L62
            boolean r0 = r1 instanceof vg2.b
            if (r0 == 0) goto L41
            vg2.b r1 = (vg2.b) r1
            wq4.p22 r0 = r1.f381531o
            int r0 = r0.f406996d
            goto L63
        L41:
            boolean r0 = r1 instanceof ug2.z
            if (r0 == 0) goto L4c
            ug2.z r1 = (ug2.z) r1
            wq4.p22 r0 = r1.f372877e
            int r0 = r0.f406996d
            goto L63
        L4c:
            boolean r0 = r1 instanceof ug2.c
            if (r0 == 0) goto L57
            ug2.c r1 = (ug2.c) r1
            wq4.p22 r0 = r1.f372833e
            int r0 = r0.f406996d
            goto L63
        L57:
            boolean r0 = r1 instanceof ug2.f0
            if (r0 == 0) goto L62
            ug2.f0 r1 = (ug2.f0) r1
            wq4.p22 r0 = r1.f372843d
            int r0 = r0.f406996d
            goto L63
        L62:
            r0 = r4
        L63:
            if (r0 != 0) goto L92
            wq4.ac2 r1 = r8.f345901y
            if (r1 == 0) goto L92
            java.util.LinkedList r1 = r1.getList(r2)
            if (r1 == 0) goto L92
            java.util.Iterator r1 = r1.iterator()
        L73:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L8b
            java.lang.Object r5 = r1.next()
            r6 = r5
            wq4.p22 r6 = (wq4.p22) r6
            int r6 = r6.f406997e
            r7 = 4
            if (r6 != r7) goto L87
            r6 = r2
            goto L88
        L87:
            r6 = r4
        L88:
            if (r6 == 0) goto L73
            goto L8c
        L8b:
            r5 = r3
        L8c:
            wq4.p22 r5 = (wq4.p22) r5
            if (r5 == 0) goto L92
            int r0 = r5.f406996d
        L92:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getLoadModeContainerId: containerId="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Finder.LiveEntranceFragmentViewCallback"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.o():int");
    }

    public final List p() {
        ArrayList arrayList = new ArrayList();
        for (j5 j5Var : this.f345887m) {
            if ((j5Var instanceof vg2.a) && !(j5Var instanceof ug2.o)) {
                arrayList.addAll(((vg2.a) j5Var).g());
            }
        }
        return arrayList;
    }

    public final String q() {
        return (String) ((oh5.n) this.S).getValue();
    }

    public final List r() {
        ArrayList arrayList = new ArrayList();
        for (j5 j5Var : this.f345887m) {
            if (j5Var instanceof ug2.q) {
                arrayList.addAll(((ug2.q) j5Var).g());
            }
        }
        return arrayList;
    }

    public final boolean s() {
        Object next;
        Iterator it = this.f345887m.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((j5) next) instanceof gh2.c) {
                break;
            }
        }
        return next != null;
    }

    public final boolean u(p22 p22Var) {
        int i16 = 0;
        for (Object obj : this.f345887m) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            j5 j5Var = (j5) obj;
            if ((j5Var instanceof vg2.a) && !(j5Var instanceof vg2.b)) {
                vg2.a aVar = (vg2.a) j5Var;
                if (aVar.i() == p22Var.f406996d) {
                    aVar.b(p22Var.f407001i);
                    aVar.f(p22Var.f407003n);
                    y2 y2Var = this.f345895s;
                    int i18 = p22Var.f406996d;
                    LinkedList card_list = p22Var.f407000h;
                    kotlin.jvm.internal.o.f(card_list, "card_list");
                    y2Var.getClass();
                    Iterator it = ((ArrayList) y2Var.f345857a).iterator();
                    while (it.hasNext()) {
                        ((x2) it.next()).d(i18, card_list);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#transResponseToListData-oldContainerAppend insert container_id=container.container_id", null);
                    return true;
                }
            }
            i16 = i17;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(boolean r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.z1.v(boolean, java.lang.String, boolean):void");
    }

    public final void w(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "trigger enter event from " + str, null);
        boolean z16 = this.f345866b0 && !this.f345868c0;
        MMActivity mMActivity = this.f345863a;
        kotlin.jvm.internal.o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        int a16 = ((MMFinderUI) mMActivity).getA();
        if (a16 != 135 || z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "skip report enter event, " + a16 + ", " + z16, null);
            return;
        }
        qh2.o oVar = qh2.o.f337059a;
        int i16 = this.M;
        int i17 = this.X;
        int iIntValue = ((Number) ((oh5.n) this.T).getValue()).intValue();
        com.tencent.mm.protobuf.g gVar = this.U;
        y71 y71Var = this.Y;
        al2 contextObj = this.f345869d;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNewSquareStateReporter", "reportNewSquareEnter contextId:" + contextObj.getString(1), null);
        if (qh2.o.f337060b) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNewSquareStateReporter", "enterStateReport skip report", null);
        } else {
            kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) qh2.o.f337069k).getValue(), null, null, new qh2.h(contextObj, oVar.a(3, i16, 0, 0, i17, iIntValue, gVar, y71Var), null), 3, null);
        }
    }

    public final void x() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "resetVerticalSquareMode curIsVerticalStreamType: " + this.f345876g0, null);
        this.f345876g0 = false;
        alive();
        alive();
        WxRefreshLayout wxRefreshLayout = this.f345892p;
        if (wxRefreshLayout == null) {
            kotlin.jvm.internal.o.o("refreshLayout");
            throw null;
        }
        wxRefreshLayout.setEnableLoadMode(true);
        LiveVerticalStaggeredGridLayoutManager liveVerticalStaggeredGridLayoutManager = this.f345885l;
        if (liveVerticalStaggeredGridLayoutManager == null) {
            kotlin.jvm.internal.o.o("recyclerViewLayoutManager");
            throw null;
        }
        liveVerticalStaggeredGridLayoutManager.G = false;
        com.tencent.mm.sdk.platformtools.m2.e("LiveVerticalStaggeredGridLayoutManager", "setIsNeedNestScroll: " + liveVerticalStaggeredGridLayoutManager.G, null);
        FinderParentRecyclerView finderParentRecyclerView = this.f345881j;
        if (finderParentRecyclerView != null) {
            finderParentRecyclerView.setCanScrollVertically(true);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    public final void y(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "showFakeLoading isShow: " + z16, null);
        ah0.v.V(new q1(z16, this));
    }

    public final void z(r22 r22Var) {
        if (r22Var != null) {
            Fragment fragment = this.f345865b;
            kotlin.jvm.internal.o.g(fragment, "fragment");
            t2 t2Var = (t2) d05.z.f207384a.b(fragment).a(t2.class);
            t2Var.N3(r22Var);
            t2Var.L3();
        }
    }
}
