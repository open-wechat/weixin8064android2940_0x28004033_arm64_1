package bi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.b0;
import ph5.n0;
import rg2.u2;
import ug2.g0;
import wq4.al2;
import wq4.d22;
import wq4.dr2;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f16329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f16330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f16331f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f16332g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f16333h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar, com.tencent.mm.modelbase.f fVar, di5.l lVar, boolean z16, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f16329d = xVar;
        this.f16330e = fVar;
        this.f16331f = lVar;
        this.f16332g = z16;
        this.f16333h = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f16329d, this.f16330e, this.f16331f, this.f16332g, this.f16333h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        LinkedList<p22> linkedList;
        LinkedList linkedList2;
        d22 d22Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x xVar = this.f16329d;
        String str = xVar.f16357g;
        StringBuilder sb6 = new StringBuilder("#loadDataWithCgi cgi end. errType=");
        com.tencent.mm.modelbase.f fVar = this.f16330e;
        sb6.append(fVar.f66520a);
        sb6.append(" errCode=");
        sb6.append(fVar.f66521b);
        sb6.append(" themeId: ");
        sb6.append(xVar.f16355e);
        m2.j(str, sb6.toString(), null);
        int i16 = fVar.f66520a;
        di5.l lVar = this.f16331f;
        if (i16 == 0 && fVar.f66521b == 0) {
            dr2 dr2Var = (dr2) fVar.f66523d;
            xVar.f16370t = dr2Var;
            boolean z17 = lVar == null && this.f16332g;
            xVar.getClass();
            String str2 = xVar.f16357g;
            m2.j(str2, "#transResponseToListData cleanCurrent=" + z17, null);
            if (dr2Var != null && (d22Var = dr2Var.f397536s) != null) {
                xVar.a(d22Var.getInteger(0));
                m2.j(str2, "transResponseToListData: bottomExtraInfo=" + d22Var.getInteger(1), null);
                ThemeLivingItemConvertFactory themeLivingItemConvertFactory = xVar.f16369s;
                if (themeLivingItemConvertFactory != null) {
                    themeLivingItemConvertFactory.setBottomExtraInfo(d22Var.getInteger(1));
                }
            }
            ArrayList arrayList = xVar.f16367q;
            if (z17) {
                int size = arrayList.size();
                arrayList.clear();
                a aVar2 = xVar.f16368r;
                if (aVar2 != null) {
                    aVar2.notifyItemRangeRemoved(0, size);
                }
            }
            List listC = xVar.c();
            int i17 = 10;
            int i18 = 2;
            if (dr2Var != null && (linkedList2 = dr2Var.f397524d) != null) {
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    LinkedList card_list = ((p22) it.next()).f407000h;
                    kotlin.jvm.internal.o.f(card_list, "card_list");
                    StringBuilder sb7 = new StringBuilder();
                    Iterator it5 = card_list.iterator();
                    while (it5.hasNext()) {
                        o22 o22Var = (o22) it5.next();
                        FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
                        if (((ArrayList) listC).contains(Long.valueOf(finderObject != null ? finderObject.getId() : 0L))) {
                            StringBuilder sb8 = new StringBuilder("id=");
                            FinderObject finderObject2 = (FinderObject) o22Var.getCustom(2);
                            sb8.append(finderObject2 != null ? Long.valueOf(finderObject2.getId()) : null);
                            sb8.append(" name=");
                            FinderObject finderObject3 = (FinderObject) o22Var.getCustom(2);
                            sb8.append(finderObject3 != null ? finderObject3.getNickname() : null);
                            sb7.append(sb8.toString() + '\n');
                            it5.remove();
                        }
                    }
                    String string = sb7.toString();
                    kotlin.jvm.internal.o.d(string);
                    if (!(string.length() > 0)) {
                        string = null;
                    }
                    if (string != null) {
                        m2.j(str2, "#checkAndRemoveDuplicateData remove: ".concat(string), null);
                        int i19 = u2.f345831a;
                        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                }
            }
            dr2 dr2Var2 = xVar.f16370t;
            boolean z18 = dr2Var2 != null ? dr2Var2.f397531n : true;
            m2.j(str2, "#transResponseToListData skipAsyncLoadLiveInfo=" + z18, null);
            if (dr2Var != null && (linkedList = dr2Var.f397524d) != null) {
                for (p22 p22Var : linkedList) {
                    StringBuilder sb9 = new StringBuilder("#transResponseToListData container.type=");
                    sb9.append(p22Var.f406997e);
                    sb9.append(" container.container_id=");
                    sb9.append(p22Var.f406996d);
                    sb9.append(" container.card_list.size=");
                    LinkedList<o22> linkedList3 = p22Var.f407000h;
                    sb9.append(linkedList3.size());
                    m2.j(str2, sb9.toString(), null);
                    int i26 = p22Var.f406997e;
                    if (i26 == 4 || i26 == i17 || i26 == 11) {
                        for (o22 o22Var2 : linkedList3) {
                            FinderObject finderObject4 = (FinderObject) o22Var2.getCustom(i18);
                            if (finderObject4 != null) {
                                dl2.s sVar = dl2.t.f214868a;
                                List listC2 = b0.c(finderObject4);
                                int iD = j42.y.d(0);
                                al2 al2Var = xVar.f16366p;
                                if (al2Var == null) {
                                    kotlin.jvm.internal.o.o("contextObj");
                                    throw null;
                                }
                                FinderItem finderItem = (FinderItem) n0.X(sVar.j(listC2, iD, al2Var));
                                if (finderItem != null) {
                                    int integer = o22Var2.getInteger(1);
                                    if (integer == 4) {
                                        arrayList.add(new ug2.b0(finderItem, o22Var2, p22Var, o22Var2.getString(8), z18));
                                    } else if (integer == 13) {
                                        arrayList.add(new g0(finderItem, o22Var2, p22Var, o22Var2.getString(8), z18));
                                    }
                                }
                            }
                            a aVar3 = xVar.f16368r;
                            if (aVar3 != null) {
                                aVar3.notifyItemInserted(arrayList.size() - 1);
                            }
                            i18 = 2;
                        }
                    }
                    i17 = 10;
                    i18 = 2;
                }
            }
            xVar.f16375y.E3(((dr2) fVar.f66523d).f397540w * 1000);
            z16 = true;
        } else {
            z16 = false;
        }
        if (lVar != null) {
            lVar.invoke(fVar);
        } else {
            WxRefreshLayout wxRefreshLayout = xVar.f16364n;
            if (wxRefreshLayout == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout.k(z16);
            WxRefreshLayout wxRefreshLayout2 = xVar.f16364n;
            if (wxRefreshLayout2 == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout2.f(z16);
        }
        di5.l lVar2 = this.f16333h;
        if (lVar2 != null) {
            lVar2.invoke(fVar);
        }
        return f0.f319900a;
    }
}
