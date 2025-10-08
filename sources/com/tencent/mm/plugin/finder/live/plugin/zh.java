package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import wq4.dk1;

/* loaded from: classes8.dex */
public abstract class zh extends i {
    public int A;
    public long B;

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f109287p;

    /* renamed from: q, reason: collision with root package name */
    public final aj0.c f109288q;

    /* renamed from: r, reason: collision with root package name */
    public final String f109289r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f109290s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f109291t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f109292u;

    /* renamed from: v, reason: collision with root package name */
    public final HashMap f109293v;

    /* renamed from: w, reason: collision with root package name */
    public final HashMap f109294w;

    /* renamed from: x, reason: collision with root package name */
    public vb2.e f109295x;

    /* renamed from: y, reason: collision with root package name */
    public String f109296y;

    /* renamed from: z, reason: collision with root package name */
    public long f109297z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(ViewGroup entranceRoot, aj0.c statusMonitor) throws JSONException {
        super(entranceRoot, statusMonitor, null);
        kotlin.jvm.internal.o.g(entranceRoot, "entranceRoot");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109287p = entranceRoot;
        this.f109288q = statusMonitor;
        this.f109289r = "MicroMsg.FinderLiveGameDynamicFrameSetPlugin";
        this.f109290s = new ArrayList();
        this.f109291t = new ArrayList();
        this.f109292u = new ArrayList();
        this.f109293v = new HashMap();
        this.f109294w = new HashMap();
        u1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void I0() {
        pk0.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f109289r, "pause", null);
        vb2.e eVar = this.f109295x;
        if (eVar == null || (f0Var = eVar.f380834c) == null) {
            return;
        }
        f0Var.e();
    }

