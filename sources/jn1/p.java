package jn1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;

/* loaded from: classes3.dex */
public final class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastActivity f281403d;

    public p(ScreenCastActivity screenCastActivity) {
        this.f281403d = screenCastActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f281403d.finish();
    }
}
