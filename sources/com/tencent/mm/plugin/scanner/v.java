package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.jg3;
import wq4.ze;

/* loaded from: classes6.dex */
public class v implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ e65.b f150472a;

    public v(w wVar, e65.b bVar) {
        this.f150472a = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        LinkedList linkedList;
        e65.b bVar = this.f150472a;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.FetchQRCodeInfoService", "fetchQRCodeInfo errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            bVar.c(null);
            return;
        }
        ze zeVar = (ze) oVar.f66621b.f66604a;
        if (zeVar == null || (linkedList = zeVar.f415954e) == null || linkedList.size() == 0) {
            m2.j("MicroMsg.FetchQRCodeInfoService", "resp error", null);
            bVar.c(null);
        } else {
            jg3 jg3Var = (jg3) linkedList.getFirst();
            m2.j("MicroMsg.FetchQRCodeInfoService", "fetchQRCodeInfo success, ret:%s name:%s url:%s urlType:%s", Integer.valueOf(jg3Var.f402354d), jg3Var.f402359i, jg3Var.f402355e, Integer.valueOf(jg3Var.f402357g));
            bVar.c(jg3Var);
        }
    }
}
