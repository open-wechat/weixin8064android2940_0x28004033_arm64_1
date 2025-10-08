package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes13.dex */
public class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileResultEvent f95624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageQBarDataBean f95625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95626f;

    public o3(FavImgGalleryUI favImgGalleryUI, RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent, ImageQBarDataBean imageQBarDataBean) {
        this.f95626f = favImgGalleryUI;
        this.f95624d = recogQBarOfImageFileResultEvent;
        this.f95625e = imageQBarDataBean;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        tl0 tl0Var;
        bm0 bm0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "request deal QBAR string", null);
        FavImgGalleryUI favImgGalleryUI = this.f95626f;
        if (favImgGalleryUI.f94817i.i()) {
            favImgGalleryUI.f94817i.t();
        }
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = this.f95624d;
        if (recogQBarOfImageFileResultEvent == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.fav.ui.gallery.c item = favImgGalleryUI.f94815g.getItem(favImgGalleryUI.f94813e);
        s3 s3Var = (s3) ((HashMap) favImgGalleryUI.f94820o).get(item.j());
        if (s3Var != null && s3Var.f95746a != null) {
            DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
            dl.s3 s3Var2 = dealQBarStrEvent.f51426g;
            s3Var2.f214054b = favImgGalleryUI;
            ImageQBarDataBean imageQBarDataBean = this.f95625e;
            s3Var2.f214053a = imageQBarDataBean.f149281d;
            s3Var2.f214055c = imageQBarDataBean.f149282e;
            s3Var2.f214057e = 7;
            s3Var2.f214061i = 39;
            s3Var2.f214062j = item.f();
            s3Var2.f214063k = item.e();
            s3Var2.f214065m = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            s3Var2.f214067o = true;
            s3Var2.f214056d = imageQBarDataBean.f149283f;
            Bundle bundle = new Bundle(1);
            bundle.putInt("stat_scene", 5);
            vz1.d2 d2VarP = item.p();
            favImgGalleryUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "addStatInfo4AppBrand, from fav", null);
            bundle.putInt("LaunchCodeScene_ScanScene", 4);
            if (d2VarP != null && (tl0Var = d2VarP.field_favProto) != null && (bm0Var = tl0Var.f410836d) != null) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(bm0Var.f395711o)) {
                    nt0.w1.s().equals(bm0Var.f395705f);
                }
                bundle.putString("stat_chat_talker_username", vz1.m2.b(bm0Var));
                bundle.putString("stat_send_msg_user", bm0Var.f395705f);
                bundle.putString("stat_msg_id", bm0Var.f395715s);
            }
            favImgGalleryUI.getClass();
            bundle.putInt("KMsgType", 49);
            bundle.putInt("KAppMsgType", 19);
            s3Var2.f214064l = bundle;
            dealQBarStrEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
