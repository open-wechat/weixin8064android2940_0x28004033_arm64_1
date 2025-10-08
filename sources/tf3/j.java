package tf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes7.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f364270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f364271e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f364272f;

    public j(a0 a0Var, String str, boolean z16) {
        this.f364272f = a0Var;
        this.f364270d = str;
        this.f364271e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0 g0Var = g0.INSTANCE;
        a0 a0Var = this.f364272f;
        g0Var.c(14553, 2, 3, a0Var.f364244e.h1());
        a0Var.f364249m.show();
        a0Var.f364248i = false;
        a0Var.f(this.f364270d, this.f364271e);
    }
}
