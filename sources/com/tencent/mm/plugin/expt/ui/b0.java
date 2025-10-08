package com.tencent.mm.plugin.expt.ui;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class b0 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f94286a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f94287b;

    /* renamed from: c */
    public final /* synthetic */ c0 f94288c;

    public b0(c0 c0Var, com.tencent.mm.ui.widget.picker.b0 b0Var, ArrayList arrayList) {
        this.f94288c = c0Var;
        this.f94286a = b0Var;
        this.f94287b = arrayList;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f94286a;
        b0Var.d();
        String str = (String) this.f94287b.get(b0Var.b());
        KvInfoUI kvInfoUI = this.f94288c.f94290d;
        int i16 = KvInfoUI.n;
        kvInfoUI.L6(str);
    }
}
