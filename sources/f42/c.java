package f42;

import com.tencent.mm.plugin.finder.edit.FinderFixPhotoEditPluginLayout;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderFixPhotoEditPluginLayout f225856d;

    public c(FinderFixPhotoEditPluginLayout finderFixPhotoEditPluginLayout) {
        this.f225856d = finderFixPhotoEditPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderFixPhotoEditPluginLayout.f99535w;
        FinderFixPhotoEditPluginLayout finderFixPhotoEditPluginLayout = this.f225856d;
        finderFixPhotoEditPluginLayout.getEditPhotoWrapper().c(new b(finderFixPhotoEditPluginLayout));
    }
}
