package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class rn extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI40 f104703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104704f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn(OccupyFinderUI40 occupyFinderUI40, String str, Continuation continuation) {
        super(2, continuation);
        this.f104703e = occupyFinderUI40;
        this.f104704f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rn(this.f104703e, this.f104704f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((rn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104702d;
        String str = this.f104704f;
        OccupyFinderUI40 occupyFinderUI40 = this.f104703e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            this.f104702d = 1;
            int i17 = OccupyFinderUI40.D;
            obj = occupyFinderUI40.V6(2, linkedList, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            int i18 = OccupyFinderUI40.D;
            occupyFinderUI40.getClass();
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Nc("live_sensitive_word_delete", "view_clk", ph5.b1.d(new oh5.l("sensitive_word", str)));
        }
        return oh5.f0.f319900a;
    }
}
