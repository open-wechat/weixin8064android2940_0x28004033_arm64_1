package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tencent.mm.R;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvSliderSeekBar;", "Lcom/tencent/mm/plugin/mv/ui/view/SliderSeekBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvSliderSeekBar extends SliderSeekBar {
    public MusicMvSliderSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.SliderSeekBar
    public void c() {
        int iB = is4.a.b(getContext(), 16);
        this.f142929m = new e4(this, g(R.raw.music_mv_left_bar, iB), g(R.raw.music_mv_left_bar, iB));
        this.f142930n = new e4(this, g(R.raw.music_mv_right_bar, iB), g(R.raw.music_mv_right_bar, iB));
        this.C = true;
        postInvalidate();
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.SliderSeekBar
    public void d() {
        super.d();
        this.f142931o = is4.a.b(getContext(), 16);
        this.f142942z = is4.a.b(getContext(), 16);
        this.f142924e = true;
    }

    public final Drawable g(int i16, int i17) throws Resources.NotFoundException, IOException {
        Drawable drawableE = fv4.a.e(getContext().getResources(), i16, (i17 * 1.0f) / getContext().getResources().getDrawable(i16).getIntrinsicWidth());
        kotlin.jvm.internal.o.f(drawableE, "getSVGDrawable(...)");
        return drawableE;
    }

    public MusicMvSliderSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
