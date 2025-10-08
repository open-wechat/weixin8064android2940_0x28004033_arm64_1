package com.tencent.mm.plugin.game.luggage.page;

import android.app.Activity;
import com.tencent.mm.plugin.webview.luggage.b4;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class f extends b4 {

    /* renamed from: l */
    public e f131470l;

    public f(Activity activity) {
        LinkedList linkedList;
        super(activity);
        this.f443456a = b0.class;
        zc.f fVar = this.f443460e;
        synchronized (com.tencent.mm.plugin.game.luggage.jsapi.a.class) {
            com.tencent.mm.plugin.game.luggage.jsapi.a.f131173a = new LinkedList();
            com.tencent.mm.plugin.game.luggage.jsapi.a.b();
            linkedList = com.tencent.mm.plugin.game.luggage.jsapi.a.f131173a;
        }
        fVar.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            fVar.f443394a.add((Class) it.next());
        }
    }
}
