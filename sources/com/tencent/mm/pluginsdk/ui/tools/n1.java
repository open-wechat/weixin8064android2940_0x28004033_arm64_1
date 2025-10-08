package com.tencent.mm.pluginsdk.ui.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class n1 extends s1 implements es2.x {

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.q3 f181332o;

    /* renamed from: p */
    public fs2.c f181333p;

    /* renamed from: q */
    public final List f181334q;

    /* renamed from: r */
    public final /* synthetic */ FileSelectorUI f181335r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(FileSelectorUI fileSelectorUI, z1 adapter) {
        super(fileSelectorUI, adapter);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f181335r = fileSelectorUI;
        this.f181332o = new com.tencent.mm.sdk.platformtools.q3();
        this.f181334q = new ArrayList();
    }

    @Override // es2.x
    public void H0(fs2.u ftsResult) {
        kotlin.jvm.internal.o.g(ftsResult, "ftsResult");
        int i16 = ftsResult.f233128c;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "get msgId fail, errorCode:" + ftsResult.f233128c, null);
        } else if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onFTSSearchEnd, size:" + ftsResult.f233130e.size(), null);
            Iterator it = ftsResult.f233130e.iterator();
            while (it.hasNext()) {
                ((ArrayList) this.f181334q).add(Long.valueOf(((fs2.w) it.next()).f233144d));
            }
        }
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.n1.d():void");
    }
}
