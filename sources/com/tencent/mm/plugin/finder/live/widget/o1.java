package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ny2 f112657d;

    /* renamed from: e */
    public final /* synthetic */ String f112658e;

    /* renamed from: f */
    public final /* synthetic */ p1 f112659f;

    public o1(ny2 ny2Var, String str, p1 p1Var) {
        this.f112657d = ny2Var;
        this.f112658e = str;
        this.f112659f = p1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget$refresh$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
        StringBuilder sb6 = new StringBuilder("{\"gameappid\":\"");
        boolean z16 = true;
        zw2 zw2Var = (zw2) this.f112657d.getCustom(1);
        sb6.append(zw2Var != null ? zw2Var.getString(0) : null);
        sb6.append("\"}");
        x2Var.c(10, sb6.toString());
        String str = this.f112658e;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        p1 p1Var = this.f112659f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(p1Var.f112773m, "url empty:" + str, null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            MMActivity mMActivityA3 = p1Var.A3();
            if (mMActivityA3 != null) {
                oq4.l.n(mMActivityA3, "webview", ".ui.tools.WebViewUI", intent, p1Var.f112774n);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderGameLivePostStickerWidget$refresh$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
