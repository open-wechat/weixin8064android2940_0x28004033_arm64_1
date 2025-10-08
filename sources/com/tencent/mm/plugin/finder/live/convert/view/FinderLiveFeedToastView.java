package com.tencent.mm.plugin.finder.live.convert.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b\"\u0010#B#\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010%\u001a\u00020$\u00a2\u0006\u0004\b\"\u0010&J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/convert/view/FinderLiveFeedToastView;", "Landroid/widget/FrameLayout;", "", "str", "Loh5/f0;", "setTitle", "setDesc", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setDescClickListener", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getTitleTxtView", "()Landroid/widget/TextView;", "setTitleTxtView", "(Landroid/widget/TextView;)V", "titleTxtView", "e", "getDescTxtView", "setDescTxtView", "descTxtView", "Landroid/view/View;", "f", "Landroid/view/View;", "getDescRoot", "()Landroid/view/View;", "setDescRoot", "(Landroid/view/View;)V", "descRoot", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveFeedToastView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public TextView titleTxtView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public TextView descTxtView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View descRoot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedToastView(Context context) {
        super(context);
        o.g(context, "context");
        a();
    }

    public final void a() {
        View.inflate(getContext(), R.layout.f44975dh1, this);
        View viewFindViewById = findViewById(R.id.qcn);
        o.f(viewFindViewById, "findViewById(...)");
        setTitleTxtView((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.f41362q44);
        o.f(viewFindViewById2, "findViewById(...)");
        setDescTxtView((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.qcl);
        o.f(viewFindViewById3, "findViewById(...)");
        setDescRoot(viewFindViewById3);
    }

    public final View getDescRoot() {
        View view = this.descRoot;
        if (view != null) {
            return view;
        }
        o.o("descRoot");
        throw null;
    }

    public final TextView getDescTxtView() {
        TextView textView = this.descTxtView;
        if (textView != null) {
            return textView;
        }
        o.o("descTxtView");
        throw null;
    }

    public final TextView getTitleTxtView() {
        TextView textView = this.titleTxtView;
        if (textView != null) {
            return textView;
        }
        o.o("titleTxtView");
        throw null;
    }

    public final void setDesc(String str) {
        o.g(str, "str");
        getDescTxtView().setText(str);
        View descRoot = getDescRoot();
        int i16 = str.length() > 0 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(descRoot, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/view/FinderLiveFeedToastView", "setDesc", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        descRoot.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(descRoot, "com/tencent/mm/plugin/finder/live/convert/view/FinderLiveFeedToastView", "setDesc", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setDescClickListener(View.OnClickListener listener) {
        o.g(listener, "listener");
        getDescRoot().setOnClickListener(listener);
    }

    public final void setDescRoot(View view) {
        o.g(view, "<set-?>");
        this.descRoot = view;
    }

    public final void setDescTxtView(TextView textView) {
        o.g(textView, "<set-?>");
        this.descTxtView = textView;
    }

    public final void setTitle(String str) {
        o.g(str, "str");
        getTitleTxtView().setText(str);
    }

    public final void setTitleTxtView(TextView textView) {
        o.g(textView, "<set-?>");
        this.titleTxtView = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedToastView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedToastView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        a();
    }
}
