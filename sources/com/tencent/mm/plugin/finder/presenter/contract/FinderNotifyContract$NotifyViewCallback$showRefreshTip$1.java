package com.tencent.mm.plugin.finder.presenter.contract;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.sdk.platformtools.x8;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContract$NotifyViewCallback$showRefreshTip$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ String f116224d;

    /* renamed from: e */
    public final /* synthetic */ FinderNotifyContract.NotifyViewCallback f116225e;

    /* renamed from: f */
    public final /* synthetic */ boolean f116226f;

    /* renamed from: g */
    public final /* synthetic */ int f116227g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyViewCallback$showRefreshTip$1(String str, FinderNotifyContract.NotifyViewCallback notifyViewCallback, boolean z16, int i16) {
        super(0);
        this.f116224d = str;
        this.f116225e = notifyViewCallback;
        this.f116226f = z16;
        this.f116227g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f116224d;
        boolean zK0 = x8.K0(str);
        FinderNotifyContract.NotifyViewCallback notifyViewCallback = this.f116225e;
        if (zK0) {
            TextView textView = notifyViewCallback.f116168q;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = notifyViewCallback.f116168q;
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(str);
                textView2.setClickable(this.f116226f);
                textView2.setTextColor(this.f116227g);
            }
        }
        return f0.f319900a;
    }
}
