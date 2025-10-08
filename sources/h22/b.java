package h22;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class b extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f258431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        super(2);
        this.f258431d = gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        Intent intent;
        Context targetContext = (Context) obj;
        String audioPath = (String) obj2;
        o.g(targetContext, "targetContext");
        o.g(audioPath, "audioPath");
        g gVar = this.f258431d;
        gVar.getClass();
        Activity activity = targetContext instanceof Activity ? (Activity) targetContext : null;
        long longExtra = 0;
        if (activity != null && (intent = activity.getIntent()) != null) {
            longExtra = intent.getLongExtra("key_source_feed_id", 0L);
        }
        gVar.j(1002, targetContext, longExtra);
        return f0.f319900a;
    }
}
