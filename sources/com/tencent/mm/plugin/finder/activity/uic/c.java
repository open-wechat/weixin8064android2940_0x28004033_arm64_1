package com.tencent.mm.plugin.finder.activity.uic;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class c extends b22.k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.k, b22.q
    public void B3(int i16, String str) {
        super.B3(i16, str);
        ImageView imageView = this.f11272g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ViewGroup viewGroup = this.f11274i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
