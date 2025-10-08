package o30;

import com.tencent.mm.storage.i8;
import oh5.f0;
import sn0.g0;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f316251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f316252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f316253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, long j16, r rVar) {
        super(0);
        this.f316251d = str;
        this.f316252e = j16;
        this.f316253f = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        i8 i8VarK = g0.U0.k(this.f316251d, this.f316252e);
        if (i8VarK != null) {
            r.Ca(this.f316253f, i8VarK);
        }
        return f0.f319900a;
    }
}
