package com.tencent.mm.ui.chatting.gallery.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import ay4.a;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/ui/chatting/gallery/view/FullScreenStatusMaskView;", "Landroid/widget/FrameLayout;", "", StateEvent.Name.MESSAGE, "Loh5/f0;", "setMessage", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FullScreenStatusMaskView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final View f189446d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f189447e;

    /* renamed from: f, reason: collision with root package name */
    public final View f189448f;

    /* renamed from: g, reason: collision with root package name */
    public final ProgressBar f189449g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f189450h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenStatusMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = ad.b(getContext()).inflate(R.layout.bdf, this);
        o.f(viewInflate, "inflate(...)");
        this.f189446d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.gha);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f189447e = textView;
        View viewFindViewById2 = viewInflate.findViewById(R.id.oy5);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f189448f = viewFindViewById2;
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new a(this));
        View viewFindViewById3 = viewInflate.findViewById(R.id.gh_);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f189449g = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.gh9);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f189450h = (WeImageView) viewFindViewById4;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void setMessage(CharSequence charSequence) {
        this.f189447e.setText(charSequence);
    }
}
