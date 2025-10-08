package com.tencent.mm.plugin.expt.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class d implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f94291a;

    /* renamed from: b */
    public final /* synthetic */ String[] f94292b;

    /* renamed from: c */
    public final /* synthetic */ e f94293c;

    public d(e eVar, com.tencent.mm.ui.widget.picker.b0 b0Var, String[] strArr) {
        this.f94293c = eVar;
        this.f94291a = b0Var;
        this.f94292b = strArr;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f94291a;
        b0Var.d();
        ExptAppDebugUI.L6(this.f94293c.f94294d, x8.O(this.f94292b[b0Var.b()], 0));
    }
}
