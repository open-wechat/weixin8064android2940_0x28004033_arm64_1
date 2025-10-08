package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gn extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn(OccupyFinderUI39 occupyFinderUI39, String str, Continuation continuation) {
        super(2, continuation);
        this.f104342e = occupyFinderUI39;
        this.f104343f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gn(this.f104342e, this.f104343f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104341d;
        String str = this.f104343f;
        OccupyFinderUI39 occupyFinderUI39 = this.f104342e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            this.f104341d = 1;
            int i17 = OccupyFinderUI39.f103882z;
            obj = occupyFinderUI39.U6(2, linkedList, this);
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
            int i18 = OccupyFinderUI39.f103882z;
            occupyFinderUI39.W6("live_sensitive_word_delete", "view_clk", str);
        }
        return oh5.f0.f319900a;
    }
}
