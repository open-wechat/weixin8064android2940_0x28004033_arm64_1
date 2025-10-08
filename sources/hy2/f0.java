package hy2;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class f0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f265640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f265641e;

    public f0(d0 d0Var, Context context) {
        this.f265641e = d0Var;
        this.f265640d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f265640d.getSharedPreferences("tinker_patch_share_config", 4).edit().putString("tinker_before_install", this.f265641e.f265627d.f133944m).apply();
    }
}
