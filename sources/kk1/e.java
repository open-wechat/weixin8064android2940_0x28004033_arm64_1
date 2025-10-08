package kk1;

import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizContactInfoDialogFragment f290832d;

    public e(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        this.f290832d = bizContactInfoDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f290832d.dismissAllowingStateLoss();
    }
}
