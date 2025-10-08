package qz0;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class a5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.m1 f340970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b5 f340971e;

    public a5(b5 b5Var, com.tencent.mm.modelsimple.m1 m1Var) {
        this.f340971e = b5Var;
        this.f340970d = m1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f340971e.f340980d.b();
        rg0.j1.d().d(this.f340970d);
    }
}
