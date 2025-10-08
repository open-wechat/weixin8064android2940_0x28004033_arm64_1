package com.tencent.mm.plugin.finder.view;

import android.widget.FrameLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f124018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f124020f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderCommentEditText f124021g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CharSequence f124022h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(FinderCommentFooter finderCommentFooter, FrameLayout frameLayout, FinderCommentEditText finderCommentEditText, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.f124019e = finderCommentFooter;
        this.f124020f = frameLayout;
        this.f124021g = finderCommentEditText;
        this.f124022h = charSequence;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d5(this.f124019e, this.f124020f, this.f124021g, this.f124022h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124018d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f124018d = 1;
            int i17 = FinderCommentFooter.G1;
            this.f124019e.getClass();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new q5(this.f124021g, this.f124022h, this.f124020f, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
