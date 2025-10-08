package com.tencent.mm.plugin.finder.presenter.contract;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.sdk.platformtools.x8;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyViewCallback$showRefreshTip$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f116324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f116326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f116327g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyViewCallback$showRefreshTip$1(String str, FinderNotifyContractNew.NotifyViewCallback notifyViewCallback, boolean z16, int i16) {
        super(0);
        this.f116324d = str;
        this.f116325e = notifyViewCallback;
        this.f116326f = z16;
        this.f116327g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f116324d;
        boolean zK0 = x8.K0(str);
        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = this.f116325e;
        if (zK0) {
            TextView textView = notifyViewCallback.f116280o;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = notifyViewCallback.f116280o;
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(str);
                textView2.setClickable(this.f116326f);
                textView2.setTextColor(this.f116327g);
            }
        }
        return f0.f319900a;
    }
}
