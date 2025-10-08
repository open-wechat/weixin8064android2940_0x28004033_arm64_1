package xu1;

import com.tencent.mm.sticker.loader.StickerLoadInfo;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class f implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f427644a;

    public f(l lVar) {
        this.f427644a = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        l lVar = this.f427644a;
        lVar.getClass();
        pu4.i iVar = pu4.i.f330806a;
        String url = lVar.f427651b;
        kotlin.jvm.internal.o.g(url, "url");
        StickerLoadInfo stickerLoadInfo = new StickerLoadInfo(1);
        stickerLoadInfo.f183210i = url;
        iVar.d(stickerLoadInfo);
    }
}
