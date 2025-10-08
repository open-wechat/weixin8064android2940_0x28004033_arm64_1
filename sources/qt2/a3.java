package qt2;

import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f339724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageFolderMgrView f339725e;

    public a3(ImageFolderMgrView imageFolderMgrView, LinkedList linkedList) {
        this.f339725e = imageFolderMgrView;
        this.f339724d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageFolderMgrView imageFolderMgrView = this.f339725e;
        imageFolderMgrView.f130166i.d(this.f339724d);
        imageFolderMgrView.f130166i.notifyDataSetChanged();
    }

    public String toString() {
        return super.toString() + "|onQueryAlbumFinished";
    }
}
