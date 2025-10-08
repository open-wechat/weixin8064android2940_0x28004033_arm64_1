package p62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class v7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f325177d;

    public v7(kotlinx.coroutines.q2 q2Var) {
        this.f325177d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "REQUEST_CODE_CROP_IMAGE user cancel upload", null);
        kotlinx.coroutines.o2.a(this.f325177d, null, 1, null);
    }
}
