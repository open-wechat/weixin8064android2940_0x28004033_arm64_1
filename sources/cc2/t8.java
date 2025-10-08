package cc2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.q02;

/* loaded from: classes.dex */
public final class t8 extends dc2.c {

    /* renamed from: h */
    public final String f22663h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22663h = "audience.more.morefunction.rewardlimitamount";
    }

    @Override // dc2.e
    public String g() {
        return this.f22663h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        q02 q02Var = ((zd2.q5) this.f209953a.c(zd2.q5.class)).f444024i;
        return q02Var != null && q02Var.getInteger(0) == 1;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        ((ViewGroup) bottomSheet.f125216f.findViewById(R.id.oax)).setVisibility(0);
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.oay);
    }
}
