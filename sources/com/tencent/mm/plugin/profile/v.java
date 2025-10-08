package com.tencent.mm.plugin.profile;

import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class v implements gr.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMActivity f145496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f145497b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f145498c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f145499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f145500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f145501f;

    public v(l lVar, MMActivity mMActivity, d3 d3Var, int i16, boolean z16, String str) {
        this.f145501f = lVar;
        this.f145496a = mMActivity;
        this.f145497b = d3Var;
        this.f145498c = i16;
        this.f145499d = z16;
        this.f145500e = str;
    }

    @Override // gr.i
    public void a() {
        this.f145501f.f(this.f145496a, this.f145497b, this.f145498c, this.f145499d, this.f145500e);
    }
}
