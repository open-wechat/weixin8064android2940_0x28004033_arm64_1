package xq0;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;

/* loaded from: classes6.dex */
public final class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordButton f426259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f426260e;

    public c3(RecordButton recordButton, int i16) {
        this.f426259d = recordButton;
        this.f426260e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecordButton recordButton = this.f426259d;
        View view = recordButton.f65416d;
        GradientDrawable gradientDrawable = (GradientDrawable) (view != null ? view.getBackground() : null);
        if (gradientDrawable != null) {
            View view2 = recordButton.f65416d;
            gradientDrawable.setColor(is4.a.d(view2 != null ? view2.getContext() : null, this.f426260e));
        }
    }
}
