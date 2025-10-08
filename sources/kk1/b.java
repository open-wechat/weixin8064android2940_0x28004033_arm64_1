package kk1;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;

/* loaded from: classes3.dex */
public final class b implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ BizContactInfoDialogFragment f290829d;

    public b(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        this.f290829d = bizContactInfoDialogFragment;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new a(this.f290829d));
        valueAnimatorOfFloat.start();
    }
}
