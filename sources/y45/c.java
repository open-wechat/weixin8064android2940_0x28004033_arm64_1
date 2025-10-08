package y45;

import com.tencent.mm.ui.widget.AlbumChooserView;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f429792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlbumChooserView f429793e;

    public c(AlbumChooserView albumChooserView, String str) {
        this.f429793e = albumChooserView;
        this.f429792d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlbumChooserView albumChooserView = this.f429793e;
        albumChooserView.f197855f = false;
        albumChooserView.f197853d.setText(this.f429792d);
    }
}
