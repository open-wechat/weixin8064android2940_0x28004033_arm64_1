package com.tencent.mm.plugin.fav.ui.detail;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s3;
import java.util.ArrayList;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f95119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavoriteImgDetailUI f95120e;

    public e0(FavoriteImgDetailUI favoriteImgDetailUI, x0 x0Var) {
        this.f95120e = favoriteImgDetailUI;
        this.f95119d = x0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        tl0 tl0Var;
        bm0 bm0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteImgDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FavoriteImgDetailUI", "request deal QBAR string", null);
        x0 x0Var = this.f95119d;
        if (x0Var.f95211c.i()) {
            x0Var.f95211c.t();
        }
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        s3 s3Var = dealQBarStrEvent.f51426g;
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95120e;
        s3Var.f214054b = favoriteImgDetailUI;
        s3Var.f214053a = x0Var.f95213e;
        s3Var.f214055c = x0Var.f95214f;
        s3Var.f214057e = 7;
        s3Var.f214061i = 39;
        s3Var.f214065m = x0Var.f95216h;
        s3Var.f214067o = true;
        zk0 zk0Var = x0Var.f95209a;
        if (zk0Var != null) {
            s3Var.f214062j = zk0Var.f416107s;
            s3Var.f214063k = zk0Var.f416111u;
        }
        s3Var.f214056d = x0Var.f95215g;
        Bundle bundle = new Bundle(1);
        bundle.putInt("stat_scene", 5);
        int i16 = FavoriteImgDetailUI.f95040x;
        favoriteImgDetailUI.getClass();
        m2.j("MicroMsg.FavoriteImgDetailUI", "addStatInfo4AppBrand, from fav", null);
        bundle.putInt("LaunchCodeScene_ScanScene", 4);
        vz1.d2 d2Var = favoriteImgDetailUI.f95043p;
        if (d2Var != null && (tl0Var = d2Var.field_favProto) != null && (bm0Var = tl0Var.f410836d) != null) {
            bundle.putString("stat_chat_talker_username", vz1.m2.b(bm0Var));
            bundle.putString("stat_send_msg_user", bm0Var.f395705f);
            bundle.putString("stat_msg_id", bm0Var.f395715s);
        }
        s3Var.f214064l = bundle;
        dealQBarStrEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteImgDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
