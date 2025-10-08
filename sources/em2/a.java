package em2;

import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f222073a;

    /* renamed from: b, reason: collision with root package name */
    public final String f222074b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f222075c;

    /* renamed from: d, reason: collision with root package name */
    public int f222076d;

    /* renamed from: e, reason: collision with root package name */
    public final String f222077e;

    /* renamed from: f, reason: collision with root package name */
    public final int f222078f;
    private long field_id;
    private String field_username;

    /* renamed from: g, reason: collision with root package name */
    public final String f222079g;

    public a(String app_name, String entity_id, String userName, boolean z16) {
        o.g(app_name, "app_name");
        o.g(entity_id, "entity_id");
        o.g(userName, "userName");
        this.f222073a = entity_id;
        this.f222074b = userName;
        this.f222075c = z16;
        this.f222077e = "";
        this.f222078f = app_name.concat(entity_id).hashCode();
        this.field_id = app_name.concat(entity_id).hashCode();
        this.f222079g = "";
        this.field_username = "";
        new LinkedList();
    }

    public final long a() {
        return this.field_id;
    }
}
