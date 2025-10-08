package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import wq4.po0;

/* loaded from: classes6.dex */
public final class i7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f96770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f96771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f96772f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ po0 f96773g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f96774h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f96775i;

    public i7(MMActivity mMActivity, int i16, long j16, po0 po0Var, String str, int i17) {
        this.f96770d = mMActivity;
        this.f96771e = i16;
        this.f96772f = j16;
        this.f96773g = po0Var;
        this.f96774h = str;
        this.f96775i = i17;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        MMActivity activity = this.f96770d;
        if (i17 == -1) {
            tw4.e1.S(activity, activity.getString(R.string.f46532yi));
        }
        if (this.f96771e == 7) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            boolean z16 = i17 == -1;
            long j16 = this.f96772f;
            po0 po0Var = this.f96773g;
            String string = po0Var != null ? po0Var.getString(0) : null;
            kotlin.jvm.internal.o.g(activity, "activity");
            f3Var.Nc(2, z16, "", j16, string, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
            return;
        }
        fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
        boolean z17 = i17 == -1;
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str = this.f96774h;
        if (str == null) {
            str = "";
        }
        f3Var2.Cd(2, z17, str, this.f96771e, this.f96772f, "", this.f96775i);
    }
}
