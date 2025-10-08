package qt2;

import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;

/* loaded from: classes10.dex */
public class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageFolderMgrView f340112d;

    public z2(ImageFolderMgrView imageFolderMgrView) {
        this.f340112d = imageFolderMgrView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageFolderMgrView imageFolderMgrView = this.f340112d;
        imageFolderMgrView.f130166i.a(imageFolderMgrView.f130171q, imageFolderMgrView.f130170p);
        imageFolderMgrView.f130171q = null;
        imageFolderMgrView.f130170p.clear();
        imageFolderMgrView.f130166i.notifyDataSetChanged();
    }
}
