package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164077d;

    public j4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f164077d = textStatusCardFeedsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusCardFeedsActivity textStatusCardFeedsActivity = this.f164077d;
        if (textStatusCardFeedsActivity.f163544f) {
            return;
        }
        textStatusCardFeedsActivity.f163544f = true;
        int intExtra = textStatusCardFeedsActivity.getIntent().getIntExtra("KEY_START_CARD_ANIM_X_OFFSET", -1);
        int intExtra2 = textStatusCardFeedsActivity.getIntent().getIntExtra("KEY_START_CARD_ANIM_Y_OFFSET", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            textStatusCardFeedsActivity.getContentView().postDelayed(new p3(textStatusCardFeedsActivity), 300L);
            return;
        }
        View contentView = textStatusCardFeedsActivity.getContentView();
        if (contentView != null) {
            contentView.setClipToOutline(true);
        }
        contentView.setTranslationX(intExtra);
        contentView.setTranslationY(intExtra2);
        int iH = is4.a.h(textStatusCardFeedsActivity, R.dimen.f36530db);
        int iH2 = is4.a.h(textStatusCardFeedsActivity, R.dimen.f36530db);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(0.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity", "handleEnterAnimInner", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        contentView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity", "handleEnterAnimInner", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ViewPropertyAnimator viewPropertyAnimatorAlpha = contentView.animate().translationX(0.0f).translationY(0.0f).alpha(1.0f);
        viewPropertyAnimatorAlpha.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorAlpha.setDuration(200L);
        viewPropertyAnimatorAlpha.start();
        viewPropertyAnimatorAlpha.setUpdateListener(new r3(contentView, iH2, iH2, iH));
        viewPropertyAnimatorAlpha.setListener(new s3(textStatusCardFeedsActivity));
    }
}
