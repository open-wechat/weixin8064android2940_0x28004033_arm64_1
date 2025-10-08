package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveShoppingListSubPageHeader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import v52.j5;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListTipsPage;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setTitle", "", "content", "setContent", "Lkotlin/Function0;", "dismissAction", "setDismissAction", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveShoppingListTipsPage extends ConstraintLayout {

    /* renamed from: v, reason: collision with root package name */
    public final FinderLiveShoppingListSubPageHeader f118889v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f118890w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingListTipsPage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void setContent(CharSequence content) {
        o.g(content, "content");
        this.f118890w.setText(content);
    }

    public final void setDismissAction(a dismissAction) {
        o.g(dismissAction, "dismissAction");
        this.f118889v.setDismissAction(dismissAction);
    }

    public final void setTitle(String text) {
        o.g(text, "text");
        this.f118889v.setTitle(text);
    }

    public /* synthetic */ FinderLiveShoppingListTipsPage(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingListTipsPage(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.e5u, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.gxy);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118889v = (FinderLiveShoppingListSubPageHeader) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cgi);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f118890w = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j5.f378529f);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            typedArrayObtainStyledAttributes.getString(1);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                textView.setText(string);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
