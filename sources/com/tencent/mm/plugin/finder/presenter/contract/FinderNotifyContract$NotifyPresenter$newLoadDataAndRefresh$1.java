package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.content.res.Resources;
import android.os.SystemClock;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyPresenter$newLoadDataAndRefresh$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f116141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f116142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f116143g;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$newLoadDataAndRefresh$1$1, reason: invalid class name */
    final class AnonymousClass1 extends q implements a {

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116144d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f116145e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ArrayList f116146f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f116147g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FinderNotifyContract.NotifyPresenter notifyPresenter, int i16, ArrayList arrayList, boolean z16) {
            super(0);
            this.f116144d = notifyPresenter;
            this.f116145e = i16;
            this.f116146f = arrayList;
            this.f116147g = z16;
        }

        @Override // di5.a
        public Object invoke() throws Resources.NotFoundException {
            FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116144d;
            int i16 = this.f116145e;
            FinderNotifyContract.NotifyViewCallback notifyViewCallbackF = notifyPresenter.f(i16);
            if (notifyViewCallbackF != null) {
                notifyViewCallbackF.o(this.f116146f, this.f116147g, false, i16);
            }
            return f0.f319900a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$newLoadDataAndRefresh$1(FinderNotifyContract.NotifyPresenter notifyPresenter, ArrayList arrayList, int i16, boolean z16) {
        super(0);
        this.f116140d = notifyPresenter;
        this.f116141e = arrayList;
        this.f116142f = i16;
        this.f116143g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116140d;
        String str = notifyPresenter.f116086g;
        StringBuilder sb6 = new StringBuilder("tobe mergeData from db data from DB:");
        ArrayList arrayList = this.f116141e;
        sb6.append(arrayList.size());
        m2.j(str, sb6.toString(), null);
        long jUptimeMillis = SystemClock.uptimeMillis();
        FinderNotifyContract finderNotifyContract = FinderNotifyContract.f116081a;
        int i16 = this.f116142f;
        long jA = jUptimeMillis - finderNotifyContract.a(i16);
        a20 a20Var = a20.f118939a;
        v.T(jA >= ((Number) a20Var.a1().p()).longValue() ? 0L : ((Number) a20Var.a1().p()).longValue() - jA, new AnonymousClass1(notifyPresenter, i16, arrayList, this.f116143g));
        return f0.f319900a;
    }
}
