package vz4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.component.tg;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.chatting.q5;
import com.tencent.mm.ui.chatting.viewitems.ao;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.report.KV17560Reporter;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class s2 extends q5 {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f387754i;

    /* renamed from: g, reason: collision with root package name */
    public int f387755g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f387756h;

    public s2(nx4.c cVar, gt gtVar) {
        super(cVar, gtVar);
        this.f387755g = 0;
        this.f387756h = false;
        this.f387756h = gtVar.f180291a.J0() != 1;
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, i8 i8Var) {
        if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(cVar.g(), i8Var.G, null)) {
            return;
        }
        gt gtVar = this.f190063e;
        ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).aa(i8Var);
        b((d3) gtVar, view);
        if (com.tencent.mm.storage.d3.A4(i8Var.V0())) {
            return;
        }
        boolean z16 = this.f387756h;
        long jP0 = i8Var.P0();
        String strV0 = i8Var.V0();
        nf0.e eVar = nf0.i.f310828h;
        if (eVar != null) {
            fg0.l lVar = (fg0.l) eVar;
            ((rd5.t0) rd5.t0.f344539d).q(new fg0.k(lVar, jP0, z16, strV0), "KaraEvent");
        }
    }

    public final void b(d3 d3Var, View view) {
        int height;
        int width;
        i8 i8Var = d3Var.f180291a;
        com.tencent.mm.modelstat.a aVar = com.tencent.mm.modelstat.a.Click;
        nx4.c cVar = this.f190062d;
        com.tencent.mm.modelstat.b.d(i8Var, aVar, cVar.f315269q, cVar.k());
        if (2 != d3Var.R) {
            i8 i8Var2 = d3Var.f180291a;
            if (i8Var2.J0() == 0) {
                i8 i8Var3 = d3Var.f180291a;
                hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
                String strI0 = i8Var3.I0();
                ((gb0.i1) v0Var).getClass();
                aw0.t2 t2VarG = aw0.b3.g(strI0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "videoReceiverEvent video status:" + t2VarG.f9972i + " is sender:" + i8Var3.J0(), null);
                int i16 = d3Var.R;
                if (i16 == 3) {
                    c(t2VarG);
                } else if (i16 == 4) {
                    if (n8.b().F()) {
                        aw0.b3.A(i8Var3.I0());
                    } else {
                        nx4.c cVar2 = this.f190062d;
                        u7.k(cVar2.g(), cVar2.f315264l.getContentView());
                    }
                }
            }
            if (i8Var2.J0() == 1) {
                i8 i8Var4 = d3Var.f180291a;
                if (i8Var4 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DesignerClickListener", "videoSendEvent but msg is null ", null);
                    return;
                }
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.t2 t2VarG2 = aw0.m2.ya().g(i8Var4.I0());
                if (t2VarG2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DesignerClickListener", "videoSendEvent but video info is null [%s]", i8Var4.I0());
                    return;
                }
                int i17 = t2VarG2.f9972i;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", " videoSendEvent status : " + i17, null);
                int i18 = d3Var.R;
                if (i18 != 3) {
                    if (i18 != 4) {
                        if (i18 != 5) {
                            if (i18 != 6) {
                                return;
                            }
                        }
                    }
                    if (i17 == 112) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "this video come from pc weixin, user pause recv now.", null);
                        aw0.b3.A(i8Var4.I0());
                        return;
                    } else {
                        aw0.b3.B(i8Var4.I0());
                        SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
                        sendMsgFailEvent.f52095g.f213711a = i8Var4;
                        sendMsgFailEvent.e();
                        return;
                    }
                }
                if (i17 == 113) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "this video come from pc weixin, user restart now.", null);
                    c(t2VarG2);
                    return;
                }
                if (t2VarG2.k()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DesignerClickListener", "this video come from gallery, but it is illegal.", null);
                    String string = this.f190062d.g().getString(R.string.f49182k75);
                    if (i17 == 142) {
                        string = this.f190062d.g().getString(R.string.f49182k75);
                    } else if (i17 == 141) {
                        string = this.f190062d.g().getString(R.string.k76);
                    } else if (i17 == 140) {
                        string = this.f190062d.g().getString(R.string.f49181k74);
                    }
                    tw4.e1.r(this.f190062d.g(), string, this.f190062d.g().getString(R.string.jz9));
                    return;
                }
                i8Var4.unsetOmittedFailResend();
                ((k8) n8.b().v()).vb(i8Var4.getMsgId(), i8Var4, true);
                if (kc.a() - i8Var4.getCreateTime() >= 432000000) {
                    nx4.c cVar3 = this.f190062d;
                    tw4.e1.z(cVar3.g(), cVar3.q().getString(t2VarG2.f9972i == 198 ? R.string.f46460wi : R.string.f46461wj), "", cVar3.q().getString(R.string.f46455wd), cVar3.q().getString(R.string.f46319sg), new com.tencent.mm.pluginsdk.model.app.m0(i8Var4), new com.tencent.mm.pluginsdk.model.app.n0());
                    i8 i8VarCh = sn0.g0.ch(i8Var4.V0(), i8Var4.getMsgId());
                    i8VarCh.C1(5);
                    ((k8) n8.b().v()).vb(i8Var4.getMsgId(), i8VarCh, true);
                    return;
                }
                if (t2VarG2.f9972i == 198) {
                    aw0.b3.D(i8Var4.I0());
                    return;
                }
                final String strI02 = i8Var4.I0();
                ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
                aw0.b3.N(strI02);
                ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: vz4.s2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = strI02;
                        fs4.d0 d0Var = fs4.d0.f233201a;
                        if (str == null) {
                            return;
                        }
                        ((rd5.t0) rd5.t0.f344539d).b(new fs4.z(str), "MicroMsg.VideoSendReporter");
                    }
                });
                return;
            }
            return;
        }
        if (gp.b.C(this.f190062d.g()) || gp.b.v(this.f190062d.g()) || gp.b.e(this.f190062d.g())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "Voip or multitalk is running, can't do this", null);
            return;
        }
        i8 i8Var5 = d3Var.f180291a;
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
            width = view.getWidth();
            height = view.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        long msgId = i8Var5.getMsgId();
        long jP0 = i8Var5.P0();
        String strR = d3Var.f191144b;
        String str = d3Var.f191147e;
        int i19 = this.f387755g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "[ImageGalleryUI] showImgGallery", null);
        nx4.c cVar4 = this.f190062d;
        Intent intent = new Intent(cVar4.g(), (Class<?>) ImageGalleryUI.class);
        intent.putExtra("show_search_chat_content_result", ((tg) ((hx4.l1) cVar4.f315255c.a(hx4.l1.class))).f188143f);
        intent.putExtra("img_gallery_msg_id", msgId);
        intent.putExtra("key_is_biz_chat", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar4.f315255c.a(hx4.g.class))).f187075r);
        intent.putExtra("key_biz_chat_id", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar4.f315255c.a(hx4.g.class))).o0());
        intent.putExtra("img_gallery_msg_svr_id", jP0);
        intent.putExtra("img_gallery_talker", strR);
        intent.putExtra("img_gallery_chatroom_name", str);
        intent.putExtra("img_gallery_left", iArr[0]);
        intent.putExtra("img_gallery_top", iArr[1]);
        intent.putExtra("img_gallery_width", width);
        intent.putExtra("img_gallery_height", height);
        intent.putExtra("KOpenArticleSceneFromScene", 1);
        intent.putExtra("img_gallery_enter_from_chatting_ui", true);
        intent.putExtra("msg_type", i19);
        String strV = cVar4.v();
        if (i8Var5.J0() == 1) {
            strR = cVar4.r();
        }
        Bundle bundle = new Bundle();
        if (cVar4.B()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(jP0));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", strR);
        intent.putExtra("_stat_obj", bundle);
        if (i8Var5.P2()) {
            intent.putExtra("img_gallery_mp_video_click_from", 2);
        }
        KV17560Reporter kV17560ReporterC = KV17560Reporter.c(cVar4.g());
        kV17560ReporterC.f196445h = x8.q0(jP0);
        kV17560ReporterC.f196446i = com.tencent.mm.ui.report.b0.Video;
        int i26 = bundle.getInt("stat_scene", 0);
        if (i26 == 1) {
            kV17560ReporterC.f196442e = com.tencent.mm.ui.report.d0.SingleChat;
            kV17560ReporterC.b(com.tencent.mm.ui.report.c0.EnterSingleChat);
        } else if (i26 == 2) {
            kV17560ReporterC.f196442e = com.tencent.mm.ui.report.d0.GroupChat;
            kV17560ReporterC.b(com.tencent.mm.ui.report.c0.EnterGroupChat);
        }
        kV17560ReporterC.a(intent);
        ao.a(intent, cVar4.g());
        nx4.c cVar5 = this.f190062d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar5, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemVideoMvvm$VideoClickListener", "showImgGallery", "(Lcom/tencent/mm/storage/MsgInfo;JJLjava/lang/String;Ljava/lang/String;[IIII)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar5.W((Intent) arrayList.get(0));
        ie0.a.f(cVar5, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemVideoMvvm$VideoClickListener", "showImgGallery", "(Lcom/tencent/mm/storage/MsgInfo;JJLjava/lang/String;Ljava/lang/String;[IIII)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar4.f315264l.overridePendingTransition(0, 0);
        if (i8Var5.X2() && d3Var.f191144b != null) {
            com.tencent.mm.ui.chatting.a aVar2 = com.tencent.mm.ui.chatting.a.EnterFullScreen;
            PString pString = new PString();
            PString pString2 = new PString();
            if (com.tencent.mm.ui.chatting.e.b(i8Var5, pString, pString2)) {
                com.tencent.mm.ui.chatting.e.a(aVar2, i8Var5, pString.value, pString2.value);
            }
            if (d3Var.f191144b.toLowerCase().endsWith("@chatroom")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11444, 2);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11444, 1);
            }
        }
        u40.s sVar = (u40.s) ((v40.v) bv4.n0.c(v40.v.class));
        sVar.getClass();
        if (i8Var5.getMsgId() <= 0) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new u40.e(sVar, i8Var5), "c2c_origin_auto_clean");
    }

    public final void c(aw0.t2 t2Var) {
        boolean zF = n8.b().F();
        nx4.c cVar = this.f190062d;
        if (!zF) {
            u7.k(cVar.g(), cVar.f315264l.getContentView());
            return;
        }
        if (t2Var.f9972i == 198) {
            aw0.b3.C(t2Var.d());
            return;
        }
        if (!com.tencent.mm.network.v2.a(cVar.g()) && !f387754i) {
            f387754i = true;
            tw4.e1.n(cVar.g(), R.string.k77, R.string.f46545yv, new t2(this, t2Var), new u2(this));
        } else {
            String strD = t2Var.d();
            ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
            aw0.b3.M(strD);
        }
    }

    public s2(nx4.c cVar) {
        super(cVar, null);
        this.f387755g = 0;
        this.f387756h = false;
    }
}
