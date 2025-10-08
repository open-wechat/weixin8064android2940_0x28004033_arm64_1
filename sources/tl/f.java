package tl;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.UINotifyEvent;
import com.tencent.mm.plugin.account.ui.DisasterUI;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class f extends n {

    /* renamed from: d, reason: collision with root package name */
    public e f365377d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f365378e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f365379f;

    public f() {
        super(0);
        this.f365378e = new HashMap();
        this.f365379f = new HashMap();
    }

    public final void b() {
        e eVar = this.f365377d;
        if (eVar == null || ((HashMap) eVar.f365376d).get(0) == null || x8.K0(this.f365377d.f365375c)) {
            return;
        }
        m2.j("MicroMsg.BroadcastController", "summerdize checkShowDisasterContent showDisasterContent[%s]", this.f365377d.f365375c);
        Intent intent = new Intent();
        intent.putExtra("key_disaster_content", this.f365377d.f365375c);
        intent.putExtra("key_disaster_url", ((UINotifyEvent) ((HashMap) this.f365377d.f365376d).get(0)).f52245g.f213197b);
        intent.setClass(a3.f181960a, DisasterUI.class).addFlags(268435456);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/broadcast/BroadcastController", "checkShowDisasterContent", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/broadcast/BroadcastController", "checkShowDisasterContent", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f365377d.f365375c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r38) {
        /*
            Method dump skipped, instructions count: 2256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl.f.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
