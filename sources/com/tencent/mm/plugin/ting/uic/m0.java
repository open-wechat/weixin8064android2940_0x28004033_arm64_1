package com.tencent.mm.plugin.ting.uic;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import f74.v4;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class m0 extends h93.h {

    /* renamed from: d */
    public static final k0 f164817d = new k0(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(animateData, "animateData");
        if (a3.q()) {
            v4.g("onMultiTaskItemClick main process", "TingMultiTaskRegisterUIC");
            k0.a(f164817d, info, getActivity());
        } else {
            Bundle bundle = new Bundle();
            bundle.putParcelable("tingTaskInfo", info);
            com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, l0.class);
        }
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 23 || i16 == 24;
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // h93.b
    public boolean e6(MultiTaskInfo info, MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(info, "info");
        return false;
    }
}
