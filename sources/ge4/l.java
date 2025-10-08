package ge4;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import java.util.List;
import ph5.p0;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f237853a;

    /* renamed from: b, reason: collision with root package name */
    public final FragmentActivity f237854b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f237855c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f237856d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f237857e;

    /* renamed from: f, reason: collision with root package name */
    public k f237858f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f237859g;

    /* renamed from: h, reason: collision with root package name */
    public String f237860h;

    /* renamed from: i, reason: collision with root package name */
    public String f237861i;

    /* renamed from: j, reason: collision with root package name */
    public int f237862j;

    /* renamed from: k, reason: collision with root package name */
    public String f237863k;

    /* renamed from: l, reason: collision with root package name */
    public List f237864l;

    /* renamed from: m, reason: collision with root package name */
    public String f237865m;

    /* renamed from: n, reason: collision with root package name */
    public String f237866n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f237867o;

    /* renamed from: p, reason: collision with root package name */
    public String f237868p;

    public l(int i16, FragmentActivity context, di5.l successCallback, di5.l failCallback, di5.a cancelCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(successCallback, "successCallback");
        kotlin.jvm.internal.o.g(failCallback, "failCallback");
        kotlin.jvm.internal.o.g(cancelCallback, "cancelCallback");
        this.f237853a = i16;
        this.f237854b = context;
        this.f237855c = successCallback;
        this.f237856d = failCallback;
        this.f237857e = cancelCallback;
        this.f237858f = k.f237849d;
        this.f237860h = "";
        String string = context.getString(R.string.l9t);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f237861i = string;
        this.f237863k = "";
        this.f237864l = p0.f327427d;
        String string2 = context.getString(R.string.l9s);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        this.f237865m = string2;
        String string3 = context.getString(R.string.l_0);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        this.f237866n = string3;
        this.f237868p = "";
    }
}
