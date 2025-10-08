package com.tencent.mm.plugin.emoji.ui.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.x;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/picker/GalleryTabTittleView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "", "visibility", "setArrowVisibility", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GalleryTabTittleView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final MMTextView f92676d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f92677e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryTabTittleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        MMTextView mMTextView = new MMTextView(context);
        this.f92676d = mMTextView;
        WeImageView weImageView = new WeImageView(context);
        this.f92677e = weImageView;
        setOrientation(0);
        mMTextView.setText(R.string.ldi);
        mMTextView.setTextColor(getResources().getColorStateList(R.color.f35743ac2));
        mMTextView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.f36708ia));
        setGravity(16);
        addView(mMTextView);
        weImageView.s(R.raw.emoji_album_arrow_down, R.color.f35393an);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(x.a(context, 8.0f), x.a(context, 5.0f));
        layoutParams.leftMargin = x.a(context, 4.0f);
        addView(weImageView, layoutParams);
    }

    public final void a() {
        this.f92677e.animate().rotation(0.0f).setDuration(300L).start();
    }

    public final void setArrowVisibility(int i16) {
        this.f92677e.setVisibility(i16);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }
}
