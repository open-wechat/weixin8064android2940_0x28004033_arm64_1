package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomUpgradeResultUI f61603d;

    public w7(RoomUpgradeResultUI roomUpgradeResultUI) {
        this.f61603d = roomUpgradeResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomUpgradeResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d()};
        RoomUpgradeResultUI roomUpgradeResultUI = this.f61603d;
        intent.putExtra("rawUrl", roomUpgradeResultUI.getString(R.string.b00, objArr));
        intent.putExtra("geta8key_username", nt0.w1.s());
        oq4.l.m(roomUpgradeResultUI, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", 0);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomUpgradeResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
