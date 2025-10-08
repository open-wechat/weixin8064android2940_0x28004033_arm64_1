package bg2;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import md2.j4;
import md2.k4;
import sf2.j5;

/* loaded from: classes2.dex */
public final class f1 implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f15516d;

    /* renamed from: e */
    public final /* synthetic */ q1 f15517e;

    public f1(ArrayList arrayList, q1 q1Var) {
        this.f15516d = arrayList;
        this.f15517e = q1Var;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return true;
        }
        ArrayList arrayList = this.f15516d;
        Object obj = arrayList.get(i16 - iX);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        j5 j5Var = (j5) obj;
        boolean z16 = j5Var instanceof BaseFinderFeed;
        if (!z16 || !j4.f304079a.C((BaseFinderFeed) j5Var)) {
            m2.j("NearbyLiveViewCallback", "onItemLongClick return for not live feed.", null);
        }
        if (!z16) {
            return true;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        if (!j4.f304079a.C(baseFinderFeed)) {
            return true;
        }
        k4 k4Var = k4.f304092a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1VarE1 = k4Var.e1(context, baseFinderFeed, 1001, this.f15517e.a(), new e1(arrayList, j5Var, adapter, i16));
        if (i1VarE1 == null) {
            return true;
        }
        i1VarE1.u();
        return true;
    }
}
