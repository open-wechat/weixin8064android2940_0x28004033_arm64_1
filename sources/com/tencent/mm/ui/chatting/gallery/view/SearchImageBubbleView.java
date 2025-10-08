package com.tencent.mm.ui.chatting.gallery.view;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\b\u0013\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/ui/chatting/gallery/view/SearchImageBubbleView;", "Landroid/widget/LinearLayout;", "Landroid/view/View;", "anchorView", "Loh5/f0;", "setAnchorView", "", MimeTypes.BASE_TYPE_TEXT, "setBubbleText", "", "width", "setViewWidth", "Landroid/view/View$OnClickListener;", "onClickListener", "setBubbleClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SearchImageBubbleView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f189451d;

    /* renamed from: e, reason: collision with root package name */
    public View f189452e;

    /* renamed from: f, reason: collision with root package name */
    public View f189453f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f189454g;

    /* renamed from: h, reason: collision with root package name */
    public final Point f189455h;

    /* renamed from: i, reason: collision with root package name */
    public final Point f189456i;

    /* renamed from: m, reason: collision with root package name */
    public int f189457m;

    /* renamed from: n, reason: collision with root package name */
    public int f189458n;

    /* renamed from: o, reason: collision with root package name */
    public int f189459o;

    /* renamed from: p, reason: collision with root package name */
    public int f189460p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchImageBubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.view.SearchImageBubbleView.onMeasure(int, int):void");
    }

    public final void setAnchorView(View view) {
        this.f189453f = view;
    }

    public final void setBubbleClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.f189451d;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        } else {
            o.o("bubbleTextView");
            throw null;
        }
    }

    public final void setBubbleText(String text) {
        o.g(text, "text");
        TextView textView = this.f189451d;
        if (textView != null) {
            textView.setText(text);
        } else {
            o.o("bubbleTextView");
            throw null;
        }
    }

    public final void setViewWidth(int i16) {
        this.f189457m = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchImageBubbleView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f189454g = true;
        this.f189455h = new Point(0, 0);
        this.f189456i = new Point(0, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bkg, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.mee);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.mef);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f189451d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.b1q);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f189452e = viewFindViewById3;
        this.f189459o = getResources().getDimensionPixelSize(R.dimen.f37042ry);
        this.f189458n = getResources().getDimensionPixelSize(R.dimen.f37040rw);
    }
}
