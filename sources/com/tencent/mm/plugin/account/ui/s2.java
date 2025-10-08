package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class s2 extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.owo);
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.f45241dp4, (ViewGroup) null);
            oj.p0(((TextView) viewInflate.findViewById(R.id.gzf)).getPaint());
            frameLayout.addView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R.id.bzi);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new r2(this));
            }
        }
    }
}
