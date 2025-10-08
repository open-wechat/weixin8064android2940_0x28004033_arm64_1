package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import di5.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyPresenter$loadDataAndRefresh$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116123d;

    /* renamed from: e */
    public final /* synthetic */ long f116124e;

    /* renamed from: f */
    public final /* synthetic */ int f116125f;

    /* renamed from: g */
    public final /* synthetic */ int f116126g;

    /* renamed from: h */
    public final /* synthetic */ boolean f116127h;

    /* renamed from: i */
    public final /* synthetic */ boolean f116128i;

    /* renamed from: m */
    public final /* synthetic */ boolean f116129m;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$loadDataAndRefresh$1$1 */
    final class AnonymousClass1 extends q implements a {

        /* renamed from: d */
        public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116130d;

        /* renamed from: e */
        public final /* synthetic */ int f116131e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f116132f;

        /* renamed from: g */
        public final /* synthetic */ boolean f116133g;

        /* renamed from: h */
        public final /* synthetic */ boolean f116134h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FinderNotifyContract.NotifyPresenter notifyPresenter, int i16, ArrayList arrayList, boolean z16, boolean z17) {
            super(0);
            this.f116130d = notifyPresenter;
            this.f116131e = i16;
            this.f116132f = arrayList;
            this.f116133g = z16;
            this.f116134h = z17;
        }

        @Override // di5.a
        public Object invoke() throws Resources.NotFoundException {
            FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116130d;
            int i16 = this.f116131e;
            FinderNotifyContract.NotifyViewCallback notifyViewCallbackF = notifyPresenter.f(i16);
            if (notifyViewCallbackF != null) {
                notifyViewCallbackF.o(this.f116132f, this.f116133g, this.f116134h, i16);
            }
            return f0.f319900a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$loadDataAndRefresh$1(FinderNotifyContract.NotifyPresenter notifyPresenter, long j16, int i16, int i17, boolean z16, boolean z17, boolean z18) {
        super(0);
        this.f116123d = notifyPresenter;
        this.f116124e = j16;
        this.f116125f = i16;
        this.f116126g = i17;
        this.f116127h = z16;
        this.f116128i = z17;
        this.f116129m = z18;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f3  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract$NotifyPresenter$loadDataAndRefresh$1.invoke():java.lang.Object");
    }
}
