package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b3 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i62.f f334182a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f334183b;

    public b3(i62.f fVar, Context context) {
        this.f334182a = fVar;
        this.f334183b = context;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        i62.f fVar = this.f334182a;
        if (fVar != null) {
            fVar.b(i16, j16);
        }
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        Context context = this.f334183b;
        if (i17 == -200139) {
            Context context2 = this.f334183b;
            tw4.e1.D(context2, context2.getString(R.string.cz9), "", context.getString(R.string.f46425vi), false, null);
        } else {
            tw4.u7.g(context, context.getString(R.string.f47448dh2));
        }
        i62.f fVar = this.f334182a;
        if (fVar != null) {
            fVar.d(i16, i17, str, i18);
        }
    }
}
