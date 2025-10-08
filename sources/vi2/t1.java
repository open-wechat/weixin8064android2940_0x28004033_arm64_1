package vi2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.a72;
import wq4.oh5;
import wq4.qv3;

/* loaded from: classes2.dex */
public final class t1 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f382385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f382386e;

    public t1(WxRecyclerAdapter wxRecyclerAdapter, p2 p2Var) {
        this.f382385d = wxRecyclerAdapter;
        this.f382386e = p2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        String str;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", "click item pos:" + (i16 - this.f382385d.X()), null);
        sf2.b2 b2Var = (sf2.b2) holder.f20435i;
        if (b2Var != null) {
            p2 p2Var = this.f382386e;
            b32.j1 j1Var = p2Var.f382335d;
            if (j1Var == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            qv3 qv3Var = b2Var.f355271d;
            String str2 = qv3Var.A;
            float f16 = (float) qv3Var.f408544y;
            float f17 = (float) qv3Var.f408545z;
            um2.b bVar = (um2.b) j1Var;
            Intent intent = bVar.f374333i;
            if (intent == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent.putExtra("saveLocation", true);
            Intent intent2 = bVar.f374333i;
            if (intent2 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String str3 = qv3Var.f408527e;
            boolean z16 = x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            intent2.putExtra("get_poi_name", str3);
            Intent intent3 = bVar.f374333i;
            if (intent3 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            if (str2 == null) {
                str2 = "";
            }
            intent3.putExtra("get_city", str2);
            Intent intent4 = bVar.f374333i;
            if (intent4 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent4.putExtra("get_lat", f17);
            Intent intent5 = bVar.f374333i;
            if (intent5 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent5.putExtra("get_lng", f16);
            Intent intent6 = bVar.f374333i;
            if (intent6 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            LinkedList DescList = qv3Var.f408532m;
            kotlin.jvm.internal.o.f(DescList, "DescList");
            StringBuffer stringBuffer = new StringBuffer();
            int size = DescList.size();
            for (int i17 = 0; i17 < size; i17++) {
                oh5 oh5Var = (oh5) DescList.get(i17);
                if (oh5Var != null && (str = oh5Var.f406577d) != null && !kotlin.jvm.internal.o.b(str, "")) {
                    String str4 = oh5Var.f406577d;
                    kotlin.jvm.internal.o.f(str4, "getString(...)");
                    String lowerCase = str4.toLowerCase();
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    if (!kotlin.jvm.internal.o.b(lowerCase, "null")) {
                        stringBuffer.append(oh5Var.f406577d);
                        if (i17 < DescList.size() - 1) {
                            stringBuffer.append("\u00b7");
                        }
                    }
                }
            }
            intent6.putExtra("get_poi_address", stringBuffer.toString());
            Intent intent7 = bVar.f374333i;
            if (intent7 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String str5 = qv3Var.f408526d;
            intent7.putExtra("get_poi_classify_id", str5 != null ? str5 : "");
            b32.j1 j1Var2 = p2Var.f382335d;
            if (j1Var2 == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            ((um2.b) j1Var2).d(false);
            WxRecyclerView wxRecyclerView = p2Var.f382336e;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("lbsRecyclerView");
                throw null;
            }
            wxRecyclerView.setVisibility(8);
            b32.j1 j1Var3 = p2Var.f382335d;
            if (j1Var3 == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            a72 a72Var = ((um2.b) j1Var3).f374331g;
            if (a72Var != null) {
                fk2.k2 k2Var = fk2.k2.f230402a;
                FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setLbsFlag(5);
                    finderFeedReportObject.setSelectLocation(a72Var);
                    finderFeedReportObject.setRecommend_lbs_position(i16);
                }
            }
        }
    }
}
