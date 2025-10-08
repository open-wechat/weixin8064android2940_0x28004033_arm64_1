package bj4;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.SimilarEmoticonSearchLongpressStruct;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.view.TouchableLayout;
import dq.u0;
import gq.j0;
import gq.y;
import kotlin.jvm.internal.o;
import mh4.e3;
import o55.r;

/* loaded from: classes10.dex */
public final class j implements j0 {

    /* renamed from: a */
    public final /* synthetic */ SosSimilarUI f16549a;

    public j(SosSimilarUI sosSimilarUI) {
        this.f16549a = sosSimilarUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ba  */
    @Override // gq.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r17, android.content.Context r18, int r19, dq.u0 r20) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bj4.j.a(android.view.View, android.content.Context, int, dq.u0):void");
    }

    @Override // gq.j0
    public void b(View view, Context context, int i16, u0 u0Var) throws Resources.NotFoundException {
        String str;
        o.g(context, "context");
        SosSimilarUI sosSimilarUI = this.f16549a;
        u0 u0VarW = ((y) sosSimilarUI.f172015f).w(i16);
        if (u0VarW instanceof dq.g) {
            dq.g gVar = (dq.g) u0VarW;
            IEmojiInfo iEmojiInfoFa = ((k0) ((v5) n0.c(v5.class))).fa(gVar.f215331b.getMd5());
            boolean z16 = (iEmojiInfoFa != null ? ((EmojiInfo) iEmojiInfoFa).field_catalog : 0) == 81;
            SimilarEmoticonSearchLongpressStruct similarEmoticonSearchLongpressStruct = new SimilarEmoticonSearchLongpressStruct();
            d dVar = sosSimilarUI.f172014e;
            similarEmoticonSearchLongpressStruct.f57494f = dVar.c() ? 59 : 78;
            similarEmoticonSearchLongpressStruct.f57492d = similarEmoticonSearchLongpressStruct.b("SessionId", dVar.f16534h, true);
            similarEmoticonSearchLongpressStruct.f57493e = similarEmoticonSearchLongpressStruct.b("SearchId", dVar.f16535i, true);
            similarEmoticonSearchLongpressStruct.f57495g = similarEmoticonSearchLongpressStruct.b("ClickMD5", gVar.f215331b.getMd5(), true);
            SimilarEmojiQueryModel similarEmojiQueryModel = dVar.f16531e;
            if (similarEmojiQueryModel == null || (str = similarEmojiQueryModel.f182667e) == null) {
                str = "";
            }
            similarEmoticonSearchLongpressStruct.f57496h = similarEmoticonSearchLongpressStruct.b("QueryMD5", str, true);
            similarEmoticonSearchLongpressStruct.f57497i = dVar.f16532f;
            similarEmoticonSearchLongpressStruct.f57498j = i16;
            similarEmoticonSearchLongpressStruct.f57499k = System.currentTimeMillis();
            similarEmoticonSearchLongpressStruct.f57500l = similarEmoticonSearchLongpressStruct.b("RequestId", dVar.f16535i, true);
            similarEmoticonSearchLongpressStruct.f57501m = 1L;
            similarEmoticonSearchLongpressStruct.f57502n = z16 ? 1L : 0L;
            similarEmoticonSearchLongpressStruct.k();
            e3.m(similarEmoticonSearchLongpressStruct);
            if (z16) {
                return;
            }
            new r(sosSimilarUI).g(view, 0, 0L, new a(gVar), new b(sosSimilarUI, gVar, dVar, i16), TouchableLayout.f200170d, TouchableLayout.f200171e);
        }
    }
}
