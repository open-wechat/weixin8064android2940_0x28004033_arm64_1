package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class n5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133223d;

    /* renamed from: e, reason: collision with root package name */
    public String f133224e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.b f133225f;

    /* renamed from: g, reason: collision with root package name */
    public int f133226g;

    public n5(Context context, String str) {
        this.f133223d = context;
        this.f133224e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GamePreemptiveCliclListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof com.tencent.mm.plugin.game.model.b)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePreemptiveCliclListener", "No GameAppInfo", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GamePreemptiveCliclListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f133225f = (com.tencent.mm.plugin.game.model.b) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePreemptiveCliclListener", "Clicked appid = " + this.f133225f.field_appId, null);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = this.f133225f.field_appId;
        ((cs.c) i0Var).getClass();
        Context context = this.f133223d;
        if (!com.tencent.mm.pluginsdk.model.app.w.q(context, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePreemptiveCliclListener", "get preemptive url:[%s]", this.f133224e);
            if (x8.K0(this.f133224e)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePreemptiveCliclListener", "null or nill preemptive url", null);
            } else {
                aw2.f.u(context, this.f133224e);
                Context context2 = this.f133223d;
                com.tencent.mm.plugin.game.model.b bVar = this.f133225f;
                com.tencent.mm.game.report.l.g(context2, bVar.f131779h2, bVar.f131780i2, bVar.f131781j2, 11, bVar.field_appId, this.f133226g, bVar.f131777f2, bVar.f131788q2);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GamePreemptiveCliclListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.game.model.b bVar2 = this.f133225f;
        String str2 = bVar2.field_appId;
        String str3 = bVar2.field_packageName;
        String str4 = bVar2.field_openId;
        com.tencent.mm.plugin.game.model.f.j(context, str2);
        Context context3 = this.f133223d;
        com.tencent.mm.plugin.game.model.b bVar3 = this.f133225f;
        com.tencent.mm.game.report.l.g(context3, bVar3.f131779h2, bVar3.f131780i2, bVar3.f131781j2, 3, bVar3.field_appId, this.f133226g, bVar3.f131777f2, bVar3.f131788q2);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GamePreemptiveCliclListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
