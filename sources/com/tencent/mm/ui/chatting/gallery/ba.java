package com.tencent.mm.ui.chatting.gallery;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.pointers.PString;
import java.util.ArrayList;
import wq4.u26;

/* loaded from: classes3.dex */
public class ba implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga f188820d;

    public ba(ga gaVar) {
        this.f188820d = gaVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() != null && (view.getTag() instanceof com.tencent.mm.storage.i8)) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) view.getTag();
            com.tencent.mm.ui.chatting.a aVar = com.tencent.mm.ui.chatting.a.EnterCompleteVideo;
            PString pString = new PString();
            PString pString2 = new PString();
            if (com.tencent.mm.ui.chatting.e.b(i8Var, pString, pString2)) {
                com.tencent.mm.ui.chatting.e.a(aVar, i8Var, pString.value, pString2.value);
            }
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String strI0 = i8Var.I0();
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(strI0);
            u26 u26Var = t2VarG.E;
            if (u26Var != null && !yy0.t1.b(u26Var.f411249d)) {
                String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false);
                Intent intent = new Intent();
                intent.putExtra("KFromTimeLine", false);
                intent.putExtra("KStremVideoUrl", u26Var.f411249d);
                intent.putExtra("KThumUrl", u26Var.f411254i);
                intent.putExtra("KThumbPath", strLb);
                intent.putExtra("KMediaId", "fakeid_" + i8Var.getMsgId());
                intent.putExtra("KMediaVideoTime", u26Var.f411250e);
                intent.putExtra("KMediaTitle", u26Var.f411253h);
                intent.putExtra("StreamWording", u26Var.f411251f);
                intent.putExtra("StremWebUrl", u26Var.f411252g);
                String strV0 = i8Var.V0();
                boolean zE4 = com.tencent.mm.storage.d3.E4(strV0);
                String strS = zE4 ? nt0.g9.s(i8Var.j()) : strV0;
                intent.putExtra("KSta_StremVideoAduxInfo", u26Var.f411255m);
                intent.putExtra("KSta_StremVideoPublishId", u26Var.f411256n);
                intent.putExtra("KSta_SourceType", 1);
                intent.putExtra("KSta_Scene", (zE4 ? com.tencent.mm.ui.chatting.b.TalkChat : com.tencent.mm.ui.chatting.b.Chat).f186845d);
                intent.putExtra("KSta_FromUserName", strS);
                intent.putExtra("KSta_ChatName", strV0);
                intent.putExtra("KSta_MsgId", i8Var.P0());
                intent.putExtra("KSta_SnsStatExtStr", t2VarG.F);
                if (zE4) {
                    intent.putExtra("KSta_ChatroomMembercount", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(strV0));
                }
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_new_stream_video, 1);
                ga gaVar = this.f188820d;
                if (iSa > 0) {
                    oq4.l.j(gaVar.f188952b.f189142g.getContext(), "sns", ".ui.SnsAdStreamVideoPlayUI", intent, null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryViewHolder", "use new stream video play UI", null);
                } else {
                    oq4.l.j(gaVar.f188952b.f189142g.getContext(), "sns", ".ui.VideoAdPlayerUI", intent, null);
                }
            } else if (u26Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(u26Var.f411251f) && !com.tencent.mm.sdk.platformtools.x8.K0(u26Var.f411252g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryViewHolder", "moreBtn click,opening " + u26Var.f411252g, null);
                Intent intent2 = new Intent();
                Bundle bundle = new Bundle();
                bundle.putString("key_snsad_statextstr", t2VarG.F);
                intent2.putExtra("jsapiargs", bundle);
                intent2.putExtra("rawUrl", u26Var.f411252g);
                intent2.putExtra("useJs", true);
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new aa(this, intent2));
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
