package com.tencent.mm.ui.chatting;

import java.util.List;

/* loaded from: classes6.dex */
public class e0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f188487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f188488f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f188489g;

    public e0(AppAttachNewDownloadUI appAttachNewDownloadUI, String str, List list, List list2, String str2) {
        this.f188486d = str;
        this.f188487e = list;
        this.f188488f = list2;
        this.f188489g = str2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        String str = this.f188486d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            g4Var.setHeaderTitle(str);
        }
        int i16 = 0;
        while (true) {
            List list = this.f188487e;
            if (i16 >= list.size()) {
                break;
            }
            g4Var.f(((Integer) this.f188488f.get(i16)).intValue(), (CharSequence) list.get(i16));
            i16++;
        }
        String str2 = this.f188489g;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        g4Var.f(-1, str2);
    }
}
