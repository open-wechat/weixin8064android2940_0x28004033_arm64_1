package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zn extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI40 f104975e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn(OccupyFinderUI40 occupyFinderUI40, Continuation continuation) {
        super(2, continuation);
        this.f104975e = occupyFinderUI40;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zn(this.f104975e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104974d;
        OccupyFinderUI40 occupyFinderUI40 = this.f104975e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f104974d = 1;
            int i17 = OccupyFinderUI40.D;
            obj = occupyFinderUI40.V6(3, new LinkedList(), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            int i18 = OccupyFinderUI40.D;
            View viewW6 = occupyFinderUI40.W6();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewW6, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40$search$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewW6.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewW6, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40$search$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value = ((oh5.n) occupyFinderUI40.f103892u).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40$search$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40$search$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
