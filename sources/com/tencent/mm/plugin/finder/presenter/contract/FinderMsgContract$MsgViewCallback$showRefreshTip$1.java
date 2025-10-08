package com.tencent.mm.plugin.finder.presenter.contract;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.sdk.platformtools.x8;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgContract$MsgViewCallback$showRefreshTip$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f115985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMsgContract.MsgViewCallback f115986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f115987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f115988g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$MsgViewCallback$showRefreshTip$1(String str, FinderMsgContract.MsgViewCallback msgViewCallback, boolean z16, int i16) {
        super(0);
        this.f115985d = str;
        this.f115986e = msgViewCallback;
        this.f115987f = z16;
        this.f115988g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f115985d;
        boolean zK0 = x8.K0(str);
        FinderMsgContract.MsgViewCallback msgViewCallback = this.f115986e;
        if (zK0) {
            TextView textView = msgViewCallback.f115948p;
            if (textView == null) {
                o.o("refreshTip");
                throw null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = msgViewCallback.f115948p;
            if (textView2 == null) {
                o.o("refreshTip");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = msgViewCallback.f115948p;
            if (textView3 == null) {
                o.o("refreshTip");
                throw null;
            }
            textView3.setText(str);
            TextView textView4 = msgViewCallback.f115948p;
            if (textView4 == null) {
                o.o("refreshTip");
                throw null;
            }
            textView4.setClickable(this.f115987f);
            TextView textView5 = msgViewCallback.f115948p;
            if (textView5 == null) {
                o.o("refreshTip");
                throw null;
            }
            textView5.setTextColor(this.f115988g);
        }
        return f0.f319900a;
    }
}
