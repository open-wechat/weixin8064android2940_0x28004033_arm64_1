package bw;

import android.os.Bundle;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.e6;
import wq4.f6;
import wq4.td4;
import wq4.ud4;

@cv4.b
/* loaded from: classes7.dex */
public final class g extends bv4.w implements f1 {
    /* JADX WARN: Removed duplicated region for block: B:108:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List aa(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.g.aa(java.lang.String):java.util.List");
    }

    public void da(String username, Collection agreements, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(agreements, "agreements");
        if (!a3.q()) {
            Bundle bundle = new Bundle();
            bundle.setClassLoader(b.class.getClassLoader());
            bundle.putString(d4.COL_USERNAME, username);
            bundle.putParcelableArrayList("agreements", new ArrayList<>(agreements));
            bundle.putBoolean("agreed", z16);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, b.class, null);
            return;
        }
        String strK = rg0.j1.b().k();
        if (z16) {
            Collection<IChatBotAgreement$AgreementInfo> collection = agreements;
            ArrayList arrayList = new ArrayList(ph5.d0.q(collection, 10));
            for (IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo : collection) {
                e6 e6Var = new e6();
                e6Var.f397958d = iChatBotAgreement$AgreementInfo.f62168d;
                e6Var.f397959e = iChatBotAgreement$AgreementInfo.f62171g;
                arrayList.add(e6Var);
            }
            dw.e.G0().O0(strK, arrayList);
        } else {
            dw.e.G0().x0(strK);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = agreements.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                if (!arrayList2.isEmpty()) {
                    IChatBotAgreement$AgreementInfo[] iChatBotAgreement$AgreementInfoArr = (IChatBotAgreement$AgreementInfo[]) arrayList2.toArray(new IChatBotAgreement$AgreementInfo[0]);
                    IChatBotAgreement$AgreementInfo[] iChatBotAgreement$AgreementInfoArr2 = (IChatBotAgreement$AgreementInfo[]) Arrays.copyOf(iChatBotAgreement$AgreementInfoArr, iChatBotAgreement$AgreementInfoArr.length);
                    com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                    lVar.f66576c = "/cgi-bin/micromsg-bin/modserviceagreement";
                    lVar.f66577d = 13262;
                    td4 td4Var = new td4();
                    td4Var.f410688d = z16 ? 1 : 2;
                    LinkedList linkedList = td4Var.f410689e;
                    for (IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo2 : iChatBotAgreement$AgreementInfoArr2) {
                        f6 f6Var = new f6();
                        f6Var.f398810d = iChatBotAgreement$AgreementInfo2.f62168d;
                        f6Var.f398811e = iChatBotAgreement$AgreementInfo2.f62171g;
                        linkedList.add(f6Var);
                    }
                    lVar.f66574a = td4Var;
                    lVar.f66575b = new ud4();
                    c3.d(lVar.a(), f.f18468d, false);
                    return;
                }
                return;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo3 = (IChatBotAgreement$AgreementInfo) next;
            int i18 = iChatBotAgreement$AgreementInfo3.f62171g;
            if (i18 <= 0 || i18 == Integer.MAX_VALUE) {
                m2.e("MicroMsg.ChatBotAgreementService", "[!] agreement " + i16 + " with version " + iChatBotAgreement$AgreementInfo3.f62171g + " is special and shouldn't notify sign status to server.", null);
                i = 0;
            }
            if (i != 0) {
                arrayList2.add(next);
            }
            i16 = i17;
        }
    }
}
