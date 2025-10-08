package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ja extends androidx.recyclerview.widget.h3 {

    /* renamed from: n, reason: collision with root package name */
    public static final wu0.g f187594n;

    /* renamed from: d, reason: collision with root package name */
    public final View f187595d;

    /* renamed from: e, reason: collision with root package name */
    public final RelativeLayout f187596e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f187597f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f187598g;

    /* renamed from: h, reason: collision with root package name */
    public final RelativeLayout f187599h;

    /* renamed from: i, reason: collision with root package name */
    public final RelativeLayout f187600i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f187601m;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_brand_app_default_icon_for_tail;
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417299t = true;
        fVar.f417281b = true;
        fVar.f417280a = true;
        f187594n = fVar.a();
    }

    public ja(View view) {
        super(view);
        this.f187595d = view;
        this.f187596e = (RelativeLayout) view.findViewById(R.id.oe9);
        this.f187597f = (ImageView) view.findViewById(R.id.oec);
        this.f187598g = (TextView) view.findViewById(R.id.oem);
        this.f187599h = (RelativeLayout) view.findViewById(R.id.oea);
        this.f187600i = (RelativeLayout) view.findViewById(R.id.oeh);
        this.f187601m = (TextView) view.findViewById(R.id.oej);
    }
}
