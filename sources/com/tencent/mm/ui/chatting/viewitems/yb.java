package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class yb extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f193107s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.v_);
        xb xbVar = new xb();
        xbVar.a(ziVar, true);
        ziVar.setTag(xbVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var) {
        String str;
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        String strJ = i8Var.j();
        rn0.q qVarU = strJ != null ? rn0.q.u(strJ) : null;
        int itemId = menuItem.getItemId();
        if (itemId != 111) {
            if (itemId != 131) {
                return false;
            }
            ec.a(cVar, menuItem, i8Var);
            return false;
        }
        final String str2 = (qVarU == null || (str = qVarU.f347459o) == null || str.length() <= 0 || (dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o)) == null) ? null : dVarO0.field_fileFullPath;
        if (i8Var.C2() || com.tencent.mm.ui.chatting.component.w3.b(i8Var, str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFromImg", "img is expired or clean!!!", null);
            tw4.e1.s(cVar.g(), cVar.g().getString(R.string.g0_), cVar.g().getString(R.string.f46545yv), new ac(this));
            return false;
        }
        new com.tencent.mm.sdk.platformtools.q3().post(new bc(this, i8Var));
        com.tencent.mm.ui.chatting.manager.z.a(i8Var, cVar.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.yb$$a
            @Override // java.lang.Runnable
            public final void run() {
                nx4.c cVar2 = cVar;
                Intent intent = new Intent(cVar2.g(), (Class<?>) MsgRetransmitUI.class);
                intent.putExtra("Retr_File_Name", str2);
                boolean zB = cVar2.B();
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                intent.putExtra("Retr_Msg_content", nt0.g9.l(zB, i8Var2.j(), i8Var2.J0()));
                intent.putExtra("Retr_Msg_Type", 16);
                intent.putExtra("Retr_Msg_Id", i8Var2.getMsgId());
                intent.putExtra("Retr_MsgTalker", i8Var2.V0());
                intent.putExtra("scene_from", 17);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(cVar2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "lambda$onContextItemSelected$0", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Ljava/lang/String;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                cVar2.W((Intent) arrayList.get(0));
                ie0.a.f(cVar2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "lambda$onContextItemSelected$0", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Ljava/lang/String;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        });
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (view != null && i8Var != null) {
            int iC = ((gt) view.getTag()).c();
            com.tencent.mm.pluginsdk.model.app.t0.r(nt0.g9.l(this.f193107s.B(), i8Var.j(), i8Var.J0()));
            rn0.q qVarU = rn0.q.u(nt0.g9.l(this.f193107s.B(), i8Var.j(), i8Var.J0()));
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str = qVarU.f347415d;
            ((cs.c) i0Var).getClass();
            if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(str, false, false)) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 111, 0, this.f193107s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, this.f193107s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (i8Var.S0() != 5) {
                MenuItem menuItemC = g4Var.c(iC, 131, 0, view.getContext().getString(R.string.b2d), R.raw.icons_filled_pencil);
                int[] iArr = new int[2];
                int width = view.getWidth();
                int height = view.getHeight();
                view.getLocationInWindow(iArr);
                Intent intent = new Intent();
                intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]);
                ((tw4.h4) menuItemC).A = intent;
            }
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            long msgId = i8Var.getMsgId();
            dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            d6Var.f212577a = msgId;
            d6Var.f212578b = i8Var.V0();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                g4Var.c(iC, 129, 0, view.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
            }
            if (nt0.s9.z(i8Var)) {
                g4Var.clear();
            }
            if (!this.f193107s.D()) {
                g4Var.c(iC, 100, 0, this.f193107s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int height;
        int i16;
        int i17;
        int i18;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        String strL = nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0());
        rn0.q qVarU = strL != null ? rn0.q.u(strL) : null;
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFromImg", "content is null", null);
            return true;
        }
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationInWindow(iArr);
            int width = view.getWidth();
            height = view.getHeight();
            i16 = width;
        } else {
            height = 0;
            i16 = 0;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG == null || !mVarG.k()) {
            i17 = height;
            i18 = i16;
        } else {
            i17 = height;
            i18 = i16;
            com.tencent.mm.ui.chatting.l5.d(cVar, qVarU, a0.p(cVar, i8Var), mVarG, i8Var.P0(), cVar.v());
        }
        String str2 = qVarU.f347459o;
        if (str2 == null || str2.length() <= 0) {
            String str3 = qVarU.f347439j;
            if (str3 != null && str3.length() > 0) {
                String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVarU.f347439j, StateEvent.Name.MESSAGE);
                PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVarU.f347415d);
                com.tencent.mm.ui.chatting.l5.k(cVar, strAa, strAa, packageInfoG == null ? null : packageInfoG.versionName, packageInfoG == null ? 0 : packageInfoG.versionCode, qVarU.f347415d, false, i8Var.getMsgId(), i8Var.P0(), i8Var, qVarU, w(cVar, i8Var));
            }
        } else {
            com.tencent.mm.pluginsdk.model.app.d dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o);
            if (dVarO0 != null && dVarO0.y0()) {
                String str4 = dVarO0.field_fileFullPath;
                if (!com.tencent.mm.vfs.w6.k(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFromImg", "Img not exist, bigImgPath: %s, msgId: %d, msgSvrId: %d", str4, Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
                    Intent intent = new Intent();
                    intent.setClassName(cVar.g(), "com.tencent.mm.ui.chatting.ResourcesExceedUI");
                    intent.putExtra("clean_view_type", 1);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "onItemClick", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cVar.W((Intent) arrayList.get(0));
                    ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "onItemClick", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return true;
                }
                if (str4 != null && !str4.equals("") && com.tencent.mm.vfs.w6.k(str4)) {
                    long msgId = i8Var.getMsgId();
                    long jP0 = i8Var.P0();
                    String strV0 = i8Var.V0();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFromImg", "[ImageGalleryUI] enter", null);
                    Intent intent2 = new Intent(this.f193107s.g(), (Class<?>) ImageGalleryUI.class);
                    intent2.putExtra("img_gallery_msg_id", msgId);
                    intent2.putExtra("img_gallery_talker", strV0);
                    intent2.putExtra("img_gallery_left", iArr[0]);
                    intent2.putExtra("img_gallery_top", iArr[1]);
                    intent2.putExtra("img_gallery_width", i18);
                    intent2.putExtra("img_gallery_height", i17);
                    String strV = this.f193107s.v();
                    String strW = w(this.f193107s, i8Var);
                    Bundle bundle = new Bundle();
                    if (this.f193107s.B()) {
                        bundle.putInt("stat_scene", 2);
                    } else {
                        bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
                    }
                    bundle.putString("stat_msg_id", "msg_" + Long.toString(jP0));
                    bundle.putString("stat_chat_talker_username", strV);
                    bundle.putString("stat_send_msg_user", strW);
                    intent2.putExtra("_stat_obj", bundle);
                    ao.a(intent2, this.f193107s.g());
                    nx4.c cVar2 = this.f193107s;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(cVar2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "showImg", "(Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cVar2.W((Intent) arrayList2.get(0));
                    ie0.a.f(cVar2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "showImg", "(Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } else if (i8Var.J0() == 0) {
                long msgId2 = i8Var.getMsgId();
                String strV02 = i8Var.V0();
                Intent intent3 = new Intent();
                intent3.setClassName(this.f193107s.g(), "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
                intent3.putExtra("app_msg_id", msgId2);
                intent3.putExtra("msg_talker", strV02);
                nx4.c cVar3 = this.f193107s;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent3);
                Collections.reverse(arrayList3);
                ie0.a.d(cVar3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "doGetMsgImg", "(JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                cVar3.W((Intent) arrayList3.get(0));
                ie0.a.f(cVar3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgFromImg", "doGetMsgImg", "(JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        nx4.c cVar2;
        xb xbVar;
        com.tencent.mm.storage.i8 i8Var2;
        String str2;
        int i16;
        com.tencent.mm.pluginsdk.model.app.m mVar;
        rn0.q qVar;
        String str3;
        xb xbVar2 = (xb) g0Var;
        this.f193107s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str4 = qVarU.f347415d;
            int i17 = qVarU.F;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str4, i17);
            if (mVarH != null) {
                n(cVar, qVarU, i8Var);
            }
            String str5 = (mVarH == null || (str3 = mVarH.field_appName) == null || str3.trim().length() <= 0) ? qVarU.G : mVarH.field_appName;
            String str6 = qVarU.f347415d;
            if (str6 == null || str6.length() <= 0 || !com.tencent.mm.ui.chatting.l5.t(str5)) {
                xbVar2.f193030c.setVisibility(8);
            } else {
                xbVar2.f193030c.setText(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarH, str5));
                xbVar2.f193030c.setVisibility(0);
                if (mVarH == null || !mVarH.k()) {
                    com.tencent.mm.ui.chatting.l5.o(cVar, xbVar2.f193030c, qVarU.f347415d);
                } else {
                    com.tencent.mm.ui.chatting.l5.m(cVar, xbVar2.f193030c, i8Var, qVarU, mVarH.field_packageName, i8Var.P0());
                }
                com.tencent.mm.ui.chatting.l5.s(cVar, xbVar2.f193030c, qVarU.f347415d);
            }
            String str7 = qVarU.f347495x;
            if (str7 == null || str7.length() == 0) {
                xbVar2.f193033f.setVisibility(8);
            } else {
                xbVar2.f193033f.setVisibility(0);
                C(cVar, xbVar2.f193033f, gt.a(qVarU.f347495x));
            }
            if (qVarU.f347435i != 2) {
                i16 = 0;
                mVar = mVarH;
                qVar = qVarU;
                xbVar = xbVar2;
                i8Var2 = i8Var;
            } else {
                xbVar2.f193029b.setVisibility(0);
                com.tencent.mm.pluginsdk.model.app.d dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o);
                String strI0 = i8Var.I0();
                Boolean bool = Boolean.FALSE;
                if (dVarO0 != null) {
                    str2 = dVarO0.field_fileFullPath;
                    bool = Boolean.TRUE;
                } else {
                    str2 = strI0;
                }
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                i16 = 0;
                mVar = mVarH;
                String str8 = str2;
                qVar = qVarU;
                xbVar = xbVar2;
                i8Var2 = i8Var;
                if (!com.tencent.mm.modelimage.c2.ya().G6(i8Var, xbVar2.f193029b, str8, bool.booleanValue(), is4.a.g(cVar.g()), qVarU.P, qVarU.O, true, R.drawable.bzt, xbVar2.f193035h, R.drawable.f37950lw, 1, true, null)) {
                    xbVar.f193029b.setImageResource(R.raw.chatfrom_bg_pic);
                    xbVar.f193029b.post(new zb(this, xbVar));
                }
            }
            if (cVar.B() || !((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Pa(mVar)) {
                cVar2 = cVar;
                xbVar.f193034g.setVisibility(8);
            } else {
                xbVar.f193034g.setVisibility(i16);
                xbVar.f193033f.setVisibility(8);
                ImageView imageView = xbVar.f193034g;
                gt gtVar = new gt();
                gtVar.f191165w = qVar;
                gtVar.f180291a = i8Var2;
                cVar2 = cVar;
                com.tencent.mm.ui.chatting.l5.l(cVar2, imageView, gtVar);
            }
        } else {
            cVar2 = cVar;
            xbVar = xbVar2;
            i8Var2 = i8Var;
        }
        xbVar.clickArea.setTag(new gt(i8Var2, cVar.B(), xbVar, null));
        xbVar.clickArea.setOnClickListener(s(cVar2));
        xbVar.clickArea.setOnLongClickListener(q(cVar2));
        xbVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar2.f315255c.a(hx4.w.class))).f186784s1);
    }
}
