package lq;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import vj.c0;

/* loaded from: classes7.dex */
public final class l implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f299208a;

    public l(n nVar) {
        this.f299208a = nVar;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public final void a() {
        n nVar = this.f299208a;
        nVar.getClass();
        g0 g0Var = g0.INSTANCE;
        EmojiInfo emojiInfo = nVar.f299213c;
        g0Var.c(12789, 2, emojiInfo.getMd5(), 0, emojiInfo.field_designerID, emojiInfo.field_groupId, "", "", "", "", "", emojiInfo.field_activityid);
        String str = emojiInfo.field_groupId;
        if (x8.K0(str)) {
            return;
        }
        kotlin.jvm.internal.o.d(str);
        c0 c0Var = new c0(str);
        c0Var.f383223f = 25;
        c0Var.f383170a = 46;
        p6 p6Var = (p6) n0.c(p6.class);
        if (p6Var == null) {
            m2.e(nVar.f299214d, "emoticon liteapp service not found", null);
        } else {
            ((t3) p6Var).aa(nVar.f299211a, c0Var);
        }
    }
}
