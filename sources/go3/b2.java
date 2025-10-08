package go3;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class b2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f254843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254844e;

    public b2(Context context, String str) {
        this.f254843d = context;
        this.f254844e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Context context = this.f254843d;
        String str = this.f254844e;
        com.tencent.mm.sdk.platformtools.b0.d(context, str, str, null);
    }
}
