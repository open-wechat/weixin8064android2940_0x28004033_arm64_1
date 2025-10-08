package tt4;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.pb;
import com.tencent.mm.ui.widget.dialog.a0;
import cu1.h;
import dq.g;
import dq.u0;
import dq.z0;
import gq.p;
import kotlin.jvm.internal.o;
import oq4.l;
import qt1.s;
import rd5.t0;

/* loaded from: classes10.dex */
public final class c extends p {

    /* renamed from: i */
    public SimilarEmojiQueryModel f367006i;

    public c(int i16) {
        super(i16, null, null, 6, null);
    }

    @Override // gq.p, gq.j0
    public void a(View view, Context context, int i16, u0 u0Var) {
        o.g(context, "context");
        if (u0Var == null) {
            return;
        }
        if (i9.ContextSearch.k(context, null)) {
            boolean z16 = u0Var instanceof g;
            m2.j("MicroMsg.SimilarEmoji", "onClick: " + i16 + ", md5 :" + (z16 ? ((g) u0Var).f215331b.getMd5() : ""), null);
            if (z16) {
                g gVar = (g) u0Var;
                if (gVar.f215332c == 102) {
                    g0.INSTANCE.z(1257L, 4L);
                    IEmojiInfo iEmojiInfo = gVar.f215331b;
                    o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
                    ((t0) t0.f344539d).g(new ut4.a(i16, (EmojiInfo) iEmojiInfo));
                    if (gVar.f215331b.B0() == 1) {
                        if (!x8.K0(gVar.f215331b.getGroupId())) {
                            if (((h) ((gz.g) ((s) n0.c(s.class))).aa()).T(gVar.f215331b.getGroupId())) {
                                m2.j("MicroMsg.SimilarEmoji", "buy and resend emoji", null);
                            }
                        }
                        IEmojiInfo iEmojiInfo2 = gVar.f215331b;
                        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                        aVar.f198315a = "";
                        aVar.f198335s = context.getString(R.string.j5f);
                        aVar.A = true;
                        aVar.f198338v = c05.b.a(context).getString(R.string.bup);
                        aVar.E = new b(iEmojiInfo2, context);
                        aVar.f198339w = c05.b.a(context).getString(R.string.sg);
                        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                        g0Var.e(aVar);
                        a0 a0Var = aVar.f198329m;
                        if (a0Var != null) {
                            a0Var.a(g0Var.f198412r);
                        }
                        Window window = g0Var.getWindow();
                        if (window != null) {
                            window.setSoftInputMode(48);
                            window.setFlags(131072, 131072);
                        }
                        g0Var.show();
                        return;
                    }
                    IEmojiInfo iEmojiInfo3 = gVar.f215331b;
                    if (r4.f().c().X1(iEmojiInfo3.getMd5()) == null) {
                        r4.f().c().insert((EmojiInfo) iEmojiInfo3);
                    }
                    i8 i8Var = this.f255247d;
                    if (i8Var != null) {
                        i8Var.b(iEmojiInfo3);
                        return;
                    }
                    return;
                }
            }
            if ((u0Var instanceof z0) && ((z0) u0Var).f215417b == 101) {
                if (this.f367006i == null) {
                    m2.j("MicroMsg.SimilarEmoji", "can not jump for null data!", null);
                    return;
                }
                RelatedEmoticonActionStruct relatedEmoticonActionStruct = new RelatedEmoticonActionStruct();
                relatedEmoticonActionStruct.f57034d = ut4.c.f375640a;
                relatedEmoticonActionStruct.f57035e = 5L;
                EmojiInfo emojiInfo = ut4.c.f375641b;
                relatedEmoticonActionStruct.r(emojiInfo != null ? emojiInfo.field_groupId : null);
                EmojiInfo emojiInfo2 = ut4.c.f375641b;
                relatedEmoticonActionStruct.q(emojiInfo2 != null ? emojiInfo2.getMd5() : null);
                relatedEmoticonActionStruct.f57041k = 4L;
                relatedEmoticonActionStruct.p(ut4.c.f375642c);
                relatedEmoticonActionStruct.k();
                Intent intent = new Intent();
                intent.putExtra("KEY_NET_PARAM", this.f367006i);
                l.n(((pb) context).getBaseContext(), "webview", ".emojistore.ui.SosSimilarUI", intent, 229);
            }
        }
    }
}
