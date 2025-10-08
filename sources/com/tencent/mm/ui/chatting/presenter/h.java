package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f189916i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f189917m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f189918n;

    public h(i iVar, View view) {
        super(view);
        this.f189916i = (ImageView) view.findViewById(R.id.dum);
        ImageView imageView = (ImageView) view.findViewById(R.id.dur);
        this.f189917m = imageView;
        this.f189918n = (TextView) view.findViewById(R.id.f40899du0);
        ((TextView) view.findViewById(R.id.dvy)).setVisibility(8);
        imageView.setVisibility(8);
    }
}
