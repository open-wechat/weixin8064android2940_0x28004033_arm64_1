package cp3;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import rg0.j1;
import wq4.ym3;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ym3 f205227a;

    /* renamed from: b, reason: collision with root package name */
    public int f205228b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f205229c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f205230d;

    /* renamed from: e, reason: collision with root package name */
    public long f205231e;

    /* renamed from: f, reason: collision with root package name */
    public long f205232f;

    /* renamed from: g, reason: collision with root package name */
    public final e4 f205233g;

    /* renamed from: h, reason: collision with root package name */
    public long f205234h;

    public f(ym3 downloadInfo) {
        o.g(downloadInfo, "downloadInfo");
        this.f205227a = downloadInfo;
        this.f205229c = new LinkedList();
        this.f205230d = new HashMap();
        this.f205233g = new e4(j1.e().a(), (d4) new e(this), true);
    }
}
