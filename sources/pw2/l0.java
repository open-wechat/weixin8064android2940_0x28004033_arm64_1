package pw2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(GameLifeConversationUI gameLifeConversationUI) {
        super(0);
        this.f331306d = gameLifeConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        int i16 = GameLifeConversationUI.f133534p;
        GameLifeConversationUI gameLifeConversationUI = this.f331306d;
        View f200111x = gameLifeConversationUI.K6().f284447e.getF200111x();
        View viewFindViewById2 = f200111x != null ? f200111x.findViewById(R.id.ilp) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationUI$loadMoreFailed$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationUI$loadMoreFailed$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View f200111x2 = gameLifeConversationUI.K6().f284447e.getF200111x();
        if (f200111x2 != null && (viewFindViewById = f200111x2.findViewById(R.id.f42086im2)) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationUI$loadMoreFailed$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationUI$loadMoreFailed$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new k0(gameLifeConversationUI));
        }
        return oh5.f0.f319900a;
    }
}
