package bd4;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: c, reason: collision with root package name */
    public TextView f14544c;

    /* renamed from: d, reason: collision with root package name */
    public int f14545d;

    /* renamed from: e, reason: collision with root package name */
    public int f14546e;

    /* renamed from: a, reason: collision with root package name */
    public String[] f14542a = {""};

    /* renamed from: b, reason: collision with root package name */
    public final String[] f14543b = {"...", "", ".", ".."};

    /* renamed from: f, reason: collision with root package name */
    public final e4 f14547f = new e4(new b0(this), true);

    public final void a(TextView tv5, String baseStr, int i16) {
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(baseStr, "baseStr");
        b();
        this.f14546e = 0;
        this.f14544c = tv5;
        this.f14545d = i16;
        String[] strArr = this.f14543b;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(baseStr + str);
        }
        this.f14542a = (String[]) arrayList.toArray(new String[0]);
        e4 e4Var = this.f14547f;
        if (e4Var != null) {
            kotlin.jvm.internal.o.d(e4Var);
            long j16 = this.f14545d;
            e4Var.c(j16, j16);
        }
        m2.m("MicroMsg.DynamicTextWrap", "start textview:" + tv5, new Object[0]);
    }

    public final void b() {
        e4 e4Var = this.f14547f;
        if (e4Var != null) {
            kotlin.jvm.internal.o.d(e4Var);
            e4Var.d();
        }
        m2.m("MicroMsg.DynamicTextWrap", "stop textview: " + this.f14544c, new Object[0]);
        this.f14544c = null;
    }
}
