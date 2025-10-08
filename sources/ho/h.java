package ho;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f263478e = {1};

    /* renamed from: a, reason: collision with root package name */
    public final int f263479a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f263480b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final List f263481c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public Map f263482d = null;

    public h(int i16) {
        this.f263479a = i16;
    }

    public static String a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (String str : strArr) {
            sb6.append(".");
            sb6.append(str);
        }
        return sb6.toString();
    }
}
