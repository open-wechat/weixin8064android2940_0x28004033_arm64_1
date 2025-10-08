package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI;
import com.tencent.mm.ui.tools.m5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class z implements com.tencent.mm.ui.chatting.adapter.i0 {

    /* renamed from: a */
    public final /* synthetic */ c0 f190052a;

    public z(c0 c0Var) {
        this.f190052a = c0Var;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void a(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileHistoryListPresenter", "[onItemClick] position:%s", Integer.valueOf(i16));
        view.getContext();
        c0 c0Var = this.f190052a;
        c0Var.getClass();
        Intent intent = new Intent();
        Context context = c0Var.f189995d;
        intent.setClassName(context, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        intent.putExtra("app_msg_id", f0Var.f186767d);
        intent.putExtra("msg_talker", c0Var.f189996e);
        if (c0Var.f189875q == 3) {
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
            intent.putExtra("app_show_share", false);
            ((MediaHistoryListUI) context).startActivityForResult(intent, 4);
            return;
        }
        Context context2 = c0Var.f189995d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/chatting/presenter/FileHistoryListPresenter", "enterFileProfile", "(Landroid/content/Context;Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryListAdapter$BaseMediaHistoryListItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/ui/chatting/presenter/FileHistoryListPresenter", "enterFileProfile", "(Landroid/content/Context;Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryListAdapter$BaseMediaHistoryListItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void b(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileHistoryListPresenter", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.h(14, 1);
        new m5(view.getContext()).a(view, new x(this, f0Var), new y(this, f0Var), null);
    }
}
