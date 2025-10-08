package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import di5.l;
import di5.p;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/modelbase/f;", "Lwq4/c31;", "cgiBack", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/modelbase/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyPresenter$doScene$2 extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116109d;

    /* renamed from: e */
    public final /* synthetic */ int f116110e;

    /* renamed from: f */
    public final /* synthetic */ x0 f116111f;

    /* renamed from: g */
    public final /* synthetic */ int f116112g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$doScene$2$1", f = "FinderNotifyContract.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$doScene$2$1 */
    final class AnonymousClass1 extends vh5.l implements p {

        /* renamed from: d */
        public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116113d;

        /* renamed from: e */
        public final /* synthetic */ int f116114e;

        /* renamed from: f */
        public final /* synthetic */ int f116115f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FinderNotifyContract.NotifyPresenter notifyPresenter, int i16, int i17, Continuation continuation) {
            super(2, continuation);
            this.f116113d = notifyPresenter;
            this.f116114e = i16;
            this.f116115f = i17;
        }

        @Override // vh5.a
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.f116113d, this.f116114e, this.f116115f, continuation);
        }

        @Override // di5.p
        public Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            final int i16;
            a aVar = a.f373049d;
            ResultKt.throwOnFailure(obj);
            int i17 = this.f116114e;
            final FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116113d;
            if (i17 != 1) {
                int[] iArr = notifyPresenter.f116084e;
                int length = iArr.length;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (i19 >= length) {
                        i16 = -1;
                        break;
                    }
                    int i26 = i18 + 1;
                    if (i17 == iArr[i19]) {
                        i16 = i18;
                        break;
                    }
                    i19++;
                    i18 = i26;
                }
            } else {
                notifyPresenter.getClass();
                i16 = this.f116115f;
            }
            f0 f0Var = f0.f319900a;
            String str = notifyPresenter.f116086g;
            if (i16 < 0) {
                m2.s(str, "not my scene or type, ignore", null);
                return f0Var;
            }
            final FinderNotifyContract.NotifyViewCallback notifyViewCallbackF = notifyPresenter.f(i16);
            if (notifyViewCallbackF != null) {
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$refreshEmpty$runnable$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (notifyPresenter.e(i16).isEmpty()) {
                            FinderNotifyContract.NotifyViewCallback notifyViewCallback = notifyViewCallbackF;
                            v.V(new FinderNotifyContract$NotifyViewCallback$showRefreshTip$1(notifyViewCallback.getResources().getString(R.string.el4), notifyViewCallback, true, notifyViewCallback.getResources().getColor(R.color.BW_0_Alpha_0_9)));
                        }
                    }
                };
                long jUptimeMillis = SystemClock.uptimeMillis() - FinderNotifyContract.f116081a.a(i16);
                a20 a20Var = a20.f118939a;
                if (jUptimeMillis >= ((Number) a20Var.a1().p()).longValue()) {
                    runnable.run();
                } else {
                    long jLongValue = ((Number) a20Var.a1().p()).longValue() - jUptimeMillis;
                    Pattern pattern = v.f3296a;
                    x3.i(runnable, jLongValue);
                }
            } else {
                m2.s(str, "viewCallback is null, index:" + i16 + " viewCallbacks.size:" + notifyPresenter.f116091o.size(), null);
            }
            return f0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$doScene$2(FinderNotifyContract.NotifyPresenter notifyPresenter, int i16, x0 x0Var, int i17) {
        super(1);
        this.f116109d = notifyPresenter;
        this.f116110e = i16;
        this.f116111f = x0Var;
        this.f116112g = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116109d;
        String str = notifyPresenter.f116086g;
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errCode ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" errMsg ");
        sb6.append(fVar != null ? fVar.f66522c : null);
        sb6.append(" requestScene ");
        int i16 = this.f116110e;
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        x0 x0Var = this.f116111f;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new AnonymousClass1(notifyPresenter, i16, this.f116112g, null), 3, null);
        }
        return f0.f319900a;
    }
}
