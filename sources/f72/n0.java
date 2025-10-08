package f72;

import android.graphics.RectF;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f226304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ArrayList arrayList) {
        super(1);
        this.f226304d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f226304d.add(new RectF(it.getInt("left"), it.getInt("top"), it.getInt("right"), it.getInt("bottom")));
        return oh5.f0.f319900a;
    }
}
