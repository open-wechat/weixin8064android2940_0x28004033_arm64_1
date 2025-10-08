package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import wq4.em3;

/* loaded from: classes10.dex */
public final class pk extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public em3 f138688d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f138689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final ImageView B3() {
        ImageView imageView = this.f138689e;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("widgetIv");
        throw null;
    }
}
