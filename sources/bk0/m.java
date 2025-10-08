package bk0;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m implements j23.i {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f16584a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f16585b;

    public m(FrameLayout frameLayout) {
        this.f16585b = frameLayout;
    }

    @Override // j23.i
    public void a(Object obj, j23.g callback) {
        View view = (View) obj;
        o.g(view, "view");
        o.g(callback, "callback");
        this.f16585b.removeView(view);
        this.f16584a.remove(Integer.valueOf(view.getId()));
    }

    @Override // j23.i
    public Object b(JSONObject data) {
        o.g(data, "data");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("position");
        String str = z.f182616a;
        o.d(jSONObjectOptJSONObject);
        return new j(dk0.b.b(Integer.valueOf(jSONObjectOptJSONObject.optInt("x"))), dk0.b.b(Integer.valueOf(jSONObjectOptJSONObject.optInt("y"))), dk0.b.b(Integer.valueOf(jSONObjectOptJSONObject.optInt("width"))), dk0.b.b(Integer.valueOf(jSONObjectOptJSONObject.optInt("height"))), jSONObjectOptJSONObject.optInt("zIndex"), data.optInt("hide"));
    }

    @Override // j23.i
    public j23.h c(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        return new j23.a();
    }

    @Override // j23.i
    public void d(Object obj, Object obj2, j23.g callback) {
        View view = (View) obj;
        j viewAttribute = (j) obj2;
        o.g(view, "view");
        o.g(viewAttribute, "viewAttribute");
        o.g(callback, "callback");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(viewAttribute.f16580c, viewAttribute.f16581d);
        layoutParams.leftMargin = viewAttribute.f16578a;
        layoutParams.topMargin = viewAttribute.f16579b;
        view.setLayoutParams(layoutParams);
    }

    @Override // j23.i
    public void e(Object obj, Object obj2, j23.g callback) {
        int i16;
        View view = (View) obj;
        j viewAttribute = (j) obj2;
        o.g(view, "view");
        o.g(viewAttribute, "viewAttribute");
        o.g(callback, "callback");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(viewAttribute.f16580c, viewAttribute.f16581d);
        layoutParams.leftMargin = viewAttribute.f16578a;
        layoutParams.topMargin = viewAttribute.f16579b;
        HashMap map = this.f16584a;
        Iterator it = map.entrySet().iterator();
        int childCount = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = viewAttribute.f16582e;
            if (!zHasNext) {
                break;
            } else if (i16 >= ((Number) ((Map.Entry) it.next()).getValue()).intValue()) {
                childCount++;
            }
        }
        FrameLayout frameLayout = this.f16585b;
        if (childCount > frameLayout.getChildCount()) {
            childCount = frameLayout.getChildCount();
        }
        frameLayout.addView(view, childCount, layoutParams);
        map.put(Integer.valueOf(view.getId()), Integer.valueOf(i16));
    }
}
