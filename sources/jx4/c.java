package jx4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import ej.l;
import java.util.HashMap;
import lq1.v;
import oh5.n;
import ph5.c1;

/* loaded from: classes6.dex */
public final class c implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f284583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f284584b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d3 f284585c;

    public c(j jVar, di5.a aVar, d3 d3Var) {
        this.f284583a = jVar;
        this.f284584b = aVar;
        this.f284585c = d3Var;
    }

    @Override // ej.l
    public void onJumpAppCancel() {
        j jVar = this.f284583a;
        if (jVar != null) {
            jVar.c(false);
        }
        StringBuilder sb6 = new StringBuilder("onJumpAppCancel, talker: ");
        d3 d3Var = this.f284585c;
        sb6.append(d3Var != null ? d3Var.h1() : null);
        m2.j("MicroMsg.ForwardBottomSheetHelper", sb6.toString(), null);
    }

    @Override // ej.l
    public void onJumpAppCheckExpose() {
        j jVar = this.f284583a;
        if (jVar != null) {
            HashMap mapH = c1.h(new oh5.l("selected_how_many_msgs_to_forward", Integer.valueOf(jVar.f284613d.size())), new oh5.l("selected_msg_list", (String) ((n) jVar.f284616g).getValue()));
            mapH.putAll(jVar.a());
            ((kq1.a) ((v) n0.c(v.class))).yc("app_jump_yuanbao_popup", "view_exp", mapH, 35480);
        }
    }

    @Override // ej.l
    public void onJumpAppFail() {
        StringBuilder sb6 = new StringBuilder("onJumpAppFail, talker: ");
        d3 d3Var = this.f284585c;
        sb6.append(d3Var != null ? d3Var.h1() : null);
        m2.j("MicroMsg.ForwardBottomSheetHelper", sb6.toString(), null);
        di5.a aVar = this.f284584b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // ej.l
    public void onJumpAppSuccess() {
        j jVar = this.f284583a;
        if (jVar != null) {
            jVar.c(true);
        }
        di5.a aVar = this.f284584b;
        if (aVar != null) {
            aVar.invoke();
        }
        StringBuilder sb6 = new StringBuilder("onJumpAppSuccess, talker: ");
        d3 d3Var = this.f284585c;
        sb6.append(d3Var != null ? d3Var.h1() : null);
        m2.j("MicroMsg.ForwardBottomSheetHelper", sb6.toString(), null);
    }

    @Override // ej.l
    public void onJumpDownloadPage() {
        j jVar = this.f284583a;
        if (jVar != null) {
            ((kq1.a) ((v) n0.c(v.class))).lc("jump_yuanbao_download_end", jVar.a(), 35480);
        }
        di5.a aVar = this.f284584b;
        if (aVar != null) {
            aVar.invoke();
        }
        StringBuilder sb6 = new StringBuilder("onJumpDownloadPage, talker: ");
        d3 d3Var = this.f284585c;
        sb6.append(d3Var != null ? d3Var.h1() : null);
        m2.j("MicroMsg.ForwardBottomSheetHelper", sb6.toString(), null);
    }
}
