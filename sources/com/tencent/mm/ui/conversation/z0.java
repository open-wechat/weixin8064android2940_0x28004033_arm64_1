package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class z0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f195343d;

    /* renamed from: e */
    public final /* synthetic */ Context f195344e;

    /* renamed from: f */
    public final /* synthetic */ boolean f195345f;

    /* renamed from: g */
    public final /* synthetic */ String f195346g;

    /* renamed from: h */
    public final /* synthetic */ boolean f195347h;

    public z0(PBool pBool, Context context, boolean z16, String str, boolean z17) {
        this.f195343d = pBool;
        this.f195344e = context;
        this.f195345f = z16;
        this.f195346g = str;
        this.f195347h = z17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195343d.value = true;
        Context context = this.f195344e;
        boolean z16 = this.f195345f;
        String str = this.f195346g;
        u1.a(context, z16, str);
        if (this.f195347h) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 0, 4, str);
        }
    }
}
