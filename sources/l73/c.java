package l73;

import com.tencent.mm.sdk.platformtools.a4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z4;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public static final c f296390a = new c();

    /* renamed from: b */
    public static final oh5.g f296391b = oh5.h.a(b.f296389d);

    /* renamed from: c */
    public static final oh5.g f296392c = oh5.h.a(a.f296388d);

    public final ln4.a a(String msgTalker) {
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        String strS = b().f182644a.s(msgTalker);
        if (strS != null) {
            try {
                ln4.a aVar = new ln4.a();
                aVar.fromXml(strS);
                return aVar;
            } catch (IOException unused) {
                m2.e("MicroMsg.Conversation.ConversationDraftMMKV", "can not parse from mmkv data for ".concat(msgTalker), null);
            } catch (ClassCastException unused2) {
                m2.e("MicroMsg.Conversation.ConversationDraftMMKV", "can not parse to msg processing info for ".concat(msgTalker), null);
                return null;
            }
        }
        return null;
    }

    public final z4 b() {
        return (z4) ((oh5.n) f296392c).getValue();
    }

    public final void c(String msgTalker, String modifyFrom) {
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        kotlin.jvm.internal.o.g(modifyFrom, "modifyFrom");
        z4 z4VarB = b();
        z4VarB.getClass();
        z4VarB.f182644a.R(msgTalker);
        ((at4.g) ((oh5.n) b().f182645b).getValue()).notify(new d(a4.f181970e, msgTalker, null, modifyFrom));
    }

    public final void d(ln4.a draftInfo, String talker, String modifyFrom) {
        kotlin.jvm.internal.o.g(draftInfo, "draftInfo");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(modifyFrom, "modifyFrom");
        boolean z16 = true;
        if (!(draftInfo.k().length() > 0)) {
            ln4.c cVarM = draftInfo.m();
            if ((cVarM != null ? cVarM.k() : 0L) <= 0 && !draftInfo.p() && !(!draftInfo.o().isEmpty())) {
                z16 = false;
            }
        }
        if (z16) {
            b().a(talker, draftInfo.toXml(), false);
            ((at4.g) ((oh5.n) b().f182645b).getValue()).notify(new d(a4.f181969d, talker, draftInfo, modifyFrom));
            return;
        }
        m2.j("MicroMsg.Conversation.ConversationDraftMMKV", "[" + talker + "]'s draft not valid,will do remove", null);
        c(talker, modifyFrom);
    }

    public final void e(String msgTalker, Long l16, wn4.e eVar) {
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        ln4.a aVarA = a(msgTalker);
        if (aVarA == null) {
            aVarA = new ln4.a();
        }
        if (l16 == null || l16.longValue() <= 0) {
            aVarA.s(null);
        } else {
            ln4.c cVarM = aVarA.m();
            if (cVarM == null) {
                cVarM = new ln4.c();
            }
            cVarM.p(l16.longValue());
            cVarM.s(eVar);
            cVarM.r(msgTalker);
            aVarA.s(cVarM);
        }
        d(aVarA, msgTalker, "");
    }
}
