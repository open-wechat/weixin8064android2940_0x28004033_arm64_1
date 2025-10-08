package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SpamMediaToEmojiOPStruct;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingImgMvvmView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@ym.c(exportInterface = hx4.m1.class)
/* loaded from: classes7.dex */
public class ug extends a implements hx4.m1, k30.b, at2.a {

    /* renamed from: e */
    public com.tencent.mm.ui.widget.dialog.o3 f188218e;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Fa(this);
        com.tencent.mm.modelimage.c2.sa().f67038d = this;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Sa(this);
        com.tencent.mm.modelimage.c2.sa().f67038d = null;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Sa(this);
        com.tencent.mm.modelimage.c2.sa().f67038d = null;
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        j0(i16, i17, intent);
    }

    @Override // k30.b
    public void W(k30.c cVar) {
        View view;
        k30.d dVar = cVar.f285929b;
        if (dVar == k30.d.f285939f) {
            kk3.c0 c0Var = kk3.c0.f290904a;
            String str = cVar.f285928a.f285958f;
            if (str != null) {
                c0Var.j(kk3.c0.f290908e.t(str, ""));
            }
            hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
            long j16 = cVar.f285930c;
            boolean z16 = cVar.f285933f;
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
            HashMap map = (HashMap) kVar.N;
            if (map.containsKey(Long.valueOf(j16))) {
                if (((HashMap) kVar.P).containsKey(Long.valueOf(j16))) {
                    WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j16));
                    view = weakReference != null ? (View) weakReference.get() : null;
                    if (view != null) {
                        Object tag = view.getTag();
                        if (tag instanceof vz4.h2) {
                            ChattingImgMvvmView chattingImgMvvmView = ((vz4.h2) tag).f387673c;
                            if (!z16) {
                                chattingImgMvvmView.getClass();
                                return;
                            }
                            com.tencent.mm.ui.chatting.l5.y(chattingImgMvvmView.getHolder().d(), false, false);
                            chattingImgMvvmView.getHolder().e().setVisibility(4);
                            chattingImgMvvmView.getHolder().f().setVisibility(4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (dVar == k30.d.f285938e) {
            int iRound = Math.round(cVar.f285932e * 100.0f);
            hx4.w wVar2 = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
            long j17 = cVar.f285930c;
            com.tencent.mm.ui.chatting.adapter.k kVar2 = (com.tencent.mm.ui.chatting.adapter.k) wVar2;
            HashMap map2 = (HashMap) kVar2.N;
            if (map2.containsKey(Long.valueOf(j17))) {
                if (((HashMap) kVar2.P).containsKey(Long.valueOf(j17))) {
                    WeakReference weakReference2 = (WeakReference) map2.get(Long.valueOf(j17));
                    view = weakReference2 != null ? (View) weakReference2.get() : null;
                    if (view != null) {
                        Object tag2 = view.getTag();
                        if (tag2 instanceof vz4.h2) {
                            ChattingImgMvvmView chattingImgMvvmView2 = ((vz4.h2) tag2).f387673c;
                            chattingImgMvvmView2.getClass();
                            int i16 = iRound >= 100 ? 100 : (int) ((iRound * 100) / 100);
                            if (i16 < 100 || chattingImgMvvmView2.getHolder().e().getVisibility() == 0) {
                                TextView textViewE = chattingImgMvvmView2.getHolder().e();
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(i16);
                                sb6.append('%');
                                textViewE.setText(sb6.toString());
                                com.tencent.mm.ui.chatting.l5.y(chattingImgMvvmView2.getHolder().d(), true, false);
                                chattingImgMvvmView2.getHolder().e().setVisibility(0);
                                chattingImgMvvmView2.getHolder().f().setVisibility(0);
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean i0(MenuItem menuItem, final com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 110) {
            return false;
        }
        com.tencent.mm.ui.chatting.manager.z.a(i8Var, this.f186947d.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.component.ug$$a
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.modelimage.e0 e0VarN2;
                ug ugVar = this.f188219d;
                Activity activityG = ugVar.f186947d.g();
                nx4.c cVar = ugVar.f186947d;
                Map map = com.tencent.mm.ui.chatting.l5.f189705a;
                if (!nt0.n8.b().F()) {
                    tw4.u7.k(activityG, cVar.f315264l.getContentView());
                    return;
                }
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                if (i8Var2.getMsgId() > 0) {
                    ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                    e0VarN2 = com.tencent.mm.modelimage.c2.ya().D2(i8Var2.V0(), i8Var2.getMsgId());
                } else {
                    e0VarN2 = null;
                }
                if ((e0VarN2 == null || e0VarN2.f66876a <= 0) && i8Var2.P0() > 0) {
                    ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                    e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var2.V0(), i8Var2.P0());
                }
                if (e0VarN2 == null) {
                    return;
                }
                String strC = com.tencent.mm.modelimage.f0.c(i8Var2, e0VarN2);
                if (i8Var2.C2()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "image is clean!!!", null);
                    tw4.e1.s(activityG, activityG.getString(R.string.g07), activityG.getString(R.string.yv), new com.tencent.mm.ui.chatting.i5());
                    return;
                }
                if (!w3.b(i8Var2, strC)) {
                    String strC2 = com.tencent.mm.modelimage.y0.c(i8Var2);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC2)) {
                        wy4.f.i0(6, cVar.A(), strC2);
                    }
                    BizScreenshotMsgInfo bizScreenshotMsgInfoB = BizScreenshotMsgInfo.f67108m.b(i8Var2);
                    if (bizScreenshotMsgInfoB != null && bizScreenshotMsgInfoB.a()) {
                        ((xt.s) ((vj.v6) bv4.n0.c(vj.v6.class))).fa(bizScreenshotMsgInfoB, cVar.B() ? 2 : 1, 6);
                    }
                    ey4.a aVar = new ey4.a();
                    long msgId = i8Var2.getMsgId();
                    int i16 = aVar.f25376d;
                    aVar.set(i16 + 0, Long.valueOf(msgId));
                    aVar.set(i16 + 2, Long.valueOf(i8Var2.P0()));
                    aVar.set(i16 + 3, Integer.valueOf(i8Var2.getType()));
                    String strV0 = i8Var2.V0();
                    if (strV0 == null) {
                        strV0 = "";
                    }
                    aVar.set(i16 + 1, strV0);
                    ds2.r rVar = new ds2.r();
                    rVar.f215816a = true;
                    rVar.f215819d.f215830a = 1;
                    ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(activityG, aVar, rVar);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "img is expired or clean!!!", null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHelper", "[ImageGalleryUI] enter", null);
                Intent intent = new Intent(activityG, (Class<?>) ImageGalleryUI.class);
                intent.putExtra("img_gallery_msg_id", i8Var2.getMsgId());
                intent.putExtra("img_gallery_msg_svr_id", i8Var2.P0());
                intent.putExtra("img_gallery_talker", i8Var2.V0());
                intent.putExtra("img_gallery_chatroom_name", i8Var2.V0());
                intent.putExtra("img_gallery_is_restransmit_after_download", true);
                intent.putExtra("Retr_show_success_tips", true);
                if (cVar != null) {
                    w3.a(cVar, i8Var2, intent);
                } else {
                    String strV02 = i8Var2.V0();
                    String strV03 = i8Var2.V0();
                    Bundle bundle = new Bundle();
                    bundle.putInt("stat_scene", nt0.b2.E(strV02) ? 7 : 1);
                    bundle.putString("stat_msg_id", "msg_" + Long.toString(i8Var2.P0()));
                    bundle.putString("stat_chat_talker_username", strV02);
                    bundle.putString("stat_send_msg_user", strV03);
                    intent.putExtra("_stat_obj", bundle);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper", "retransmitImg", "(Lcom/tencent/mm/storage/MsgInfo;Landroid/content/Context;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityG.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activityG, "com/tencent/mm/ui/chatting/ChattingItemHelper", "retransmitImg", "(Lcom/tencent/mm/storage/MsgInfo;Landroid/content/Context;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        });
        if (!nt0.s9.L(i8Var)) {
            return true;
        }
        SpamMediaToEmojiOPStruct spamMediaToEmojiOPStruct = new SpamMediaToEmojiOPStruct();
        spamMediaToEmojiOPStruct.f57932d = i8Var.P0();
        spamMediaToEmojiOPStruct.f57933e = i8Var.getType();
        spamMediaToEmojiOPStruct.f57934f = nt0.s9.l(i8Var);
        spamMediaToEmojiOPStruct.f57935g = 4L;
        spamMediaToEmojiOPStruct.k();
        return true;
    }

    public boolean j0(int i16, int i17, Intent intent) {
        this.f186947d.b();
        boolean z16 = false;
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendImgComponent", "[dealWithRequestCode] resultCode:%d", Integer.valueOf(i17));
            return false;
        }
        if (i16 == 200) {
            if (intent == null) {
                return true;
            }
            Intent intent2 = new Intent();
            intent2.setClassName(this.f186947d.g(), "com.tencent.mm.ui.tools.CropImageNewUI");
            intent2.putExtra("CropImageMode", 4);
            intent2.putExtra("CropImage_Filter", true);
            String strV = this.f186947d.v();
            intent2.putExtra("CropImage_Has_Raw_Img_Btn", (com.tencent.mm.storage.d3.w4(strV) || com.tencent.mm.storage.d3.j4(strV)) ? false : true);
            intent2.putExtra("from_source", 3);
            BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
            String strA = py2.a.a();
            if (intent.getData().toString().startsWith("content://com.google.android.gallery3d")) {
                new com.tencent.mm.ui.tools.k0(intent, baseChattingUIFragment, strA, null, intent2, 203).execute(0);
            } else {
                String strB = com.tencent.mm.ui.tools.p0.b(baseChattingUIFragment.getContext(), intent, strA);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                    intent2.putExtra("CropImage_ImgPath", strB);
                    baseChattingUIFragment.startActivityForResult(intent2, 203);
                }
            }
            return true;
        }
        if (i16 != 201) {
            if (i16 == 203) {
                hx4.k0 k0Var = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
                String stringExtra = intent.getStringExtra("CropImage_OutputPath");
                if (stringExtra == null) {
                    ((n8) k0Var).f187816e.clearFocus();
                    return true;
                }
                boolean zA = nt0.w1.a(stringExtra, this.f186947d.v(), intent.getBooleanExtra("CropImage_Compress_Img", true));
                int intExtra = intent.getIntExtra("from_source", 0);
                int intExtra2 = intent.getIntExtra("CropImage_rotateCount", 0);
                intent.getIntExtra("from_source", 0);
                k0(zA ? 1 : 0, intExtra, intExtra2, stringExtra);
                ((n8) k0Var).f187816e.clearFocus();
            } else if (i16 == 217) {
                if (intent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendImgComponent", "CONTEXT_MENU_WECHAT_GALLERY_IMAGE intent == null", null);
                    return true;
                }
                String stringExtra2 = intent.getStringExtra("GalleryUI_ToUser");
                String strV2 = com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) ? this.f186947d.v() : stringExtra2;
                nx4.p pVarT = this.f186947d.t();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendImgComponent", "CONTEXT_MENU_WECHAT_GALLERY_IMAGE userFromIntent:%s rawUsername:%s", stringExtra2, this.f186947d.v());
                hx4.k0 k0Var2 = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
                n8 n8Var = (n8) k0Var2;
                n8Var.f187816e.clearFocus();
                n8Var.f187816e.setBottomPanelVisibility(8);
                rg0.j1.e().k(new wg(this, intent, strV2, pVarT, k0Var2, i16), 100L);
            }
            return false;
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        Context applicationContext = this.f186947d.g().getApplicationContext();
        String strA2 = py2.a.a();
        ((i70.e) oVar).getClass();
        String strB2 = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA2);
        if (strB2 == null) {
            return true;
        }
        if (com.tencent.mm.vfs.w6.k(strB2)) {
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Activity activityG = this.f186947d.g();
            ((m70.g) b0Var).getClass();
            ExportFileUtil.b(activityG, strB2, null);
        }
        Intent intent3 = new Intent();
        ArrayList<String> arrayList = new ArrayList<>(1);
        arrayList.add(strB2);
        intent3.putExtra("query_source_type", 3);
        intent3.putExtra("preview_image", true);
        intent3.putExtra("isTakePhoto", true);
        intent3.putExtra("GalleryUI_FromUser", this.f186947d.r());
        intent3.putExtra("GalleryUI_ToUser", this.f186947d.v());
        intent3.putExtra("is_long_click", true);
        intent3.putStringArrayListExtra("preview_image_list", arrayList);
        intent3.addFlags(67108864);
        if (this.f186947d.f315255c.a(hx4.k0.class) == null || ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendImgComponent", "onResult, footer is null", null);
        } else {
            wn4.b quoteSendExtCommonInfo = ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.getQuoteSendExtCommonInfo();
            if (quoteSendExtCommonInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendImgComponent", "quoteExtCommonInfo is not null", null);
                m45.d.b(intent3, "key_quote_extcommon", quoteSendExtCommonInfo, new m45.h());
                z16 = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendImgComponent", "quoteExtCommonInfo is null", null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendImgComponent", "appendQuoteInfoToIntent:%b", Boolean.valueOf(z16));
        oq4.l.p(this.f186947d.f315264l, "gallery", ".ui.GalleryEntryUI", intent3, 217);
        return true;
    }

    public void k0(int i16, int i17, int i18, String str) {
        if (str == null || str.equals("") || !com.tencent.mm.vfs.w6.k(str)) {
            return;
        }
        if (this.f186947d.s().h1().equals("medianote") && (nt0.w1.q() & 16384) == 0) {
            return;
        }
        d30.o0 o0Var = new d30.o0();
        o0Var.f207679a = 4;
        String strR = this.f186947d.r();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        k30.g gVar = new k30.g(str, i16, strR == null ? "" : strR, this.f186947d.v(), o0Var);
        gVar.f285959g = i18;
        gVar.f285961i = "component_send_img";
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
        this.f186947d.H(true);
    }

    public final bh l0(String str) throws Throwable {
        bh bhVar = new bh(null);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f188218e;
        if ((o3Var == null || !o3Var.h()) && !com.tencent.mm.sdk.platformtools.x8.K0(str) && com.tencent.mm.sdk.platformtools.y1.f(str)) {
            Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, 300, 300, false);
            if (bitmapO == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendImgComponent", "showAlert fail, bmp is null", null);
                return bhVar;
            }
            hx4.k0 k0Var = (hx4.k0) this.f186947d.f315255c.a(hx4.k0.class);
            ImageView imageView = new ImageView(this.f186947d.g());
            this.f186947d.q().getDimensionPixelSize(R.dimen.hf);
            imageView.setImageBitmap(bitmapO);
            ContentResolver contentResolver = this.f186947d.f315264l.getContentResolver();
            ArrayList arrayList = new ArrayList();
            arrayList.add("default_input_method");
            arrayList.add(contentResolver);
            Object obj = new Object();
            Collections.reverse(arrayList);
            String str2 = (String) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/SendImgComponent", "sendImgFromInput", "(Ljava/lang/String;)Lcom/tencent/mm/ui/chatting/component/SendImgComponent$IMESendImageResult;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
            boolean z16 = com.tencent.mm.sdk.platformtools.y1.d(com.tencent.mm.vfs.w6.O(str, 0, -1)) && str2 != null && (str2.contains("com.sohu.inputmethod.sogou") || str2.contains("com.tencent.qqpinyin"));
            if (!z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1062, 20);
            } else if (str2.contains("com.sohu.inputmethod.sogou")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1062, 1);
            } else if (str2.contains("com.tencent.qqpinyin")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1062, 2);
            }
            if (z16 && com.tencent.mm.storage.d3.F3(this.f186947d.v())) {
                bhVar.f187052b = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendImgComponent", "gamelife fobidden image: from the third playground", null);
                co.a.makeText(this.f186947d.g(), this.f186947d.q().getString(R.string.bxy), 0).show();
                return bhVar;
            }
            com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(this.f186947d.g(), 1, 2);
            this.f188218e = o3Var2;
            o3Var2.q(this.f186947d.g().getResources().getString(R.string.o6q));
            com.tencent.mm.ui.oj.o0(this.f188218e.C.getPaint(), 0.8f);
            this.f188218e.j(imageView);
            this.f188218e.m(this.f186947d.g().getResources().getString(R.string.sg), this.f186947d.g().getResources().getString(R.string.ya));
            com.tencent.mm.ui.widget.dialog.o3 o3Var3 = this.f188218e;
            yg ygVar = new yg(this);
            zg zgVar = new zg(this, z16, k0Var, str2, str);
            o3Var3.D = ygVar;
            o3Var3.E = zgVar;
            o3Var3.A();
            bhVar.f187051a = true;
            bhVar.f187052b = true;
        }
        return bhVar;
    }
}
