package pp2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.widget.DemoFooter;
import com.tencent.mm.plugin.finder.profile.widget.DemoHeader;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.nv1;
import wq4.rv1;
import wq4.sv1;
import x52.nl;

/* loaded from: classes3.dex */
public interface za {
    static void a(za zaVar, sv1 sv1Var, String str, boolean z16, String str2, int i16, int i17, nv1 nv1Var, int i18, Object obj) {
        rv1 rv1Var;
        RecyclerView recyclerView;
        WxRefreshLayout wxRefreshLayout;
        LinkedList list;
        LinkedList list2;
        Object next;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showList");
        }
        sv1 sv1Var2 = (i18 & 1) != 0 ? null : sv1Var;
        String str3 = (i18 & 2) != 0 ? "" : str;
        boolean z17 = false;
        boolean z18 = (i18 & 4) != 0 ? false : z16;
        String refPageType = (i18 & 8) != 0 ? "" : str2;
        int i19 = (i18 & 16) != 0 ? -1 : i16;
        int i26 = (i18 & 32) != 0 ? 0 : i17;
        nv1 nv1Var2 = (i18 & 64) != 0 ? null : nv1Var;
        com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = (com.tencent.mm.plugin.finder.profile.widget.b4) zaVar;
        b4Var.getClass();
        kotlin.jvm.internal.o.g(refPageType, "refPageType");
        if (((Number) nl.f420402a.m().p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", "multi notice disable, return.", null);
            return;
        }
        b4Var.B = str3 != null ? str3 : "";
        b4Var.D = refPageType;
        b4Var.C = i26;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = b4Var.f117638k;
        boolean z19 = o3Var != null && o3Var.h();
        List list3 = b4Var.f117641n;
        if (z19) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", "dialog is showing, special something.", null);
            if (z18) {
                ArrayList arrayList = new ArrayList();
                if (sv1Var2 != null && (list2 = sv1Var2.getList(0)) != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        rv1 rv1Var2 = (rv1) it.next();
                        Iterator it5 = ((ArrayList) list3).iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it5.next();
                                if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.finder.profile.widget.v2) next).f117910a.getString(4), rv1Var2.getString(4))) {
                                    break;
                                }
                            }
                        }
                        com.tencent.mm.plugin.finder.profile.widget.v2 v2Var = (com.tencent.mm.plugin.finder.profile.widget.v2) next;
                        if (v2Var != null) {
                            rv1Var2.set(1, Integer.valueOf(v2Var.f117910a.getInteger(1)));
                        }
                        kotlin.jvm.internal.o.d(rv1Var2);
                        arrayList.add(new com.tencent.mm.plugin.finder.profile.widget.v2(b4Var, rv1Var2));
                    }
                }
                ArrayList arrayList2 = (ArrayList) list3;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                b4Var.e();
                return;
            }
            return;
        }
        b4Var.f117645r = sv1Var2;
        b4Var.f117646s = nv1Var2;
        g32.w0 w0Var = b4Var.f117644q;
        if (w0Var != null) {
            w0Var.e();
        }
        ArrayList arrayList3 = (ArrayList) list3;
        arrayList3.clear();
        if (sv1Var2 == null || (list = sv1Var2.getList(0)) == null) {
            rv1Var = null;
        } else {
            Iterator it6 = list.iterator();
            rv1Var = null;
            while (it6.hasNext()) {
                rv1 rv1Var3 = (rv1) it6.next();
                if (rv1Var3.getBoolean(15)) {
                    rv1Var = rv1Var3;
                } else {
                    arrayList3.add(new com.tencent.mm.plugin.finder.profile.widget.v2(b4Var, rv1Var3));
                }
            }
        }
        if (arrayList3.size() > 1) {
            ph5.g0.t(arrayList3, new com.tencent.mm.plugin.finder.profile.widget.v3());
        }
        if (rv1Var != null) {
            arrayList3.add(0, new com.tencent.mm.plugin.finder.profile.widget.v2(b4Var, rv1Var));
        }
        Context context = b4Var.f117629b;
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(context, 0, 0);
        b4Var.f117638k = o3Var2;
        o3Var2.t(s65.x.a(context, 600.0f));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.b6s, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        if (sv1Var2 != null) {
            sv1Var2.getInteger(2);
        }
        b4Var.f117640m = (RecyclerView) viewInflate.findViewById(R.id.lq8);
        b4Var.f117643p = (WxRefreshLayout) viewInflate.findViewById(R.id.lr1);
        b4Var.f117642o = new com.tencent.mm.plugin.finder.profile.widget.n3(b4Var, b4Var.f117628a, b4Var.f117630c, b4Var.f117629b, b4Var.f117633f, false, 16, null);
        RecyclerView recyclerView2 = b4Var.f117640m;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView3 = b4Var.f117640m;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(b4Var.f117642o);
        }
        if (!b4Var.f117634g) {
            WxRefreshLayout wxRefreshLayout2 = b4Var.f117643p;
            if (wxRefreshLayout2 != null) {
                wxRefreshLayout2.F(new DemoHeader(context, null));
            }
            WxRefreshLayout wxRefreshLayout3 = b4Var.f117643p;
            if (wxRefreshLayout3 != null) {
                wxRefreshLayout3.D(new DemoFooter(context, null));
            }
        }
        WxRefreshLayout wxRefreshLayout4 = b4Var.f117643p;
        if (wxRefreshLayout4 != null) {
            wxRefreshLayout4.setOnSimpleAction(new com.tencent.mm.plugin.finder.profile.widget.w3(b4Var));
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = b4Var.f117638k;
        if (o3Var3 != null) {
            o3Var3.l(new com.tencent.mm.plugin.finder.profile.widget.x3(b4Var));
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var4 = b4Var.f117638k;
        if (o3Var4 != null) {
            o3Var4.k(viewInflate, 0, 0);
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var5 = b4Var.f117638k;
        if (o3Var5 != null) {
            o3Var5.A();
        }
        if (arrayList3.isEmpty() && (wxRefreshLayout = b4Var.f117643p) != null) {
            wxRefreshLayout.c();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", "scroll to " + i19, null);
        if (i19 > 0 && i19 < arrayList3.size() && (recyclerView = b4Var.f117640m) != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(Integer.valueOf(i19));
            Collections.reverse(arrayList4);
            ie0.a.d(recyclerView, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget", "showList", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeListInfo;Ljava/lang/String;ZLjava/lang/String;IILcom/tencent/mm/protocal/protobuf/FinderLiveNextLiveNotificationInfo;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget", "showList", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeListInfo;Ljava/lang/String;ZLjava/lang/String;IILcom/tencent/mm/protocal/protobuf/FinderLiveNextLiveNotificationInfo;)V", "Undefined", "scrollToPosition", "(I)V");
        }
        TextView textView = b4Var.f117639l;
        if (textView != null && textView.getVisibility() == 0) {
            z17 = true;
        }
        if (z17) {
            lf0.g gVar = new lf0.g();
            gVar.s("source_type", Integer.valueOf(b4Var.f117632e == 102 ? 2 : 1));
            gVar.o("notice_type", 2);
            bv4.m mVarC = bv4.n0.c(y00.w0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0.f4((y00.w0) mVarC, yc2.n4.f434172e, b4Var.f117628a, 0L, 0, b4Var.f117636i, null, null, null, null, "", gVar.toString(), "", "", 0L, 0, null, 57824, null);
        }
    }
}
