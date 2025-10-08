package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI, Continuation continuation) {
        super(2, continuation);
        this.f104659d = finderLiveVisitorRoleUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qc(this.f104659d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ProgressBar progressBar = this.f104659d.f103634t;
        if (progressBar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(progressBar, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(progressBar, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI$onCreate$2$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        progressBar.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(progressBar, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI$onCreate$2$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(progressBar, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return progressBar;
    }
}
