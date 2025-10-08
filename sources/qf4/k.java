package qf4;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336532e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f336533f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f336534g;

    public k(boolean z16, Activity activity, int i16, int i17) {
        this.f336531d = z16;
        this.f336532e = activity;
        this.f336533f = i16;
        this.f336534g = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f336531d) {
            this.f336532e.finish();
        }
        dialogInterface.dismiss();
        int i17 = this.f336533f;
        r1.t0(i17 == 1 ? 8 : i17 == 2 ? 11 : 0, 1, x8.i1(), this.f336534g);
    }
}
