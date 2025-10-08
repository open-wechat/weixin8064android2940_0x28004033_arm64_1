package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f132868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameTabWidget2 f132869e;

    public s0(GameTabWidget2 gameTabWidget2, String str) {
        this.f132869e = gameTabWidget2;
        this.f132868d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f132868d;
        if (x8.K0(str)) {
            return;
        }
        Iterator it = ((ArrayList) this.f132869e.f132754n).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null && (view.getTag() instanceof GameTabData2.TabItem) && str.equals(((GameTabData2.TabItem) view.getTag()).f132717d)) {
                view.performClick();
                return;
            }
        }
    }
}
