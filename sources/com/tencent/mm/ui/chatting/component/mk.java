package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SpamMediaToEmojiOPStruct;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import wq4.e74;

@ym.c(exportInterface = hx4.d2.class)
/* loaded from: classes7.dex */
public class mk extends a implements hx4.d2 {

    /* renamed from: e */
    public final SparseBooleanArray f187796e = new SparseBooleanArray();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        Map map = com.tencent.mm.plugin.sight.decode.model.s.H;
        hb0.k0 k0Var = (hb0.k0) bv4.n0.c(hb0.k0.class);
        com.tencent.mm.plugin.sight.decode.model.c cVar = new com.tencent.mm.plugin.sight.decode.model.c();
        ((gb0.i1) k0Var).getClass();
        aw0.m2.Fa(cVar, 0L);
        this.f187796e.clear();
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.VideoComponent", "dealWithRequestCode, request code:%d, data is null", Integer.valueOf(i16));
            return;
        }
        String stringExtra = intent.getStringExtra("GalleryUI_ToUser");
        String strV = this.f186947d.v();
        String str = com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) ? strV : stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "dealWithRequestCode, intentUser:%s, currentUser:%s", stringExtra, strV);
        if (i16 == 208) {
            l0(intent, str);
            return;
        }
        boolean zV = false;
        if (i16 == 218) {
            if (intent.getBooleanExtra("from_record", false)) {
                m0(intent);
                return;
            } else {
                l0(intent, str);
                return;
            }
        }
        if (i16 != 226) {
            if (i16 == 215) {
                l0(intent, str);
                return;
            } else {
                if (i16 != 216) {
                    return;
                }
                m0(intent);
                return;
            }
        }
        SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
        if (sightCaptureResult == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.VideoComponent", "[dealWithRequestCode] REQUEST_SIGHT_CAPTURE! null == captureResult", null);
            return;
        }
        Object objA = m45.d.a(intent, "key_quote_extcommon");
        if (objA instanceof wn4.b) {
            sightCaptureResult.f140013q = (wn4.b) objA;
        }
        ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.T0(false, true);
        if (sightCaptureResult.f140004e) {
            ug ugVar = (ug) ((hx4.m1) this.f186947d.f315255c.a(hx4.m1.class));
            ugVar.getClass();
            String str2 = sightCaptureResult.f140012p;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return;
            }
            try {
                boolean z16 = sightCaptureResult.f140005f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SendImgComponent", "doSendChattingImage, path: %s", str2);
                d30.o0 o0Var = new d30.o0();
                o0Var.f207679a = z16 ? 2 : 1;
                String strS = nt0.w1.s();
                k30.g gVar = new k30.g(str2, 0, strS == null ? "" : strS, ugVar.f186947d.v(), o0Var);
                gVar.f285961i = "sight_capture_send_img";
                wn4.b bVar = sightCaptureResult.f140013q;
                if (bVar != null) {
                    gVar.f285957e.f207697s = bVar;
                }
                ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.SendImgComponent", "doSendChattingImage error: %s", e16.getMessage());
                return;
            }
        }
        String str3 = sightCaptureResult.f140006g;
        String str4 = sightCaptureResult.f140007h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "video path %s thumb path %s", str3, str4);
        wn4.b bVar2 = sightCaptureResult.f140013q;
        String xml = bVar2 != null ? bVar2.toXml(false, "msg") : "";
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378991s;
        String strCb = ((y40.b) t0Var).cb(null, wVar, sightCaptureResult.f140008i, true);
        if (!str3.equals(strCb)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "filepath not videopath and move it %s %s", str3, strCb);
            com.tencent.mm.vfs.w6.c(str3, strCb);
            ((d80.t1) ((e80.t0) bv4.n0.c(e80.t0.class))).da(str3);
        }
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, sightCaptureResult.f140008i, true);
        if (!str4.equals(strLb)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "filepath not thumbPath and move it %s %s", str4, strLb);
            com.tencent.mm.vfs.w6.x(str4, strLb);
        }
        String str5 = sightCaptureResult.f140008i;
        String strV2 = this.f186947d.v();
        aw0.t2 t2Var = new aw0.t2();
        t2Var.f9961a = str5;
        int i18 = sightCaptureResult.f140010n;
        t2Var.f9976m = i18;
        t2Var.f9980q = strV2;
        t2Var.f9982s = (String) rg0.j1.u().d().l(2, "");
        t2Var.f9973j = com.tencent.mm.sdk.platformtools.x8.i1();
        t2Var.f9974k = com.tencent.mm.sdk.platformtools.x8.i1();
        e74 e74Var = sightCaptureResult.f140011o;
        t2Var.H = e74Var;
        t2Var.f9983t = 0;
        t2Var.f9987x = 1;
        t2Var.f9986w = xml;
        int iQ = aw0.u2.q(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, wVar, str5, false));
        if (iQ <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "get Video size failed :" + str5, null);
        } else {
            t2Var.f9969f = iQ;
            String strLb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str5, false);
            int iQ2 = aw0.u2.q(strLb2);
            if (iQ2 <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "get Thumb size failed :" + strLb2 + " size:" + iQ2, null);
            } else {
                t2Var.f9971h = iQ2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "prepareMMSightRecord file:" + str5 + " thumbsize:" + t2Var.f9971h + " videosize:" + t2Var.f9969f, null);
                t2Var.p(102);
                com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                i8Var.G1(t2Var.h());
                i8Var.setType(43);
                i8Var.p1(1);
                if (!((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).Fa()) {
                    i8Var.m1(str5);
                }
                i8Var.C1(1);
                i8Var.h1(nt0.g9.o(t2Var.h()));
                t2Var.f9977n = nt0.g9.x(i8Var);
                t2Var.n(i8Var.V0());
                zV = aw0.m2.ya().v(t2Var, true);
            }
        }
        if (!zV) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VideoComponent", "prepareMMSightRecord failed", null);
            return;
        }
        long jL = com.tencent.mm.vfs.w6.l(str3);
        fs4.d0 d0Var = fs4.d0.f233201a;
        d0Var.j(this.f186947d.v(), sightCaptureResult.f140008i, i18 * 1000, jL, jL, 1L, false);
        if (e74Var != null && !e74Var.f397991d) {
            d0Var.f(sightCaptureResult.f140008i, 2);
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String str6 = sightCaptureResult.f140008i;
        ((gb0.i1) v0Var).getClass();
        aw0.b3.N(str6);
    }

    public boolean i0(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        if (!i8Var.isVideo() && !i8Var.X2()) {
            return z16;
        }
        aw0.t2 t2VarS = com.tencent.mm.ui.chatting.gallery.m0.s(i8Var);
        if (t2VarS == null) {
            return false;
        }
        int i16 = t2VarS.f9972i;
        int iF = aw0.b3.f(t2VarS);
        boolean zI = t2VarS.i();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "it is video download: %b, status %d, download progress %d", Boolean.valueOf(zI), Integer.valueOf(i16), Integer.valueOf(iF));
        return zI;
    }

    public boolean j0(MenuItem menuItem, final com.tencent.mm.storage.i8 i8Var) {
        int iAa;
        int i16;
        int i17;
        int itemId = menuItem.getItemId();
        if (itemId == 106) {
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.t2 t2VarG = aw0.m2.ya().g(i8Var.I0());
            if (t2VarG == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VideoComponent", "save video but videoInfo is null!", null);
                return true;
            }
            if (t2VarG.f9972i != 199) {
                rg0.j1.e().j(new nk(this, t2VarG.d(), 6));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "[ImageGalleryUI] enter", null);
                Intent intent = new Intent(this.f186947d.g(), (Class<?>) ImageGalleryUI.class);
                intent.putExtra("img_gallery_msg_id", i8Var.getMsgId());
                intent.putExtra("img_gallery_msg_svr_id", i8Var.P0());
                intent.putExtra("img_gallery_talker", i8Var.V0());
                intent.putExtra("img_gallery_chatroom_name", i8Var.V0());
                intent.putExtra("img_gallery_enter_video_opcode", aw0.b3.c(i8Var.getMsgId(), 2));
                w3.a(this.f186947d, i8Var, intent);
                BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickSaveVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
                ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickSaveVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                this.f186947d.f315264l.overridePendingTransition(0, 0);
                return true;
            }
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), false);
            if (com.tencent.mm.storage.d3.E4(t2VarG.h())) {
                iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(t2VarG.h());
            } else {
                iAa = 0;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(106L, 215L, 1L, false);
            g0Var.c(12084, Integer.valueOf(t2VarG.f9969f), Integer.valueOf(t2VarG.f9976m * 1000), 0, 2, t2VarG.h(), Integer.valueOf(iAa), aw0.t2.c(t2VarG.g()), Long.valueOf(t2VarG.f9973j));
            String str = t2VarG.S;
            ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
            aw0.t2 t2VarG2 = aw0.b3.g(str);
            if (t2VarG2 != null && t2VarG2.f9972i == 199) {
                strCb = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, false);
            }
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(this.f186947d.g(), strCb, new ok(this));
            return true;
        }
        if (itemId == 107) {
            com.tencent.mm.ui.chatting.manager.z.a(i8Var, this.f186947d.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.component.mk$$a
                @Override // java.lang.Runnable
                public final void run() {
                    mk mkVar = this.f187797d;
                    mkVar.getClass();
                    if (!nt0.n8.b().F()) {
                        tw4.u7.k(mkVar.f186947d.g(), mkVar.f186947d.f315264l.getContentView());
                        return;
                    }
                    com.tencent.mm.storage.i8 i8Var2 = i8Var;
                    if (i8Var2.P2()) {
                        Intent intent2 = new Intent(mkVar.f186947d.g(), (Class<?>) MsgRetransmitUI.class);
                        intent2.putExtra("Retr_Msg_Id", i8Var2.getMsgId());
                        intent2.putExtra("Retr_MsgTalker", i8Var2.V0());
                        intent2.putExtra("Retr_Msg_content", i8Var2.j());
                        intent2.putExtra("Retr_From", "chattingui");
                        intent2.putExtra("Retr_Msg_Type", 1);
                        BaseChattingUIFragment baseChattingUIFragment2 = mkVar.f186947d.f315264l;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent2);
                        Collections.reverse(arrayList2);
                        ie0.a.d(baseChattingUIFragment2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickRetransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        baseChattingUIFragment2.startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(baseChattingUIFragment2, "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickRetransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
                    String strI0 = i8Var2.I0();
                    ((gb0.i1) v0Var).getClass();
                    aw0.t2 t2VarG3 = aw0.b3.g(strI0);
                    if (t2VarG3 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VideoComponent", "retransmit video but videoInfo is null!", null);
                        return;
                    }
                    String strF = t2VarG3.f();
                    if (!com.tencent.mm.vfs.w6.k(strF)) {
                        strF = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var2, v55.w.f378991s, i8Var2.I0(), false);
                    }
                    if (i8Var2.C2()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "video is clean!!!", null);
                        tw4.e1.s(mkVar.f186947d.g(), mkVar.f186947d.g().getString(R.string.k6n), mkVar.f186947d.g().getString(R.string.yv), new pk(mkVar));
                        return;
                    }
                    if (!w3.b(i8Var2, strF)) {
                        if (!i8Var2.isVideo() && !i8Var2.X2()) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.VideoComponent", "retranmist video unknow status.", null);
                            return;
                        }
                        Intent intent3 = new Intent(mkVar.f186947d.g(), (Class<?>) MsgRetransmitUI.class);
                        intent3.putExtra("Retr_length", t2VarG3.f9976m);
                        intent3.putExtra("Retr_File_Name", i8Var2.I0());
                        intent3.putExtra("Retr_video_isexport", t2VarG3.f9983t);
                        intent3.putExtra("Retr_Msg_Id", i8Var2.getMsgId());
                        intent3.putExtra("Retr_MsgTalker", i8Var2.V0());
                        intent3.putExtra("Retr_From", "chattingui");
                        if (i8Var2.X2()) {
                            intent3.putExtra("Retr_Msg_Type", 11);
                        } else {
                            intent3.putExtra("Retr_Msg_Type", 1);
                        }
                        BaseChattingUIFragment baseChattingUIFragment3 = mkVar.f186947d.f315264l;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent3);
                        Collections.reverse(arrayList3);
                        ie0.a.d(baseChattingUIFragment3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickRetransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        baseChattingUIFragment3.startActivity((Intent) arrayList3.get(0));
                        ie0.a.f(baseChattingUIFragment3, "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickRetransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "video is expired", null);
                    rg0.j1.e().j(new nk(mkVar, t2VarG3.d(), 3));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "[ImageGalleryUI] enter", null);
                    Intent intent4 = new Intent(mkVar.f186947d.g(), (Class<?>) ImageGalleryUI.class);
                    intent4.putExtra("img_gallery_msg_id", i8Var2.getMsgId());
                    intent4.putExtra("img_gallery_msg_svr_id", i8Var2.P0());
                    intent4.putExtra("img_gallery_talker", i8Var2.V0());
                    intent4.putExtra("img_gallery_chatroom_name", i8Var2.V0());
                    intent4.putExtra("img_gallery_enter_video_opcode", aw0.b3.c(i8Var2.getMsgId(), 1));
                    w3.a(mkVar.f186947d, i8Var2, intent4);
                    BaseChattingUIFragment baseChattingUIFragment4 = mkVar.f186947d.f315264l;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(intent4);
                    Collections.reverse(arrayList4);
                    ie0.a.d(baseChattingUIFragment4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickRetransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    baseChattingUIFragment4.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(baseChattingUIFragment4, "com/tencent/mm/ui/chatting/component/VideoComponent", "longClickRetransmitVideo", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mkVar.f186947d.f315264l.overridePendingTransition(0, 0);
                    if (t2VarG3.j()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "start complete online video", null);
                        hb0.v0 v0Var2 = (hb0.v0) bv4.n0.c(hb0.v0.class);
                        String strI02 = i8Var2.I0();
                        ((gb0.i1) v0Var2).getClass();
                        aw0.b3.L(strI02);
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "start complete offline video", null);
                    hb0.v0 v0Var3 = (hb0.v0) bv4.n0.c(hb0.v0.class);
                    String strI03 = i8Var2.I0();
                    ((gb0.i1) v0Var3).getClass();
                    aw0.b3.M(strI03);
                }
            });
            if (!nt0.s9.L(i8Var)) {
                return false;
            }
            SpamMediaToEmojiOPStruct spamMediaToEmojiOPStruct = new SpamMediaToEmojiOPStruct();
            spamMediaToEmojiOPStruct.f57932d = i8Var.P0();
            spamMediaToEmojiOPStruct.f57933e = i8Var.getType();
            spamMediaToEmojiOPStruct.f57934f = nt0.s9.l(i8Var);
            spamMediaToEmojiOPStruct.f57935g = 4L;
            spamMediaToEmojiOPStruct.k();
            return false;
        }
        if (itemId != 130) {
            return false;
        }
        if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(this.f186947d.g(), i8Var.G, null)) {
            return true;
        }
        Intent intent2 = menuItem.getIntent();
        int[] iArr = new int[2];
        if (intent2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VideoComponent", "[LONGCLICK_MENU_MUTE_PLAY] intent is null!", null);
            i17 = 0;
            i16 = 0;
        } else {
            int intExtra = intent2.getIntExtra("img_gallery_width", 0);
            int intExtra2 = intent2.getIntExtra("img_gallery_height", 0);
            iArr[0] = intent2.getIntExtra("img_gallery_left", 0);
            iArr[1] = intent2.getIntExtra("img_gallery_top", 0);
            i16 = intExtra;
            i17 = intExtra2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "[ImageGalleryUI] LONGCLICK_MENU_MUTE_PLAY", null);
        Intent intent3 = new Intent(this.f186947d.g(), (Class<?>) ImageGalleryUI.class);
        intent3.putExtra("img_gallery_msg_id", i8Var.getMsgId());
        intent3.putExtra("img_gallery_msg_svr_id", i8Var.P0());
        intent3.putExtra("img_gallery_talker", i8Var.V0());
        intent3.putExtra("img_gallery_chatroom_name", i8Var.V0());
        intent3.putExtra("img_gallery_left", iArr[0]);
        intent3.putExtra("img_gallery_top", iArr[1]);
        intent3.putExtra("img_gallery_width", i16);
        intent3.putExtra("img_gallery_height", i17);
        intent3.putExtra("img_gallery_enter_video_opcode", aw0.b3.c(i8Var.getMsgId(), 3));
        w3.a(this.f186947d, i8Var, intent3);
        BaseChattingUIFragment baseChattingUIFragment2 = this.f186947d.f315264l;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent3);
        Collections.reverse(arrayList2);
        ie0.a.d(baseChattingUIFragment2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/VideoComponent", "dealWithLongClick", "(Landroid/view/MenuItem;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseChattingUIFragment2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(baseChattingUIFragment2, "com/tencent/mm/ui/chatting/component/VideoComponent", "dealWithLongClick", "(Landroid/view/MenuItem;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f186947d.f315264l.overridePendingTransition(0, 0);
        return true;
    }

    public final void k0(Intent intent, String str) {
        aw0.j0 j0Var = new aw0.j0();
        j0Var.a(this.f186947d.g(), intent, str, !intent.getBooleanExtra("CropImage_Compress_Img", true) && aw0.b3.s(), new tk(this, str));
        nx4.c cVar = this.f186947d;
        cVar.S(cVar.g(), this.f186947d.q().getString(R.string.yv), this.f186947d.q().getString(R.string.zq), true, true, new uk(this, j0Var));
    }

    public void l0(Intent intent, String str) {
        if (com.tencent.mm.network.v2.a(this.f186947d.g())) {
            k0(intent, str);
        } else {
            tw4.e1.n(this.f186947d.g(), R.string.k77, R.string.yv, new sk(this, intent, str), null);
        }
    }

    public final void m0(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "sendVideoFromCustomRecord", null);
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VideoComponent", "data == null", null);
            return;
        }
        String stringExtra = intent.getStringExtra("VideoRecorder_ToUser");
        String stringExtra2 = intent.getStringExtra("VideoRecorder_FileName");
        int intExtra = intent.getIntExtra("VideoRecorder_VideoLength", 0);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VideoComponent", "fileName " + stringExtra2 + " length " + intExtra + " user " + stringExtra, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) || intExtra < 0) {
            return;
        }
        if (!stringExtra.equals("medianote") || (nt0.w1.q() & 16384) != 0) {
            aw0.b3.o(stringExtra2, null, intExtra, stringExtra, null, 0, "", 43, null, "", null, null, null);
            ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
            aw0.b3.N(stringExtra2);
            this.f186947d.H(true);
            return;
        }
        aw0.t2 t2Var = new aw0.t2();
        t2Var.f9961a = stringExtra2;
        t2Var.f9976m = intExtra;
        t2Var.f9980q = stringExtra;
        t2Var.f9982s = (String) rg0.j1.u().d().l(2, "");
        t2Var.f9973j = com.tencent.mm.sdk.platformtools.x8.i1();
        t2Var.f9974k = com.tencent.mm.sdk.platformtools.x8.i1();
        t2Var.f9968e = intExtra;
        t2Var.f9967d = intExtra;
        int iQ = aw0.u2.q(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, stringExtra2, false));
        if (iQ <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "get Video size failed :" + stringExtra2, null);
            return;
        }
        t2Var.f9969f = iQ;
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, stringExtra2, false);
        int iQ2 = aw0.u2.q(strLb);
        if (iQ2 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "get Thumb size failed :" + strLb + " size:" + iQ2, null);
            return;
        }
        t2Var.f9971h = iQ2;
        t2Var.p(199);
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.G1(t2Var.h());
        i8Var.setType(43);
        i8Var.p1(1);
        if (!((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).Fa()) {
            i8Var.m1(stringExtra2);
        }
        i8Var.C1(2);
        i8Var.h1(nt0.g9.o(t2Var.h()));
        t2Var.f9977n = nt0.g9.x(i8Var);
        t2Var.n(i8Var.V0());
        aw0.m2.ya().v(t2Var, true);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "[onChattingResume]", null);
        hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().b(((com.tencent.mm.ui.chatting.adapter.k) wVar).D1, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VideoComponent", "[onChattingPause]", null);
        hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().y(((com.tencent.mm.ui.chatting.adapter.k) wVar).D1);
    }
}
