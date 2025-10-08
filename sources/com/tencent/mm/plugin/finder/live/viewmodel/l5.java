package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes.dex */
public final class l5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f110769d;

    public l5(s5 s5Var) {
        this.f110769d = s5Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Intent intent;
        Intent intent2;
        hu1 hu1Var = (hu1) obj;
        s5 s5Var = this.f110769d;
        if (s5Var.f110945n == null) {
            s5Var.f110945n = s5Var.F3(R.id.foo);
            s5Var.f110946o = (TextView) s5Var.F3(R.id.fop);
            s5.P3(s5Var, (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) s5Var.business(zd2.z0.class)).f444372s).getValue(), null, 2, null);
            MMActivity mMActivityA3 = s5Var.A3();
            if (((mMActivityA3 == null || (intent2 = mMActivityA3.getIntent()) == null) ? 0 : intent2.getIntExtra("KEY_PARAMS_DO_ACTION", 0)) == 4) {
                s5Var.O3(hu1Var);
                MMActivity mMActivityA32 = s5Var.A3();
                if (mMActivityA32 != null && (intent = mMActivityA32.getIntent()) != null) {
                    intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
                }
            }
            View view = s5Var.f110945n;
            if (view != null) {
                s65.a1.h(view, new j5(s5Var));
            }
        } else {
            s5.P3(s5Var, null, hu1Var, 1, null);
        }
        MMActivity mMActivityA33 = s5Var.A3();
        if (mMActivityA33 != null && hu1Var != null) {
            if (md2.k4.f304092a.n2(hu1Var)) {
                ((h4) d05.z.f207384a.a(mMActivityA33).a(h4.class)).B3(true);
            } else {
                ((h4) d05.z.f207384a.a(mMActivityA33).a(h4.class)).B3(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
