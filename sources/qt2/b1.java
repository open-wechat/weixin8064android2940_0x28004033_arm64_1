package qt2;

import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339738d;

    public b1(AlbumPreviewUI albumPreviewUI) {
        this.f339738d = albumPreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f339738d.Q1.name();
        if (m1.SKIP != this.f339738d.Q1) {
            this.f339738d.B7();
        }
    }
}
