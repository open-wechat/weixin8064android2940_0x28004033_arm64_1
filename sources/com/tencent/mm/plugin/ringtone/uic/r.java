package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f149133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f149134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f149135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z16, v vVar, Intent intent) {
        super(0);
        this.f149133d = z16;
        this.f149134e = vVar;
        this.f149135f = intent;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f149133d;
        v vVar = this.f149134e;
        if (z16) {
            u7.h(vVar.getActivity(), vVar.getActivity().getResources().getString(R.string.i2p));
        } else {
            u7.g(vVar.getActivity(), vVar.getActivity().getResources().getString(R.string.i2o));
        }
        vVar.getActivity().setResult(6, this.f149135f);
        vVar.getActivity().finish();
        return oh5.f0.f319900a;
    }
}
