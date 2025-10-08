package y62;

import android.text.TextUtils;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class lp extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ er f431202d;

    /* renamed from: e */
    public final /* synthetic */ qb2.h f431203e;

    /* renamed from: f */
    public final /* synthetic */ String f431204f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp(er erVar, qb2.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f431202d = erVar;
        this.f431203e = hVar;
        this.f431204f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lp(this.f431202d, this.f431203e, this.f431204f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lp lpVar = (lp) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lpVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderJumpInfo finderJumpInfo;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = er.V;
        StringBuilder sb6 = new StringBuilder("remove, currentTitle: ");
        c75.c cVar = this.f431202d.f430562r;
        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        sb6.append((hVar == null || (finderJumpInfo = hVar.f334415d) == null) ? null : finderJumpInfo.getWording());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb6.toString(), null);
        er erVar = this.f431202d;
        qb2.h hVar2 = this.f431203e;
        String dislikeBannerId = this.f431204f;
        synchronized (erVar.f430565u) {
            if (erVar.f430569y.size() > 0) {
                ArrayList arrayList = erVar.f430569y;
                if (kotlin.jvm.internal.o.b(hVar2, arrayList.get(erVar.f430564t % arrayList.size()))) {
                    ArrayList arrayList2 = erVar.f430569y;
                    arrayList2.remove(erVar.f430564t % arrayList2.size());
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "after remove dataList size: " + erVar.f430569y.size(), null);
                    WxRecyclerAdapter wxRecyclerAdapter = erVar.f430559o;
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyItemRemoved(erVar.f430564t);
                    }
                }
            }
        }
        dd2.e eVar = (dd2.e) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63107y).getValue();
        eVar.getClass();
        kotlin.jvm.internal.o.g(dislikeBannerId, "dislikeBannerId");
        if (!TextUtils.isEmpty(dislikeBannerId)) {
            synchronized (eVar) {
                z52.e eVar2 = new z52.e();
                eVar2.field_dislikeBannerId = dislikeBannerId;
                eVar2.field_timestamp = System.currentTimeMillis();
                boolean zReplace = eVar.replace(eVar2);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDislikeBannerStorage", "recordDislikeBanner dislikeBannerId:%s ret:%b", dislikeBannerId, Boolean.valueOf(zReplace));
                if (zReplace && !eVar.f210249f.contains(dislikeBannerId)) {
                    eVar.f210249f.add(dislikeBannerId);
                }
            }
        }
        if (this.f431202d.f430569y.size() <= 0) {
            RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.f431202d.f430558n;
            if (recyclerHorizontalViewPager != null) {
                recyclerHorizontalViewPager.setVisibility(8);
            }
            er erVar2 = this.f431202d;
            erVar2.f430561q = true;
            RecyclerHorizontalViewPager recyclerHorizontalViewPager2 = erVar2.f430558n;
            if (recyclerHorizontalViewPager2 != null) {
                recyclerHorizontalViewPager2.setFrozeTouch(false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "only one banner gone banner plugin", null);
        } else {
            this.f431202d.k4();
        }
        return oh5.f0.f319900a;
    }
}
