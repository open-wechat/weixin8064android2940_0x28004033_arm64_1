package c84;

import bv4.n0;
import com.tencent.mm.repairer.config.ting.player.RepairerConfigTingHearingAidEnable;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f20871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar) {
        super(0);
        this.f20871d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingHearingAidEnable());
        m2.j(this.f20871d.f20904l, "tingConfig RepairerConfigTingHearingAidEnable: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
