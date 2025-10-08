package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.List;

/* loaded from: classes13.dex */
public class u2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f174621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f174622e;

    public u2(x2 x2Var, List list, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f174621d = list;
        this.f174622e = i1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = 0;
        while (true) {
            List list = this.f174621d;
            if (i16 >= list.size()) {
                return;
            }
            mh4.c2 c2Var = (mh4.c2) list.get(i16);
            g4Var.p(i16, c2Var.f305052b, c2Var.f305053c, 0);
            if (c2Var.f305054d) {
                this.f174622e.R1 = i16;
            }
            i16++;
        }
    }
}
