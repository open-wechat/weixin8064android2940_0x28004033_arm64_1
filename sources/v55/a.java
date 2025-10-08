package v55;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f378869d;

    /* renamed from: e */
    public final /* synthetic */ RemoteViews f378870e;

    /* renamed from: f */
    public final /* synthetic */ Intent f378871f;

    /* renamed from: g */
    public final /* synthetic */ Context f378872g;

    /* renamed from: h */
    public final /* synthetic */ String f378873h;

    /* renamed from: i */
    public final /* synthetic */ String f378874i;

    /* renamed from: m */
    public final /* synthetic */ String f378875m;

    /* renamed from: n */
    public final /* synthetic */ boolean f378876n;

    /* renamed from: o */
    public final /* synthetic */ boolean f378877o;

    public a(boolean z16, RemoteViews remoteViews, Intent intent, Context context, String str, String str2, String str3, boolean z17, boolean z18) {
        this.f378869d = z16;
        this.f378870e = remoteViews;
        this.f378871f = intent;
        this.f378872g = context;
        this.f378873h = str;
        this.f378874i = str2;
        this.f378875m = str3;
        this.f378876n = z17;
        this.f378877o = z18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f378869d || com.tencent.mm.app.x.INSTANCE.f51246n || this.f378870e == null) {
            m2.j("MicroMsg.ActivityHelper", "start permission notification in Q and use activity", null);
            this.f378871f.putExtra("Voip_Call_From", 1);
            Context context = this.f378872g;
            Intent intent = this.f378871f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/util/ActivityHelper$checkAndStartActivityWithoutOp$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/util/ActivityHelper$checkAndStartActivityWithoutOp$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        m2.j("MicroMsg.ActivityHelper", "start permission notification in Q and use service", null);
        this.f378871f.putExtra("Voip_Call_From", 0);
        Context context2 = this.f378872g;
        Intent intent2 = this.f378871f;
        RemoteViews remoteViews = this.f378870e;
        String description = this.f378873h;
        String str = this.f378874i;
        String channelId = this.f378875m;
        boolean z16 = this.f378876n;
        boolean z17 = this.f378877o;
        kotlin.jvm.internal.o.g(context2, "context");
        kotlin.jvm.internal.o.g(intent2, "intent");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(channelId, "channelId");
        a0.a(context2, intent2, remoteViews, description, str, channelId, z16, z17);
    }
}
