package wd1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f390630d;

    public e(k kVar, f fVar) {
        this.f390630d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.AppBrandAuthorizeDialog", "stev dialog onCancel", null);
        this.f390630d.a(3, null);
    }
}
