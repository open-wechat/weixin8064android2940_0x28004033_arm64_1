package com.tencent.mm.plugin.finder.assist;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.List;
import wq4.vg0;

/* loaded from: classes4.dex */
public final class g7 implements p53.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f96702b;

    public g7(AppCompatActivity appCompatActivity, kotlin.jvm.internal.h0 h0Var) {
        this.f96701a = appCompatActivity;
        this.f96702b = h0Var;
    }

    @Override // p53.w0
    public final void a(int i16, int i17, List list, byte[] bArr) {
        vg0 vg0Var;
        AppCompatActivity appCompatActivity = this.f96701a;
        if (i16 == 0 && i17 == 0) {
            boolean z16 = false;
            if (list != null && (vg0Var = (vg0) ph5.n0.X(list)) != null && vg0Var.f412495e == 0) {
                z16 = true;
            }
            if (!z16) {
                tw4.u7.g(appCompatActivity, appCompatActivity.getString(R.string.cwy));
            }
        } else {
            tw4.u7.g(appCompatActivity, appCompatActivity.getString(R.string.cwy));
        }
        ((qp2.f) this.f96702b.f292782d).b();
    }
}
