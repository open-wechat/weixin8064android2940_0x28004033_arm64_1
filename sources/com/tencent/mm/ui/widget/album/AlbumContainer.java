package com.tencent.mm.ui.widget.album;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import z45.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/ui/widget/album/AlbumContainer;", "Lcom/tencent/mm/ui/widget/album/AlbumContainerViewBase;", "Lz45/a;", "albumFiller", "Lz45/a;", "getAlbumFiller", "()Lz45/a;", "setAlbumFiller", "(Lz45/a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class AlbumContainer extends AlbumContainerViewBase {

    /* renamed from: n, reason: collision with root package name */
    public AlbumContainerView f198122n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlbumContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.widget.album.AlbumContainerViewBase
    public void c() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        AlbumContainerView albumContainerView = new AlbumContainerView(context, getAlbumWidth(), getGap());
        this.f198122n = albumContainerView;
        albumContainerView.setVisibility(0);
        addView(albumContainerView, new FrameLayout.LayoutParams(-2, -2));
        ArrayList<View> itemViews = getItemViews();
        View view = this.f198122n;
        if (view != null) {
            itemViews.add(view);
        } else {
            o.o("chattingAlbumView");
            throw null;
        }
    }

    public final a getAlbumFiller() {
        return null;
    }

    public final void setAlbumFiller(a aVar) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        o.g(context, "context");
    }
}
