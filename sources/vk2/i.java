package vk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f383782d;

    /* renamed from: e */
    public final /* synthetic */ f f383783e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f383784f;

    public i(r rVar, f fVar, qd2.m0 m0Var) {
        this.f383782d = rVar;
        this.f383783e = fVar;
        this.f383784f = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$bindProductItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "1");
        qd2.m0 m0Var = this.f383784f;
        jSONObject.put("product", ah0.v.t(m0Var.f335607w));
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        h0Var.xd(wk5.i0.r(string2, ",", ";", false));
        Context context = this.f383783e.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        long j16 = m0Var.f335607w;
        String string3 = m0Var.f335606v.getString(26);
        if (string3 == null) {
            string3 = "";
        }
        String str = string3;
        r rVar = this.f383782d;
        rVar.getClass();
        if (str.length() == 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "2");
            jSONObject2.put("product", ah0.v.t(j16));
            yc2.h0 h0Var2 = (yc2.h0) bv4.n0.c(yc2.h0.class);
            String string4 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            h0Var2.xd(wk5.i0.r(string4, ",", ";", false));
            string = context.getString(R.string.ee6);
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", "6");
            jSONObject3.put("product", ah0.v.t(j16));
            jSONObject3.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str);
            yc2.h0 h0Var3 = (yc2.h0) bv4.n0.c(yc2.h0.class);
            String string5 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            h0Var3.xd(wk5.i0.r(string5, ",", ";", false));
            string = context.getString(R.string.ee7);
        }
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        i1Var.f198461i = new j(str, string);
        i1Var.A = new k(str, j16);
        i1Var.f198453d = l.f383813d;
        i1Var.f198469q = new q(context, str, string, rVar, j16);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$bindProductItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
