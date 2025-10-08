package d15;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f207544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f207545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f207546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, v vVar, long j16) {
        super(0);
        this.f207544d = context;
        this.f207545e = vVar;
        this.f207546f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f207545e;
        Class cls = vVar.f207550a.f207499u;
        Context context = this.f207544d;
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.addFlags(536870912);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("intent_key_view_performer_builder", vVar.toString());
        HashMap map = v.f207548h;
        String string = vVar.toString();
        g gVar = vVar.f207550a;
        map.put(string, gVar);
        gVar.f207487i.put("intent_key_cost", Long.valueOf(System.currentTimeMillis()));
        m2.j("ViewFluentPerformer", "startTransparentActivity real startActivity, post cost: " + (System.currentTimeMillis() - this.f207546f), null);
        Context context2 = this.f207544d;
        if (context2 instanceof Activity) {
            Activity activity = (Activity) context2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(7701);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/ui/fluent/ViewFluentPerformer$startTransparentActivity$call$1", "invoke", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/ui/fluent/ViewFluentPerformer$startTransparentActivity$call$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/fluent/ViewFluentPerformer$startTransparentActivity$call$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return f0.f319900a;
    }
}
