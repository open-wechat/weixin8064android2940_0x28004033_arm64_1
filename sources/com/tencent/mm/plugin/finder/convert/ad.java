package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes.dex */
public final class ad implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f97366b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ od f97367c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97369e;

    public ad(c75.s0 s0Var, TextView textView, od odVar, View view, BaseFinderFeed baseFinderFeed) {
        this.f97365a = s0Var;
        this.f97366b = textView;
        this.f97367c = odVar;
        this.f97368d = view;
        this.f97369e = baseFinderFeed;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new zc((Bitmap) obj, this.f97365a, this.f97366b, this.f97367c, this.f97368d, this.f97369e));
    }
}
