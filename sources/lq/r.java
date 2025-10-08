package lq;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.widget.dialog.g0;
import tw4.e1;

/* loaded from: classes10.dex */
public abstract class r {

    /* renamed from: a */
    public final Context f299221a;

    /* renamed from: b */
    public final EmojiInfo f299222b;

    /* renamed from: c */
    public final o f299223c;

    /* renamed from: d */
    public final String f299224d;

    public r(Context context, EmojiInfo emojiInfo, String str, o callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f299221a = context;
        this.f299222b = emojiInfo;
        this.f299223c = callback;
        this.f299224d = "MicroMsg.EmojiExchangeCheck";
        if (!ru1.m.k(emojiInfo) && !ru1.m.j(emojiInfo) && !x8.K0(emojiInfo.field_groupId)) {
            if (!((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).T(emojiInfo.field_groupId) && !emojiInfo.k()) {
                String field_groupId = emojiInfo.field_groupId;
                kotlin.jvm.internal.o.f(field_groupId, "field_groupId");
                new cq.b(field_groupId, 1, str).j().K(new p(this));
                m2.j("MicroMsg.EmojiExchangeCheck", "do exchange " + emojiInfo.field_md5 + ' ' + emojiInfo.field_groupId + ", " + str, null);
                return;
            }
        }
        m2.j("MicroMsg.EmojiExchangeCheck", "no need exchange %s %s", emojiInfo.field_md5, emojiInfo.field_groupId);
        callback.a(true);
    }

    public final void a(String msg, di5.a dismissCallback) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(dismissCallback, "dismissCallback");
        g0 g0VarE = e1.E(this.f299221a, msg, "", true);
        if (g0VarE != null) {
            g0VarE.setOnDismissListener(new q(dismissCallback));
        }
    }
}
