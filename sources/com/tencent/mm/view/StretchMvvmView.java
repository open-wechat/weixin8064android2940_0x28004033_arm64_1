package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.mvvm.MvvmView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.p0;
import s65.w5;
import yw0.p;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0004B'\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u000e\u00a2\u0006\u0004\b$\u0010%R.\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/view/StretchMvvmView;", "Lyw0/p;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/mvvm/MvvmView;", "Ls65/w5;", "value", "f", "Ls65/w5;", "getLayoutConfig", "()Ls65/w5;", "setLayoutConfig", "(Ls65/w5;)V", "layoutConfig", "", "", "g", "Ljava/util/List;", "getMStretchIds", "()Ljava/util/List;", "setMStretchIds", "(Ljava/util/List;)V", "mStretchIds", "Loh5/l;", "", "h", "Loh5/l;", "getMForceStretch", "()Loh5/l;", "setMForceStretch", "(Loh5/l;)V", "mForceStretch", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class StretchMvvmView<T extends p> extends MvvmView<T> {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public w5 layoutConfig;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public List mStretchIds;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public l mForceStretch;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StretchMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void b(Context context) {
        o.g(context, "context");
        super.b(context);
    }

    public final w5 getLayoutConfig() {
        return this.layoutConfig;
    }

    public final l getMForceStretch() {
        return this.mForceStretch;
    }

    public final List<Integer> getMStretchIds() {
        return this.mStretchIds;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public final void setLayoutConfig(w5 w5Var) {
        w5 w5Var2 = this.layoutConfig;
        this.layoutConfig = w5Var;
        o.b(w5Var2, w5Var);
    }

    public final void setMForceStretch(l lVar) {
        o.g(lVar, "<set-?>");
        this.mForceStretch = lVar;
    }

    public final void setMStretchIds(List<Integer> list) {
        o.g(list, "<set-?>");
        this.mStretchIds = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StretchMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.layoutConfig = new w5(0.0d, 0.0d, 0, 7, null);
        this.mStretchIds = p0.f327427d;
        Boolean bool = Boolean.TRUE;
        this.mForceStretch = new l(bool, bool);
    }
}
