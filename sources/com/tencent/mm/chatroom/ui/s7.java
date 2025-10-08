package com.tencent.mm.chatroom.ui;

import android.app.Activity;
import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class s7 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ boolean f61516d;

    /* renamed from: e */
    public final /* synthetic */ ProgressDialog f61517e;

    /* renamed from: f */
    public final /* synthetic */ Activity f61518f;

    /* renamed from: g */
    public final /* synthetic */ t7 f61519g;

    public s7(boolean z16, ProgressDialog progressDialog, Activity activity, t7 t7Var) {
        this.f61516d = z16;
        this.f61517e = progressDialog;
        this.f61518f = activity;
        this.f61519g = t7Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16;
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g.CTRL_INDEX, this);
        if (!this.f61516d) {
            this.f61517e.cancel();
        }
        this.f61518f.getString(R.string.i75);
        km.e0 e0Var = (km.e0) n1Var;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(e0Var.f291362f);
            if (e2VarG0 == null) {
                e2VarG0 = new com.tencent.mm.storage.e2();
            }
            e2VarG0.d1(nt0.w1.s(), e0Var.f291363g);
            nt0.s1.L(e2VarG0);
            z16 = true;
        } else {
            z16 = false;
        }
        t7 t7Var = this.f61519g;
        if (t7Var != null) {
            int i18 = e0Var.f291364h;
            RoomAlphaProcessUI roomAlphaProcessUI = (RoomAlphaProcessUI) t7Var;
            if (z16) {
                tw4.e1.U(roomAlphaProcessUI, roomAlphaProcessUI.getString(R.string.i76), 0, null);
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new z5(roomAlphaProcessUI, z16, i18), 200L);
            } else {
                tw4.e1.s(roomAlphaProcessUI, roomAlphaProcessUI.getString(R.string.i75), "", null);
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new a6(roomAlphaProcessUI, z16), 200L);
            }
        }
    }
}
