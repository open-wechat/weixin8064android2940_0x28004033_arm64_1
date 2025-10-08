package aa4;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;

/* loaded from: classes9.dex */
public class w extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TopStoryCommentFloatDialog f2123e;

    public w(TopStoryCommentFloatDialog topStoryCommentFloatDialog, int i16) {
        this.f2123e = topStoryCommentFloatDialog;
        this.f2122d = i16;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.f2123e;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) topStoryCommentFloatDialog.f165280d.getLayoutParams();
        layoutParams.bottomMargin = (int) (this.f2122d * f16);
        topStoryCommentFloatDialog.f165280d.setLayoutParams(layoutParams);
    }
}
