package d84;

import bv4.n0;
import com.tencent.mm.repairer.config.ting.player.RepairerConfigTingHearingAidEnable;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f209027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(q qVar) {
        super(0);
        this.f209027d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingHearingAidEnable());
        m2.j(this.f209027d.f209070s, "tingConfig RepairerConfigTingHearingAidEnable: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
