package cn1;

import an1.t;
import an1.u;
import android.content.Context;
import android.media.projection.MediaProjection;
import android.os.Build;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f25386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ym1.b f25387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f25388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, ym1.b bVar, Context context) {
        super(0);
        this.f25386d = oVar;
        this.f25387e = bVar;
        this.f25388f = context;
    }

    @Override // di5.a
    public Object invoke() {
        MediaProjection mediaProjection;
        o oVar = this.f25386d;
        Context context = this.f25388f;
        d dVar = new d(oVar, context);
        oVar.getClass();
        ym1.b bVar = this.f25387e;
        bVar.f263317j = false;
        int i16 = bVar.f263312e;
        if (i16 == 0) {
            i16 = 30;
        }
        bVar.f263312e = i16;
        int iSa = bVar.f263311d;
        if (iSa == 0) {
            e0 e0Var = (e0) n0.c(e0.class);
            d0 d0Var = d0.clicfg_finder_screec_cast_pc_video_bitrate;
            bVar.f263311d = ((oy1.e) e0Var).sa(d0Var, 4000) * 1000;
            iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0Var, 4000) * 1000;
        }
        bVar.f263311d = iSa;
        m2.j("MicroMsg.ScreenCastManager", "config is " + bVar, null);
        oVar.f25406f = new t(bVar, dVar);
        e eVar = new e(context, oVar);
        ym1.a aVar = bVar.f437782p;
        ym1.a aVar2 = aVar.f437778a ? aVar : null;
        if (aVar2 != null) {
            if (Build.VERSION.SDK_INT >= 29 && u3.j.a(context, "android.permission.RECORD_AUDIO") == 0 && (mediaProjection = oVar.f25402b) != null) {
                try {
                    oVar.f25407g = new an1.g(mediaProjection, context, aVar, eVar);
                } catch (Exception e16) {
                    m2.e("MicroMsg.ScreenCastManager", "createMediaProjection failed cause " + e16, null);
                }
            }
            if (oVar.f25407g == null) {
                m2.j("MicroMsg.ScreenCastManager", "mScreenCastAudioEncoder still null", null);
                oVar.f25407g = new an1.e(aVar2, eVar);
            }
        }
        u uVar = oVar.f25407g;
        if (uVar != null) {
            uVar.a();
        }
        oVar.f25411k = true;
        return f0.f319900a;
    }
}
