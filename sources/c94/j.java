package c94;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingADErrorCode;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f21062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f21063e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f21064f;

    public j(di5.l lVar, c0 c0Var, h0 h0Var) {
        this.f21062d = lVar;
        this.f21063e = c0Var;
        this.f21064f = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        TingADErrorCode tingADErrorCode = TingADErrorCode.OPEN_FAIL;
        di5.l lVar = this.f21062d;
        c0 c0Var = this.f21063e;
        h0 h0Var = this.f21064f;
        l.c(lVar, c0Var, h0Var, tingADErrorCode);
        l.d(h0Var);
        m2.s("MicroMsg.TingAdHelper", "openAD user cancel", null);
        l.f21068a.a(14, null);
    }
}
