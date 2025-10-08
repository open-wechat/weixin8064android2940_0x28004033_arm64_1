package v55;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f378879d;

    /* renamed from: e */
    public final /* synthetic */ RemoteViews f378880e;

    /* renamed from: f */
    public final /* synthetic */ Intent f378881f;

    /* renamed from: g */
    public final /* synthetic */ String f378882g;

    /* renamed from: h */
    public final /* synthetic */ String f378883h;

    /* renamed from: i */
    public final /* synthetic */ Context f378884i;

    /* renamed from: m */
    public final /* synthetic */ String f378885m;

    /* renamed from: n */
    public final /* synthetic */ String f378886n;

    /* renamed from: o */
    public final /* synthetic */ boolean f378887o;

    public b(boolean z16, RemoteViews remoteViews, Intent intent, String str, String str2, Context context, String str3, String str4, boolean z17) {
        this.f378879d = z16;
        this.f378880e = remoteViews;
        this.f378881f = intent;
        this.f378882g = str;
        this.f378883h = str2;
        this.f378884i = context;
        this.f378885m = str3;
        this.f378886n = str4;
        this.f378887o = z17;
    }

    @Override // java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        String str;
        if (!this.f378879d || com.tencent.mm.app.x.INSTANCE.f51246n || this.f378880e == null) {
            this.f378881f.putExtra("startMethod", 1);
            m2.j("MicroMsg.ActivityHelper", "start permission notification in Q and use activity", null);
            oq4.l.j(this.f378884i, this.f378882g, this.f378883h, this.f378881f, null);
            return;
        }
        m2.j("MicroMsg.ActivityHelper", "start permission notification in Q and use service", null);
        this.f378881f.putExtra("startMethod", 0);
        String str2 = "com.tencent.mm.plugin." + this.f378882g;
        if (wk5.i0.x(this.f378883h, ".", false, 2, null)) {
            str = str2 + this.f378883h;
        } else {
            str = this.f378883h;
        }
        String str3 = str;
        Class.forName(str3, false, this.f378884i.getClassLoader());
        Context context = this.f378884i;
        Intent intent = this.f378881f;
        RemoteViews remoteViews = this.f378880e;
        String description = this.f378885m;
        String channelId = this.f378886n;
        boolean z16 = this.f378887o;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(channelId, "channelId");
        a0.a(context, intent, remoteViews, description, str3, channelId, z16, true);
    }
}
