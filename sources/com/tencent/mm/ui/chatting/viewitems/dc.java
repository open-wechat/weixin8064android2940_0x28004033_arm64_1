package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class dc extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190805s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44659wu);
        xb xbVar = new xb();
        xbVar.a(ziVar, false);
        ziVar.setTag(xbVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        String str;
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        String strJ = i8Var.j();
        String str2 = null;
        rn0.q qVarU = strJ != null ? rn0.q.u(strJ) : null;
        int itemId = menuItem.getItemId();
        if (itemId != 111) {
            if (itemId != 131) {
                return false;
            }
            ec.a(cVar, menuItem, i8Var);
            return false;
        }
        if (qVarU != null && (str = qVarU.f347459o) != null && str.length() > 0 && (dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o)) != null) {
            str2 = dVarO0.field_fileFullPath;
        }
        Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", i8Var.j());
        intent.putExtra("Retr_File_Name", str2);
        intent.putExtra("Retr_Msg_Type", 16);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgToImg", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgToImg", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgToImg", "[onCreateContextMenu] v is null", null);
            return false;
        }
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgToImg", "[onCreateContextMenu] tag is null", null);
            return false;
        }
        int iC = gtVar.c();
        i8Var.j();
        rn0.q qVarU = rn0.q.u(nt0.g9.l(this.f190805s.B(), i8Var.j(), i8Var.J0()));
        if (qVarU != null) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str = qVarU.f347415d;
            ((cs.c) i0Var).getClass();
            if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(str, false, false)) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 111, 0, this.f190805s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
        }
        oq4.l.g("favorite");
        g4Var.c(iC, 116, 0, this.f190805s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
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
        if (!i8Var.w2() && i8Var.r2() && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f190805s) && a0.F(i8Var.V0()))) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        if (!this.f190805s.D()) {
            g4Var.c(iC, 100, 0, this.f190805s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int i16;
        int i17;
        if (view == null) {
            return true;
        }
        String strJ = i8Var.j();
        rn0.q qVarU = strJ != null ? rn0.q.u(strJ) : null;
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgToImg", "content is null", null);
            return true;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int width = view.getWidth();
        int height = view.getHeight();
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (mVarI != null) {
            i16 = height;
            i17 = width;
            com.tencent.mm.ui.chatting.l5.d(cVar, qVarU, nt0.w1.s(), mVarI, i8Var.P0(), cVar.v());
        } else {
            i16 = height;
            i17 = width;
        }
        String str2 = qVarU.f347459o;
        if (str2 == null || str2.length() <= 0) {
            String str3 = qVarU.f347439j;
            if (str3 == null || str3.length() <= 0) {
                return false;
            }
            String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVarU.f347439j, StateEvent.Name.MESSAGE);
            PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVarU.f347415d);
            com.tencent.mm.ui.chatting.l5.k(cVar, strAa, strAa, packageInfoG == null ? null : packageInfoG.versionName, packageInfoG == null ? 0 : packageInfoG.versionCode, qVarU.f347415d, false, i8Var.getMsgId(), i8Var.P0(), i8Var, qVarU, w(cVar, i8Var));
            return false;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o);
        if (dVarO0 == null) {
            return false;
        }
        if (i8Var.J0() == 1) {
            String str4 = dVarO0.field_fileFullPath;
            if (!com.tencent.mm.vfs.w6.k(str4)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgToImg", "onItemClick::bigImgPath: %s, msgId: %d, msgSvrId: %d", str4, Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
                Intent intent = new Intent();
                intent.setClassName(cVar.g(), "com.tencent.mm.ui.chatting.ResourcesExceedUI");
                intent.putExtra("clean_view_type", 1);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgToImg", "onItemClick", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                cVar.W((Intent) arrayList.get(0));
                ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgToImg", "onItemClick", "(Landroid/view/View;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (str4 != null && !str4.equals("") && com.tencent.mm.vfs.w6.k(str4)) {
                long msgId = i8Var.getMsgId();
                long jP0 = i8Var.P0();
                String strV0 = i8Var.V0();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgToImg", "[ImageGalleryUI] enter", null);
                Intent intent2 = new Intent(this.f190805s.g(), (Class<?>) ImageGalleryUI.class);
                intent2.putExtra("img_gallery_msg_id", msgId);
                intent2.putExtra("img_gallery_talker", strV0);
                intent2.putExtra("img_gallery_left", iArr[0]);
                intent2.putExtra("img_gallery_top", iArr[1]);
                intent2.putExtra("img_gallery_width", i17);
                intent2.putExtra("img_gallery_height", i16);
                String strV = this.f190805s.v();
                String strW = w(this.f190805s, i8Var);
                Bundle bundle = new Bundle();
                if (this.f190805s.B()) {
                    bundle.putInt("stat_scene", 2);
                } else {
                    bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
                }
                bundle.putString("stat_msg_id", "msg_" + Long.toString(jP0));
                bundle.putString("stat_chat_talker_username", strV);
                bundle.putString("stat_send_msg_user", strW);
                intent2.putExtra("_stat_obj", bundle);
                ao.a(intent2, this.f190805s.g());
                nx4.c cVar2 = this.f190805s;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(cVar2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgToImg", "showImg", "(Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                cVar2.W((Intent) arrayList2.get(0));
                ie0.a.f(cVar2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgImg$ChattingItemAppMsgToImg", "showImg", "(Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            cVar.H(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x012c  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r26, nx4.c r27, com.tencent.mm.storage.i8 r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.dc.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
