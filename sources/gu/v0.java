package gu;

import com.tencent.mm.autogen.events.BrandServiceCreationCenterInfoUpdateEvent;

/* loaded from: classes12.dex */
public final class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f256066d;

    public v0(int i16) {
        this.f256066d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ku.h.f294039a.a();
        int i16 = this.f256066d;
        if (i16 == 6) {
            rj1.t tVar = rj1.t.f346510a;
            if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_time_line_img_preload, 1) == 1) || com.tencent.mm.storage.i1.f183474d) {
                return;
            }
            tVar.a().getBoolean("brand_service_need_preload", false);
            return;
        }
        if (i16 == 8) {
            new BrandServiceCreationCenterInfoUpdateEvent().e();
        } else if (i16 == 9) {
            ((g2) ((iu.j) bv4.n0.c(iu.j.class))).getClass();
            k.f255954a.b(r.f256012a.e());
        }
    }
}
