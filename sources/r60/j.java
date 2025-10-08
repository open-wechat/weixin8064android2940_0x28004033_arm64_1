package r60;

import android.util.SparseBooleanArray;
import kotlin.jvm.internal.o;
import ra1.w0;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f342741a;

    /* renamed from: b, reason: collision with root package name */
    public e f342742b;

    /* renamed from: c, reason: collision with root package name */
    public e f342743c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseBooleanArray f342744d;

    public j(w0 openMaterialReporter, int i16) {
        o.g(openMaterialReporter, "openMaterialReporter");
        this.f342741a = openMaterialReporter;
        this.f342744d = new SparseBooleanArray(8 >= i16 ? 8 : i16);
    }
}
