package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class y2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: n, reason: collision with root package name */
    public static final wu0.g f61626n;

    /* renamed from: d, reason: collision with root package name */
    public final View f61627d;

    /* renamed from: e, reason: collision with root package name */
    public final RelativeLayout f61628e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f61629f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f61630g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f61631h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f61632i;

    /* renamed from: m, reason: collision with root package name */
    public final RelativeLayout f61633m;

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
        f61626n = fVar.a();
    }

    public y2(View view) {
        super(view);
        this.f61627d = view;
        this.f61628e = (RelativeLayout) view.findViewById(R.id.oew);
        this.f61629f = (ImageView) view.findViewById(R.id.oep);
        this.f61630g = (ImageView) view.findViewById(R.id.oes);
        this.f61631h = (ImageView) view.findViewById(R.id.a0z);
        this.f61632i = (TextView) view.findViewById(R.id.oey);
        this.f61633m = (RelativeLayout) view.findViewById(R.id.oeu);
    }
}
