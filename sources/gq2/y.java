package gq2;

import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f255451d;

    public y(z zVar) {
        this.f255451d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        z zVar = this.f255451d;
        com.tencent.mm.wallet_core.a.c(zVar.f255454f, new Bundle(), zVar.f255453e);
    }
}
