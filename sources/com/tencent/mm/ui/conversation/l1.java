package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f194919d;

    /* renamed from: e */
    public final /* synthetic */ Context f194920e;

    /* renamed from: f */
    public final /* synthetic */ boolean f194921f;

    /* renamed from: g */
    public final /* synthetic */ String f194922g;

    /* renamed from: h */
    public final /* synthetic */ boolean f194923h;

    /* renamed from: i */
    public final /* synthetic */ Runnable f194924i;

    public l1(PBool pBool, Context context, boolean z16, String str, boolean z17, Runnable runnable) {
        this.f194919d = pBool;
        this.f194920e = context;
        this.f194921f = z16;
        this.f194922g = str;
        this.f194923h = z17;
        this.f194924i = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f194919d.value = true;
        Context context = this.f194920e;
        boolean z16 = this.f194921f;
        String str = this.f194922g;
        u1.a(context, z16, str);
        if (this.f194923h) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 1, 4, str);
        }
        Runnable runnable = this.f194924i;
        if (runnable != null) {
            runnable.run();
        }
    }
}
