package eq;

import bq.t;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconPreloadStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.l4;
import com.tencent.mm.storage.r4;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.c0;
import ph5.p0;
import qt1.s;
import wq4.e95;
import wq4.f95;
import wq4.j04;
import wq4.x85;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a */
    public final c65.b f223049a;

    /* renamed from: b */
    public String f223050b;

    /* renamed from: c */
    public String f223051c;

    /* renamed from: d */
    public boolean f223052d;

    public i(c65.b bVar) {
        this.f223049a = bVar;
    }

    public void a(String desc, n nVar) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(desc, "desc");
        int i18 = 0;
        int i19 = 1;
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_emoji_suggest_remote_enable, false) && l4.f183600d.fa();
        boolean zIsTeenMode = ((ea0.e) ((fa0.e) n0.c(fa0.e.class))).isTeenMode();
        Object[] objArr = null;
        m2.j("MicroMsg.EmojiSuggestMatchWord", "searchSuggest: remoteEnable " + z16, null);
        j jVar = j.f223053a;
        long j16 = j.f223055c;
        int i26 = j.f223054b;
        LinkedList linkedList = j.f223056d;
        synchronized (linkedList) {
        }
        q qVar = new q(j16, i26, linkedList.size(), null, 8, null);
        if (zIsTeenMode || !z16) {
            if (nVar != null) {
                nVar.a(p0.f327427d, qVar);
                return;
            }
            return;
        }
        e eVarX0 = r4.f().f183751p.x0(desc);
        if (eVarX0 != null) {
            m2.j("MicroMsg.EmojiSuggestMatchWord", "searchSuggest: has cache " + eVarX0.field_updateTime, null);
            g0.INSTANCE.B(1418L, (long) 32, 1L);
            f95 f95Var = new f95();
            byte[] bArr = eVarX0.field_content;
            if (bArr != null) {
                try {
                    f95Var.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            String str = f95Var.f398891e;
            if (str == null) {
                str = "";
            }
            qVar.f223069d = str;
            if (nVar != null) {
                LinkedList Emoji = f95Var.f398890d;
                kotlin.jvm.internal.o.f(Emoji, "Emoji");
                ArrayList arrayList = new ArrayList(ph5.d0.q(Emoji, 10));
                int i27 = 0;
                for (Object obj : Emoji) {
                    int i28 = i27 + 1;
                    if (i27 < 0) {
                        c0.p();
                        throw null;
                    }
                    x85 x85Var = (x85) obj;
                    EmojiInfo emojiInfoX1 = r4.f().c().X1(x85Var.f414096d.f394713d);
                    if (emojiInfoX1 == null) {
                        emojiInfoX1 = new EmojiInfo();
                        ru1.m.a(x85Var.f414096d, emojiInfoX1);
                        emojiInfoX1.field_catalog = 65;
                    }
                    ArrayList arrayListD = t.g().d();
                    kotlin.jvm.internal.o.f(arrayListD, "getEmojiGroupInfoList(...)");
                    if (arrayListD.isEmpty()) {
                        i16 = i18;
                    } else {
                        Iterator it = arrayListD.iterator();
                        while (it.hasNext()) {
                            if (kotlin.jvm.internal.o.b(((EmojiGroupInfo) it.next()).field_productID, emojiInfoX1.field_groupId)) {
                                i16 = i19;
                                break;
                            }
                        }
                        i16 = i18;
                    }
                    if (x85Var.f414100h != i19) {
                        i17 = i19;
                    } else if (i16 != 0) {
                        i17 = i18;
                    } else {
                        m2.j("MicroMsg.EmojiSuggestMatchWord", "searchSuggest: delete local emoji " + emojiInfoX1.getMd5(), objArr);
                        i17 = i19;
                    }
                    arrayList.add(new p(emojiInfoX1, new o(i17, x85Var.f414100h, f95Var.f398893g, i28)));
                    i27 = i28;
                    i19 = 1;
                    i18 = 0;
                    objArr = null;
                }
                nVar.a(arrayList, qVar);
            }
        } else {
            m2.j("MicroMsg.EmojiSuggestMatchWord", "searchSuggest: no cache", null);
            if (nVar != null) {
                nVar.a(p0.f327427d, qVar);
            }
        }
        e eVarX02 = r4.f().f183751p.x0(desc);
        StringBuilder sb6 = new StringBuilder("checkUpdate: ");
        sb6.append(desc);
        sb6.append(", ");
        sb6.append(eVarX02 != null ? Integer.valueOf(eVarX02.field_updateTime) : null);
        sb6.append(" needUpdate:");
        sb6.append(eVarX02 != null ? Boolean.valueOf(eVarX02.y0()) : null);
        m2.j("MicroMsg.EmojiSuggestMatchWord", sb6.toString(), null);
        if (eVarX02 == null || eVarX02.y0()) {
            j04 j04Var = new j04();
            if (this.f223052d) {
                ArrayList arrayListB = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).B(desc);
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_suggest_remote_shuffle_size, 20);
                m2.j("MicroMsg.EmojiSuggestMatchWord", "checkUpdate: shuffle " + iSa + ", local " + arrayListB.size(), null);
                int iMin = Math.min(iSa, arrayListB.size());
                for (int i29 = 0; i29 < iMin; i29++) {
                    j04Var.f402009d.add(arrayListB.get(i29));
                }
            }
            e95 e95Var = new e95();
            e95Var.f398050d = desc;
            e95Var.f398051e = this.f223050b;
            e95Var.f398052f = this.f223051c;
            e95Var.f398055i = 4;
            e95Var.f398056m = new com.tencent.mm.protobuf.g(j04Var.toByteArray());
            SuggestEmoiconPreloadStruct suggestEmoiconPreloadStruct = new SuggestEmoiconPreloadStruct();
            suggestEmoiconPreloadStruct.f58072d = suggestEmoiconPreloadStruct.b("SessionId", this.f223051c, true);
            suggestEmoiconPreloadStruct.f58073e = System.currentTimeMillis();
            g0.INSTANCE.B(1418L, 40, 1L);
            new bq.c(e95Var).j().K(new h(this, suggestEmoiconPreloadStruct, desc));
        }
    }
}
