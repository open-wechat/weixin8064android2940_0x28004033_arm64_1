package ge4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f237834a;

    /* renamed from: b, reason: collision with root package name */
    public final int f237835b;

    /* renamed from: c, reason: collision with root package name */
    public final i f237836c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f237837d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f237838e;

    /* renamed from: f, reason: collision with root package name */
    public int f237839f;

    /* renamed from: g, reason: collision with root package name */
    public final String f237840g;

    /* renamed from: h, reason: collision with root package name */
    public String f237841h;

    public h(String title, int i16, i type, di5.l getOrderBuff, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(getOrderBuff, "getOrderBuff");
        this.f237834a = title;
        this.f237835b = i16;
        this.f237836c = type;
        this.f237837d = getOrderBuff;
        this.f237840g = "";
        if (type == i.f237843e) {
            this.f237840g = "";
            return;
        }
        String string = a3.f181960a.getString(R.string.lhm);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f237840g = string;
    }
}
