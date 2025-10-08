package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class en extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(OccupyFinderUI39 occupyFinderUI39, String str, Continuation continuation) {
        super(2, continuation);
        this.f104239e = occupyFinderUI39;
        this.f104240f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new en(this.f104239e, this.f104240f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((en) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104238d;
        String str = this.f104240f;
        OccupyFinderUI39 occupyFinderUI39 = this.f104239e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            this.f104238d = 1;
            int i17 = OccupyFinderUI39.f103882z;
            obj = occupyFinderUI39.U6(1, linkedList, this);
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
            occupyFinderUI39.W6("live_sensitive_word_add", "view_clk", str);
        }
        return oh5.f0.f319900a;
    }
}
