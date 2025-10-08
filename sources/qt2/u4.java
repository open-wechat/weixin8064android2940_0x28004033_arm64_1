package qt2;

import com.tencent.mm.plugin.gallery.ui.MediaTabAlbumUI;

/* loaded from: classes6.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MediaTabAlbumUI f340052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(MediaTabAlbumUI mediaTabAlbumUI) {
        super(0);
        this.f340052d = mediaTabAlbumUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f340052d.getIntent().getBooleanExtra("key_check_permission_on_create", true));
    }
}
