package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;

/* loaded from: classes7.dex */
public class xn extends a0 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44633w0);
        wn wnVar = new wn(this);
        wnVar.a(ziVar);
        ziVar.setTag(wnVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        menuItem.getItemId();
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        g4Var.c(((gt) view.getTag()).c(), 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicrMsg.ChattingItemHardDeviceMsgLike", "hy: user clicked on the like item", null);
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicrMsg.ChattingItemHardDeviceMsgLike", "onItemClick, msg is null.", null);
            return false;
        }
        String strX1 = i8Var.X1();
        rn0.q qVarU = rn0.q.u(strX1);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicrMsg.ChattingItemHardDeviceMsgLike", "onItemClick, content is null.", null);
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347439j)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", qVarU.f347439j);
            oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            return true;
        }
        if ((((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(qVarU.E0, true).getType() & 524288) != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicrMsg.ChattingItemHardDeviceMsgLike", "we run black user", null);
        } else {
            int i16 = qVarU.I;
            if (i16 == 2) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347456n0)) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_is_latest", true);
                    intent2.putExtra("app_username", qVarU.G);
                    intent2.putExtra("device_type", qVarU.B0);
                    intent2.putExtra("locate_to_username", qVarU.E0);
                    oq4.l.j(cVar.g(), "exdevice", ".ui.ExdeviceRankInfoUI", intent2, null);
                } else {
                    Intent intent3 = new Intent();
                    intent3.putExtra("key_rank_info", strX1);
                    intent3.putExtra("key_rank_title", qVarU.f347500y0);
                    intent3.putExtra("key_champion_info", qVarU.f347504z0);
                    intent3.putExtra("key_champion_coverimg", qVarU.f347504z0);
                    intent3.putExtra("rank_id", qVarU.f347456n0);
                    intent3.putExtra("app_username", qVarU.G);
                    intent3.putExtra("device_type", qVarU.B0);
                    intent3.putExtra("key_champioin_username", qVarU.f347496x0);
                    intent3.putExtra("locate_to_username", qVarU.E0);
                    oq4.l.j(cVar.g(), "exdevice", ".ui.ExdeviceRankInfoUI", intent3, null);
                }
                m14.g.a(30);
            } else if (i16 == 4) {
                Intent intent4 = new Intent();
                intent4.putExtra(gl.d4.COL_USERNAME, qVarU.E0);
                intent4.putExtra("app_username", "gh_43f2581f6fd6");
                oq4.l.j(cVar.g(), "exdevice", ".ui.ExdeviceProfileUI", intent4, null);
                m14.g.a(29);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        int i16;
        wn wnVar = (wn) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        gt gtVar = new gt(i8Var, cVar.B(), g0Var, null);
        if (qVarU != null && (qVarU.I == 2 || (i16 = qVarU.A0) == 2 || i16 == 4)) {
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            ImageView imageView = wnVar.f192985b;
            String str2 = qVarU.E0;
            ((com.tencent.mm.feature.avatar.w) zVar).getClass();
            com.tencent.mm.pluginsdk.ui.u.b(imageView, str2, 0.5f, true);
            wnVar.f192986c.i(0, cVar.q().getDimension(R.dimen.f36708ia));
            wnVar.f192986c.setTextColor(cVar.g().getResources().getColor(R.color.a0c));
            wnVar.f192986c.setEllipsize(TextUtils.TruncateAt.END);
            wnVar.f192986c.setSingleLine(true);
            wnVar.f192986c.setShouldEllipsize(true);
            NoMeasuredTextView noMeasuredTextView = wnVar.f192986c;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG = cVar.g();
            String str3 = qVarU.D0;
            ((w90.e) xVar).getClass();
            noMeasuredTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, str3));
        }
        g0Var.clickArea.setOnLongClickListener(q(cVar));
        g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        g0Var.clickArea.setTag(gtVar);
        g0Var.clickArea.setOnClickListener(s(cVar));
    }
}
