package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB!\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001b\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR8\u0010\u0016\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/LazyBitmapDrawableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "g", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "h", "getInvalidateVerifyTag", "setInvalidateVerifyTag", "(Ljava/lang/String;)V", "invalidateVerifyTag", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function1;", "Loh5/f0;", "i", "Ljava/lang/ref/WeakReference;", "getInvalidDrawableCallback", "()Ljava/lang/ref/WeakReference;", "setInvalidDrawableCallback", "(Ljava/lang/ref/WeakReference;)V", "invalidDrawableCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class LazyBitmapDrawableTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public String invalidateVerifyTag;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public WeakReference invalidDrawableCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyBitmapDrawableTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.TAG = "LazyBitmapDrawableTextView";
        this.invalidateVerifyTag = "";
    }

    public final WeakReference<di5.l> getInvalidDrawableCallback() {
        return this.invalidDrawableCallback;
    }

    public final String getInvalidateVerifyTag() {
        return this.invalidateVerifyTag;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        WeakReference weakReference;
        di5.l lVar;
        kotlin.jvm.internal.o.g(drawable, "drawable");
        md2.k4 k4Var = md2.k4.f304092a;
        StringBuilder sb6 = new StringBuilder("invalidateDrawable drawable:");
        boolean z16 = drawable instanceof com.tencent.mm.pluginsdk.ui.t1;
        com.tencent.mm.pluginsdk.ui.t1 t1Var = z16 ? (com.tencent.mm.pluginsdk.ui.t1) drawable : null;
        sb6.append(t1Var != null ? t1Var.f180886m : null);
        k4Var.M2(this.TAG, sb6.toString());
        String str = this.invalidateVerifyTag;
        com.tencent.mm.pluginsdk.ui.t1 t1Var2 = z16 ? (com.tencent.mm.pluginsdk.ui.t1) drawable : null;
        if (kotlin.jvm.internal.o.b(str, t1Var2 != null ? t1Var2.f180886m : null) && (weakReference = this.invalidDrawableCallback) != null && (lVar = (di5.l) weakReference.get()) != null) {
            lVar.invoke(this.invalidateVerifyTag);
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable who, Runnable what, long j16) {
        kotlin.jvm.internal.o.g(who, "who");
        kotlin.jvm.internal.o.g(what, "what");
        md2.k4 k4Var = md2.k4.f304092a;
        StringBuilder sb6 = new StringBuilder("scheduleDrawable drawable:");
        com.tencent.mm.pluginsdk.ui.t1 t1Var = who instanceof com.tencent.mm.pluginsdk.ui.t1 ? (com.tencent.mm.pluginsdk.ui.t1) who : null;
        sb6.append(t1Var != null ? t1Var.f180886m : null);
        k4Var.M2(this.TAG, sb6.toString());
        super.scheduleDrawable(who, what, j16);
    }

    public final void setInvalidDrawableCallback(WeakReference<di5.l> weakReference) {
        this.invalidDrawableCallback = weakReference;
    }

    public final void setInvalidateVerifyTag(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.invalidateVerifyTag = str;
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        md2.k4 k4Var = md2.k4.f304092a;
        StringBuilder sb6 = new StringBuilder("unscheduleDrawable drawable:");
        com.tencent.mm.pluginsdk.ui.t1 t1Var = drawable instanceof com.tencent.mm.pluginsdk.ui.t1 ? (com.tencent.mm.pluginsdk.ui.t1) drawable : null;
        sb6.append(t1Var != null ? t1Var.f180886m : null);
        k4Var.M2(this.TAG, sb6.toString());
        super.unscheduleDrawable(drawable);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable who) {
        kotlin.jvm.internal.o.g(who, "who");
        boolean zVerifyDrawable = super.verifyDrawable(who);
        md2.k4 k4Var = md2.k4.f304092a;
        StringBuilder sb6 = new StringBuilder("verifyDrawable superValud:");
        sb6.append(zVerifyDrawable);
        sb6.append(" view tag:");
        sb6.append(this.invalidateVerifyTag);
        sb6.append(",drawable tag:");
        boolean z16 = who instanceof com.tencent.mm.pluginsdk.ui.t1;
        com.tencent.mm.pluginsdk.ui.t1 t1Var = z16 ? (com.tencent.mm.pluginsdk.ui.t1) who : null;
        sb6.append(t1Var != null ? t1Var.f180886m : null);
        k4Var.M2(this.TAG, sb6.toString());
        if (!zVerifyDrawable) {
            String str = this.invalidateVerifyTag;
            com.tencent.mm.pluginsdk.ui.t1 t1Var2 = z16 ? (com.tencent.mm.pluginsdk.ui.t1) who : null;
            if (!kotlin.jvm.internal.o.b(str, t1Var2 != null ? t1Var2.f180886m : null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyBitmapDrawableTextView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.TAG = "LazyBitmapDrawableTextView";
        this.invalidateVerifyTag = "";
    }
}
