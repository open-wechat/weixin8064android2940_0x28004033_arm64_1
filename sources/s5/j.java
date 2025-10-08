package s5;

import java.util.HashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* loaded from: classes6.dex */
public abstract class j implements r {

    /* renamed from: c, reason: collision with root package name */
    public static final Set f351886c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final String f351887a;

    /* renamed from: b, reason: collision with root package name */
    public final String f351888b;

    public j(String str, String str2) {
        this.f351887a = str;
        this.f351888b = str2;
        ((HashSet) f351886c).add(this);
    }

    public abstract boolean a();

    public boolean b() {
        return BoundaryInterfaceReflectionUtil.containsFeature(a.f351872a, this.f351888b);
    }
}
