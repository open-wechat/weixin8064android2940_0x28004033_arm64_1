package nx0;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;

/* loaded from: classes7.dex */
public final class y implements mx0.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f315088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y7 f315089b;

    public y(String str, y7 y7Var) {
        this.f315088a = str;
        this.f315089b = y7Var;
    }

    @Override // mx0.w
    public void a(mx0.i0 i0Var) {
        Object[] objArr = new Object[2];
        String str = this.f315088a;
        objArr[0] = str;
        objArr[1] = Boolean.valueOf((i0Var != null ? i0Var.f307452d : null) != null);
        m2.j("MicroMsg.OpenIMKFGetContactInterceptor", "getContact username: %s, success: %s", objArr);
        y7 y7Var = this.f315089b;
        if (y7Var != null) {
            y7Var.a(str, (i0Var != null ? i0Var.f307452d : null) != null);
        }
    }

    @Override // mx0.w
    public void b(String str) {
    }
}
