package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import di5.l;
import di5.p;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/modelbase/f;", "Lwq4/c31;", "cgiBack", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/modelbase/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgPresenter$doScene$2 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgPresenter f115921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f115922e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$doScene$2$1", f = "FinderMsgContract.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$doScene$2$1, reason: invalid class name */
    final class AnonymousClass1 extends vh5.l implements p {

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FinderMsgContract.MsgPresenter f115923d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FinderMsgContract.MsgPresenter msgPresenter, Continuation continuation) {
            super(2, continuation);
            this.f115923d = msgPresenter;
        }

        @Override // vh5.a
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.f115923d, continuation);
        }

        @Override // di5.p
        public Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((x0) obj, (Continuation) obj2);
            f0 f0Var = f0.f319900a;
            anonymousClass1.invokeSuspend(f0Var);
            return f0Var;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f373049d;
            ResultKt.throwOnFailure(obj);
            FinderMsgContract.MsgPresenter msgPresenter = this.f115923d;
            final FinderMsgContract.MsgViewCallback msgViewCallback = msgPresenter.f115909h;
            if (msgViewCallback != null) {
                final boolean zIsEmpty = msgPresenter.f115910i.isEmpty();
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$MsgPresenter$doScene$2$1$1$runnable$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z16 = zIsEmpty;
                        FinderMsgContract.MsgViewCallback msgViewCallback2 = msgViewCallback;
                        if (z16) {
                            v.V(new FinderMsgContract$MsgViewCallback$showRefreshTip$1(msgViewCallback2.getResources().getString(R.string.f47782el4), msgViewCallback2, true, msgViewCallback2.getResources().getColor(R.color.BW_0_Alpha_0_9)));
                        }
                        RefreshLoadMoreLayout refreshLoadMoreLayout = msgViewCallback2.f115945m;
                        if (refreshLoadMoreLayout != null) {
                            refreshLoadMoreLayout.P(0);
                        } else {
                            o.o("rlLayout");
                            throw null;
                        }
                    }
                };
                long jUptimeMillis = SystemClock.uptimeMillis();
                FinderMsgContract.f115902a.getClass();
                long j16 = jUptimeMillis - FinderMsgContract.f115903b;
                a20 a20Var = a20.f118939a;
                if (j16 >= ((Number) a20Var.a1().p()).longValue()) {
                    runnable.run();
                } else {
                    long jLongValue = ((Number) a20Var.a1().p()).longValue() - j16;
                    Pattern pattern = v.f3296a;
                    x3.i(runnable, jLongValue);
                }
            }
            return f0.f319900a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgPresenter$doScene$2(FinderMsgContract.MsgPresenter msgPresenter, x0 x0Var) {
        super(1);
        this.f115921d = msgPresenter;
        this.f115922e = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderMsgContract.MsgPresenter msgPresenter = this.f115921d;
        String str = msgPresenter.f115908g;
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errCode ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" errMsg ");
        sb6.append(fVar != null ? fVar.f66522c : null);
        sb6.append(" requestScene ");
        sb6.append(msgPresenter.f115906e);
        m2.j(str, sb6.toString(), null);
        x0 x0Var = this.f115922e;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new AnonymousClass1(msgPresenter, null), 3, null);
        }
        return f0.f319900a;
    }
}
