package jn1;

import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastActivity f281404d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ScreenCastActivity screenCastActivity) {
        super(1);
        this.f281404d = screenCastActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws ClassNotFoundException {
        gn1.c it = (gn1.c) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = ScreenCastActivity.f90106r;
        ScreenCastActivity screenCastActivity = this.f281404d;
        screenCastActivity.getClass();
        switch (it.ordinal()) {
            case 0:
                m2.j("MicroMsg.ScreenCastActivity", "trans to pc disconnect", null);
                screenCastActivity.O6(3);
                break;
            case 1:
                screenCastActivity.O6(1);
                break;
            case 2:
                m2.j("MicroMsg.ScreenCastActivity", "trans to pc CONNECTED", null);
                if (wm1.n.f393561e == null) {
                    wm1.n.f393561e = new cn1.o();
                }
                cn1.o oVar = wm1.n.f393561e;
                if ((oVar == null || oVar.f25411k) ? false : true) {
                    if (oVar == null) {
                        wm1.n.f393561e = new cn1.o();
                    }
                    cn1.o oVar2 = wm1.n.f393561e;
                    if (oVar2 != null) {
                        oVar2.f25411k = true;
                    }
                    Object systemService = screenCastActivity.getSystemService("media_projection");
                    kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                    Intent intentCreateScreenCaptureIntent = ((MediaProjectionManager) systemService).createScreenCaptureIntent();
                    kotlin.jvm.internal.o.f(intentCreateScreenCaptureIntent, "createScreenCaptureIntent(...)");
                    screenCastActivity.startActivityForResult(intentCreateScreenCaptureIntent, screenCastActivity.f90113n);
                    screenCastActivity.O6(4);
                    break;
                }
                break;
            case 3:
                m2.j("MicroMsg.ScreenCastActivity", "trans to pc timeout", null);
                screenCastActivity.O6(2);
                break;
            case 4:
                m2.j("MicroMsg.ScreenCastActivity", "trans to pc ERROR", null);
                screenCastActivity.O6(5);
                break;
            case 5:
                m2.j("MicroMsg.ScreenCastActivity", "trans to pc timeout", null);
                screenCastActivity.N6();
                screenCastActivity.O6(7);
                break;
            case 6:
                m2.j("MicroMsg.ScreenCastActivity", "trans to pc service removed", null);
                screenCastActivity.N6();
                screenCastActivity.O6(8);
                break;
        }
        return f0.f319900a;
    }
}
