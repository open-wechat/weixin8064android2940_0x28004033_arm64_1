package i24;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryMsgInputView f266430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f266431e;

    public j1(StoryMsgInputView storyMsgInputView, Context context) {
        this.f266430d = storyMsgInputView;
        this.f266431e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryMsgInputView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryMsgInputView storyMsgInputView = this.f266430d;
        int inputType = storyMsgInputView.getInputType();
        Context context = this.f266431e;
        if (inputType == 0) {
            storyMsgInputView.setInputType(2);
            storyMsgInputView.setKeyboardVisibility(true);
            storyMsgInputView.f162099h.setImageDrawable(gk.e(context, R.raw.icons_filled_sticker, -1));
        } else {
            if (storyMsgInputView.f162105q) {
                storyMsgInputView.setInputType(0);
                storyMsgInputView.setKeyboardVisibility(false);
            } else {
                storyMsgInputView.setInputType(0);
                storyMsgInputView.f162097f.setVisibility(0);
            }
            storyMsgInputView.f162099h.setImageDrawable(gk.e(context, R.raw.icons_filled_keyboard_night, -1));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryMsgInputView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
