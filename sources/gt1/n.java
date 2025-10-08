package gt1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n implements j23.i {

    /* renamed from: a */
    public final /* synthetic */ s f255727a;

    public n(s sVar) {
        this.f255727a = sVar;
    }

    @Override // j23.i
    public void a(Object obj, j23.g callback) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // j23.i
    public Object b(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data;
    }

    @Override // j23.i
    public j23.h c(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        return new m();
    }

    @Override // j23.i
    public void d(Object obj, Object obj2, j23.g callback) {
        di5.a aVar;
        View view = (View) obj;
        JSONObject viewAttribute = (JSONObject) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewAttribute, "viewAttribute");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObjectOptJSONObject = viewAttribute.optJSONObject("position");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", 0) : 0;
        m2.j("MicroMsg.MagicEcsKFDynamicCardService", "onRequestUpdateCoverViewPositionAndSize height: " + iOptInt, null);
        if (iOptInt > 0) {
            s sVar = this.f255727a;
            WeakReference weakReference = sVar.f255740m;
            if (weakReference != null && (aVar = (di5.a) weakReference.get()) != null) {
                aVar.invoke();
            }
            sVar.f255740m = null;
        }
    }

    @Override // j23.i
    public void e(Object obj, Object obj2, j23.g callback) {
        View view = (View) obj;
        JSONObject viewAttribute = (JSONObject) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewAttribute, "viewAttribute");
        kotlin.jvm.internal.o.g(callback, "callback");
    }
}
