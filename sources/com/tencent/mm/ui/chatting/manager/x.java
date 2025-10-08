package com.tencent.mm.ui.chatting.manager;

import android.content.DialogInterface;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes.dex */
public final class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f189754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f189755e;

    public x(Runnable runnable, String str) {
        this.f189754d = runnable;
        this.f189755e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Runnable runnable = this.f189754d;
        if (runnable != null) {
            runnable.run();
        }
        g0.INSTANCE.c(17509, 2, this.f189755e);
    }
}
