package em2;

import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f222080a;

    /* renamed from: b, reason: collision with root package name */
    public final String f222081b;

    /* renamed from: c, reason: collision with root package name */
    public int f222082c;

    /* renamed from: d, reason: collision with root package name */
    public final String f222083d;

    /* renamed from: e, reason: collision with root package name */
    public final String f222084e;

    /* renamed from: f, reason: collision with root package name */
    public final int f222085f;
    private long field_id;
    private String field_username;

    /* renamed from: g, reason: collision with root package name */
    public final String f222086g;

    public b(String app_name, String entity_id) {
        o.g(app_name, "app_name");
        o.g(entity_id, "entity_id");
        this.f222080a = app_name;
        this.f222081b = entity_id;
        this.f222083d = "";
        this.f222084e = "";
        this.f222085f = (app_name + entity_id).hashCode();
        this.field_id = (app_name + entity_id).hashCode();
        this.f222086g = "";
        this.field_username = "";
        new LinkedList();
        new LinkedList();
    }

    public final long a() {
        return this.field_id;
    }
}
