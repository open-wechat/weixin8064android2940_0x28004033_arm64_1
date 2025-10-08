package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class cq implements s65.k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430394d;

    public cq(er erVar) {
        this.f430394d = erVar;
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) throws JSONException {
        RecyclerHorizontalViewPager recyclerHorizontalViewPager;
        String url;
        String string;
        FinderJumpInfo finderJumpInfo;
        FinderJumpInfo finderJumpInfo2;
        er erVar = this.f430394d;
        int i17 = erVar.f430564t;
        ArrayList arrayList = erVar.f430569y;
        if (i17 != -1) {
            erVar.f430564t = i16;
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "hand change index: " + erVar.f430564t, null);
            if (arrayList.size() > 0) {
                erVar.f430562r = (c75.c) arrayList.get(erVar.f430564t % arrayList.size());
            }
        }
        c75.c cVar = erVar.f430562r;
        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        String str2 = er.V;
        StringBuilder sb6 = new StringBuilder("pagechange title :");
        sb6.append((hVar == null || (finderJumpInfo2 = hVar.f334415d) == null) ? null : finderJumpInfo2.getWording());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb6.toString(), null);
        wf1 wf1Var = hVar != null ? hVar.f334419h : null;
        boolean z18 = false;
        int ext_type = (hVar == null || (finderJumpInfo = hVar.f334415d) == null) ? 0 : finderJumpInfo.getExt_type();
        String str3 = "";
        if (hVar != null) {
            erVar.V3(hVar);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[3];
            if (wf1Var == null || (string = wf1Var.getString(0)) == null) {
                string = "";
            }
            objArr[0] = string;
            objArr[1] = 2;
            objArr[2] = Integer.valueOf(erVar.Y3(hVar));
            g0Var.c(27755, objArr);
            LinkedList<qb2.h> linkedList = erVar.C;
            if (ext_type == 1) {
                p62.r3 r3Var = p62.r3.f325098a;
                wf1 wf1Var2 = hVar.f334419h;
                r3Var.a(1, wf1Var2 != null ? wf1Var2.getString(0) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "gift add 2 del, index = " + arrayList.indexOf(hVar), null);
                linkedList.add(hVar);
            } else {
                for (qb2.h hVar2 : linkedList) {
                    int iIndexOf = arrayList.indexOf(hVar2);
                    if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
                        String str4 = er.V;
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "gift 2 del, index = " + iIndexOf, null);
                        arrayList.remove(hVar2);
                        WxRecyclerAdapter wxRecyclerAdapter = erVar.f430559o;
                        if (wxRecyclerAdapter != null) {
                            wxRecyclerAdapter.notifyItemRemoved(iIndexOf);
                        }
                    }
                }
                linkedList.clear();
            }
            if (erVar.M) {
                erVar.k4();
                erVar.M = false;
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = erVar.f430559o;
            if (wxRecyclerAdapter2 != null) {
                int i18 = erVar.f430564t;
                String str5 = er.V;
                wxRecyclerAdapter2.notifyItemChanged(i18, "bannerselected");
            }
        }
        if (hVar == null || wf1Var == null) {
            return;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = wf1Var.getInteger(1);
        int integer = wf1Var.getInteger(15);
        FinderJumpInfo finderJumpInfo3 = hVar.f334415d;
        if (finderJumpInfo3.getHtml5_info() != null) {
            Html5Info html5_info = finderJumpInfo3.getHtml5_info();
            if (html5_info != null && html5_info.getStyle() == 1) {
                Html5Info html5_info2 = finderJumpInfo3.getHtml5_info();
                if (html5_info2 != null && (url = html5_info2.getUrl()) != null) {
                    str3 = url;
                }
                x52.nl nlVar = x52.nl.f420402a;
                oh5.g gVar = x52.nl.f420459h0;
                if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 2) {
                    if (integer == 1) {
                        if (str3.length() == 0) {
                            StringBuilder sb7 = new StringBuilder("[preloadAdH5] fail, stack:");
                            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            sb7.append(new com.tencent.mm.sdk.platformtools.c4());
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb7.toString(), null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "[preloadAdH5] url:".concat(str3), null);
                            sj1.b0 b0Var = new sj1.b0();
                            b0Var.f356750a = str3;
                            b0Var.f356752c = com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(b0Var);
                            ((rj1.c1) ((sj1.f0) rg0.j1.s(sj1.f0.class))).h(arrayList2);
                        }
                    }
                    if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 0 && (recyclerHorizontalViewPager = erVar.f430558n) != null) {
                        recyclerHorizontalViewPager.postDelayed(new bq(f0Var, str3, hVar, erVar, wf1Var), wf1Var.getInteger(16));
                    }
                }
            }
        }
        if (finderJumpInfo3.getJumpinfo_type() == 3) {
            NativeInfo native_info = finderJumpInfo3.getNative_info();
            if (native_info != null && native_info.getNative_type() == 17) {
                z18 = true;
            }
            if (z18) {
                ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).da(0L, "", "", false, true);
            }
        }
    }
}
