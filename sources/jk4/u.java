package jk4;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.Map;
import mh4.v0;
import org.json.JSONObject;
import ph5.b1;
import ph5.c1;
import sb0.w1;

/* loaded from: classes9.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f280774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f280775e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280776f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f280777g;

    public u(w wVar, y yVar, int i16, ViewGroup viewGroup, String str) {
        this.f280774d = wVar;
        this.f280775e = yVar;
        this.f280776f = viewGroup;
        this.f280777g = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachRecommendBoxUIC$updateRecommendBox$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f280774d;
        wVar.getClass();
        y item = this.f280775e;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(wVar.f280780e);
        sb6.append("|39|");
        x xVar = wVar.f280782g;
        if (xVar == null || (str = xVar.f280788c) == null) {
            str = "";
        }
        sb6.append(eo.r0.b(str, ProtocolPackage.ServerEncoding));
        String itemInfo = sb6.toString();
        String docInfo = item.a();
        boolean z16 = wVar.f280781f;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        kotlin.jvm.internal.o.g(docInfo, "docInfo");
        Activity context = wVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i0 i0Var = (i0) zVar.a((AppCompatActivity) context).a(i0.class);
        i0Var.K3();
        Map mapK = c1.k(new oh5.l("clickId", i0Var.f280727x));
        mapK.put("items", i0Var.f280721r);
        i0Var.O3(3004, itemInfo, docInfo, z16, mapK);
        v0 v0Var = (v0) bv4.n0.c(v0.class);
        int i16 = wVar.f280779d;
        StringBuilder sb7 = new StringBuilder("{\"teachData\":{\"type\":");
        x xVar2 = wVar.f280782g;
        sb7.append(xVar2 != null ? Integer.valueOf(xVar2.f280787b) : null);
        sb7.append(",\"item\":");
        sb7.append(item.f280790a);
        sb7.append("}}");
        ((w1) v0Var).Ia(i16, 14, new JSONObject(sb7.toString()));
        Context context2 = this.f280776f.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((i0) zVar2.a((AppCompatActivity) context2).a(i0.class)).P3(64, this.f280777g, item.f280793d, b1.d(new oh5.l(oa.b.SOURCE, Integer.valueOf(item.f280794e))));
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachRecommendBoxUIC$updateRecommendBox$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
