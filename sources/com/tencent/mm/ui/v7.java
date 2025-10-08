package com.tencent.mm.ui;

import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class v7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LauncherUI f197733d;

    public v7(LauncherUI launcherUI) {
        this.f197733d = launcherUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ArrayList arrayList = LauncherUI.f185233z;
        LauncherUI launcherUI = this.f197733d;
        launcherUI.b7(true);
        LauncherUI.C = false;
        rg0.j1.n().f345592b.g(new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.o0());
        launcherUI.c7();
    }
}
