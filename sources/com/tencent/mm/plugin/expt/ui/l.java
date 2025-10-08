package com.tencent.mm.plugin.expt.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class l implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f94302a;

    /* renamed from: b */
    public final /* synthetic */ String[] f94303b;

    /* renamed from: c */
    public final /* synthetic */ m f94304c;

    public l(m mVar, com.tencent.mm.ui.widget.picker.b0 b0Var, String[] strArr) {
        this.f94304c = mVar;
        this.f94302a = b0Var;
        this.f94303b = strArr;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f94302a;
        b0Var.d();
        ExptDebugUI.L6(this.f94304c.f94305d, x8.O(this.f94303b[b0Var.b()], 0));
    }
}
