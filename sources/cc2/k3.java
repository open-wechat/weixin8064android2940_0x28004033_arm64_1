package cc2;

import android.view.View;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class k3 extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22382h;

    /* renamed from: i, reason: collision with root package name */
    public final List f22383i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22382h = "";
        this.f22383i = ph5.c0.k(new h3(helper, i16));
    }

    @Override // dc2.e
    public List f() {
        return this.f22383i;
    }

    @Override // dc2.e
    public String g() {
        return this.f22382h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View viewFindViewById = bottomSheet.f125216f.findViewById(R.id.qli);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new j3(p8Var, this));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AnchorRecommendSettingsOption", "addItem: click recommend setting fail, view is null", null);
        }
    }
}
