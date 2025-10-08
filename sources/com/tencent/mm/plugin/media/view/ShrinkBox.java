package com.tencent.mm.plugin.media.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import h53.d;
import h53.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0007\u00a2\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\"\u0010\u000e\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/media/view/ShrinkBox;", "Landroid/widget/RelativeLayout;", "Lh53/d;", "", "compressed", "Loh5/f0;", "setShrunk", "", "d", "I", "getPriority", "()I", "setPriority", "(I)V", DownloadInfo.PRIORITY, "e", "getViewId", "viewId", "Lh53/n;", "g", "Lh53/n;", "getShrinkListener", "()Lh53/n;", "setShrinkListener", "(Lh53/n;)V", "shrinkListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class ShrinkBox extends RelativeLayout implements d {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int priority;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int viewId;

    /* renamed from: f, reason: collision with root package name */
    public boolean f139799f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public n shrinkListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShrinkBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // h53.d
    /* renamed from: a, reason: from getter */
    public boolean getF139799f() {
        return this.f139799f;
    }

    @Override // h53.d
    public int getPriority() {
        return this.priority;
    }

    public n getShrinkListener() {
        return this.shrinkListener;
    }

    @Override // h53.d
    public int getViewId() {
        return this.viewId;
    }

    public void setPriority(int i16) {
        this.priority = i16;
    }

    public void setShrinkListener(n nVar) {
        this.shrinkListener = nVar;
    }

    @Override // h53.d
    public void setShrunk(boolean z16) {
        this.f139799f = z16;
        n shrinkListener = getShrinkListener();
        if (shrinkListener != null) {
            shrinkListener.b(z16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShrinkBox(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.viewId = getId();
    }
}
