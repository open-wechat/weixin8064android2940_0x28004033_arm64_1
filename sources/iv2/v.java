package iv2;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.w0;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;

/* loaded from: classes15.dex */
public class v implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f272674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f272675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f272676f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f272677g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f272678h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f272679i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f272680m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f272681n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Boolean f272682o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w f272683p;

    public v(w wVar, Boolean bool, String str, Bundle bundle, String str2, String str3, String str4, String str5, String str6, Boolean bool2) {
        this.f272683p = wVar;
        this.f272674d = bool;
        this.f272675e = str;
        this.f272676f = bundle;
        this.f272677g = str2;
        this.f272678h = str3;
        this.f272679i = str4;
        this.f272680m = str5;
        this.f272681n = str6;
        this.f272682o = bool2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        w0.b(new u(this, i16, i17, str, oVar));
        return 0;
    }
}
