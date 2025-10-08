package po2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class y implements z {
    @Override // po2.z
    public void a(Context context, i tab) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        m2.j("Finder.FinderTabViewAction", "onTabUnSelected : " + tab.f329203a, null);
    }

    @Override // po2.z
    public void b(Context context, i tab) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        m2.j("Finder.FinderTabViewAction", "onTabSelected : " + tab.f329203a, null);
    }

    public void c(Context context, i tab) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        m2.j("Finder.FinderTabViewAction", "onTabConTabDoubleClicklick : " + tab.f329203a, null);
    }
}
