package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRecordPluginLayout f425126d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(FinderRecordPluginLayout finderRecordPluginLayout) {
        super(1);
        this.f425126d = finderRecordPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Float fL0 = ph5.n0.l0(it);
        float fFloatValue = fL0 != null ? fL0.floatValue() : 0.0f;
        float f16 = 100;
        FinderRecordPluginLayout finderRecordPluginLayout = this.f425126d;
        finderRecordPluginLayout.F = (long) ((fFloatValue / f16) * finderRecordPluginLayout.E);
        finderRecordPluginLayout.f122860u.getClass();
        Float fL02 = ph5.n0.l0(it);
        float fFloatValue2 = fL02 != null ? fL02.floatValue() : 0.0f;
        finderRecordPluginLayout.f122851i.f290225f.setTag(R.id.e7e, Integer.valueOf((int) (((fFloatValue2 / f16) * r7.f290229m) / 1000)));
        return oh5.f0.f319900a;
    }
}
