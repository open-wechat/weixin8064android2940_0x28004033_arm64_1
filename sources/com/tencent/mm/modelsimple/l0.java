package com.tencent.mm.modelsimple;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.account.ui.DisasterUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NetSceneGetDisasterInfo$1$1 f67221d;

    public l0(NetSceneGetDisasterInfo$1$1 netSceneGetDisasterInfo$1$1) {
        this.f67221d = netSceneGetDisasterInfo$1$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdize NetSceneGetDisasterInfo onGYNetEnd manualauthSucc showtony[%b]", Boolean.valueOf(a3.f181962c));
        Intent intent = new Intent();
        NetSceneGetDisasterInfo$1$1 netSceneGetDisasterInfo$1$1 = this.f67221d;
        intent.putExtra("key_disaster_content", netSceneGetDisasterInfo$1$1.f67138d);
        intent.putExtra("key_disaster_url", netSceneGetDisasterInfo$1$1.f67139e);
        intent.setClass(a3.f181960a, DisasterUI.class).addFlags(268435456);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/modelsimple/NetSceneGetDisasterInfo$1$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/modelsimple/NetSceneGetDisasterInfo$1$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
