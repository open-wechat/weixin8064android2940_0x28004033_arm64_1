package qq3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class i extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ j f339106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(1);
        this.f339106d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility$initConfig$2$4");
        View it = (View) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility$initConfig$2$4");
        o.g(it, "it");
        String string = this.f339106d.getString(R.string.jh8);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility$initConfig$2$4");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsUserUIAccessibility$initConfig$2$4");
        return string;
    }
}
