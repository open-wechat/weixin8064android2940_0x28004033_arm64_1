package qt2;

import com.tencent.mm.plugin.gallery.ui.SelectAlbumPreviewFolderUI;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f339784d;

    /* renamed from: e */
    public final /* synthetic */ SelectAlbumPreviewFolderUI f339785e;

    public d5(SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI, LinkedList linkedList) {
        this.f339785e = selectAlbumPreviewFolderUI;
        this.f339784d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI = this.f339785e;
        selectAlbumPreviewFolderUI.f130213e.addAll(this.f339784d);
        selectAlbumPreviewFolderUI.f130214f.notifyDataSetChanged();
    }
}
