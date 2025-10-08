package s72;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.an0;
import wq4.ay1;
import wq4.g21;
import wq4.jb4;
import wq4.jp1;
import wq4.jp3;
import wq4.l52;
import wq4.tr1;
import wq4.v61;
import wq4.ws1;
import wq4.x26;
import wq4.xr1;
import x52.nl;

/* loaded from: classes3.dex */
public final class c4 extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public final String f352841e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f352842f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f352843g;

    /* renamed from: h, reason: collision with root package name */
    public MMPAGView f352844h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f352845i;

    /* renamed from: m, reason: collision with root package name */
    public Object f352846m;

    /* renamed from: n, reason: collision with root package name */
    public String f352847n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f352848o;

    /* renamed from: p, reason: collision with root package name */
    public List f352849p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f352850q;

    /* renamed from: r, reason: collision with root package name */
    public long f352851r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352841e = "Finder.LiveConvertTemplateInfoController";
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f352845i = true;
        this.f352849p = ph5.p0.f327427d;
    }

    @Override // u42.c
    public void C3() {
        LinkedList list;
        Object next;
        FinderItem feedObject;
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        this.f352842f = s0Var != null ? (ViewGroup) s0Var.n(R.id.r9w) : null;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
        an0 an0VarD = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
        if (!(finderObject != null && FinderItem.Companion.f(finderObject))) {
            ViewGroup viewGroup = this.f352842f;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else if (an0VarD != null && (list = an0VarD.getList(12)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                jp3 jp3Var = (jp3) next;
                if (jp3Var.getInteger(0) == 8 && ((x26) jp3Var.getCustom(3)) != null) {
                    break;
                }
            }
            jp3 jp3Var2 = (jp3) next;
            if (jp3Var2 != null) {
                x26 x26Var = (x26) jp3Var2.getCustom(3);
                List list2 = x26Var != null ? x26Var.getList(0) : null;
                if (list2 == null) {
                    list2 = ph5.p0.f327427d;
                }
                this.f352849p = list2;
            }
        }
        StringBuilder sb6 = new StringBuilder("allow lottery type list ");
        sb6.append(this.f352849p);
        sb6.append(" feed ");
        sb6.append(finderObject != null ? finderObject.getNickname() : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f352841e, sb6.toString(), null);
        if (!this.f352849p.isEmpty()) {
            c75.s0 s0Var2 = gVar.f369890i;
            this.f352843g = s0Var2 != null ? (FrameLayout) s0Var2.n(R.id.r7v) : null;
            ViewGroup viewGroup2 = this.f352842f;
            if (viewGroup2 != null) {
                viewGroup2.setOnClickListener(new z3(this));
            }
            N3();
        }
    }

    @Override // u42.c
    public void I3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f352841e, "onUnFocusFeedCenter", null);
        O3();
    }

    public final void M3(ay1 ay1Var) {
        boolean z16;
        boolean z17 = false;
        if (ay1Var != null) {
            Integer numValueOf = Integer.valueOf(ay1Var.getInteger(0));
            Integer[] numArr = {2, 8, 16};
            int i16 = 0;
            while (true) {
                if (i16 >= 3) {
                    z16 = false;
                    break;
                } else {
                    if (kotlin.jvm.internal.o.b(numArr[i16], numValueOf)) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
            }
            if (z16) {
                z17 = true;
            }
        }
        this.f352850q = z17;
    }

    public final void N3() {
        Context context;
        if (this.f352845i) {
            MMPAGView mMPAGView = this.f352844h;
            u42.g gVar = this.f369882d;
            String str = this.f352841e;
            if (mMPAGView == null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "initSmallAnim create smallAnim!", null);
                c75.s0 s0Var = gVar.f369890i;
                if (s0Var == null || (context = s0Var.f20431e) == null) {
                    context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
                kotlin.jvm.internal.o.d(context);
                this.f352844h = new MMPAGView(context);
                s65.k2 k2Var = s65.k2.f352543a;
                s65.i2[] i2VarArr = s65.i2.f352507d;
                MMPAGView mMPAGView2 = this.f352844h;
                if (mMPAGView2 != null) {
                    mMPAGView2.o(nl.f420402a.a(s65.x5.Z1));
                }
            }
            FrameLayout frameLayout = this.f352843g;
            boolean z16 = false;
            if (frameLayout != null && frameLayout.indexOfChild(this.f352844h) == -1) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "initSmallAnim add smallAnim!", null);
                MMPAGView mMPAGView3 = this.f352844h;
                ViewParent parent = mMPAGView3 != null ? mMPAGView3.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.f352844h);
                }
                FrameLayout frameLayout2 = this.f352843g;
                if (frameLayout2 != null) {
                    frameLayout2.removeAllViews();
                }
                MMPAGView mMPAGView4 = this.f352844h;
                if (mMPAGView4 != null) {
                    mMPAGView4.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                }
                kotlinx.coroutines.x0 x0Var = gVar.f369888g;
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new x3(this, null), 2, null);
                }
            }
            FrameLayout frameLayout3 = this.f352843g;
            if (frameLayout3 != null) {
                s65.a1.h(frameLayout3, new y3(this));
            }
        }
    }

    public final void O3() {
        kotlinx.coroutines.q2 q2Var = this.f352848o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f352844h = null;
        FrameLayout frameLayout = this.f352843g;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        ViewGroup viewGroup = this.f352842f;
        if (viewGroup != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertTemplateInfoController", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertTemplateInfoController", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f352846m = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.c4.P3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Q3(LinkedList linkedList, boolean z16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj;
        String str = this.f352841e;
        String string = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "updateTemplateInfo fromJoinLive " + z16, null);
        if (this.f352849p.isEmpty()) {
            return;
        }
        if (!this.f352845i) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "isPagEnable: false", null);
            return;
        }
        if (this.f352850q) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "isChargeLive, return", null);
            return;
        }
        boolean z17 = true;
        if (linkedList != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : linkedList) {
                if (((l52) obj2).getInteger(0) == 30001) {
                    arrayList4.add(obj2);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                l52 l52Var = (l52) it.next();
                tr1 tr1Var = new tr1();
                com.tencent.mm.protobuf.g byteString = l52Var.getByteString(1);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG == null) {
                    tr1Var = null;
                } else {
                    try {
                        tr1Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                if (tr1Var != null) {
                    arrayList.add(tr1Var);
                }
            }
        } else {
            arrayList = null;
        }
        if (linkedList != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : linkedList) {
                if (((l52) obj3).getInteger(0) == 30014) {
                    arrayList5.add(obj3);
                }
            }
            arrayList2 = new ArrayList();
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                l52 l52Var2 = (l52) it5.next();
                ws1 ws1Var = new ws1();
                com.tencent.mm.protobuf.g byteString2 = l52Var2.getByteString(1);
                byte[] bArrG2 = byteString2 != null ? byteString2.g() : null;
                if (bArrG2 == null) {
                    ws1Var = null;
                } else {
                    try {
                        ws1Var.parseFrom(bArrG2);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                    }
                }
                if (ws1Var != null) {
                    arrayList2.add(ws1Var);
                }
            }
        } else {
            arrayList2 = null;
        }
        StringBuilder sb6 = new StringBuilder("current room lottery type list ");
        List list = ph5.p0.f327427d;
        List list2 = arrayList == null ? list : arrayList;
        ArrayList arrayList6 = new ArrayList(ph5.d0.q(list2, 10));
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            xr1 xr1Var = (xr1) ((tr1) it6.next()).getCustom(14);
            arrayList6.add(xr1Var != null ? Integer.valueOf(xr1Var.getInteger(0)) : null);
        }
        sb6.append(arrayList6);
        sb6.append(", milestone lottery list ");
        if (arrayList2 != null) {
            list = arrayList2;
        }
        ArrayList arrayList7 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            jb4 jb4Var = ((ws1) it7.next()).f413673f;
            arrayList7.add(jb4Var != null ? Integer.valueOf(jb4Var.f402246g) : null);
        }
        sb6.append(arrayList7);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (arrayList != null) {
            arrayList3 = new ArrayList();
            for (Object obj4 : arrayList) {
                xr1 xr1Var2 = (xr1) ((tr1) obj4).getCustom(14);
                Integer numValueOf = xr1Var2 != null ? Integer.valueOf(xr1Var2.getInteger(0)) : null;
                if ((numValueOf != null && numValueOf.intValue() == 1 && this.f352849p.contains(2)) || (numValueOf != null && numValueOf.intValue() == 2 && this.f352849p.contains(1)) || (numValueOf != null && numValueOf.intValue() == 0 && this.f352849p.contains(3))) {
                    arrayList3.add(obj4);
                }
            }
        } else {
            arrayList3 = null;
        }
        if (arrayList3 == null || arrayList3.isEmpty()) {
            if (arrayList2 == null || arrayList2.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "No valid lottery. Hide lottery icon", null);
                O3();
                return;
            }
        }
        if (this.f352846m == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "Found new lottery. Show lottery icon", null);
            kotlinx.coroutines.q2 q2Var = this.f352848o;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
            this.f352848o = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new b4(this, null), 3, null) : null;
            if (arrayList3 == null || (obj = (tr1) ph5.n0.X(arrayList3)) == null) {
                obj = arrayList2 != null ? (ws1) ph5.n0.X(arrayList2) : null;
            }
            this.f352846m = obj;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                z17 = false;
            }
            if (z17) {
                Object obj5 = this.f352846m;
                tr1 tr1Var2 = obj5 instanceof tr1 ? (tr1) obj5 : null;
                if (tr1Var2 != null) {
                    string = tr1Var2.getString(0);
                }
            } else {
                Object obj6 = this.f352846m;
                ws1 ws1Var2 = obj6 instanceof ws1 ? (ws1) obj6 : null;
                if (ws1Var2 != null) {
                    string = ws1Var2.f413671d;
                }
            }
            this.f352847n = string;
        }
    }

    @Override // u42.h
    public void c2(g21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        jp1 jp1Var = (jp1) resp.getCustom(3);
        M3(jp1Var != null ? (ay1) jp1Var.getCustom(28) : null);
        Q3(resp.getList(15), false);
    }

    @Override // u42.h
    public void x3(v61 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        jp1 jp1Var = (jp1) resp.getCustom(3);
        M3(jp1Var != null ? (ay1) jp1Var.getCustom(28) : null);
        Q3(resp.getList(9), true);
    }
}
