package com.tencent.mm.plugin.finder.presenter.contract;

import ah0.v;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.sdk.platformtools.x3;
import di5.a;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyViewCallback$dismissRefreshViewOnError$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyViewCallback f116285d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyViewCallback$dismissRefreshViewOnError$1(FinderNotifyContractNew.NotifyViewCallback notifyViewCallback) {
        super(0);
        this.f116285d = notifyViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        Runnable runnable = this.f116285d.f116276h;
        if (runnable != null) {
            Pattern pattern = v.f3296a;
            x3.l(runnable);
        }
        TextView textView = this.f116285d.f116280o;
        if (textView != null) {
            textView.setVisibility(8);
        }
        return f0.f319900a;
    }
}
