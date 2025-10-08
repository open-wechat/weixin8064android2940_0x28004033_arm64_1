package com.tencent.mm.plugin.gallery.picker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uw4.e;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0013J\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/view/FolderItemView;", "Landroid/widget/FrameLayout;", "", "getLayoutId", "Luw4/e;", "d", "Luw4/e;", "getHolder", "()Luw4/e;", "setHolder", "(Luw4/e;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FolderItemView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public e holder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FolderItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        ad.b(getContext()).inflate(getLayoutId(), this).setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }

    public final e getHolder() {
        e eVar = this.holder;
        if (eVar != null) {
            return eVar;
        }
        o.o("holder");
        throw null;
    }

    public final int getLayoutId() {
        return R.layout.cif;
    }

    public final void setHolder(e eVar) {
        o.g(eVar, "<set-?>");
        this.holder = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FolderItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ad.b(getContext()).inflate(getLayoutId(), this).setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }
}
