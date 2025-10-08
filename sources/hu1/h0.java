package hu1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.p2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Arrays;
import vj.o7;

/* loaded from: classes10.dex */
public final class h0 extends o7 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: i */
    public final EmojiInfo f265211i;

    /* renamed from: j */
    public final String f265212j;

    /* renamed from: k */
    public final int f265213k;

    /* renamed from: l */
    public final int f265214l;

    /* renamed from: m */
    public final int f265215m;

    public h0(EmojiInfo safeEmojiInfo) {
        kotlin.jvm.internal.o.g(safeEmojiInfo, "safeEmojiInfo");
        this.f265211i = safeEmojiInfo;
        this.f265212j = "MicroMsg.emoji.MMEmotionMsgBrowseLiteAppLogic";
        this.f265213k = 1;
        this.f265214l = 2;
        this.f265215m = 3;
    }

    public final void a(Context context) {
        Intent intent = new Intent();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(this.f383258h);
        intent.putStringArrayListExtra("k_outside_expose_proof_item_list", arrayList);
        if (x8.K0(this.f383256f)) {
            intent.putExtra("k_username", this.f383253c);
        } else {
            intent.putExtra("k_username", this.f383256f);
        }
        intent.putExtra("k_expose_msg_id", this.f383257g);
        intent.putExtra("k_expose_msg_type", 47);
        intent.putExtra("showShare", false);
        String KExposeH5Url = p2.f196340a;
        kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
        String str = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{51}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void b(Context viewContext) {
        kotlin.jvm.internal.o.g(viewContext, "viewContext");
        i1 i1Var = new i1(viewContext, 1, false);
        i1Var.f198461i = new f0(this);
        i1Var.f198469q = new g0(this, viewContext);
        i1Var.u();
    }

    public final void c(int i16) {
        int i17 = this.f383251a != 9 ? 2 : 1;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i16);
        EmojiInfo emojiInfo = this.f265211i;
        g0Var.c(12789, numValueOf, emojiInfo.getMd5(), Integer.valueOf(i17), emojiInfo.field_designerID, emojiInfo.field_groupId, this.f383253c, String.valueOf(this.f383251a + 100000), "", "", emojiInfo.field_activityid, this.f383254d, null, "");
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) {
        return false;
    }
}
