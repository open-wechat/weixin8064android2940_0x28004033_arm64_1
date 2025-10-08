package d15;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f207478d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g gVar;
        di5.l lVar;
        Activity activity = (Activity) obj;
        kotlin.jvm.internal.o.g(activity, "activity");
        String stringExtra = activity.getIntent().getStringExtra("intent_key_view_performer");
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            StringBuilder sb6 = new StringBuilder("remove performerCache key: ");
            HashMap map = v.f207549i;
            sb6.append(map);
            m2.j("ViewFluentPerformer", sb6.toString(), null);
            v vVar = (v) map.remove(stringExtra);
            if (vVar != null && (gVar = vVar.f207550a) != null && (lVar = gVar.f207483e) != null) {
                lVar.invoke(gVar);
            }
        }
        return Boolean.FALSE;
    }
}
