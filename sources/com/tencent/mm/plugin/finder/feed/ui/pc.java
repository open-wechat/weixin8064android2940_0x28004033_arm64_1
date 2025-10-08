package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI, Continuation continuation) {
        super(2, continuation);
        this.f104627d = finderLiveVisitorRoleUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pc(this.f104627d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ProgressBar progressBar = this.f104627d.f103634t;
        if (progressBar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(progressBar, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(progressBar, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI$onCreate$2$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        progressBar.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(progressBar, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI$onCreate$2$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(progressBar, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return progressBar;
    }
}
