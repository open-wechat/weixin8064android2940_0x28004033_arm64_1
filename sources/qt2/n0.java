package qt2;

import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class n0 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339947b;

    public n0(AlbumPreviewUI albumPreviewUI) {
        this.f339947b = albumPreviewUI;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        int itemViewType = this.f339947b.f130129m.getItemViewType(i16);
        return (itemViewType == 2 || itemViewType == 3) ? 4 : 1;
    }
}
