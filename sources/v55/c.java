package v55;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f378890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f378891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f378892f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f378893g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f378894h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f378895i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f378896m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, Context context, Intent intent, String str, String str2, String str3, boolean z17) {
        super(0);
        this.f378890d = z16;
        this.f378891e = context;
        this.f378892f = intent;
        this.f378893g = str;
        this.f378894h = str2;
        this.f378895i = str3;
        this.f378896m = z17;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f378890d || com.tencent.mm.app.x.INSTANCE.f51246n) {
            m2.j("MicroMsg.ActivityHelper", "start permission notification in Q and use activity", null);
            Context context = this.f378891e;
            Intent intent = this.f378892f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/util/ActivityHelper$checkAndStartActivityWithoutOp$startActivity$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/util/ActivityHelper$checkAndStartActivityWithoutOp$startActivity$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            m2.j("MicroMsg.ActivityHelper", "start permission notification in Q and use service", null);
            Context context2 = this.f378891e;
            Intent intent2 = this.f378892f;
            String description = this.f378893g;
            String str = this.f378894h;
            String channelId = this.f378895i;
            boolean z16 = this.f378896m;
            kotlin.jvm.internal.o.g(context2, "context");
            kotlin.jvm.internal.o.g(intent2, "intent");
            kotlin.jvm.internal.o.g(description, "description");
            kotlin.jvm.internal.o.g(channelId, "channelId");
            a0.a(context2, intent2, null, description, str, channelId, z16, true);
        }
        return oh5.f0.f319900a;
    }
}
