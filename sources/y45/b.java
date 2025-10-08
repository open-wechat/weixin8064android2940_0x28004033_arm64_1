package y45;

import com.tencent.mm.ui.widget.AlbumChooserView;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumChooserView f429773d;

    public b(AlbumChooserView albumChooserView) {
        this.f429773d = albumChooserView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f429773d.f197855f = false;
    }
}
