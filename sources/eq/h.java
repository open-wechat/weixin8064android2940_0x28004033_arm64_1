package eq;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconPreloadStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import iw1.d0;
import iw1.e0;
import java.util.LinkedList;
import wq4.f95;
import wq4.x85;

/* loaded from: classes4.dex */
public final class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f223046a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SuggestEmoiconPreloadStruct f223047b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f223048c;

    public h(i iVar, SuggestEmoiconPreloadStruct suggestEmoiconPreloadStruct, String str) {
        this.f223046a = iVar;
        this.f223047b = suggestEmoiconPreloadStruct;
        this.f223048c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList linkedList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        f95 f95Var = (f95) fVar.f66523d;
        this.f223046a.getClass();
        StringBuilder sb6 = new StringBuilder("checkUpdate: cgi result: ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(i17);
        sb6.append(", ");
        sb6.append((f95Var == null || (linkedList = f95Var.f398890d) == null) ? null : Integer.valueOf(linkedList.size()));
        m2.j("MicroMsg.EmojiSuggestMatchWord", sb6.toString(), null);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SuggestEmoiconPreloadStruct suggestEmoiconPreloadStruct = this.f223047b;
        suggestEmoiconPreloadStruct.f58074f = jCurrentTimeMillis;
        suggestEmoiconPreloadStruct.f58076h = i17;
        if (i16 == 0 && i17 == 0) {
            suggestEmoiconPreloadStruct.f58075g = 1L;
            uu4.n nVar = r4.f().f183751p;
            e eVar = new e();
            eVar.field_desc = this.f223048c;
            eVar.field_updateTime = (int) x8.i1();
            eVar.field_content = f95Var.toByteArray();
            nVar.G0(eVar);
            LinkedList<x85> linkedList2 = f95Var.f398890d;
            if (linkedList2 != null && (linkedList2.isEmpty() ^ true)) {
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_suggest_remote_prefetch, 0);
                boolean zY = w4.y(a3.f181960a);
                m2.j("MicroMsg.EmojiSuggestMatchWord", "checkPrefetch: config: " + iSa + ", isWifi: " + zY, null);
                if (((iSa == 1 && zY) || iSa == 2) && linkedList2 != null) {
                    for (x85 x85Var : linkedList2) {
                        EmojiInfo emojiInfo = new EmojiInfo();
                        ru1.m.a(x85Var.f414096d, emojiInfo);
                        emojiInfo.field_catalog = 65;
                        up.h.f374649a.e(emojiInfo, null);
                    }
                }
            }
            g0.INSTANCE.B(1418L, 41, 1L);
        } else {
            suggestEmoiconPreloadStruct.f58075g = 2L;
        }
        return Boolean.valueOf(suggestEmoiconPreloadStruct.k());
    }
}
