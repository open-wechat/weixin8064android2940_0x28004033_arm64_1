package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class a implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f368312d = new a();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet$1");
        g4Var.clear();
        g4Var.f(0, "\u663e\u793a\u83dc\u5355");
        g4Var.f(1, "\u5207\u6362HDR/SDR");
        g4Var.f(2, "\u663e\u793a\u89c6\u9891\u4fe1\u606f");
        g4Var.f(3, "\u6e05\u7406\u8be5\u89c6\u9891");
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet$1");
    }
}
