package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes.dex */
public final class yc implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99309a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f99310b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ od f99311c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f99312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99313e;

    public yc(c75.s0 s0Var, TextView textView, od odVar, View view, BaseFinderFeed baseFinderFeed) {
        this.f99309a = s0Var;
        this.f99310b = textView;
        this.f99311c = odVar;
        this.f99312d = view;
        this.f99313e = baseFinderFeed;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new xc((Bitmap) obj, this.f99309a, this.f99310b, this.f99311c, this.f99312d, this.f99313e));
    }
}
