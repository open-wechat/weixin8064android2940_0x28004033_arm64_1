package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import dl.s3;
import java.util.HashMap;
import java.util.Map;
import tw4.t4;
import vz1.d2;
import vz1.f2;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes13.dex */
public class l implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FavMediaGalleryUI f95400d;

    public l(FavMediaGalleryUI favMediaGalleryUI) {
        this.f95400d = favMediaGalleryUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        tl0 tl0Var;
        bm0 bm0Var;
        FavMediaGalleryUI favMediaGalleryUI = this.f95400d;
        c item = favMediaGalleryUI.f95312h.getItem(favMediaGalleryUI.f95309e);
        if (item == null) {
        }
        String strJ = item.j();
        if (!w6.k(strJ) && menuItem.getItemId() != 4) {
            m2.s("MicroMsg.FavMediaGalleryUI", "file not exists", null);
            return;
        }
        switch (menuItem.getItemId()) {
            case 0:
                f2.d(favMediaGalleryUI.B, 1, 0, -1);
                if (item.k() != 2) {
                    String strW = item.w();
                    String strJ2 = item.j();
                    Intent intent = new Intent();
                    intent.putExtra("Select_Conv_Type", 3);
                    intent.putExtra("select_is_ret", true);
                    intent.putExtra("mutil_select_is_ret", true);
                    if (w6.k(strW)) {
                        intent.putExtra("image_path", strW);
                    } else {
                        intent.putExtra("image_path", strJ2);
                    }
                    intent.putExtra("Retr_Msg_Type", 1);
                    oq4.l.v(favMediaGalleryUI.getContext(), ".ui.transmit.SelectConversationUI", intent, 1);
                    break;
                } else if (!y1.c(strJ)) {
                    vz1.o1.A0(strJ, favMediaGalleryUI, item.t());
                    break;
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Select_Conv_Type", 3);
                    intent2.putExtra("select_is_ret", true);
                    oq4.l.v(favMediaGalleryUI, ".ui.transmit.SelectConversationUI", intent2, 1);
                    break;
                }
            case 1:
                vz1.o1.B0(strJ, favMediaGalleryUI);
                f2.d(favMediaGalleryUI.B, 0, 0, -1);
                break;
            case 2:
                if (item.k() != 2) {
                    favMediaGalleryUI.getClass();
                    ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(favMediaGalleryUI.getContext(), strJ, new m(favMediaGalleryUI, strJ));
                    break;
                } else {
                    favMediaGalleryUI.getClass();
                    if (!x8.K0(strJ)) {
                        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(favMediaGalleryUI, strJ, new n(favMediaGalleryUI));
                        break;
                    } else {
                        m2.s("MicroMsg.FavMediaGalleryUI", "save image fail, path is null", null);
                        break;
                    }
                }
            case 3:
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) ((HashMap) favMediaGalleryUI.f95324w).get(strJ);
                if (recogQBarOfImageFileResultEvent != null) {
                    DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
                    i6 i6Var = i6.f181266a;
                    String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                    int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                    int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                    s3 s3Var = dealQBarStrEvent.f51426g;
                    s3Var.f214054b = favMediaGalleryUI;
                    s3Var.f214053a = strD;
                    s3Var.f214055c = iB;
                    s3Var.f214057e = 7;
                    s3Var.f214061i = 39;
                    s3Var.f214062j = item.f();
                    s3Var.f214063k = item.e();
                    s3Var.f214065m = strJ;
                    s3Var.f214067o = true;
                    s3Var.f214056d = iC;
                    Bundle bundle = new Bundle(1);
                    bundle.putInt("stat_scene", 5);
                    d2 d2VarP = item.p();
                    m2.j("MicroMsg.FavMediaGalleryUI", "addStatInfo4AppBrand, from fav", null);
                    bundle.putInt("LaunchCodeScene_ScanScene", 4);
                    if (d2VarP != null && (tl0Var = d2VarP.field_favProto) != null && (bm0Var = tl0Var.f410836d) != null) {
                        bundle.putString("stat_chat_talker_username", vz1.m2.b(bm0Var));
                        bundle.putString("stat_send_msg_user", bm0Var.f395705f);
                        bundle.putString("stat_msg_id", bm0Var.f395715s);
                    }
                    bundle.putInt("KMsgType", 49);
                    bundle.putInt("KAppMsgType", 24);
                    s3Var.f214064l = bundle;
                    dealQBarStrEvent.e();
                    break;
                }
                break;
            case 4:
                favMediaGalleryUI.f95320s.f412607f = favMediaGalleryUI.f95312h.getCount() - favMediaGalleryUI.f95309e;
                ((b12.i) ((vz1.s3) bv4.n0.c(vz1.s3.class))).aa(favMediaGalleryUI.getContext(), item.p(), favMediaGalleryUI.f95320s);
                favMediaGalleryUI.finish();
                break;
            case 5:
                if (i9.ContextTranslate.k(favMediaGalleryUI.getContext(), null)) {
                    favMediaGalleryUI.f95323v.a();
                    break;
                }
                break;
            case 6:
                String strO2 = favMediaGalleryUI.o2();
                m2.j("MicroMsg.FavMediaGalleryUI", "edit image path:%s msgId:%s", strO2, 0L);
                RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(strO2, "");
                recordConfigProviderB.F = 0;
                UICustomParam uICustomParam = new UICustomParam((go.a) null);
                Map map = uICustomParam.f61692h;
                Boolean bool = Boolean.TRUE;
                HashMap map2 = (HashMap) map;
                map2.put("plugin_filter", bool);
                map2.put("plugin_poi", bool);
                map2.put("plugin_tip", bool);
                map2.put("plugin_menu", bool);
                recordConfigProviderB.f146463o = uICustomParam;
                gi3.i.f247264a.f(favMediaGalleryUI.getContext(), 4369, R.anim.e0, -1, recordConfigProviderB, 1, 2);
                break;
        }
    }
}
