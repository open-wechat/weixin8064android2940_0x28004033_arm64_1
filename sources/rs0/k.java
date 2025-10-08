package rs0;

import android.content.Context;
import com.tencent.mm.R;
import kk3.o0;
import kotlin.jvm.internal.q;
import oh5.f0;
import tw4.e1;

/* loaded from: classes4.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f348907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f348908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f348909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f348910g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f348911h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f348912i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f348913m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f348914n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, o0 o0Var, String str2, String str3, Context context, boolean z16, int i16, String str4) {
        super(1);
        this.f348907d = str;
        this.f348908e = o0Var;
        this.f348909f = str2;
        this.f348910g = str3;
        this.f348911h = context;
        this.f348912i = z16;
        this.f348913m = i16;
        this.f348914n = str4;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        boolean z16 = true;
        if (((Boolean) obj).booleanValue()) {
            lp1.g.f299044a.i("SnsTemplate", "miaojiansheet", 1);
        } else {
            lp1.g.f299044a.i("SnsTemplate", "miaojiansheet", 2);
        }
        String str2 = this.f348907d;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        String str3 = "";
        if (z16) {
            str = str3;
        } else {
            String str4 = "&assetUris=" + str2 + "&launchType=" + this.f348908e.f290972d + "&showTemplatesList=1";
            String str5 = this.f348909f;
            if (!kotlin.jvm.internal.o.b(str5, "")) {
                str4 = str4 + "&templateId=" + str5;
            }
            String str6 = this.f348910g;
            if (kotlin.jvm.internal.o.b(str6, "")) {
                str = str4;
            } else {
                str3 = str4 + "&musicKey=" + str6;
                str = str3;
            }
        }
        Context context = this.f348911h;
        boolean z17 = this.f348912i;
        e1.j(context, z17 ? R.string.f46385ub : 0, z17 ? R.string.f46545yv : R.string.g1d, z17 ? R.string.f46478x1 : R.string.f48086fs3, R.string.f46319sg, new n(z17, this.f348914n, this.f348913m, str, context), o.f348922d);
        return f0.f319900a;
    }
}
