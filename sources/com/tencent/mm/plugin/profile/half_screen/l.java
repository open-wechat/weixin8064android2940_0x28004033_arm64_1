package com.tencent.mm.plugin.profile.half_screen;

import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class l extends kotlin.jvm.internal.m implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144725d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f144726e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f144727f;

    /* renamed from: g */
    public final /* synthetic */ List f144728g;

    /* renamed from: h */
    public final /* synthetic */ String f144729h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(kotlin.jvm.internal.h0 h0Var, WeakReference weakReference, di5.l lVar, List list, String str) {
        super(1, kotlin.jvm.internal.n.class, "onCgiEnd", "dealModRemarkImage$onCgiEnd(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/ref/WeakReference;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/modelbase/Cgi$CgiBack;)V", 0);
        this.f144725d = h0Var;
        this.f144726e = weakReference;
        this.f144727f = lVar;
        this.f144728g = list;
        this.f144729h = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t.a(this.f144725d, this.f144726e, this.f144727f, this.f144728g, this.f144729h, (com.tencent.mm.modelbase.f) obj);
        return oh5.f0.f319900a;
    }
}
