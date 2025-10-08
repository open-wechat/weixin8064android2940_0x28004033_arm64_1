package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        focusFirst(R.id.ebg);
        focusOrder().next(R.id.ebg).next(R.id.f41004ea2).next(R.id.kbj).next(R.id.fuu).next(R.id.mqd).next(R.id.g2b).next(R.id.d0s).next(R.id.f41030ec4).next(R.id.ps_).next(R.id.psa).next(R.id.oa8).next(R.id.eaz);
    }
}
