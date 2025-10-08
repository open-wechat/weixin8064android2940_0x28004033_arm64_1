package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.pluginsdk.ui.tools.QBFileMenuBottomSheetHelper$IPCInvokeTask_ShowConfirmDialog;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w5 f181301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(w5 w5Var) {
        super(1);
        this.f181301d = w5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        String str2 = z9.f182649a;
        w5 w5Var = this.f181301d;
        o3 o3Var = w5Var.f181485b;
        com.tencent.mm.ipcinvoker.d0.d(str2, new QBFileMenuBottomSheetHelper$IPCInvokeTask_ShowConfirmDialog.IPCData(str, o3Var.f181356e, o3Var.f181357f, o3Var.f181355d, Long.valueOf(o3Var.f181361j), w5Var.f181485b.f181362k), QBFileMenuBottomSheetHelper$IPCInvokeTask_ShowConfirmDialog.class, j5.f181280d);
        return oh5.f0.f319900a;
    }
}
