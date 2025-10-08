package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import wq4.iu2;

/* loaded from: classes.dex */
public final class q8 extends UIComponent implements pp2.s7 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f110895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110895d = new p8(this);
    }

    public static final void B3(q8 q8Var, boolean z16) {
        q8Var.getClass();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.g8.b(b32.r.f11603a, z16, 2, null, 4, null);
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        if (((iu2) fVar.d().getCustom(17)) == null) {
            fVar.d().set(17, new iu2());
        }
        iu2 iu2Var = (iu2) fVar.d().getCustom(17);
        if (iu2Var != null) {
            iu2Var.set(1, Boolean.valueOf(z16));
        }
        bVar.B0(fVar, q12.j.f332242x);
    }

    public final void C3() {
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) findViewById(R.id.rbb);
        if (mMSwitchBtn != null) {
            iu2 iu2Var = (iu2) k12.b.f285577e.u1().d().getCustom(17);
            mMSwitchBtn.setCheck(iu2Var != null ? iu2Var.getBoolean(1) : true);
            mMSwitchBtn.setSwitchListener(new m8(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        C3();
    }
}
