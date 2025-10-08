package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sendtowework.AppBrandData;
import gl.d4;
import java.util.HashMap;
import nt0.qc;

/* loaded from: classes7.dex */
public class q implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ String f77927d;

    /* renamed from: e */
    public final /* synthetic */ boolean f77928e;

    /* renamed from: f */
    public final /* synthetic */ int f77929f;

    /* renamed from: g */
    public final /* synthetic */ t8 f77930g;

    /* renamed from: h */
    public final /* synthetic */ int f77931h;

    /* renamed from: i */
    public final /* synthetic */ w f77932i;

    public q(w wVar, String str, boolean z16, int i16, t8 t8Var, int i17) {
        this.f77932i = wVar;
        this.f77927d = str;
        this.f77928e = z16;
        this.f77929f = i16;
        this.f77930g = t8Var;
        this.f77931h = i17;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString(d4.COL_USERNAME, this.f77927d);
        if (this.f77928e) {
            bundle.putInt("wxaTradeCommentScore", this.f77929f);
        }
        int i16 = this.f77931h;
        w wVar = this.f77932i;
        wVar.getClass();
        String string = bundle.getString(d4.COL_USERNAME);
        String string2 = bundle.getString("nickname");
        String string3 = bundle.getString("brandIconURL");
        String string4 = bundle.getString("appId");
        int i17 = bundle.getInt("wxaTradeCommentScore", 0);
        HashMap map = new HashMap();
        map.put("desc", "");
        map.put("type", 1);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, string2);
        map.put("img_url", string3);
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("mutil_select_is_ret", true);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("scene_from", 3);
        intent.putExtra("appbrand_params", map);
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("from_scene_forward_to_wework", 6);
        intent.putExtra("content_type_forward_to_wework", 5);
        intent.putExtra("Select_Data_Send_To_WeWork", new AppBrandData(string, null, string3, string3, string2, string2, 1));
        t8 t8Var = this.f77930g;
        Activity activityU = t8Var.getRuntime().U();
        s sVar = new s(wVar, string4, string2, string3, t8Var, i16, activityU, string, bundle, i17);
        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
        ue.h.a(activityU).f(new t(wVar, sVar));
        zm4.d dVar = new zm4.d();
        dVar.M(1);
        dVar.O(qc.c(string, ""));
        dVar.R(qc.c(string3, ""));
        dVar.S(i17);
        dVar.Q(qc.c(string3, ""));
        bn4.b bVar = new bn4.b();
        int i18 = bVar.f437858d;
        bVar.set(i18 + 6, 33);
        bVar.set(i18 + 2, qc.c(string2, ""));
        String strC = qc.c(string, "");
        int i19 = bVar.f17155e;
        bVar.set(i19 + 11, strC);
        bVar.set(i19 + 12, qc.c(string2, ""));
        bVar.set(i19 + 38, dVar);
        dx4.b bVar2 = new dx4.b();
        bVar2.o(bVar);
        ds2.r rVar = new ds2.r();
        rVar.f215817b = 1;
        rVar.f215820e = false;
        ((b45.d0) ((ds2.b0) n0.c(ds2.b0.class))).da(activityU, bVar2, rVar);
    }
}
