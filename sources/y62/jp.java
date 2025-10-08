package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vf1;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class jp extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(er erVar, Continuation continuation) {
        super(2, continuation);
        this.f431029d = erVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jp(this.f431029d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jp jpVar = (jp) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jpVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        String url;
        wf1 wf1Var;
        wf1 wf1Var2;
        wf1 wf1Var3;
        LinkedList list;
        wf1 wf1Var4;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        while (!((zd2.v0) this.f431029d.business(zd2.v0.class)).X2.isEmpty()) {
            er erVar = this.f431029d;
            synchronized (erVar.f430565u) {
                vf1 vf1Var = (vf1) ((zd2.v0) erVar.business(zd2.v0.class)).X2.poll();
                if (vf1Var != null) {
                    Iterator it = erVar.f430569y.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i17 = -1;
                            break;
                        }
                        c75.c cVar = (c75.c) it.next();
                        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
                        if (kotlin.jvm.internal.o.b((hVar == null || (wf1Var4 = hVar.f334419h) == null) ? null : wf1Var4.getString(0), vf1Var.getString(0))) {
                            break;
                        }
                        i17++;
                    }
                    if (i17 != -1 && erVar.f430569y.size() > 0) {
                        Object obj2 = erVar.f430569y.get(i17);
                        qb2.h hVar2 = obj2 instanceof qb2.h ? (qb2.h) obj2 : null;
                        if (((hVar2 == null || (wf1Var3 = hVar2.f334419h) == null || (list = wf1Var3.getList(13)) == null) ? 0 : list.size()) != vf1Var.getList(1).size() && hVar2 != null) {
                            hVar2.f334418g = 0;
                        }
                        if (vf1Var.getList(1).size() > 0) {
                            wf1 wf1Var5 = hVar2 != null ? hVar2.f334419h : null;
                            if (wf1Var5 != null) {
                                wf1Var5.set(13, vf1Var.getList(1));
                            }
                        }
                        String str = er.V;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("version banner livemsg ");
                        sb6.append((hVar2 == null || (wf1Var2 = hVar2.f334419h) == null) ? null : new Integer(wf1Var2.getInteger(19)));
                        sb6.append(" , wording: ");
                        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) vf1Var.getCustom(2);
                        sb6.append(finderJumpInfo != null ? finderJumpInfo.getWording() : null);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb6.toString(), null);
                        FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) vf1Var.getCustom(2);
                        if (finderJumpInfo2 != null) {
                            qb2.h hVar3 = new qb2.h(finderJumpInfo2);
                            Iterator it5 = erVar.f430568x.iterator();
                            int i18 = 0;
                            while (true) {
                                if (!it5.hasNext()) {
                                    i16 = -1;
                                    break;
                                }
                                c75.c cVar2 = (c75.c) it5.next();
                                qb2.h hVar4 = cVar2 instanceof qb2.h ? (qb2.h) cVar2 : null;
                                if (kotlin.jvm.internal.o.b((hVar4 == null || (wf1Var = hVar4.f334419h) == null) ? null : wf1Var.getString(0), vf1Var.getString(0))) {
                                    i16 = i18;
                                    break;
                                }
                                i18++;
                            }
                            erVar.f430568x.set(i16, hVar3);
                            wf1 wf1Var6 = hVar3.f334419h;
                            if (wf1Var6 != null && wf1Var6.getBoolean(20)) {
                                oh5.l lVar = erVar.U;
                                String str2 = lVar != null ? (String) lVar.f319907d : null;
                                String str3 = lVar != null ? (String) lVar.f319908e : null;
                                if (str2 != null && str3 != null) {
                                    String str4 = er.V;
                                    StringBuilder sb7 = new StringBuilder();
                                    sb7.append("banner cacheInfo clear id: ");
                                    sb7.append(str3);
                                    sb7.append(" url ");
                                    sb7.append(str2);
                                    sb7.append(" , new info : id ");
                                    wf1 wf1Var7 = hVar3.f334419h;
                                    sb7.append(wf1Var7 != null ? wf1Var7.getString(0) : null);
                                    sb7.append(" wording ");
                                    sb7.append(hVar3.f334415d.getWording());
                                    sb7.append(" needPreload ");
                                    wf1 wf1Var8 = hVar3.f334419h;
                                    sb7.append(wf1Var8 != null ? new Integer(wf1Var8.getInteger(1)) : null);
                                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb7.toString(), null);
                                    ((xb0.h3) ((yb0.x2) bv4.n0.c(yb0.x2.class))).da(str2);
                                    erVar.T.put(str3, new Long(0L));
                                }
                                if (wf1Var6.getInteger(1) == 1) {
                                    Html5Info html5_info = hVar3.f334415d.getHtml5_info();
                                    if (html5_info == null || (url = html5_info.getUrl()) == null) {
                                        url = "";
                                    }
                                    er.O3(erVar, url, wf1Var6);
                                }
                            }
                            if (!kotlin.jvm.internal.o.b(hVar2 != null ? hVar2.f334415d : null, finderJumpInfo2)) {
                                erVar.f430569y.set(i17, hVar3);
                                if (i17 == erVar.f430564t % erVar.f430569y.size()) {
                                    String str5 = er.V;
                                    StringBuilder sb8 = new StringBuilder();
                                    sb8.append("notify index: ");
                                    sb8.append(i17);
                                    sb8.append(", wording: ");
                                    FinderJumpInfo finderJumpInfo3 = (FinderJumpInfo) vf1Var.getCustom(2);
                                    sb8.append(finderJumpInfo3 != null ? finderJumpInfo3.getWording() : null);
                                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb8.toString(), null);
                                    WxRecyclerAdapter wxRecyclerAdapter = erVar.f430559o;
                                    if (wxRecyclerAdapter != null) {
                                        wxRecyclerAdapter.notifyItemChanged(erVar.f430564t, "bannerselected");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
