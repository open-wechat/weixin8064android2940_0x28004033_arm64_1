package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import di5.p;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.f;
import vh5.l;
import wq4.c31;
import wq4.x94;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0004\b\b\u0010\t"}, d2 = {"Lwq4/c31;", "<anonymous parameter 0>", "Ljava/util/LinkedList;", "Lgl/dd;", "newMenList", "Lwq4/x94;", "lastReadInfo", "Loh5/f0;", "invoke", "(Lwq4/c31;Ljava/util/LinkedList;Lwq4/x94;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyPresenter$doScene$1 extends q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ x0 f116100d;

    /* renamed from: e */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116101e;

    /* renamed from: f */
    public final /* synthetic */ int f116102f;

    /* renamed from: g */
    public final /* synthetic */ int f116103g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$doScene$1$1", f = "FinderNotifyContract.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$doScene$1$1 */
    final class AnonymousClass1 extends l implements p {

        /* renamed from: d */
        public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116104d;

        /* renamed from: e */
        public final /* synthetic */ int f116105e;

        /* renamed from: f */
        public final /* synthetic */ int f116106f;

        /* renamed from: g */
        public final /* synthetic */ LinkedList f116107g;

        /* renamed from: h */
        public final /* synthetic */ x94 f116108h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FinderNotifyContract.NotifyPresenter notifyPresenter, int i16, int i17, LinkedList linkedList, x94 x94Var, Continuation continuation) {
            super(2, continuation);
            this.f116104d = notifyPresenter;
            this.f116105e = i16;
            this.f116106f = i17;
            this.f116107g = linkedList;
            this.f116108h = x94Var;
        }

        @Override // vh5.a
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.f116104d, this.f116105e, this.f116106f, this.f116107g, this.f116108h, continuation);
        }

        @Override // di5.p
        public Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        }

        /* JADX WARN: Removed duplicated region for block: B:137:0x00ac  */
        @Override // vh5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 444
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$doScene$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$doScene$1(x0 x0Var, FinderNotifyContract.NotifyPresenter notifyPresenter, int i16, int i17) {
        super(3);
        this.f116100d = x0Var;
        this.f116101e = notifyPresenter;
        this.f116102f = i16;
        this.f116103g = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        LinkedList newMenList = (LinkedList) obj2;
        x94 x94Var = (x94) obj3;
        o.g((c31) obj, "<anonymous parameter 0>");
        o.g(newMenList, "newMenList");
        x0 x0Var = this.f116100d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new AnonymousClass1(this.f116101e, this.f116102f, this.f116103g, newMenList, x94Var, null), 3, null);
        }
        return f0.f319900a;
    }
}
