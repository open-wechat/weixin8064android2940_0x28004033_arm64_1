package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveShoppingListSubPageHeader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Loh5/f0;", "setTitle", "Lkotlin/Function0;", "dismissAction", "setDismissAction", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveShoppingListSubPageHeader extends ConstraintLayout {

    /* renamed from: v, reason: collision with root package name */
    public final TextView f109726v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingListSubPageHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void setDismissAction(di5.a dismissAction) {
        kotlin.jvm.internal.o.g(dismissAction, "dismissAction");
        View viewFindViewById = findViewById(R.id.tll);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new xb(dismissAction));
        }
    }

    public final void setTitle(String title) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f109726v.setText(title);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingListSubPageHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.e5t, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f109726v = textView;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v52.j5.f378528e);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                textView.setText(string);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
