package ku1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import mu1.a1;
import wq4.af0;

/* loaded from: classes10.dex */
public final class l0 implements mu1.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294107a;

    public l0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        this.f294107a = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // mu1.o0
    public void b(mu1.m holder, int i16, mu1.n0 n0Var) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (n0Var != null && n0Var.getType() == 4) {
            a1 a1Var = n0Var instanceof a1 ? (a1) n0Var : null;
            af0 af0Var = a1Var != null ? a1Var.f306973a : null;
            if (af0Var != null) {
                EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI = this.f294107a;
                emojiStoreV3SingleProductAlbumUI.f92956y = true;
                EmojiInfo emojiInfoI = ru1.m.i(af0Var);
                ru1.e eVar = ru1.e.f349658a;
                AppCompatActivity context = emojiStoreV3SingleProductAlbumUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ou1.g gVarD = ru1.e.d(eVar, context, emojiInfoI, true, null, null, null, 0, 0L, 0, 0, 0L, null, null, null, 16376, null);
                if (!x8.K0(af0Var.f394728v)) {
                    String StoreMeaning = af0Var.f394728v;
                    kotlin.jvm.internal.o.f(StoreMeaning, "StoreMeaning");
                    gVarD.c(StoreMeaning);
                }
            }
            nu1.a.c(af0Var, 0, 3, 0L, 29);
        }
    }
}
