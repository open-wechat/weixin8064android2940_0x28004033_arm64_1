package h30;

import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final r6 f258655a;

    /* renamed from: b, reason: collision with root package name */
    public String f258656b;

    /* renamed from: c, reason: collision with root package name */
    public String f258657c;

    /* renamed from: d, reason: collision with root package name */
    public int f258658d;

    /* renamed from: e, reason: collision with root package name */
    public int f258659e;

    /* renamed from: f, reason: collision with root package name */
    public int f258660f;

    /* renamed from: g, reason: collision with root package name */
    public List f258661g;

    /* renamed from: h, reason: collision with root package name */
    public wn4.b f258662h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f258663i;

    public k(r6 preBuildFolder) {
        o.g(preBuildFolder, "preBuildFolder");
        this.f258655a = preBuildFolder;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f258656b = string;
        this.f258657c = "";
        this.f258661g = new ArrayList();
        this.f258663i = new HashMap();
    }
}
