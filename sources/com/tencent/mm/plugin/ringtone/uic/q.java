package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.u7;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f149125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f149126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f149127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f149128g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r3 r3Var, boolean z16, v vVar, Intent intent) {
        super(0);
        this.f149125d = r3Var;
        this.f149126e = z16;
        this.f149127f = vVar;
        this.f149128g = intent;
    }

    @Override // di5.a
    public Object invoke() {
        this.f149125d.hide();
        boolean z16 = this.f149126e;
        v vVar = this.f149127f;
        if (z16) {
            u7.h(vVar.getActivity(), vVar.getActivity().getResources().getString(R.string.i2p));
        } else {
            u7.g(vVar.getActivity(), vVar.getActivity().getResources().getString(R.string.i2o));
        }
        vVar.getActivity().setResult(6, this.f149128g);
        vVar.getActivity().finish();
        return oh5.f0.f319900a;
    }
}
