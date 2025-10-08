package bj4;

import android.content.Context;
import b45.u5;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.a6;
import com.tencent.mm.feature.emoji.u0;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.h0;
import p53.s1;
import p53.z0;
import tw4.u7;

/* loaded from: classes10.dex */
public final class g implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f16541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SosSimilarUI f16542b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16543c;

    public g(h0 h0Var, SosSimilarUI sosSimilarUI, Context context) {
        this.f16541a = h0Var;
        this.f16542b = sosSimilarUI;
        this.f16543c = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        i8 i8Var;
        h0 h0Var = this.f16541a;
        SosSimilarUI sosSimilarUI = this.f16542b;
        if (z16) {
            a6 a6Var = (a6) n0.c(a6.class);
            IEmojiInfo iEmojiInfo = (IEmojiInfo) h0Var.f292782d;
            ((u0) a6Var).getClass();
            tt4.d dVar = tt4.a.f367003a;
            if (dVar != null && (i8Var = dVar.f255247d) != null) {
                i8Var.b((EmojiInfo) iEmojiInfo);
            }
            z0 z0VarA = s1.a();
            SimilarEmojiQueryModel similarEmojiQueryModel = sosSimilarUI.f172014e.f16531e;
            ((u5) z0VarA).ma(str, similarEmojiQueryModel != null ? similarEmojiQueryModel.f182671i : null);
            Context context = this.f16543c;
            u7.makeText(context, context.getString(R.string.f46525yc), 1).show();
        }
        sosSimilarUI.M6((IEmojiInfo) h0Var.f292782d, z16);
    }
}
