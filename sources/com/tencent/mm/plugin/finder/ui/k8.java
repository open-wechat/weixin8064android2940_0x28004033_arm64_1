package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveRealNameVerifyJumpUI;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostHelperUI f121746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(FinderLivePostHelperUI finderLivePostHelperUI) {
        super(2);
        this.f121746d = finderLivePostHelperUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String verifyUrl = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(verifyUrl, "verifyUrl");
        FinderLivePostHelperUI finderLivePostHelperUI = this.f121746d;
        finderLivePostHelperUI.f120941v = iIntValue;
        if (iIntValue == 1) {
            finderLivePostHelperUI.f120942w.alive();
            Intent intent = new Intent();
            intent.setClass(finderLivePostHelperUI.getContext(), FinderLiveRealNameVerifyJumpUI.class);
            intent.putExtra("enterRealnameVerifyUI", true);
            AppCompatActivity context = finderLivePostHelperUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderLivePostHelperUI", "goToPayRealNameVerify", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/ui/FinderLivePostHelperUI", "goToPayRealNameVerify", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (iIntValue != 4) {
            FinderLivePostHelperUI.V6(finderLivePostHelperUI, verifyUrl, 10001);
        } else {
            LifecycleScope uICScope = finderLivePostHelperUI.getUICScope();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(uICScope, kotlinx.coroutines.internal.b0.f293133a, null, new j8(finderLivePostHelperUI, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
