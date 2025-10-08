package com.tencent.mm.plugin.finder.nearby.video;

import android.content.res.Resources;
import cj2.i1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import g32.k3;
import g32.p2;
import g32.s2;
import j42.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import sf2.c3;
import wq4.lo2;
import wq4.po2;
import wq4.tr0;

/* loaded from: classes2.dex */
public final class e implements p2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f115247a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f115248b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f115249c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f115250d;

    public e(int i16, f fVar, boolean z16, k3 k3Var) {
        this.f115247a = i16;
        this.f115248b = fVar;
        this.f115249c = z16;
        this.f115250d = k3Var;
    }

    @Override // g32.p2
    public void a(int i16, int i17, String str, s2 resp, List interceptors) throws Resources.NotFoundException {
        String strL;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(interceptors, "interceptors");
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.plugin.finder.feed.model.e eVar = new com.tencent.mm.plugin.finder.feed.model.e(new LinkedList(), i16, i17, str);
            eVar.f101926d = this.f115248b.f115251g;
            eVar.f101930h = 1;
            eVar.f101932j = resp.f235702h;
            eVar.f101936n = resp.getByteString(2);
            this.f115250d.a(eVar, this.f115247a);
            return;
        }
        int i18 = 4;
        if (this.f115247a == 0) {
            m2.j("Finder.NearbyVideoFeedFetcher", "tabType=" + this.f115248b.f115251g + " headWording=" + resp.getString(3) + " endWording=" + resp.getString(4) + " prefetch_last_feed_count=" + resp.getInteger(8) + " continueFlag:" + resp.f235698d, null);
            j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_HEADER_WORDING_STRING_SYNC, resp.getString(3));
            j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_FOOTER_WORDING_STRING_SYNC, resp.getString(4));
            j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_PRELOAD_NUM_INT_SYNC, Integer.valueOf(resp.getInteger(8)));
        }
        if (((po2) resp.getCustom(17)) != null) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_TIMELINE_PRELOAD_REFRESH_CONFIG_STRING_SYNC;
            po2 po2Var = (po2) resp.getCustom(17);
            r2VarD.x(y2Var, x8.l(po2Var != null ? po2Var.toByteArray() : null));
            FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) d05.u.f207372a.e(w6.class).a(FinderStreamTabPreloadCore.class);
            int i19 = this.f115248b.f115251g;
            po2 po2VarE3 = finderStreamTabPreloadCore.E3();
            Iterator it = finderStreamTabPreloadCore.f115630e.iterator();
            while (it.hasNext()) {
                ((i1) it.next()).p(i19, po2VarE3);
            }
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
        ArrayList arrayList = new ArrayList();
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            FinderObject finderObject = (FinderObject) next;
            kotlin.jvm.internal.o.d(finderObject);
            oh5.g gVar = i0.f276623a;
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            int mediaType = objectDesc != null ? objectDesc.getMediaType() : 0;
            if (mediaType == 2 || mediaType == i18 || mediaType == 9) {
                z = true;
            } else {
                m2.s("FinderExt", " isAcceptNearbyVideoObj return for invalid mediaType:" + mediaType, null);
            }
            if (z) {
                arrayList.add(next);
            }
            i18 = 4;
        }
        if (arrayList.size() < resp.getList(1).size()) {
            m2.e("Finder.NearbyVideoFeedFetcher", "[onCgiBack] has filter some feed. valid=" + arrayList.size() + " raw=" + resp.getList(1).size(), null);
        }
        boolean z16 = resp.getInteger(6) > 0;
        List listJ = dl2.t.f214868a.j(arrayList, j42.y.d(this.f115248b.f115251g), this.f115248b.f115252h);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listJ, 10));
        Iterator it6 = ((ArrayList) listJ).iterator();
        while (it6.hasNext()) {
            arrayList2.add(dl2.t.f214868a.p((FinderItem) it6.next()));
        }
        LinkedList linkedList = new LinkedList(arrayList2);
        com.tencent.mm.plugin.finder.feed.model.e eVar2 = new com.tencent.mm.plugin.finder.feed.model.e(linkedList, i16, i17, str);
        eVar2.f101926d = this.f115248b.f115251g;
        eVar2.f101934l = resp.f235699e;
        eVar2.f101933k = resp.f235700f;
        eVar2.f101930h = resp.f235698d;
        eVar2.f101928f = arrayList;
        eVar2.f101932j = resp.f235702h;
        eVar2.f101936n = resp.getByteString(2);
        eVar2.f101935m = (tr0) resp.getCustom(14);
        eVar2.f101929g = resp.getInteger(5);
        eVar2.f101931i = resp.getInteger(6) != 0;
        eVar2.f101937o = (lo2) resp.getCustom(18);
        if (this.f115247a != 2) {
            dl2.t.f214868a.m(linkedList, j42.y.d(this.f115248b.f115251g), "", z16);
        }
        int i26 = this.f115247a;
        if (i26 == 0 || i26 == 1) {
            c3.f355288d.i(this.f115248b.f115251g, arrayList);
        }
        if (this.f115249c) {
            r2 r2VarD2 = j1.u().d();
            y2 y2VarC = j42.y.c(this.f115248b.f115251g);
            if (resp.getByteString(2) == null) {
                strL = null;
            } else {
                com.tencent.mm.protobuf.g byteString = resp.getByteString(2);
                strL = x8.l(byteString != null ? byteString.g() : null);
            }
            r2VarD2.x(y2VarC, strL);
        }
        this.f115248b.f115254m = resp.f235702h;
        this.f115250d.a(eVar2, this.f115247a);
    }
}
