package ll2;

import ac5.m;
import ac5.p;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class h implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f298693a;

    public h(JSONObject jSONObject) {
        this.f298693a = jSONObject;
    }

    @Override // ac5.m
    public JSONObject a(List dataStream, p uniqueTag) {
        o.g(dataStream, "dataStream");
        o.g(uniqueTag, "uniqueTag");
        return this.f298693a;
    }
}
