package k42;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.FinderLiveStartOtherActivityEvent;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorWithoutAffinityUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.o7;
import com.tencent.mm.ui.uc;
import java.util.List;
import x52.nl;

/* loaded from: classes.dex */
public final class r implements uc {

    /* renamed from: d, reason: collision with root package name */
    public final List f286227d = ph5.c0.i(kotlin.jvm.internal.i0.a(FinderLiveAnchorWithoutAffinityUI.class).d(), kotlin.jvm.internal.i0.a(FinderLiveAnchorAffinityUI.class).d());

    @Override // com.tencent.mm.ui.sc, oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        String className;
        ComponentName componentName;
        try {
            List list = this.f286227d;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (componentName = activity.getComponentName()) == null || (className = componentName.getClassName()) == null) {
                className = "";
            }
            if (list.contains(className)) {
                nl nlVar = nl.f420402a;
                boolean z16 = true;
                if (((Number) ((o32.g) ((oh5.n) nl.K5).getValue()).p()).intValue() != 1) {
                    z16 = false;
                }
                m2.j("FinderLiveAnchorStartActivityInterceptor", "start activity from anchor live, canPostMiniWindow:" + z16, null);
                if (z16) {
                    FinderLiveStartOtherActivityEvent finderLiveStartOtherActivityEvent = new FinderLiveStartOtherActivityEvent();
                    finderLiveStartOtherActivityEvent.f51640g.getClass();
                    finderLiveStartOtherActivityEvent.e();
                }
            }
        } catch (Throwable th6) {
            m2.j("FinderLiveAnchorStartActivityInterceptor", "t :" + th6.getMessage(), null);
        }
        return false;
    }
}
