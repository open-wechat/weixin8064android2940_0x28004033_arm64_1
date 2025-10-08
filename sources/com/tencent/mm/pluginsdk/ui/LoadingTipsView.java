package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/LoadingTipsView;", "Landroid/widget/FrameLayout;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setTips", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LoadingTipsView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f179481d;

    /* renamed from: e, reason: collision with root package name */
    public View f179482e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f179483f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setTips(String str) {
        TextView textView;
        if (str == null || (textView = this.f179483f) == null) {
            return;
        }
        textView.setText(str);
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadingTipsVIew", "showEmptyTips: ", null);
        View view = this.f179482e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/LoadingTipsView", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/LoadingTipsView", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setTips(getContext().getString(R.string.cep));
    }

    public final void b() {
        View view = this.f179482e;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/LoadingTipsView", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/LoadingTipsView", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadingTipsVIew", "showLoadingWithTips: ", null);
        b();
        setTips(getContext().getString(R.string.m7f));
    }

    public final void d(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadingTipsVIew", "showLoadingWithTips: ", null);
        b();
        setTips(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingTipsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dog, this);
        this.f179481d = viewInflate;
        if (viewInflate != null) {
            this.f179482e = viewInflate.findViewById(R.id.imd);
            this.f179483f = (TextView) viewInflate.findViewById(R.id.oqc);
        }
    }
}
