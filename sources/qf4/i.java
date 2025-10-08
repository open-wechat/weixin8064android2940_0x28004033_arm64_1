package qf4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f336528d;

    /* renamed from: e */
    public final /* synthetic */ q f336529e;

    public i(q qVar, int i16) {
        this.f336529e = qVar;
        this.f336528d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r1.t0(1, 1, x8.i1(), this.f336528d);
        this.f336529e.c(1, -1, "cancel", false);
    }
}
