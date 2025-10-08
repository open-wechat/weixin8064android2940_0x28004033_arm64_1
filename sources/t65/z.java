package t65;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.gallery.i1;
import com.tencent.mm.ui.chatting.gallery.w1;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.vfs.w6;
import dl.bt;
import dl.d4;
import gl.s9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import nt0.g9;
import rg0.j1;
import tw4.e1;
import tw4.t4;

/* loaded from: classes3.dex */
public final class z implements t4 {

    /* renamed from: d */
    public final /* synthetic */ f0 f361924d;

    public z(f0 f0Var) {
        this.f361924d = f0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i17;
        String str6;
        boolean zE4;
        String strV0;
        String str7;
        int itemId = menuItem.getItemId();
        String str8 = null;
        f0 f0Var = this.f361924d;
        if (itemId == 0) {
            AppCompatActivity activity = f0Var.getActivity();
            long j16 = f0Var.f361839d;
            String str9 = f0Var.f361840e;
            kotlin.jvm.internal.o.g(activity, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageToRetransmit: " + j16, null);
                i8 i8VarN = sn0.g0.U0.n(str9, j16);
                if (i8VarN == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageToRetransmit msgInfo is null", null);
                    return;
                }
                i1 i1VarC = com.tencent.mm.ui.chatting.gallery.n0.C(i8VarN);
                if (i1VarC == i1.appimage) {
                    String strS = com.tencent.mm.ui.chatting.gallery.n0.s(i8VarN);
                    Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
                    intent.putExtra("Retr_File_Name", strS);
                    intent.putExtra("Retr_Msg_Id", i8VarN.getMsgId());
                    intent.putExtra("Retr_MsgTalker", i8VarN.V0());
                    intent.putExtra("Retr_Msg_Type", 16);
                    intent.putExtra("Retr_Msg_content", i8VarN.j());
                    intent.putExtra("Retr_Compress_Type", 0);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageToRetransmit", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity, "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageToRetransmit", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (i1VarC == i1.image) {
                    com.tencent.mm.modelimage.e0 e0VarV = w1.v(i8VarN);
                    if (e0VarV == null || e0VarV.f66876a == 0) {
                        m2.e("MicroMsg.ImageQueryComposeOp", "doRestransmitMsg fail, msgLocalId = ", null);
                        return;
                    }
                    String strX = w1.x(i8VarN, e0VarV, false);
                    if (x8.K0(strX)) {
                        m2.e("MicroMsg.ImageQueryComposeOp", "doRestransmitMsg fail, bigImgPath is null", null);
                        return;
                    }
                    if (i8VarN.J0() == 1) {
                        if (e0VarV.j()) {
                            ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
                            com.tencent.mm.modelimage.e0 e0VarD = com.tencent.mm.modelimage.f0.d(e0VarV);
                            str5 = "Retr_File_Name";
                            str = "Retr_Msg_Id";
                            str6 = "Retr_MsgTalker";
                            str3 = "Retr_Msg_Type";
                            str4 = "Retr_Compress_Type";
                            String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarN, v55.w.f378982g, e0VarD.f66880e, "", "");
                            if (e0VarD.f66876a > 0 && e0VarD.k() && w6.k(strBa)) {
                                str2 = str6;
                                i17 = 1;
                            }
                        } else {
                            str5 = "Retr_File_Name";
                            str = "Retr_Msg_Id";
                            str6 = "Retr_MsgTalker";
                            str3 = "Retr_Msg_Type";
                            str4 = "Retr_Compress_Type";
                        }
                        str2 = str6;
                        i17 = 0;
                    } else {
                        str = "Retr_Msg_Id";
                        str2 = "Retr_MsgTalker";
                        str3 = "Retr_Msg_Type";
                        str4 = "Retr_Compress_Type";
                        if (e0VarV.k() && e0VarV.j()) {
                            ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
                            com.tencent.mm.modelimage.e0 e0VarD2 = com.tencent.mm.modelimage.f0.d(e0VarV);
                            str5 = "Retr_File_Name";
                            String strBa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarN, v55.w.f378982g, e0VarD2.f66880e, "", "");
                            if (e0VarD2.f66876a > 0 && e0VarD2.k() && w6.k(strBa2)) {
                                i17 = 1;
                            }
                        } else {
                            str5 = "Retr_File_Name";
                        }
                        i17 = 0;
                    }
                    Intent intent2 = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
                    intent2.putExtra(str5, strX);
                    intent2.putExtra(str, j16);
                    intent2.putExtra(str2, i8VarN.V0());
                    intent2.putExtra(str3, 0);
                    intent2.putExtra(str4, i17);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageToRetransmit", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(activity, "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageToRetransmit", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                return;
            }
            return;
        }
        if (itemId == 1) {
            AppCompatActivity activity2 = f0Var.getActivity();
            long j17 = f0Var.f361839d;
            String str10 = f0Var.f361840e;
            kotlin.jvm.internal.o.g(activity2, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageDownload: " + j17 + ' ' + str10, null);
                i8 i8VarN2 = sn0.g0.U0.n(str10, j17);
                if (i8VarN2 == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageDownload msgInfo is null", null);
                    return;
                } else {
                    com.tencent.mm.ui.chatting.gallery.n0.k(activity2, i8VarN2, true, null);
                    return;
                }
            }
            return;
        }
        if (itemId == 2) {
            AppCompatActivity activity3 = f0Var.getActivity();
            long j18 = f0Var.f361839d;
            String str11 = f0Var.f361840e;
            kotlin.jvm.internal.o.g(activity3, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageToFav: " + j18, null);
                i8 i8VarN3 = sn0.g0.U0.n(str11, j18);
                if (i8VarN3 == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageToFav msgInfo is null", null);
                    return;
                }
                oq4.l.g("favorite");
                DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                x1.k(doFavoriteEvent, i8VarN3);
                d4 d4Var = doFavoriteEvent.f51437g;
                d4Var.f212565i = activity3;
                d4Var.f212569m = 44;
                doFavoriteEvent.e();
                if (doFavoriteEvent.f51438h.f212683a == 0) {
                    ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).da(i8VarN3);
                    return;
                }
                return;
            }
            return;
        }
        if (itemId == 5) {
            AppCompatActivity activity4 = f0Var.getActivity();
            long j19 = f0Var.f361839d;
            String str12 = f0Var.f361840e;
            kotlin.jvm.internal.o.g(activity4, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageLocateToChat: " + j19, null);
                i8 i8VarN4 = sn0.g0.U0.n(str12, j19);
                if (i8VarN4 == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageLocateToChat msgInfo is null", null);
                    return;
                }
                Intent intent3 = new Intent(activity4, (Class<?>) ChattingUI.class);
                intent3.putExtra("Chat_User", i8VarN4.V0());
                intent3.putExtra("finish_direct", true);
                intent3.putExtra("show_search_chat_content_result", true);
                intent3.putExtra("show_footer_for_search_chat_result", true);
                intent3.putExtra("key_is_biz_chat", false);
                intent3.putExtra("key_biz_chat_id", 0);
                intent3.putExtra("need_hight_item", true);
                intent3.putExtra("msg_local_id", j19);
                intent3.putExtra("img_gallery_enter_from_chatting_ui", true);
                intent3.putExtra("SELECTION_TOP_OFFSET", is4.a.b(activity4, 120));
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent3);
                Collections.reverse(arrayList3);
                ie0.a.d(activity4, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageLocateToChat", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity4.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(activity4, "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageLocateToChat", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            return;
        }
        if (itemId == 6) {
            AppCompatActivity activity5 = f0Var.getActivity();
            long j26 = f0Var.f361839d;
            String str13 = f0Var.f361840e;
            kotlin.jvm.internal.o.g(activity5, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageToEdit: " + j26, null);
                i8 i8VarN5 = sn0.g0.U0.n(str13, j26);
                if (i8VarN5 == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageToEdit msgInfo is null", null);
                    return;
                }
                com.tencent.mm.modelimage.e0 e0VarV2 = w1.v(i8VarN5);
                kotlin.jvm.internal.o.f(e0VarV2, "getImgInfo(...)");
                String strX2 = w1.x(i8VarN5, e0VarV2, false);
                m2.j("MicroMsg.ImageQueryComposeOp", "edit image path:%s msgId:%s", strX2, Long.valueOf(i8VarN5.getMsgId()));
                RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(strX2, "");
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
                gi3.i.f247264a.f(activity5, 17, R.anim.e0, -1, recordConfigProviderB, 1, 2);
                return;
            }
            return;
        }
        if (itemId == 7) {
            if (i9.ContextTranslate.k(f0Var.getActivity(), null)) {
                f0Var.getClass();
                if (j1.d().o() == 6 || j1.d().o() == 4) {
                    f0Var.f361847o = x0.f361921e;
                    f0Var.G3();
                } else {
                    e1.r(f0Var.getActivity(), f0Var.getString(R.string.wu), "");
                }
                AppCompatActivity activity6 = f0Var.getActivity();
                long j27 = f0Var.f361839d;
                String str14 = f0Var.f361840e;
                kotlin.jvm.internal.o.g(activity6, "activity");
                if (yo.p.f438033b != null) {
                    m2.j("MicroMsg.ImageQueryComposeOp", "dealImageTranslate: " + j27, null);
                    i8 i8VarN6 = sn0.g0.U0.n(str14, j27);
                    if (i8VarN6 == null) {
                        m2.e("MicroMsg.ImageQueryComposeOp", "dealImageTranslate msgInfo is null", null);
                        return;
                    }
                    yx4.w wVar = yx4.b.f440280e;
                    if (wVar == null) {
                        m2.e("MicroMsg.ImageQueryComposeOp", "dealImageTranslate scanTransImag is null", null);
                        return;
                    }
                    wVar.f440325a = nt0.w1.s().hashCode() + ((int) System.currentTimeMillis());
                    wVar.f440326b = activity6;
                    wVar.f440327c = i8VarN6;
                    wVar.f440329e = w1.v(i8VarN6);
                    if (com.tencent.mm.ui.chatting.gallery.n0.K(i8VarN6)) {
                        String strX3 = w1.x(i8VarN6, wVar.f440329e, false);
                        kotlin.jvm.internal.o.f(strX3, "getImgPath(...)");
                        wVar.f440328d = strX3;
                    } else if (com.tencent.mm.ui.chatting.gallery.n0.H(i8VarN6)) {
                        String strS2 = com.tencent.mm.ui.chatting.gallery.n0.s(i8VarN6);
                        kotlin.jvm.internal.o.f(strS2, "getAppImgPath(...)");
                        wVar.f440328d = strS2;
                    }
                    s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(wVar.f440328d);
                    if (s9VarIa == null || !w6.k(s9VarIa.field_resultFile)) {
                        m2.j("MicroMsg.ScanTransImageUtil", "try to translate img %s, sessionId %d", wVar.f440328d, Integer.valueOf(wVar.f440325a));
                        ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
                        bt btVar = scanTranslationEvent.f52084g;
                        btVar.f212438a = 1;
                        btVar.f212440c = wVar.f440328d;
                        btVar.f212439b = wVar.f440325a;
                        scanTranslationEvent.e();
                        return;
                    }
                    Intent className = new Intent().setClassName(activity6, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                    kotlin.jvm.internal.o.f(className, "setClassName(...)");
                    className.putExtra("original_file_path", wVar.f440328d);
                    className.putExtra("msg_id", i8VarN6.getMsgId());
                    className.putExtra("msg_talker", i8VarN6.V0());
                    className.putExtra("translate_source", 4);
                    com.tencent.mm.modelimage.e0 e0Var = wVar.f440329e;
                    if (e0Var != null) {
                        className.putExtra("fileid", e0Var.f());
                        com.tencent.mm.modelimage.e0 e0Var2 = wVar.f440329e;
                        kotlin.jvm.internal.o.d(e0Var2);
                        className.putExtra("aeskey", e0Var2.d());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(className);
                    Collections.reverse(arrayList4);
                    ie0.a.d(activity6, arrayList4.toArray(), "com/tencent/mm/ui/chatting/gallery/query/ScanTransImage", "startImageTrans", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity6.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(activity6, "com/tencent/mm/ui/chatting/gallery/query/ScanTransImage", "startImageTrans", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity6.finish();
                    activity6.overridePendingTransition(R.anim.p, R.anim.p);
                    return;
                }
                return;
            }
            return;
        }
        if (itemId == 9) {
            yo.p.f438032a.a(f0Var.f361839d, f0Var.f361840e, f0Var.getActivity(), 1);
            return;
        }
        if (itemId != 10) {
            return;
        }
        long j28 = f0Var.f361839d;
        String str15 = f0Var.f361840e;
        if (yo.p.f438033b != null) {
            m2.j("MicroMsg.ImageQueryComposeOp", "getMsgIsFromChatRoom: " + j28, null);
            i8 i8VarN7 = sn0.g0.U0.n(str15, j28);
            if (i8VarN7 == null) {
                m2.e("MicroMsg.ImageQueryComposeOp", "dealImageTranslate msgInfo is null", null);
                zE4 = false;
            } else {
                zE4 = d3.E4(i8VarN7.V0());
            }
        } else {
            zE4 = false;
        }
        int i18 = zE4 ? 4 : 3;
        if (f0Var.f361848p == null) {
            f0Var.f361848p = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).aa(f0Var.getActivity(), i18);
            AppCompatActivity activity7 = f0Var.getActivity();
            kotlin.jvm.internal.o.g(activity7, "activity");
            MMViewPager mMViewPager = ((l) d05.z.f207384a.a(activity7).a(l.class)).f361868e;
            if (mMViewPager != null) {
                ym3.c cVar = f0Var.f361848p;
                kotlin.jvm.internal.o.d(cVar);
                ((qn3.l) cVar).f338239e = mMViewPager;
            }
        }
        xm3.o oVar = new xm3.o();
        oVar.f425342c = f0Var.f361839d;
        oVar.f425343d = f0Var.f361840e;
        oVar.f425346g = i18;
        oVar.f425340a = System.currentTimeMillis();
        oVar.f425341b = 3;
        oVar.f425351l = false;
        oVar.f425352m = true;
        oVar.f425353n = 201;
        long j29 = f0Var.f361839d;
        String str16 = f0Var.f361840e;
        if (yo.p.f438033b != null) {
            m2.j("MicroMsg.ImageQueryComposeOp", "getMsgUsername: " + j29, null);
            i8 i8VarN8 = sn0.g0.U0.n(str16, j29);
            if (i8VarN8 == null) {
                m2.e("MicroMsg.ImageQueryComposeOp", "getMsgUsername msgInfo is null", null);
                str8 = "";
            } else {
                if (i8VarN8.J0() == 1) {
                    strV0 = nt0.w1.s();
                    kotlin.jvm.internal.o.f(strV0, "getUsernameFromUserInfo(...)");
                } else {
                    if (zE4) {
                        strV0 = g9.s(i8VarN8.j());
                        str7 = "getGroupChatMsgTalker(...)";
                    } else {
                        strV0 = i8VarN8.V0();
                        str7 = "getTalker(...)";
                    }
                    kotlin.jvm.internal.o.f(strV0, str7);
                }
                str8 = strV0;
            }
        }
        oVar.f425354o.f425339a = str8 != null ? str8 : "";
        AppCompatActivity activity8 = f0Var.getActivity();
        kotlin.jvm.internal.o.g(activity8, "activity");
        WxImageView wxImageViewB3 = ((l) d05.z.f207384a.a(activity8).a(l.class)).B3();
        if (wxImageViewB3 != null) {
            ym3.c cVar2 = f0Var.f361848p;
            kotlin.jvm.internal.o.d(cVar2);
            ((qn3.l) cVar2).a(wxImageViewB3);
        }
        xm3.l lVar = new xm3.l();
        lVar.f425338b = true;
        f0Var.G3();
        ym3.c cVar3 = f0Var.f361848p;
        kotlin.jvm.internal.o.d(cVar3);
        f0Var.f361849q = ((qn3.l) cVar3).i(oVar, lVar, f0Var.f361851s);
        f0Var.f361850r = x0.f361921e;
    }
}
