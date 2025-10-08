package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomUpgradeUI f61118d;

    public b8(RoomUpgradeUI roomUpgradeUI) {
        this.f61118d = roomUpgradeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomUpgradeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RoomUpgradeUI roomUpgradeUI = this.f61118d;
        if (roomUpgradeUI.f60955g.getVisibility() == 0) {
            Intent intent = new Intent();
            roomUpgradeUI.f60965t = roomUpgradeUI.getString(R.string.f46816b00, com.tencent.mm.sdk.platformtools.k2.d());
            intent.putExtra("rawUrl", roomUpgradeUI.f60965t);
            intent.putExtra("geta8key_username", nt0.w1.s());
            intent.putExtra("showShare", false);
            oq4.l.n(roomUpgradeUI, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, 500);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomUpgradeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
