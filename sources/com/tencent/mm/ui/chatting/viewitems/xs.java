package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.view.FoldableCellLayout;
import com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView;

/* loaded from: classes7.dex */
public final class xs extends zs {

    /* renamed from: k, reason: collision with root package name */
    public TextView f193070k;

    /* renamed from: l, reason: collision with root package name */
    public ServiceNotifyHeaderView f193071l;

    /* renamed from: m, reason: collision with root package name */
    public final at f193072m = new at();

    /* renamed from: n, reason: collision with root package name */
    public final ys f193073n = new ys();

    @Override // com.tencent.mm.ui.chatting.viewitems.zs
    public g0 a(View view) {
        super.a(view);
        this.f193070k = (TextView) view.findViewById(R.id.bqw);
        this.f193071l = (ServiceNotifyHeaderView) view.findViewById(R.id.sko);
        this.f193072m.f190620a = (ViewGroup) view.findViewById(R.id.bkn);
        this.f193073n.f193156a = (FoldableCellLayout) view.findViewById(R.id.f40351bn5);
        this.historyMsgTip = view.findViewById(R.id.bm7);
        return this;
    }
}
