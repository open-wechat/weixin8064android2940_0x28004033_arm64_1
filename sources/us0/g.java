package us0;

import android.content.Intent;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f375289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f375290e;

    public g(k kVar, boolean z16) {
        this.f375289d = kVar;
        this.f375290e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f375289d;
        if (kVar.f375304p) {
            Intent intent = new Intent();
            intent.putExtra("sns_update_preview_video_del", this.f375290e);
            kVar.getActivity().setResult(-1, intent);
        }
        kVar.getActivity().finish();
        kVar.getActivity().overridePendingTransition(0, 0);
    }
}
