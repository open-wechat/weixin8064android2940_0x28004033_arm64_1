package j52;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import wq4.di1;

/* loaded from: classes.dex */
public final class i3 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f277045a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s3 f277046b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di1 f277047c;

    public i3(String str, s3 s3Var, di1 di1Var) {
        this.f277045a = str;
        this.f277046b = s3Var;
        this.f277047c = di1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            String str = this.f277045a;
            int i16 = ((str.length() > 0) && xc2.e.f422337a.h(str)) ? 1 : 0;
            com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
            Activity context = this.f277046b.getContext();
            MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
            if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
                string = "";
            }
            String str2 = string;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            yc2.r1 r1Var = yc2.r1.f434423e;
            z3Var.a(str2, "", strC, "person_page_ext_entrance", "{\"entrance_id\":\"" + this.f277047c.getInteger(2) + "\";\"is_reddot\":\"" + i16 + "\"}");
        }
    }
}
