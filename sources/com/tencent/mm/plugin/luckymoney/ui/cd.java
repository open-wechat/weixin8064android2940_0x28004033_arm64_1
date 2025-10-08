package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes10.dex */
public final class cd extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f138141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final RelativeLayout B3() {
        return (RelativeLayout) findViewById(R.id.tfp);
    }

    public final TextView C3() {
        return (TextView) findViewById(R.id.j1a);
    }

    public final TextView D3() {
        return (TextView) findViewById(R.id.j1b);
    }
}
