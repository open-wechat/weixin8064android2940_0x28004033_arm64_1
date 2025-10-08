package qt2;

import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;

/* loaded from: classes10.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y2 f340083d;

    public x2(y2 y2Var) {
        this.f340083d = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y2 y2Var = this.f340083d;
        ImageFolderMgrView imageFolderMgrView = y2Var.f340097d;
        imageFolderMgrView.f130166i.a(imageFolderMgrView.f130171q, imageFolderMgrView.f130170p);
        ImageFolderMgrView imageFolderMgrView2 = y2Var.f340097d;
        imageFolderMgrView2.f130171q = null;
        imageFolderMgrView2.f130170p.clear();
        y2Var.f340097d.f130166i.notifyDataSetChanged();
    }
}
