package p64;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class a implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f325295d;

    public a(com.tencent.mm.modelbase.n1 n1Var) {
        this.f325295d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.TextStatus.HistoryItemLoader", "cancel loadHistoryFeed", null);
        rg0.j1.d().d(this.f325295d);
    }
}
