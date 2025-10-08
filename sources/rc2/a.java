package rc2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostUI;
import com.tencent.mm.plugin.finder.live.view.m8;
import com.tencent.mm.plugin.finder.live.view.wb;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import qb2.nc;
import wq4.ea1;
import wq4.kx1;
import wq4.lx1;
import wq4.rv1;
import wq4.ty3;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344144d;

    public a(f0 f0Var) {
        this.f344144d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        LinkedList list;
        ArrayList arrayList;
        Object next;
        ty3 ty3Var;
        n82.b bVar;
        String username;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$addItemWidget$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f344144d;
        ea1 ea1Var = f0Var.f344196J;
        if (ea1Var != null && (list = ea1Var.getList(2)) != null) {
            Iterator it = list.iterator();
            while (true) {
                arrayList = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((lx1) next).getInteger(0) == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            lx1 lx1Var = (lx1) next;
            if (lx1Var != null) {
                com.tencent.mm.protobuf.g byteString = lx1Var.getByteString(5);
                if (byteString != null) {
                    ty3Var = new ty3();
                    try {
                        ty3Var.parseFrom(byteString.g());
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                } else {
                    ty3Var = null;
                }
                if ((ty3Var != null ? ty3Var.getInteger(0) : 0) > 0) {
                    b32.g gVar = b32.h.f11556a;
                    tb2.e eVar = nc.E;
                    b32.s1 s1VarB = gVar.b(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444185n : null);
                    if (s1VarB != null) {
                        FinderContact finderContactI = b32.d.i(s1VarB);
                        m8 m8VarW = f0Var.W();
                        wb wbVar = (wb) ((oh5.n) f0Var.V).getValue();
                        LinkedList linkedList = f0Var.Q.f318560f;
                        if (linkedList != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : linkedList) {
                                if (((kx1) obj).getInteger(1) == 1) {
                                    arrayList3.add(obj);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
                            Iterator it5 = arrayList3.iterator();
                            while (it5.hasNext()) {
                                kx1 kx1Var = (kx1) it5.next();
                                rv1 rv1Var = new rv1();
                                com.tencent.mm.protobuf.g byteString2 = kx1Var.getByteString(2);
                                byte[] bArrG = byteString2 != null ? byteString2.g() : null;
                                if (bArrG != null) {
                                    try {
                                        rv1Var.parseFrom(bArrG);
                                    } catch (Exception e17) {
                                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                                    }
                                }
                                String string = rv1Var.getString(4);
                                if (string == null) {
                                    string = "";
                                }
                                arrayList4.add(string);
                            }
                            arrayList = arrayList4;
                        }
                        h hVar = new h(f0Var);
                        m8VarW.getClass();
                        com.tencent.mm.plugin.finder.live.widget.d0.J(m8VarW, wbVar, false, 0, 6, null);
                        m8VarW.f110126J = finderContactI;
                        m8VarW.P = hVar;
                        m8VarW.K = arrayList;
                        WxRefreshLayout wxRefreshLayout = m8VarW.S;
                        if (wxRefreshLayout != null) {
                            wxRefreshLayout.E(false);
                        }
                        FinderContact finderContact = m8VarW.f110126J;
                        m8.Q(m8VarW, true, null, (finderContact == null || (username = finderContact.getUsername()) == null) ? "" : username, 0, 2, null);
                        View view2 = m8VarW.M;
                        if (view2 != null) {
                            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                            int i16 = ((k0Var instanceof com.tencent.mm.plugin.finder.live.view.t1) || (k0Var instanceof com.tencent.mm.plugin.finder.live.view.y1) || (m8VarW.f111497e instanceof FinderGameLivePostUI)) ? 0 : 8;
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList5.add(Integer.valueOf(i16));
                            Collections.reverse(arrayList5);
                            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget", "show", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;Lcom/tencent/mm/protocal/protobuf/FinderContact;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget", "show", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;Lcom/tencent/mm/protocal/protobuf/FinderContact;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    }
                } else {
                    b32.s1 s1VarB2 = b32.h.f11556a.b(np2.c.e(f0Var.f111497e));
                    if (s1VarB2 != null) {
                        FinderContact finderContactI2 = b32.d.i(s1VarB2);
                        tb2.e eVar2 = nc.E;
                        if (eVar2 != null && (bVar = eVar2.f363005i) != null) {
                            kotlinx.coroutines.l.d(bVar, null, null, new k(f0Var, finderContactI2, null), 3, null);
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$addItemWidget$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
