package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class t2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f113180a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113181b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f113182c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f113183d;

    public t2(int i16, kotlin.jvm.internal.c0 c0Var, TextView textView, z2 z2Var) {
        this.f113180a = i16;
        this.f113181b = c0Var;
        this.f113182c = textView;
        this.f113183d = z2Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            kotlin.jvm.internal.c0 c0Var = this.f113181b;
            z2 z2Var = this.f113183d;
            TextView textView = this.f113182c;
            int i16 = this.f113180a;
            if (i16 == 1) {
                c0Var.f292771d = true;
                textView.setTextColor(z2Var.f113749a.getContext().getColor(R.color.UN_BW_97));
                textView.setText(R.string.f47254nf0);
                textView.setBackgroundResource(R.drawable.d0k);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                tw4.u7.m(context, context.getString(R.string.f47257nf3));
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.n4 n4Var = yc2.n4.f434173f;
                String str = z2Var.f113750b.X().f355576a;
                yc2.m1 m1Var = yc2.m1.f434097d;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("notice_type", 2);
                y00.w0.f4((y00.w0) mVarC, n4Var, str, 0L, 0, "temp_30", null, null, null, null, null, null, null, jSONObject.toString(), 0L, 0, null, 61408, null);
            } else if (i16 == 2) {
                c0Var.f292771d = false;
                textView.setTextColor(z2Var.f113749a.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
                textView.setText(R.string.ney);
                textView.setBackgroundResource(R.drawable.a_5);
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                tw4.u7.h(context2, context2.getString(R.string.cn8));
                bv4.m mVarC2 = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.n4 n4Var2 = yc2.n4.f434174g;
                String str2 = z2Var.f113750b.X().f355576a;
                yc2.m1 m1Var2 = yc2.m1.f434097d;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("notice_type", 2);
                y00.w0.f4((y00.w0) mVarC2, n4Var2, str2, 0L, 0, "temp_30", null, null, null, null, null, null, null, jSONObject2.toString(), 0L, 0, null, 61408, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
