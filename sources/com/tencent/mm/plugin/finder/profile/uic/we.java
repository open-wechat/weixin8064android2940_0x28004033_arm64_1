package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class we extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ bf f117446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(bf bfVar) {
        super(0);
        this.f117446d = bfVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f117446d.getActivity().findViewById(R.id.g03);
    }
}
