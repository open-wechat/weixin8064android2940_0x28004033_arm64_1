package ku1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes10.dex */
public final class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294113d;

    public o0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        this.f294113d = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        EmojiStoreV3SingleProductAlbumUI context = this.f294113d;
        int i16 = context.f92949r;
        String setTitle = context.f92943i;
        String setDesc = context.f92944m;
        String setIconURL = context.f92945n;
        String setAdURL = context.f92946o;
        int i17 = context.f92947p;
        int i18 = context.f92957z;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(setTitle, "setTitle");
        kotlin.jvm.internal.o.g(setDesc, "setDesc");
        kotlin.jvm.internal.o.g(setIconURL, "setIconURL");
        kotlin.jvm.internal.o.g(setAdURL, "setAdURL");
        i1 i1Var = new i1((Context) context, 1, false);
        i1Var.f198461i = new ru1.c(1001, context, 1000);
        i1Var.f198469q = new ru1.d(1001, setTitle, setDesc, i16, setIconURL, setAdURL, i17, context, 1000);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 2, 0, "", Integer.valueOf(i16));
        return false;
    }
}
