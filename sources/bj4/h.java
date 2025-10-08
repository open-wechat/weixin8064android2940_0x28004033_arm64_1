package bj4;

import android.content.Intent;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.y5;
import com.tencent.mm.feature.emoji.s0;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class h implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SosSimilarUI f16544a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f16545b;

    public h(SosSimilarUI sosSimilarUI, h0 h0Var) {
        this.f16544a = sosSimilarUI;
        this.f16545b = h0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            y5 y5Var = (y5) n0.c(y5.class);
            SosSimilarUI sosSimilarUI = this.f16544a;
            SimilarEmojiQueryModel similarEmojiQueryModel = sosSimilarUI.f172014e.f16531e;
            String str2 = similarEmojiQueryModel != null ? similarEmojiQueryModel.f182671i : null;
            h0 h0Var = this.f16545b;
            ((s0) y5Var).da(str2, (IEmojiInfo) h0Var.f292782d, null);
            Intent intent = new Intent();
            intent.putExtra("KEY_EMOJI_INFO_RESULT", (Parcelable) h0Var.f292782d);
            sosSimilarUI.setResult(-1, intent);
            sosSimilarUI.finish();
        }
    }
}
