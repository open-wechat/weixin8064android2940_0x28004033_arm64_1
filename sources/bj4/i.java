package bj4;

import android.content.Context;
import b45.u5;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.y5;
import com.tencent.mm.feature.emoji.s0;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import kotlin.jvm.internal.h0;
import p53.s1;
import p53.z0;
import tw4.u7;

/* loaded from: classes10.dex */
public final class i implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SosSimilarUI f16546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f16547b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16548c;

    public i(SosSimilarUI sosSimilarUI, h0 h0Var, Context context) {
        this.f16546a = sosSimilarUI;
        this.f16547b = h0Var;
        this.f16548c = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        h0 h0Var = this.f16547b;
        SosSimilarUI sosSimilarUI = this.f16546a;
        if (z16) {
            y5 y5Var = (y5) n0.c(y5.class);
            SimilarEmojiQueryModel similarEmojiQueryModel = sosSimilarUI.f172014e.f16531e;
            ((s0) y5Var).da(similarEmojiQueryModel != null ? similarEmojiQueryModel.f182671i : null, (IEmojiInfo) h0Var.f292782d, null);
            if (!x8.K0(str)) {
                z0 z0VarA = s1.a();
                SimilarEmojiQueryModel similarEmojiQueryModel2 = sosSimilarUI.f172014e.f16531e;
                ((u5) z0VarA).ma(str, similarEmojiQueryModel2 != null ? similarEmojiQueryModel2.f182671i : null);
            }
            Context context = this.f16548c;
            u7.makeText(context, context.getString(R.string.f46525yc), 1).show();
        }
        sosSimilarUI.M6((IEmojiInfo) h0Var.f292782d, z16);
    }
}
