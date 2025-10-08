package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.net.Uri;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class go extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191130s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View viewInflate = layoutInflater.inflate(R.layout.f44623vp, (ViewGroup) null);
        ho hoVar = new ho();
        hoVar.timeTV = (TextView) viewInflate.findViewById(R.id.f40375br1);
        hoVar.userTV = (TextView) viewInflate.findViewById(R.id.brc);
        hoVar.f191431b = (ImageView) viewInflate.findViewById(R.id.bp_);
        hoVar.f191432c = (TextView) viewInflate.findViewById(R.id.f40378br4);
        hoVar.f191433d = (TextView) viewInflate.findViewById(R.id.bkl);
        hoVar.clickArea = viewInflate.findViewById(R.id.bkg);
        viewInflate.setTag(hoVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (this.f191130s.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        com.tencent.mm.storage.f8 f8VarY7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).Y7(gtVar.f180291a.j());
        String str = f8VarY7.f183396f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.length() > 0) {
            Intent intent = new Intent();
            intent.putExtra("msgid", gtVar.f180291a.getMsgId());
            intent.putExtra("talker", gtVar.f180291a.V0());
            oq4.l.j(cVar.g(), "qqmail", ".ui.ReadMailUI", intent, null);
            return true;
        }
        String str2 = f8VarY7.f183394d;
        if ((str2 != null ? str2 : "").length() <= 0) {
            return true;
        }
        oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", new Intent("android.intent.action.VIEW", Uri.parse(f8VarY7.f183394d)), null);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f191130s = cVar;
        ho hoVar = (ho) g0Var;
        com.tencent.mm.storage.f8 f8VarY7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).Y7(i8Var.j());
        hoVar.f191432c.setText(f8VarY7.f183391a);
        hoVar.f191433d.setText(f8VarY7.f183392b);
        T(hoVar, f8VarY7.f183393c);
        hoVar.f191431b.setVisibility(f8VarY7.f183395e ? 0 : 8);
        hoVar.clickArea.setTag(new gt(i8Var, cVar.B(), hoVar, null));
        hoVar.clickArea.setOnClickListener(s(cVar));
        hoVar.clickArea.setOnLongClickListener(q(cVar));
        hoVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
    }
}
