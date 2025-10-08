package i24;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryMsgInputView f266426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f266427e;

    public i1(StoryMsgInputView storyMsgInputView, Context context) {
        this.f266426d = storyMsgInputView;
        this.f266427e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryMsgInputView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryMsgInputView storyMsgInputView = this.f266426d;
        if (!storyMsgInputView.f162105q) {
            storyMsgInputView.setInputType(2);
            storyMsgInputView.setKeyboardVisibility(true);
            storyMsgInputView.f162099h.setImageDrawable(gk.e(this.f266427e, R.raw.icons_filled_sticker, -1));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryMsgInputView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
