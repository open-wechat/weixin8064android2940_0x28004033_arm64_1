package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.storage.hd0;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p1 implements hd0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderBlockListSearchUI f121902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f121903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f121904c;

    public p1(FinderBlockListSearchUI finderBlockListSearchUI, int i16, androidx.recyclerview.widget.c2 c2Var) {
        this.f121902a = finderBlockListSearchUI;
        this.f121903b = i16;
        this.f121904c = c2Var;
    }

    @Override // com.tencent.mm.plugin.finder.storage.hd0
    public void a(boolean z16) {
        FinderBlockListSearchUI finderBlockListSearchUI = this.f121902a;
        if (!z16) {
            tw4.u7.makeText(finderBlockListSearchUI.getContext(), StateEvent.ProcessResult.FAILED, 0).show();
            return;
        }
        ArrayList arrayList = finderBlockListSearchUI.f120830s;
        int i16 = this.f121903b;
        arrayList.remove(i16);
        androidx.recyclerview.widget.c2 c2Var = this.f121904c;
        c2Var.notifyItemRemoved(((c75.n0) c2Var).X() + i16);
    }
}
