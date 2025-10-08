package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes4.dex */
public final class r7 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final RelativeLayout f151962d;

    /* renamed from: e */
    public final MMNeat7extView f151963e;

    /* renamed from: f */
    public final TextView f151964f;

    /* renamed from: g */
    public final NeatTextView f151965g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f151962d = (RelativeLayout) itemView.findViewById(R.id.mp1);
        this.f151963e = (MMNeat7extView) itemView.findViewById(R.id.mp2);
        this.f151964f = (TextView) itemView.findViewById(R.id.mp5);
        this.f151965g = (NeatTextView) itemView.findViewById(R.id.mp3);
    }
}
