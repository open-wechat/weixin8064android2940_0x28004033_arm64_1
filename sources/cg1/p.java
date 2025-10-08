package cg1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f23624d;

    public p(u uVar) {
        this.f23624d = uVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveQRCodeUI", "CLIENT_NOT_SUPPORT_SELECT_TIME, user click move all.", null);
        this.f23624d.f23631d.f87012i = false;
        bg1.d.i().k().f(true);
    }
}
