package y62;

import android.widget.LinearLayout;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f430208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f430209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f430210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(k5 k5Var, String str, String str2) {
        super(0);
        this.f430208d = k5Var;
        this.f430209e = str;
        this.f430210f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        n4 n4Var;
        k5 k5Var = this.f430208d;
        LinearLayout linearLayout = k5Var.f431082n;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        u4 u4Var = (u4) k5Var.controller(u4.class);
        if (u4Var != null && (n4Var = u4Var.f431881m) != null) {
            n4Var.c();
        }
        if (th0.q.Q1 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("features_stage", Integer.valueOf(this.f430209e.length() == 0 ? 1 : 2));
            linkedHashMap.put("features_type", this.f430210f);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Nc("live_anchor_gesture_features", "view_exp", linkedHashMap);
        }
        return oh5.f0.f319900a;
    }
}
