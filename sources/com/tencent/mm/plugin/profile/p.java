package com.tencent.mm.plugin.profile;

import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import wq4.kd;
import wq4.oh5;
import wq4.xa3;

/* loaded from: classes7.dex */
public class p implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f144857d;

    public p(l lVar) {
        this.f144857d = lVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        String string;
        oh5 oh5Var;
        n1Var.setHasCallbackToQueue(true);
        vf3.a aVar = (vf3.a) n1Var;
        Uri uri = null;
        l lVar = this.f144857d;
        com.tencent.mm.modelbase.o oVar = aVar.f381387e;
        if (i16 == 0 && i17 == 0) {
            if (aVar.f381388f == null) {
                aVar.f381388f = (xa3) oVar.f66621b.f66604a;
            }
            String str2 = aVar.f381388f.f414159d;
            try {
                uri = Uri.parse(str2);
            } catch (Exception e16) {
                m2.j("MicroMsg.NewContactWidgetNormal", "goToWework() Exception:%s", e16.getMessage());
            }
            lVar.f144801d.startActivityForResult(new Intent("android.intent.action.VIEW", uri), 111);
            m2.j("MicroMsg.NewContactWidgetNormal", "goToWework() success! openurl:%s", str2);
            return;
        }
        m2.j("MicroMsg.NewContactWidgetNormal", "goToWework() fail!", null);
        if (aVar.f381388f == null) {
            aVar.f381388f = (xa3) oVar.f66621b.f66604a;
        }
        kd kdVar = aVar.f381388f.BaseResponse;
        if (kdVar == null || (oh5Var = kdVar.f403045e) == null) {
            string = aVar.f381389g;
        } else {
            string = oh5Var.f406577d;
            boolean z16 = x8.f182599a;
            if (string == null) {
                string = "";
            }
        }
        if (x8.K0(string)) {
            string = lVar.f144801d.getString(R.string.hfg);
        }
        MMActivity mMActivity = lVar.f144801d;
        tw4.e1.E(mMActivity, string, mMActivity.getString(R.string.jz9), false);
    }
}