    @Override // aj0.a
    public void J0() throws JSONException {
        pk0.f0 f0Var;
        vb2.e eVar = this.f109295x;
        if (eVar == null || (f0Var = eVar.f380834c) == null) {
            return;
        }
        f0Var.i();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (status.ordinal() != 123) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f109297z <= 3000 || this.f109292u.size() != 0) {
            return;
        }
        this.f109297z = jCurrentTimeMillis;
        ah0.v.T(1000L, new yh(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109289r, "unMount", null);
        super.O0();
        this.f109290s.clear();
        this.f109291t.clear();
        this.f109293v.clear();
        ArrayList<xh> arrayList = this.f109292u;
        for (xh xhVar : arrayList) {
        }
        arrayList.clear();
        this.f109294w.clear();
        vb2.e eVar = this.f109295x;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        HashMap map;
        ArrayList arrayList;
        HashMap map2;
        vb2.d dVar;
        dk1 dk1Var = ((zd2.v0) P0(zd2.v0.class)).G2;
        String str = this.f109289r;
        if (dk1Var == null) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "liveGameData is null", null);
            return;
        }
        if (!dk1Var.getBoolean(3)) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "liveGameData updated is false", null);
            return;
        }
        int integer = dk1Var.getInteger(2);
        if (dk1Var.getInteger(2) == 0) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "game_frameset_visibility is 0", null);
            K0(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "liveGameData game_frameset_visibility:%d, origin game_frameset_visibility:%d", Integer.valueOf(dk1Var.getInteger(2)), Integer.valueOf(integer));
        ArrayList arrayList2 = this.f109290s;
        if (arrayList2.isEmpty() || arrayList2.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "filteredFrameSetList is empty\uff0c parentId:%s", t1());
            K0(8);
            if (this.A < 5) {
                u1();
                return;
            }
            return;
        }
        this.A = 0;
        vb2.e eVar = this.f109295x;
        if (eVar == null) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "surfaceMgr is null", null);
            return;
        }
        if ((eVar != null ? eVar.f380834c : null) == null) {
            String str2 = ((zd2.v0) P0(zd2.v0.class)).f444185n;
            vb2.e eVar2 = this.f109295x;
            if (eVar2 != null) {
                Context context = this.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                eVar2.a(context, str2, ((zd2.x0) P0(zd2.x0.class)).f444313m);
            }
        }
        vb2.e eVar3 = this.f109295x;
        if ((eVar3 != null ? eVar3.f380834c : null) == null) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "getFrameSetRoot is null", null);
            return;
        }
        int integer2 = dk1Var.getInteger(2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            vb2.d dVar2 = (vb2.d) it.next();
            if ((dVar2.f380811f & integer2) == 0) {
                arrayList3.add(dVar2);
                com.tencent.mm.sdk.platformtools.m2.j(str, "frameset id:%s is invisible, remove it", dVar2.f380806a);
            } else {
                String str3 = dVar2.f380806a;
                kotlin.jvm.internal.o.d(str3);
                arrayList4.add(str3);
            }
        }
        arrayList2.removeAll(arrayList3);
        Iterator it5 = arrayList3.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            map = this.f109293v;
            arrayList = this.f109292u;
            map2 = this.f109294w;
            if (!zHasNext) {
                break;
            }
            vb2.d dVar3 = (vb2.d) it5.next();
            xh xhVar = (xh) kotlin.jvm.internal.m0.c(map2).remove(dVar3.f380806a);
            if (xhVar != null) {
                xhVar.O0();
            }
            kotlin.jvm.internal.m0.a(arrayList).remove(xhVar);
            kotlin.jvm.internal.m0.c(map).remove(dVar3.f380806a);
            com.tencent.mm.sdk.platformtools.m2.j(str, "remove frame plugin id:%s from invisible removeList", dVar3.f380806a);
        }
        arrayList3.clear();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = this.f109291t;
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            vb2.d dVar4 = (vb2.d) it6.next();
            if (ph5.n0.M(arrayList4, dVar4.f380806a)) {
                String str4 = dVar4.f380806a;
                kotlin.jvm.internal.o.d(str4);
                arrayList5.add(str4);
            } else {
                arrayList3.add(dVar4);
            }
        }
        Iterator it7 = arrayList3.iterator();
        while (it7.hasNext()) {
            vb2.d dVar5 = (vb2.d) it7.next();
            xh xhVar2 = (xh) kotlin.jvm.internal.m0.c(map2).remove(dVar5.f380806a);
            if (xhVar2 != null) {
                xhVar2.O0();
            }
            kotlin.jvm.internal.m0.a(arrayList).remove(xhVar2);
            kotlin.jvm.internal.m0.c(map).remove(dVar5.f380806a);
            arrayList6.remove(dVar5);
            arrayList2.remove(dVar5);
            com.tencent.mm.sdk.platformtools.m2.j(str, "remove frame plugin id:%s from not contains currentFrameSetParamList", dVar5.f380806a);
        }
        arrayList6.clear();
        arrayList6.addAll(arrayList2);
        if (arrayList2.size() > 0) {
            Iterator it8 = arrayList2.iterator();
            while (it8.hasNext()) {
                vb2.d frameSetParam = (vb2.d) it8.next();
                kotlin.jvm.internal.o.g(frameSetParam, "frameSetParam");
                ViewGroup viewGroup = this.f109287p;
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                MagicSclViewContainer magicSclViewContainer = new MagicSclViewContainer(context2, null, 0, 6, null);
                String str5 = frameSetParam.f380806a;
                kotlin.jvm.internal.o.d(str5);
                magicSclViewContainer.d(str5);
                int iGenerateViewId = View.generateViewId();
                magicSclViewContainer.setId(iGenerateViewId);
                String str6 = frameSetParam.f380806a;
                kotlin.jvm.internal.o.d(str6);
                map.put(str6, Integer.valueOf(iGenerateViewId));
                Iterator it9 = it8;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(frameSetParam.f380816k, frameSetParam.f380817l);
                magicSclViewContainer.setLayoutParams(layoutParams);
                viewGroup.addView(magicSclViewContainer);
                w1(layoutParams, frameSetParam);
                magicSclViewContainer.setLayoutParams(layoutParams);
                vb2.e eVar4 = this.f109295x;
                pk0.f0 f0Var = eVar4 != null ? eVar4.f380834c : null;
                kotlin.jvm.internal.o.d(f0Var);
                magicSclViewContainer.a(f0Var);
                magicSclViewContainer.bringToFront();
                xh xhVar3 = new xh(magicSclViewContainer, this.f109288q);
                xhVar3.f109009r = frameSetParam;
                String str7 = frameSetParam.f380806a;
                kotlin.jvm.internal.o.d(str7);
                map2.put(str7, xhVar3);
                arrayList.add(xhVar3);
                it8 = it9;
            }
        }
        if (!arrayList5.isEmpty()) {
            Iterator it10 = arrayList5.iterator();
            while (it10.hasNext()) {
                String str8 = (String) it10.next();
                xh xhVar4 = (xh) map2.get(str8);
                if (xhVar4 != null) {
                    ViewGroup.LayoutParams layoutParams2 = xhVar4.f109007p.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                    Iterator it11 = arrayList6.iterator();
                    while (true) {
                        if (!it11.hasNext()) {
                            dVar = null;
                            break;
                        } else {
                            dVar = (vb2.d) it11.next();
                            if (str8.equals(dVar.f380806a)) {
                                break;
                            }
                        }
                    }
                    if (dVar != null) {
                        w1(layoutParams3, dVar);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "framePluginList size :%d", Integer.valueOf(arrayList2.size()));
        Iterator it12 = arrayList.iterator();
        while (it12.hasNext()) {
            xh xhVar5 = (xh) it12.next();
            com.tencent.mm.sdk.platformtools.m2.j(str, "plugin hasCode:%d", Integer.valueOf(xhVar5.hashCode()));
            xhVar5.s1();
        }
        if (arrayList6.size() > 0) {
            K0(0);
            v1(dk1Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(str, "check currentFrameSetParamList empty", null);
            K0(8);
        }
    }

    public abstract String t1();

    public final void u1() throws JSONException {
        this.A++;
        vb2.b bVar = vb2.b.f380799a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFrameSetDataLoader", "loadFrameSetLayoutData", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = vb2.b.f380801c;
        synchronized (arrayList) {
            if (!(!arrayList.isEmpty()) || jCurrentTimeMillis - vb2.b.f380800b > CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) {
                String strA = bVar.a();
                if (TextUtils.isEmpty(strA)) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveFrameSetDataLoader", "loadFrameSetLayoutData exptGameFrameSetData is empty!", null);
                    synchronized (arrayList) {
                        arrayList.clear();
                    }
                } else {
                    synchronized (arrayList) {
                        ArrayList arrayListA = vb2.c.f380805a.a(strA);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFrameSetDataLoader", "parseRetList size :%d", Integer.valueOf(arrayListA.size()));
                        arrayList.clear();
                        arrayList.addAll(arrayListA);
                        if (!arrayList.isEmpty()) {
                            vb2.b.f380800b = jCurrentTimeMillis;
                        }
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveFrameSetDataLoader", "fetch from frameSetData cache", null);
            }
        }
        if (arrayList.isEmpty() || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f109289r, "loadFrameSetData frameSetParamList is empty", null);
            K0(8);
            return;
        }
        String parentId = t1();
        kotlin.jvm.internal.o.g(parentId, "parentId");
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(parentId)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                vb2.d dVar = (vb2.d) it.next();
                if (parentId.equals(dVar.f380807b)) {
                    arrayList2.add(dVar);
                }
            }
        }
        if (arrayList2.isEmpty() || arrayList2.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f109289r, "loadFrameSetData filteredFrameSetList is empty\uff0c parentId:%s", t1());
            K0(8);
        } else {
            this.f109290s.clear();
            this.f109290s.addAll(arrayList2);
        }
    }

    public final void v1(dk1 gameData) {
        pk0.f0 f0Var;
        pk0.f0 f0Var2;
        kotlin.jvm.internal.o.g(gameData, "gameData");
        com.tencent.mm.protobuf.g byteString = gameData.getByteString(1);
        String strH = byteString != null ? byteString.h(com.tencent.mapsdk.internal.rv.f32703b) : null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zB = kotlin.jvm.internal.o.b(this.f109296y, strH);
        String str = this.f109289r;
        if (!zB && strH != null) {
            this.f109296y = strH;
            com.tencent.mm.sdk.platformtools.m2.j(str, "notifyGameData", null);
            vb2.e eVar = this.f109295x;
            if (eVar != null && (f0Var2 = eVar.f380834c) != null) {
                f0Var2.a(strH, null);
            }
            this.B = jCurrentTimeMillis;
            return;
        }
        if (strH == null || jCurrentTimeMillis - this.B <= 10000) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "notifyGameData", null);
        vb2.e eVar2 = this.f109295x;
        if (eVar2 != null && (f0Var = eVar2.f380834c) != null) {
            f0Var.a(strH, null);
        }
        this.B = jCurrentTimeMillis;
    }

    public final void w1(RelativeLayout.LayoutParams layoutParam, vb2.d frameSetParam) {
        kotlin.jvm.internal.o.g(layoutParam, "layoutParam");
        kotlin.jvm.internal.o.g(frameSetParam, "frameSetParam");
        layoutParam.width = frameSetParam.f380816k;
        layoutParam.height = frameSetParam.f380817l;
        layoutParam.leftMargin = frameSetParam.f380813h;
        layoutParam.rightMargin = frameSetParam.f380814i;
        layoutParam.topMargin = frameSetParam.f380812g;
        layoutParam.bottomMargin = frameSetParam.f380815j;
        int[] rules = layoutParam.getRules();
        if (rules != null) {
            if (!(rules.length == 0)) {
                int length = rules.length;
                for (int i16 = 0; i16 < length; i16++) {
                    layoutParam.removeRule(i16);
                }
            }
        }
        if (frameSetParam.f380818m) {
            layoutParam.addRule(10);
        }
        if (frameSetParam.f380819n) {
            layoutParam.addRule(9);
        }
        if (frameSetParam.f380820o) {
            layoutParam.addRule(11);
        }
        if (frameSetParam.f380821p) {
            layoutParam.addRule(12);
        }
        if (frameSetParam.f380822q) {
            layoutParam.addRule(20);
        }
        if (frameSetParam.f380823r) {
            layoutParam.addRule(21);
        }
        if (frameSetParam.f380824s) {
            layoutParam.addRule(13);
        }
        if (frameSetParam.f380826u) {
            layoutParam.addRule(15);
        }
        if (frameSetParam.f380825t) {
            layoutParam.addRule(14);
        }
        boolean zIsEmpty = TextUtils.isEmpty(frameSetParam.f380827v);
        HashMap map = this.f109293v;
        if (!zIsEmpty && map.containsKey(frameSetParam.f380827v)) {
            Object obj = map.get(frameSetParam.f380827v);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(6, ((Integer) obj).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.f380828w) && map.containsKey(frameSetParam.f380828w)) {
            Object obj2 = map.get(frameSetParam.f380828w);
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(8, ((Integer) obj2).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.f380829x) && map.containsKey(frameSetParam.f380829x)) {
            Object obj3 = map.get(frameSetParam.f380829x);
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(5, ((Integer) obj3).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.f380830y) && map.containsKey(frameSetParam.f380830y)) {
            Object obj4 = map.get(frameSetParam.f380830y);
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(7, ((Integer) obj4).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.f380831z) && map.containsKey(frameSetParam.f380831z)) {
            Object obj5 = map.get(frameSetParam.f380831z);
            kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(3, ((Integer) obj5).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.A) && map.containsKey(frameSetParam.A)) {
            Object obj6 = map.get(frameSetParam.A);
            kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(2, ((Integer) obj6).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.B) && map.containsKey(frameSetParam.B)) {
            Object obj7 = map.get(frameSetParam.B);
            kotlin.jvm.internal.o.e(obj7, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(0, ((Integer) obj7).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.C) && map.containsKey(frameSetParam.C)) {
            Object obj8 = map.get(frameSetParam.C);
            kotlin.jvm.internal.o.e(obj8, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(1, ((Integer) obj8).intValue());
        }
        if (!TextUtils.isEmpty(frameSetParam.D) && map.containsKey(frameSetParam.D)) {
            Object obj9 = map.get(frameSetParam.D);
            kotlin.jvm.internal.o.e(obj9, "null cannot be cast to non-null type kotlin.Int");
            layoutParam.addRule(16, ((Integer) obj9).intValue());
        }
        if (TextUtils.isEmpty(frameSetParam.E) || !map.containsKey(frameSetParam.E)) {
            return;
        }
        Object obj10 = map.get(frameSetParam.E);
        kotlin.jvm.internal.o.e(obj10, "null cannot be cast to non-null type kotlin.Int");
        layoutParam.addRule(17, ((Integer) obj10).intValue());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }
}
