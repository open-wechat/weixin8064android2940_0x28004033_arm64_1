package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;

/* loaded from: classes4.dex */
public class i4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f61291d;

    /* renamed from: e, reason: collision with root package name */
    public final CheckBox f61292e;

    /* renamed from: f, reason: collision with root package name */
    public final CdnImageView f61293f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f61294g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f61295h;

    public i4(View view) {
        super(view);
        this.f61291d = view;
        this.f61292e = (CheckBox) view.findViewById(R.id.mie);
        this.f61293f = (CdnImageView) view.findViewById(R.id.bgs);
        this.f61294g = (TextView) view.findViewById(R.id.f40311bh4);
        this.f61295h = (TextView) view.findViewById(R.id.bh6);
    }
}
