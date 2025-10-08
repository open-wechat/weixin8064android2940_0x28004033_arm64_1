package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class mx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f102663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f102664f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f102665g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f102666h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f102667i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(yx yxVar, int i16, int i17, int i18, int i19, String str) {
        super(0);
        this.f102662d = yxVar;
        this.f102663e = i16;
        this.f102664f = i17;
        this.f102665g = i18;
        this.f102666h = i19;
        this.f102667i = str;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView;
        or orVar = this.f102662d.f105318m;
        if (orVar != null && (recyclerView = ((gz) orVar).getRecyclerView()) != null) {
            recyclerView.post(new lx(this.f102662d, this.f102663e, this.f102664f, this.f102665g, this.f102666h, this.f102667i));
        }
        return oh5.f0.f319900a;
    }
}
