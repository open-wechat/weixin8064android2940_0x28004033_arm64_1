package ta5;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: e, reason: collision with root package name */
    public static final j f362892e = new j();

    /* renamed from: a, reason: collision with root package name */
    public boolean f362893a;

    /* renamed from: b, reason: collision with root package name */
    public final String f362894b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f362895c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f362896d;

    static {
        j jVar = new j();
        new j(jVar.f362893a, "__content__", false, jVar.f362896d).f362893a = true;
    }

    public j() {
        this.f362893a = false;
        this.f362894b = "__content__";
        this.f362895c = false;
        this.f362896d = Collections.emptyMap();
    }

    public Object clone() {
        return new j(this.f362893a, this.f362894b, this.f362895c, this.f362896d);
    }

    public j(boolean z16, String str, boolean z17, Map map) {
        this.f362893a = z16;
        this.f362894b = str;
        this.f362895c = z17;
        this.f362896d = Collections.unmodifiableMap(map);
    }
}
