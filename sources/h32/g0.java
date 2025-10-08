package h32;

import android.content.res.Resources;
import androidx.lifecycle.c1;
import cj2.i1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.y1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import g32.d3;
import g32.e3;
import g32.k3;
import g32.p2;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import rg0.j1;
import sf2.c3;
import sf2.j5;
import to2.r0;
import wq4.al2;
import wq4.lo2;
import wq4.o26;
import wq4.po2;
import wq4.tr0;
import wq4.xo2;

/* loaded from: classes2.dex */
public final class g0 implements p2 {

    /* renamed from: a */
    public final /* synthetic */ int f258744a;

    /* renamed from: b */
    public final /* synthetic */ d3 f258745b;

    /* renamed from: c */
    public final /* synthetic */ j0 f258746c;

    /* renamed from: d */
    public final /* synthetic */ boolean f258747d;

    /* renamed from: e */
    public final /* synthetic */ k3 f258748e;

    public g0(int i16, d3 d3Var, j0 j0Var, boolean z16, k3 k3Var) {
        this.f258744a = i16;
        this.f258745b = d3Var;
        this.f258746c = j0Var;
        this.f258747d = z16;
        this.f258748e = k3Var;
    }

    @Override // g32.p2
    public void a(int i16, int i17, String str, s2 resp, List interceptors) throws Resources.NotFoundException {
        boolean z16;
        ArrayList arrayList;
        xo2 xo2Var;
        BaseFinderFeed baseFinderFeed;
        String strL;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(interceptors, "interceptors");
        if (i16 == 0 && i17 == 0) {
            if (this.f258744a == 0) {
                e3.a(resp, this.f258745b.f235402d, this.f258746c.f258796u);
            }
            po2 po2Var = (po2) resp.getCustom(17);
            d05.u uVar = d05.u.f207372a;
            if (po2Var != null) {
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_FINDER_TIMELINE_PRELOAD_REFRESH_CONFIG_STRING_SYNC;
                po2 po2Var2 = (po2) resp.getCustom(17);
                r2VarD.x(y2Var, x8.l(po2Var2 != null ? po2Var2.toByteArray() : null));
                FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) uVar.e(w6.class).a(FinderStreamTabPreloadCore.class);
                int i18 = this.f258745b.f235402d;
                po2 po2VarE3 = finderStreamTabPreloadCore.E3();
                Iterator it = finderStreamTabPreloadCore.f115630e.iterator();
                while (it.hasNext()) {
                    ((i1) it.next()).p(i18, po2VarE3);
                }
            }
            c0 c0Var = this.f258746c.f258787i;
            if (c0Var != null) {
                c0Var.f258708a = null;
            }
            String string = a3.f181964e.getString(R.string.f89);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Object objM = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_HEADER_WORDING_STRING_SYNC, string);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            String string2 = a3.f181964e.getString(R.string.f88);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            Object objM2 = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_FOOTER_WORDING_STRING_SYNC, string2);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.String");
            LinkedList list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                FinderObject finderObject = (FinderObject) obj;
                kotlin.jvm.internal.o.d(finderObject);
                if (j42.i0.x(finderObject)) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() < resp.getList(1).size()) {
                m2.e(this.f258746c.f258796u, "[onCgiBack] has filter some feed. valid=" + arrayList2.size() + " raw=" + resp.getList(1).size(), null);
                ah0.z.d(np2.b.f313277b, "finderStreamReturnInvalidFeed", true, null, null, false, false, new f0(this.f258745b, this.f258744a, arrayList2, resp), 60, null);
            }
            boolean z17 = resp.getInteger(6) > 0;
            List listJ = dl2.t.f214868a.j(arrayList2, j42.y.d(this.f258745b.f235402d), this.f258746c.f258786h);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(listJ, 10));
            Iterator it5 = ((ArrayList) listJ).iterator();
            while (it5.hasNext()) {
                arrayList3.add(dl2.t.f214868a.p((FinderItem) it5.next()));
            }
            LinkedList linkedList = new LinkedList(arrayList3);
            o26 o26Var = (o26) resp.getCustom(29);
            if (o26Var != null) {
                d3 d3Var = this.f258745b;
                j0 j0Var = this.f258746c;
                c1 c1VarA = uVar.e(w6.class).a(to2.i.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                int i19 = d3Var.f235402d;
                al2 al2Var = j0Var.f258786h;
                dl2.s sVar = dl2.t.f214868a;
                z16 = z17;
                LinkedList list2 = o26Var.getList(0);
                kotlin.jvm.internal.o.f(list2, "getObject(...)");
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    FinderObject finderObject2 = (FinderObject) obj2;
                    kotlin.jvm.internal.o.d(finderObject2);
                    if (j42.i0.x(finderObject2)) {
                        arrayList4.add(obj2);
                    }
                }
                List listJ2 = sVar.j(arrayList4, j42.y.d(i19), al2Var);
                ArrayList arrayList5 = new ArrayList(ph5.d0.q(listJ2, 10));
                for (Iterator it6 = ((ArrayList) listJ2).iterator(); it6.hasNext(); it6 = it6) {
                    BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p((FinderItem) it6.next());
                    baseFinderFeedP.getFeedObject().m129setUnreadExpiredTimeVKZWuLQ(kc.e() + o26Var.getInteger(1));
                    arrayList5.add(baseFinderFeedP);
                    arrayList2 = arrayList2;
                }
                arrayList = arrayList2;
                LinkedList linkedList2 = new LinkedList(arrayList5);
                if (o26Var.getInteger(2) == 0) {
                    ((r0) uVar.e(w6.class).a(r0.class)).E3(linkedList2, j42.y.b(i19), 2);
                    StringBuilder sb6 = new StringBuilder("saveBackupInfo tabType:");
                    sb6.append(i19);
                    sb6.append(" list:");
                    ArrayList arrayList6 = new ArrayList(ph5.d0.q(linkedList2, 10));
                    Iterator it7 = linkedList2.iterator();
                    while (it7.hasNext()) {
                        arrayList6.add(j42.w.h((BaseFinderFeed) it7.next(), false, 1, null));
                    }
                    sb6.append(arrayList6);
                    m2.j("FinderBackupFeedListVM", sb6.toString(), null);
                }
            } else {
                z16 = z17;
                arrayList = arrayList2;
            }
            com.tencent.mm.plugin.finder.feed.model.e eVar = new com.tencent.mm.plugin.finder.feed.model.e(linkedList, i16, i17, str);
            eVar.f101926d = this.f258745b.f235402d;
            eVar.f101934l = Math.min(resp.f235699e, arrayList.size());
            Math.min(resp.f235701g, arrayList.size());
            eVar.f101933k = resp.f235700f;
            eVar.f101930h = resp.f235698d;
            eVar.f101928f = arrayList;
            eVar.f101932j = resp.f235702h;
            boolean z18 = this.f258746c.f258791p;
            eVar.f101936n = resp.getByteString(2);
            eVar.f101935m = (tr0) resp.getCustom(14);
            eVar.f101929g = resp.getInteger(5);
            eVar.f101931i = resp.getInteger(6) != 0;
            eVar.f101937o = (lo2) resp.getCustom(18);
            eVar.f101938p = resp;
            j0 j0Var2 = this.f258746c;
            j0Var2.getClass();
            Iterator it8 = interceptors.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    break;
                }
                i32.k kVar = (i32.k) it8.next();
                if (kVar.b(eVar, j0Var2.f258785g)) {
                    m2.s(j0Var2.f258796u, "[onCgiBack] before Interceptor is interrupted by " + kVar, null);
                    break;
                }
            }
            if (this.f258744a != 2 && this.f258746c.f258790o != 1) {
                dl2.t.f214868a.m(linkedList, j42.y.d(this.f258745b.f235402d), "", z16);
            }
            j0 j0Var3 = this.f258746c;
            j0Var3.getClass();
            Iterator it9 = interceptors.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    break;
                }
                i32.k kVar2 = (i32.k) it9.next();
                if (kVar2.a(eVar, j0Var3.f258785g)) {
                    m2.s(j0Var3.f258796u, "[onCgiBack] after Interceptor is interrupted by " + kVar2, null);
                    break;
                }
            }
            c3.f355288d.i(this.f258745b.f235402d, arrayList);
            if (this.f258747d) {
                r2 r2VarD2 = j1.u().d();
                y2 y2VarC = j42.y.c(this.f258745b.f235402d);
                if (resp.getByteString(2) == null) {
                    strL = null;
                } else {
                    com.tencent.mm.protobuf.g byteString = resp.getByteString(2);
                    strL = x8.l(byteString != null ? byteString.g() : null);
                }
                r2VarD2.x(y2VarC, strL);
                Iterator it10 = this.f258746c.f258793r.f366230m.iterator();
                while (it10.hasNext()) {
                }
            }
            this.f258746c.f258791p = resp.f235702h;
            this.f258748e.a(eVar, this.f258744a);
            int i26 = this.f258744a;
            if ((i26 == 0 || i26 == 1 || i26 == 4) && ((xo2Var = (xo2) resp.d().getCustom(30)) == null || xo2Var.getInteger(6) == 0)) {
                Iterator it11 = linkedList.iterator();
                while (true) {
                    if (!it11.hasNext()) {
                        baseFinderFeed = null;
                        break;
                    }
                    j5 j5Var = (j5) it11.next();
                    baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                    if (baseFinderFeed != null) {
                        break;
                    }
                }
                if (baseFinderFeed != null && resp.d().getLong(12) != 0) {
                    ah0.z.a(np2.b.f313277b, "finderCgiBackWrongRedDotFeed", resp.d().getLong(12) == baseFinderFeed.getFeedObject().getFeedObject().getId(), null, null, false, false, new y1(resp, baseFinderFeed), 60, null);
                }
            }
        } else {
            com.tencent.mm.plugin.finder.feed.model.e eVar2 = new com.tencent.mm.plugin.finder.feed.model.e(new LinkedList(), i16, i17, str);
            eVar2.f101926d = this.f258745b.f235402d;
            eVar2.f101930h = 1;
            eVar2.f101932j = resp.f235702h;
            eVar2.f101936n = resp.getByteString(2);
            this.f258748e.a(eVar2, this.f258744a);
        }
        c0 c0Var2 = this.f258746c.f258787i;
        if (c0Var2 != null) {
            c0Var2.f258709b = null;
        }
        if (c0Var2 == null) {
            return;
        }
        c0Var2.f258714g = false;
    }
}
