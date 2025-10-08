package ib1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.g9;

/* loaded from: classes8.dex */
public final class n1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g9 f269129d;

    public n1(g9 g9Var) {
        this.f269129d = g9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnClickListener onClickListener = this.f269129d.f182106g;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
    }
}
