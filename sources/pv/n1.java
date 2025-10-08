package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cj;
import wq4.hj;

/* loaded from: classes12.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f330942d;

    /* renamed from: e */
    public final /* synthetic */ FlutterBizPlugin f330943e;

    /* renamed from: f */
    public final /* synthetic */ int f330944f;

    /* renamed from: g */
    public final /* synthetic */ boolean f330945g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f330946h;

    /* renamed from: i */
    public final /* synthetic */ List f330947i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(FlutterBizPlugin flutterBizPlugin, int i16, boolean z16, di5.l lVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f330943e = flutterBizPlugin;
        this.f330944f = i16;
        this.f330945g = z16;
        this.f330946h = lVar;
        this.f330947i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f330943e, this.f330944f, this.f330945g, this.f330946h, this.f330947i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330942d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FlutterBizPlugin flutterBizPlugin = this.f330943e;
            if (flutterBizPlugin.f62160w) {
                ((rd5.t0) rd5.t0.f344539d).B(new f1(this.f330946h));
                return f0Var;
            }
            flutterBizPlugin.f62160w = true;
            com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
            zVar.g().y("live_bar_list_last_refresh_time", System.currentTimeMillis());
            long jCurrentTimeMillis = System.currentTimeMillis();
            m1 m1Var = new m1(this.f330943e, jCurrentTimeMillis);
            ((rd5.t0) rd5.t0.f344539d).B(new h1(this.f330943e, jCurrentTimeMillis));
            int i17 = this.f330944f;
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.f330947i);
            this.f330942d = 1;
            obj = zVar.d(i17, linkedList, m1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        hj hjVar = (hj) obj;
        if (hjVar != null) {
            int i18 = this.f330944f;
            com.tencent.mm.pluginsdk.model.z zVar2 = com.tencent.mm.pluginsdk.model.z.f179182a;
            int i19 = hjVar.f400821g;
            zVar2.g().x("bar_list_refresh_interval-" + i18, i19);
            int i26 = hjVar.f400822h;
            zVar2.g().x("bar_list_keep_data_interval-" + i18, i26);
            if (i18 == 2) {
                zVar2.w(hjVar);
            }
        } else {
            hjVar = null;
        }
        FlutterBizPlugin flutterBizPlugin2 = this.f330943e;
        String str = flutterBizPlugin2.f62144d;
        flutterBizPlugin2.f62160w = false;
        LinkedList linkedList2 = hjVar != null ? hjVar.f400818d : null;
        StringBuilder sb6 = new StringBuilder("doGetBizFinderLives cgi response size=");
        sb6.append(linkedList2 != null ? linkedList2.size() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (linkedList2 != null && !linkedList2.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            arrayList = new ArrayList();
        } else {
            List listI = com.tencent.mm.pluginsdk.model.z.f179182a.i(linkedList2, this.f330945g);
            FlutterBizPlugin flutterBizPlugin3 = this.f330943e;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listI, 10));
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                arrayList2.add(flutterBizPlugin3.a((cj) it.next()));
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f330943e.f62144d, "doGetBizFinderLives getValidBizFinderLiveInfo size=" + arrayList2.size(), null);
            arrayList = arrayList2;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new j1(this.f330943e, this.f330944f, arrayList, this.f330946h));
        return f0Var;
    }
}
