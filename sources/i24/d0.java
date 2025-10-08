package i24;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryCommentInputView f266389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f266390e;

    public d0(StoryCommentInputView storyCommentInputView, Context context) {
        this.f266389d = storyCommentInputView;
        this.f266390e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryCommentInputView storyCommentInputView = this.f266389d;
        int i16 = storyCommentInputView.f162059t;
        Context context = this.f266390e;
        if (i16 == 0) {
            storyCommentInputView.f162059t = 2;
            storyCommentInputView.setKeyboardVisibility(true);
            storyCommentInputView.f162050h.setImageDrawable(gk.e(context, R.raw.icons_filled_sticker, -1));
        } else {
            if (storyCommentInputView.f162060u) {
                storyCommentInputView.f162059t = 0;
                storyCommentInputView.setKeyboardVisibility(false);
            } else {
                storyCommentInputView.f162059t = 0;
                storyCommentInputView.f162048f.setVisibility(0);
            }
            storyCommentInputView.f162050h.setImageDrawable(gk.e(context, R.raw.icons_filled_keyboard_night, -1));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
