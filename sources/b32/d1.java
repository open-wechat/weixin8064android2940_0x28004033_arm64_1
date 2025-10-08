package b32;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f11544d = new d1();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("Finder.FinderSdkShareApi", "dialog cancel", null);
        dialogInterface.dismiss();
    }
}
