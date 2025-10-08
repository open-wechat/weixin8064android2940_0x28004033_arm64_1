package wd1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f390723d;

    public p0(c1 c1Var) {
        this.f390723d = c1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "user cancel evaluate dialog", null);
        this.f390723d.f390611b = false;
    }
}
