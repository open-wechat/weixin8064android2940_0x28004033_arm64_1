package bq4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import lq1.v;
import ph5.c1;

/* loaded from: classes6.dex */
public final class c implements ej.l {

    /* renamed from: a */
    public final /* synthetic */ d f17413a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.otherway.u f17414b;

    public c(d dVar, com.tencent.mm.pluginsdk.ui.otherway.u uVar) {
        this.f17413a = dVar;
        this.f17414b = uVar;
    }

    @Override // ej.l
    public void onJumpAppCancel() {
        y60.g gVar = this.f17413a.f17415e;
        if (gVar != null) {
            gVar.c(false);
        }
        m2.j("MicroMsg.OpenWayControllerAd", "onJumpAppCancel, itemType: " + this.f17414b.h(), null);
    }

    @Override // ej.l
    public void onJumpAppCheckExpose() {
        y60.g gVar = this.f17413a.f17415e;
        if (gVar != null) {
            HashMap mapH = c1.h(new oh5.l("has_install_yuanbao", Integer.valueOf(((Number) ((oh5.n) gVar.f430157h).getValue()).intValue())));
            mapH.putAll(gVar.f430154e);
            Map map = gVar.f430151b;
            if (map != null) {
                mapH.putAll(map);
            }
            ((kq1.a) ((v) n0.c(v.class))).yc("app_jump_yuanbao_popup", "view_exp", mapH, 35480);
        }
    }

    @Override // ej.l
    public void onJumpAppFail() {
        a aVar = this.f17413a.f17410b;
        if (aVar != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
        }
        m2.j("MicroMsg.OpenWayControllerAd", "onJumpAppFail, itemType: " + this.f17414b.h(), null);
    }

    @Override // ej.l
    public void onJumpAppSuccess() {
        d dVar = this.f17413a;
        a aVar = dVar.f17410b;
        if (aVar != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
        }
        y60.g gVar = dVar.f17415e;
        if (gVar != null) {
            gVar.c(true);
        }
        m2.j("MicroMsg.OpenWayControllerAd", "onJumpAppSuccess, itemType: " + this.f17414b.h(), null);
    }

    @Override // ej.l
    public void onJumpDownloadPage() {
        d dVar = this.f17413a;
        y60.g gVar = dVar.f17415e;
        if (gVar != null) {
            ((kq1.a) ((v) n0.c(v.class))).lc("jump_yuanbao_download_end", gVar.f430154e, 35480);
        }
        a aVar = dVar.f17410b;
        if (aVar != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
        }
        m2.j("MicroMsg.OpenWayControllerAd", "onJumpDownloadPage, itemType: " + this.f17414b.h(), null);
    }
}
