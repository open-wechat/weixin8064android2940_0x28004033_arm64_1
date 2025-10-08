package ew;

import bv4.n0;
import bw.d0;
import bw.m1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.o;
import wq4.lq4;

/* loaded from: classes7.dex */
public final class a implements op4.f {
    @Override // op4.f
    public void A0(String username, int i16, lq4 lq4Var) {
        o.g(username, "username");
        if (d3.G3(username)) {
            m2.j("MicroMsg.DelContactExtension", "[+] onDeleteContact: chatbot username:" + username + ", notify to server now.", null);
            ((d0) ((m1) n0.c(m1.class))).ma(username);
        }
    }
}
