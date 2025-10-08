package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.api.AbsStoryMuteView;
import com.tencent.mm.ui.gk;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryMuteView;", "Lcom/tencent/mm/plugin/story/api/AbsStoryMuteView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class StoryMuteView extends AbsStoryMuteView {

    /* renamed from: d, reason: collision with root package name */
    public final int f162141d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f162142e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f162143f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f162144g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMuteView(Context context) throws Resources.NotFoundException {
        super(context);
        o.g(context, "context");
        this.f162141d = 30;
        c();
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryMuteView
    public void a() {
        ImageView imageView = this.f162144g;
        if (imageView != null) {
            imageView.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryMuteView
    public void b() {
        ImageView imageView = this.f162144g;
        if (imageView != null) {
            int i16 = this.f162141d;
            imageView.setPadding(0, i16, i16, 0);
        }
    }

    public final void c() throws Resources.NotFoundException {
        LayoutInflater.from(getContext()).inflate(R.layout.f45540cx1, this);
        this.f162143f = (TextView) findViewById(R.id.npe);
        this.f162144g = (ImageView) findViewById(R.id.npd);
        Drawable drawable = getContext().getResources().getDrawable(R.raw.icons_outlined_volume_off);
        gk.f(drawable, -1);
        this.f162142e = drawable;
        o.d(drawable);
        drawable.setBounds(0, 0, a.b(getContext(), 48), a.b(getContext(), 48));
        TextView textView = this.f162143f;
        if (textView != null) {
            textView.setCompoundDrawables(null, this.f162142e, null, null);
        }
        TextView textView2 = this.f162143f;
        if (textView2 != null) {
            textView2.setText(getContext().getResources().getString(R.string.jmy));
        }
        ImageView imageView = this.f162144g;
        if (imageView != null) {
            int i16 = this.f162141d;
            imageView.setPadding(0, i16, i16, 0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        int iF = a.f(getContext(), R.dimen.a8e);
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode == Integer.MIN_VALUE) {
            iF = Math.min(iF, size);
        } else if (mode == 1073741824) {
            iF = size;
        }
        int iF2 = a.f(getContext(), R.dimen.a8e);
        int mode2 = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        if (mode2 == Integer.MIN_VALUE) {
            iF2 = Math.min(iF2, size2);
        } else if (mode2 == 1073741824) {
            iF2 = size2;
        }
        super.onMeasure(i16, i17);
        setMeasuredDimension(iF, iF2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMuteView(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f162141d = 30;
        c();
    }

    public StoryMuteView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f162141d = 30;
        c();
    }
}
