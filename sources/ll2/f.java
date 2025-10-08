package ll2;

import ac5.m;
import ac5.p;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class f implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f298692a;

    public f(l lVar) {
        this.f298692a = lVar;
    }

    @Override // ac5.m
    public JSONObject a(List dataStream, p uniqueTag) {
        o.g(dataStream, "dataStream");
        o.g(uniqueTag, "uniqueTag");
        return (JSONObject) this.f298692a.invoke(dataStream);
    }
}
