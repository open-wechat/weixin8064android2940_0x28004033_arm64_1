package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/LoadingSwitchBtn;", "Lcom/tencent/mm/ui/widget/MMSwitchBtn;", "Lqp2/f;", "loadingComponent", "Loh5/f0;", "setDelayLoading", ExifInterface.LATITUDE_SOUTH, "Lqp2/f;", "getLoadingComponent", "()Lqp2/f;", "setLoadingComponent", "(Lqp2/f;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LoadingSwitchBtn extends MMSwitchBtn {
    public final String R;

    /* renamed from: S */
    public qp2.f loadingComponent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingSwitchBtn(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.R = "Finder.LoadingSwitchBtn";
    }

    public final void g(kotlinx.coroutines.x0 scope, di5.a currentState, di5.p onChanged) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(currentState, "currentState");
        kotlin.jvm.internal.o.g(onChanged, "onChanged");
        setEnabled(true);
        setSwitchListener(new eq(currentState, this, scope, onChanged));
    }

    public final qp2.f getLoadingComponent() {
        return this.loadingComponent;
    }

    public final void setDelayLoading(qp2.f fVar) {
        this.loadingComponent = fVar;
    }

    public final void setLoadingComponent(qp2.f fVar) {
        this.loadingComponent = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingSwitchBtn(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.R = "Finder.LoadingSwitchBtn";
    }
}
