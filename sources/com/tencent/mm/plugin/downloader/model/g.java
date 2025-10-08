package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;

/* loaded from: classes6.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f91675d;

    public g(i iVar) {
        this.f91675d = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ipcinvoker.d0.d(MainProcessIPCService.f64459e, this.f91675d.f91687d, m.class, new f(this));
        dialogInterface.dismiss();
    }
}
