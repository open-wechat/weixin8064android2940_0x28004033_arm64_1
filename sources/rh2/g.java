package rh2;

import ah0.v;
import bh2.k;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNearbyDataUpdateEvent;
import com.tencent.mm.autogen.events.FinderNewSquareDataUpdateEvent;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.oc;
import dl.rc;
import dz0.w6;
import j42.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import mz.m;
import nz.q;
import pp2.f5;
import qp2.x;
import sf2.e4;
import sf2.j5;
import wq4.i52;
import wq4.li1;
import wq4.nk2;

@cv4.b
/* loaded from: classes9.dex */
public final class g extends w implements fc5.f {

    /* renamed from: d */
    public IResponse f345968d;

    /* renamed from: e */
    public long f345969e;

    /* renamed from: f */
    public boolean f345970f;

    /* renamed from: g */
    public boolean f345971g;

    /* renamed from: h */
    public String f345972h = "";

    /* renamed from: i */
    public String f345973i;

    /* renamed from: m */
    public String f345974m;

    /* renamed from: n */
    public long f345975n;

    /* JADX WARN: Removed duplicated region for block: B:510:0x0185 A[PHI: r13
  0x0185: PHI (r13v11 java.lang.String) = (r13v10 java.lang.String), (r13v10 java.lang.String), (r13v13 java.lang.String) binds: [B:507:0x017d, B:509:0x0183, B:504:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x08e8  */
    /* JADX WARN: Removed duplicated region for block: B:848:0x0aa9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(fc5.e r50, float r51, dc5.h r52) {
        /*
            Method dump skipped, instructions count: 2754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.g.aa(fc5.e, float, dc5.h):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean da(java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.g.da(java.lang.String):boolean");
    }

    public boolean fa() {
        li1 li1Var;
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderLiveEntrance");
        nk2 nk2Var = raVarI0 != null ? raVarI0.N : null;
        k kVar = k.f15920a;
        Long lValueOf = (nk2Var == null || (li1Var = (li1) nk2Var.getCustom(30)) == null) ? null : Long.valueOf(li1Var.getLong(1));
        boolean z16 = lValueOf != null && v.z(lValueOf.longValue(), (long) 1) && v.z(lValueOf.longValue(), (long) 128);
        m2.j("NewSquarePreloadUtil", "isEnablePredict: isEnableRedDotPredict=" + z16 + " preloadControlFlag=" + lValueOf, null);
        StringBuilder sb6 = new StringBuilder("isPreloadImmediately enablePreloadImmediately=");
        sb6.append(z16);
        m2.j("NearbyRefreshServiceImp", sb6.toString(), null);
        return z16;
    }

    public void ga() {
        IResponse iResponse;
        IResponse iResponse2;
        ((m) ((q) n0.c(q.class))).getClass();
        String str = ex1.a.f224471n;
        m2.j("NearbyRefreshServiceImp", "notifyDataChange " + this.f345968d + " objectId: " + this.f345969e + " scene: " + str, null);
        if (this.f345971g && this.f345968d == null) {
            mh2.d dVar = mh2.d.f304978a;
            i52 i52Var = new i52();
            i52Var.set(0, 88890);
            oh2.e eVarC = dVar.c(i52Var);
            if (eVarC != null) {
                if (eVarC.f319606t == null) {
                    m2.e(eVarC.f319591d, "appendRelatedRecommendList relatedRecommendResponse = null", null);
                } else {
                    x xVar = eVarC.f319594g;
                    List incrementList = (xVar == null || (iResponse2 = (IResponse) xVar.f338777d) == null) ? null : iResponse2.getIncrementList();
                    ArrayList arrayList = incrementList instanceof ArrayList ? (ArrayList) incrementList : null;
                    bg2.m mVar = eVarC.f319606t;
                    List<j5> incrementList2 = mVar != null ? mVar.getIncrementList() : null;
                    if (arrayList == null || incrementList2 == null) {
                        m2.e(eVarC.f319591d, "appendRelatedRecommendList list = null", null);
                    } else {
                        m2.j(eVarC.f319591d, "dataList:\n " + i0.o(arrayList) + " \n newList: \n " + i0.o(incrementList2), null);
                        Iterator it = arrayList.iterator();
                        int i16 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i16 = -1;
                                break;
                            }
                            j5 j5Var = (j5) it.next();
                            if ((j5Var instanceof e4) && o.b(((e4) j5Var).f355331d.getString(1), a3.f181964e.getString(R.string.h6n))) {
                                break;
                            } else {
                                i16++;
                            }
                        }
                        Integer numValueOf = Integer.valueOf(i16);
                        if (!(numValueOf.intValue() != -1)) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                        LinkedList linkedList = new LinkedList();
                        for (j5 j5Var2 : incrementList2) {
                            Iterator it5 = arrayList.iterator();
                            int i17 = 0;
                            while (true) {
                                if (!it5.hasNext()) {
                                    i17 = -1;
                                    break;
                                } else if (((j5) it5.next()).d(j5Var2) == 0) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                            Integer numValueOf2 = Integer.valueOf(i17);
                            if (!(numValueOf2.intValue() == -1)) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                numValueOf2.intValue();
                                linkedList.add(j5Var2);
                            }
                        }
                        x xVar2 = eVarC.f319594g;
                        IResponse iResponse3 = xVar2 != null ? (IResponse) xVar2.f338777d : null;
                        if (iResponse3 != null) {
                            bg2.m mVar2 = eVarC.f319606t;
                            iResponse3.setLastBuffer(mVar2 != null ? mVar2.getLastBuffer() : null);
                        }
                        String str2 = eVarC.f319591d;
                        StringBuilder sb6 = new StringBuilder("mergeInsertData startIndex = ");
                        sb6.append(iIntValue);
                        sb6.append(", incrementSize: ");
                        sb6.append(linkedList.size());
                        sb6.append(" lastBuffer = ");
                        x xVar3 = eVarC.f319594g;
                        sb6.append((xVar3 == null || (iResponse = (IResponse) xVar3.f338777d) == null) ? null : iResponse.getLastBuffer());
                        m2.j(str2, sb6.toString(), null);
                        arrayList.addAll(iIntValue + 1, linkedList);
                    }
                }
            }
        } else if (this.f345968d != null) {
            FinderNearbyDataUpdateEvent finderNearbyDataUpdateEvent = new FinderNearbyDataUpdateEvent();
            IResponse iResponse4 = this.f345968d;
            oc ocVar = finderNearbyDataUpdateEvent.f51655g;
            ocVar.f213760c = iResponse4;
            ocVar.f213758a = this.f345969e;
            ocVar.f213759b = this.f345971g;
            finderNearbyDataUpdateEvent.e();
            this.f345968d = null;
        }
        if (o.b(str, "135") || this.f345971g) {
            FinderNewSquareDataUpdateEvent finderNewSquareDataUpdateEvent = new FinderNewSquareDataUpdateEvent();
            long j16 = this.f345969e;
            rc rcVar = finderNewSquareDataUpdateEvent.f51658g;
            rcVar.f213987a = j16;
            rcVar.f213988b = this.f345971g;
            finderNewSquareDataUpdateEvent.e();
        }
    }
}
