package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.os.Looper;
import com.tencent.mm.autogen.events.ExtTranslateVoiceEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import dl.ds;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class RevokeMsgListener extends IListener<RevokeMsgEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final jb f186673d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f186674e;

    public RevokeMsgListener(jb jbVar, Activity activity) {
        super(com.tencent.mm.app.b0.f50648d);
        this.f186673d = null;
        this.f186673d = jbVar;
        this.f186674e = new WeakReference(activity);
        this.__eventId = 675629679;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
        Activity activity = (Activity) this.f186674e.get();
        jb jbVar = this.f186673d;
        if (jbVar != null && revokeMsgEvent != null && activity != null) {
            ds dsVar = revokeMsgEvent.f52060g;
            long j16 = dsVar.f212649a;
            String str = dsVar.f212650b;
            com.tencent.mm.storage.i8 i8Var = dsVar.f212652d;
            if (i8Var == null || i8Var.getMsgId() <= 0) {
                i8Var = dsVar.f212652d;
            }
            if (i8Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RevokeMsgListener", "in callback msgInfo null", null);
            } else {
                int type = i8Var.getType();
                if (type != 3) {
                    if (type == 34) {
                        ExtTranslateVoiceEvent extTranslateVoiceEvent = new ExtTranslateVoiceEvent();
                        extTranslateVoiceEvent.f51561g.f214561c = 1;
                        extTranslateVoiceEvent.e();
                    } else if (type == 43 || type == 62) {
                        Looper.myLooper();
                        rg0.j1.e().a();
                        int iOrdinal = jbVar.ordinal();
                        if (iOrdinal == 0) {
                            d(i8Var);
                        } else if (iOrdinal == 2) {
                            d(i8Var);
                            if (activity instanceof ImageGalleryUI) {
                                ImageGalleryUI imageGalleryUI = (ImageGalleryUI) activity;
                                if (imageGalleryUI.f188641h != null && com.tencent.mm.ui.chatting.gallery.n0.O(i8Var) && i8Var.getMsgId() == imageGalleryUI.f188641h.w().getMsgId()) {
                                    int iA7 = imageGalleryUI.A7();
                                    imageGalleryUI.L7();
                                    if (imageGalleryUI.D1 != null) {
                                        imageGalleryUI.L7();
                                        imageGalleryUI.D1.post(new com.tencent.mm.ui.chatting.gallery.k7(imageGalleryUI, iA7));
                                    }
                                    tw4.e1.F(activity, str, "", false, new ib(this, activity));
                                }
                            }
                        }
                    }
                } else if (jbVar.ordinal() == 1) {
                    if (i8Var.getMsgId() > 0) {
                        try {
                            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(hu0.x1.b("downimg", i8Var.getCreateTime(), i8Var.V0(), "" + i8Var.getMsgId()));
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RevokeMsgListener", "[oneliang][revokeMsgImage] cancel result:%s", Boolean.TRUE);
                            nt0.n8.e().c(109);
                            com.tencent.mm.modelimage.e0 e0VarV = com.tencent.mm.ui.chatting.gallery.w1.v(i8Var);
                            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                            com.tencent.mm.modelimage.c2.ga().e(e0VarV.f66876a, p53.k1.a(i8Var), 1);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RevokeMsgListener", e16, "[oneliang][revokeMsgImage] cancel failure:%s", e16.getMessage());
                        }
                    }
                    if (activity instanceof ImageGalleryUI) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RevokeMsgListener", "[oneliang][revokeMsgImage] image gallery ui,msg id is:%s,downloadingImageMsgId: %s", Long.valueOf(j16), Long.valueOf(((ImageGalleryUI) activity).H2));
                    }
                }
            }
        }
        return false;
    }

    public final void d(com.tencent.mm.storage.i8 i8Var) {
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        if (t2VarG != null) {
            try {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(hu0.x1.b("downvideo", t2VarG.f9973j, t2VarG.h(), t2VarG.d()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RevokeMsgListener", "ashutest::[oneliang][revokeMsgVideo] cancel result:%s", Boolean.TRUE);
                aw0.n3 n3VarCa = aw0.m2.Ca();
                n3VarCa.getClass();
                rg0.j1.d().d(n3VarCa.f9845u);
                n3VarCa.n();
                nt0.g9.e(i8Var, true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RevokeMsgListener", e16, "[oneliang][revokeMsgVideo] chatting item video,cancel failure:%s", e16.getMessage());
            }
        }
    }
}
