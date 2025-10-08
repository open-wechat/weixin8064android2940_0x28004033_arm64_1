package ba2;

import android.content.Context;
import com.tencent.mm.R;
import i72.u1;
import tw4.u7;
import zd2.d4;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f13728d;

    /* renamed from: e */
    public final /* synthetic */ int f13729e;

    /* renamed from: f */
    public final /* synthetic */ u1 f13730f;

    /* renamed from: g */
    public final /* synthetic */ n f13731g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, int i16, u1 u1Var, n nVar) {
        super(1);
        this.f13728d = context;
        this.f13729e = i16;
        this.f13730f = u1Var;
        this.f13731g = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = this.f13728d;
            u7.makeText(context, context.getResources().getString(this.f13729e == 1 ? R.string.dkh : R.string.dk3), 0).show();
            n nVar = this.f13731g;
            this.f13730f.X3(((d4) nVar.f13811h.m().a(d4.class)).Y, "micLayoutSelectChange");
            nVar.a();
        }
        return oh5.f0.f319900a;
    }
}
