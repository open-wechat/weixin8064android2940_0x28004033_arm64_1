package qs2;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.n51;

/* loaded from: classes7.dex */
public final class c implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f339510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f339511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f339512f;

    public c(String str, LifecycleScope lifecycleScope, g gVar) {
        this.f339510d = str;
        this.f339511e = lifecycleScope;
        this.f339512f = gVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        String string;
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            StringBuilder sb6 = new StringBuilder("getFTSHotData SceneEnd: ");
            int i16 = aVar.f9203b;
            sb6.append(i16);
            sb6.append(' ');
            int i17 = aVar.f9204c;
            sb6.append(i17);
            sb6.append(' ');
            String str = aVar.f9205d;
            sb6.append(str);
            sb6.append(' ');
            n51 n51Var = (n51) aVar.f9207f;
            sb6.append(n51Var != null ? n51Var.getString(1) : null);
            m2.j("MicroMsg.FTS.FTSHotSearchJSApi", sb6.toString(), null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", i17);
            jSONObject.put("errMsg", str);
            jSONObject.put("requestId", this.f339510d);
            if (i16 == 0 && i17 == 0) {
                if (n51Var == null || (string = n51Var.getString(1)) == null) {
                    string = "{}";
                }
                jSONObject.put("json", string);
            }
            LifecycleScope lifecycleScope = this.f339511e;
            o0 o0Var = p1.f293214a;
            l.d(lifecycleScope, b0.f293133a, null, new b(this.f339512f, jSONObject, null), 2, null);
        }
        return f0.f319900a;
    }
}
