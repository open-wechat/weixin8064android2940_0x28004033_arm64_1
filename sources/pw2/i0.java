package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import com.tencent.mm.plugin.gamelife.ui.GameLifeLoadingCoverView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(GameLifeConversationUI gameLifeConversationUI) {
        super(0);
        this.f331291d = gameLifeConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        GameLifeLoadingCoverView gameLifeLoadingCoverView = this.f331291d.f133539m;
        if (gameLifeLoadingCoverView == null) {
            kotlin.jvm.internal.o.o("loadingCoverView");
            throw null;
        }
        View view = gameLifeLoadingCoverView.f133542d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/gamelife/ui/GameLifeLoadingCoverView", "loadFailed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/gamelife/ui/GameLifeLoadingCoverView", "loadFailed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = gameLifeLoadingCoverView.f133543e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/gamelife/ui/GameLifeLoadingCoverView", "loadFailed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/gamelife/ui/GameLifeLoadingCoverView", "loadFailed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
