package fe2;

import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.plugin.finder.live.plugin.oh0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f228049e;

    public c4(l5 l5Var, xd2.p pVar) {
        this.f228048d = l5Var;
        this.f228049e = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l92.c cVar;
        vh0.p pVar;
        ArrayList<xd2.p> lastMicUserList;
        l5 l5Var = this.f228048d;
        td2.c cVar2 = l5Var.f389183c;
        if (cVar2 != null && (lastMicUserList = cVar2.getLastMicUserList()) != null) {
            lastMicUserList.clear();
        }
        ((zd2.d4) l5Var.c(zd2.d4.class)).z4(this.f228049e);
        ni0.s sVarC = l5Var.C();
        if (sVarC != null) {
            sVarC.R = true;
        }
        oh0 oh0Var = l5Var.f228166h;
        if (oh0Var != null && (cVar = (l92.c) ((zd2.d4) oh0Var.P0(zd2.d4.class)).B.getValue()) != null) {
            LinkedList<l92.a> linkedList = cVar.f296817a;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (l92.a aVar : linkedList) {
                String strB = aVar.b();
                l92.h hVar = aVar.f296807b;
                arrayList.add(new ui0.a(strB, new b75.b(hVar.f13002a, hVar.f13003b, hVar.f13004c, hVar.f13005d), false));
            }
            Object obj = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", "preAddCameraView micDataSize: " + arrayList.size(), null);
            String strK5 = ((zd2.v0) oh0Var.P0(zd2.v0.class)).k5();
            if (strK5 == null) {
                strK5 = "";
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((ui0.a) next).f373069a, strK5)) {
                    obj = next;
                    break;
                }
            }
            if (obj == null) {
                arrayList.add(new ui0.a(strK5, new b75.b(0.0f, 0.0f, 0.1f, 0.1f), true));
            }
            ni0.s sVarT1 = oh0Var.t1();
            oh0Var.f107731q.d(arrayList, cVar.f296818b, (sVarT1 == null || (pVar = sVarT1.D) == null || !pVar.f381735i) ? false : true);
        }
        ni0.s sVarC2 = l5Var.C();
        if (sVarC2 != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            sVarC2.M0(l5Var.f228155c1 ? 5 : 2);
        }
        oh0 oh0Var2 = l5Var.f228166h;
        if (oh0Var2 != null) {
            oh0Var2.u1();
        }
        oh0 oh0Var3 = l5Var.f228166h;
        if (oh0Var3 != null) {
            TRTCVideoRatioLayout tRTCVideoRatioLayout = oh0Var3.f107731q.renderRatioLayout;
            tRTCVideoRatioLayout.getClass();
            tRTCVideoRatioLayout.f64578m.d(false);
        }
    }
}
