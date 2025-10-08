package y31;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.bb;

/* loaded from: classes4.dex */
public class w0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bb f429058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f429059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f429060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f429061g;

    public w0(y0 y0Var, bb bbVar, p5 p5Var, int i16) {
        this.f429061g = y0Var;
        this.f429058d = bbVar;
        this.f429059e = p5Var;
        this.f429060f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "do accept the auto fill data protocol", null);
        bb bbVar = this.f429058d;
        bbVar.f395410f = true;
        y0 y0Var = this.f429061g;
        String strO = y0Var.o("ok");
        p5 p5Var = this.f429059e;
        p5Var.a(this.f429060f, strO);
        y0.C(y0Var, p5Var, bbVar);
    }
}
