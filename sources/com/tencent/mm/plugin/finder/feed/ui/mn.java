package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class mn extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104548e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn(OccupyFinderUI39 occupyFinderUI39, Continuation continuation) {
        super(2, continuation);
        this.f104548e = occupyFinderUI39;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mn(this.f104548e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104547d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f104547d = 1;
            int i17 = OccupyFinderUI39.f103882z;
            if (this.f104548e.U6(3, new LinkedList(), this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
