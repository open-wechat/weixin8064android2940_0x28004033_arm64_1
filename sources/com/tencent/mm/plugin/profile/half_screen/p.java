package com.tencent.mm.plugin.profile.half_screen;

import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class p extends kotlin.jvm.internal.m implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f144743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f144744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f144745g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f144746h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(kotlin.jvm.internal.h0 h0Var, WeakReference weakReference, di5.l lVar, List list, String str) {
        super(1, kotlin.jvm.internal.n.class, "onCgiEnd", "dealModRemarkImage$onCgiEnd(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/ref/WeakReference;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/modelbase/Cgi$CgiBack;)V", 0);
        this.f144742d = h0Var;
        this.f144743e = weakReference;
        this.f144744f = lVar;
        this.f144745g = list;
        this.f144746h = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t.a(this.f144742d, this.f144743e, this.f144744f, this.f144745g, this.f144746h, (com.tencent.mm.modelbase.f) obj);
        return oh5.f0.f319900a;
    }
}
