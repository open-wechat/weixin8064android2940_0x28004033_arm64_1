package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class oa extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f151872d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f151873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f151872d = (TextView) itemView.findViewById(R.id.f43115mp3);
        this.f151873e = (WeImageView) itemView.findViewById(R.id.f43116mp4);
    }
}
