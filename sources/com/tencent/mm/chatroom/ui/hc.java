package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;

/* loaded from: classes4.dex */
public class hc extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f61281d;

    /* renamed from: e, reason: collision with root package name */
    public final CdnImageView f61282e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f61283f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f61284g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f61285h;

    public hc(View view) {
        super(view);
        this.f61281d = view;
        this.f61282e = (CdnImageView) view.findViewById(R.id.bgs);
        this.f61283f = (TextView) view.findViewById(R.id.bhc);
        this.f61284g = (TextView) view.findViewById(R.id.f40311bh4);
        this.f61285h = (TextView) view.findViewById(R.id.bh6);
    }
}
