package s53;

import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f351944a;

    /* renamed from: b, reason: collision with root package name */
    public final String f351945b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f351946c;

    /* renamed from: d, reason: collision with root package name */
    public int f351947d;

    /* renamed from: e, reason: collision with root package name */
    public int f351948e;

    /* renamed from: f, reason: collision with root package name */
    public final int f351949f;

    /* renamed from: g, reason: collision with root package name */
    public long f351950g;

    /* renamed from: h, reason: collision with root package name */
    public long f351951h;

    public d0(String str, String str2, i8 i8Var, int i16) {
        ArrayList arrayList = new ArrayList();
        this.f351946c = arrayList;
        this.f351948e = 0;
        this.f351949f = 0;
        this.f351950g = 0L;
        this.f351951h = -1L;
        this.f351944a = str;
        this.f351945b = str2;
        this.f351947d = i16;
        this.f351951h = i8Var != null ? i8Var.y0() : -1L;
        if (i8Var != null) {
            arrayList.add(i8Var);
        }
    }

    public d0(String str, String str2, i8 i8Var, int i16, int i17) {
        this(str, str2, i8Var, i16);
        this.f351949f = i17;
    }
}
