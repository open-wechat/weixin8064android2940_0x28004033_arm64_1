package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.wcdb.core.Database;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class p5 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f6372a = new LinkedHashMap();

    public static final kotlinx.coroutines.flow.e3 a(Context context) {
        kotlinx.coroutines.flow.e3 e3Var;
        Map map = f6372a;
        synchronized (map) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object objP = linkedHashMap.get(context);
            if (objP == null) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                zk5.w wVarA = zk5.z.a(-1, null, null, 6, null);
                kotlinx.coroutines.flow.l2 l2Var = new kotlinx.coroutines.flow.l2(new n5(contentResolver, uriFor, new o5(wVarA, c4.k.a(Looper.getMainLooper())), wVarA, context, null));
                kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
                int i16 = kotlinx.coroutines.flow.v2.f293076a;
                objP = kotlinx.coroutines.flow.l.p(l2Var, x0VarB, new kotlinx.coroutines.flow.d3(0L, Database.DictDefaultMatchValue), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                linkedHashMap.put(context, objP);
            }
            e3Var = (kotlinx.coroutines.flow.e3) objP;
        }
        return e3Var;
    }

    public static final j1.g1 b(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.f39774ux);
        if (tag instanceof j1.g1) {
            return (j1.g1) tag;
        }
        return null;
    }
}
