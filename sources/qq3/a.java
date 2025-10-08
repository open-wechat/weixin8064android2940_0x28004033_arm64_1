package qq3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f339100d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsCommentDetailUIAccessibility$initConfig$1$1");
        View it = (View) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsCommentDetailUIAccessibility$initConfig$1$1");
        o.g(it, "it");
        if (it.getTag(R.id.f39567p4) != null) {
            it.setTag(R.id.f39567p4, null);
            z16 = true;
        } else {
            z16 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsCommentDetailUIAccessibility$initConfig$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.accessibility.SnsCommentDetailUIAccessibility$initConfig$1$1");
        return boolValueOf;
    }
}
