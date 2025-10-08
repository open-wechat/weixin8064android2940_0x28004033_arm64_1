package gq;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class u0 extends r0 {

    /* renamed from: f, reason: collision with root package name */
    public boolean f255269f;

    /* renamed from: g, reason: collision with root package name */
    public final EmojiStatusView f255270g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View itemView, boolean z16, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255269f = z16;
        View viewFindViewById = itemView.findViewById(R.id.f40001a50);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255270g = (EmojiStatusView) viewFindViewById;
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        dq.g gVar;
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        View viewFindViewById = this.itemView.findViewById(R.id.f39066bf);
        int i16 = this.f255269f ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/emoji/panel/adapter/SimilarEmojiHeadViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/emoji/panel/adapter/SimilarEmojiHeadViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        EmojiStatusView emojiStatusView = this.f255270g;
        if (emojiStatusView.getEmojiInfo() != null || (gVar = (dq.g) this.f255256e) == null) {
            return;
        }
        emojiStatusView.setEmojiInfo(gVar.f215331b);
    }
}
