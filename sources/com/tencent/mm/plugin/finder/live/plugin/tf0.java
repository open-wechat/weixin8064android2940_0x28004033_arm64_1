package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import org.json.JSONException;
import wq4.ay2;

/* loaded from: classes3.dex */
public final class tf0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uf0 f108417d;

    public tf0(uf0 uf0Var) {
        this.f108417d = uf0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        uf0 uf0Var = this.f108417d;
        LiveBottomSheetPanel liveBottomSheetPanel = uf0Var.f108540r;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.f();
        }
        com.tencent.mm.sdk.platformtools.m2.j(uf0Var.f108538p, "show", null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.jd((yc2.p0) mVarC, 1, null, 0, 6, null);
        ay2 ay2Var = ((zd2.v0) uf0Var.P0(zd2.v0.class)).f444119a3;
        if (ay2Var != null) {
            TextView textView = uf0Var.f108541s;
            if (textView != null) {
                String string = ay2Var.getString(3);
                if (string == null) {
                    string = "";
                }
                textView.setText(string);
            }
            ImageView imageView = uf0Var.f108542t;
            if (imageView != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarE = p1Var.e();
                String string2 = ay2Var.getString(4);
                dVarE.c(new oe2.z3(string2 != null ? string2 : "", com.tencent.mm.plugin.finder.storage.f40.f119621e), imageView, p1Var.h(oe2.o1.f319037s));
            }
        }
    }
}
