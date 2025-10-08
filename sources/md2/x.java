package md2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.Result;
import wq4.bc4;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f304277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f304278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f304279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(qp2.f fVar, kotlinx.coroutines.q qVar, Context context) {
        super(1);
        this.f304277d = fVar;
        this.f304278e = qVar;
        this.f304279f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        bc4 bc4Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f304277d.b();
        boolean z16 = true;
        String string = (fVar == null || (bc4Var = (bc4) fVar.f66523d) == null) ? null : bc4Var.getString(1);
        boolean z17 = fVar != null && fVar.f66520a == 0;
        Context context = this.f304279f;
        kotlinx.coroutines.q qVar = this.f304278e;
        if (z17 && fVar.f66521b == 0) {
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShareProductDialog", "MmecGetProductTagLinkReq get empty link", null);
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, context.getResources().getString(R.string.leh))));
            } else {
                com.tencent.mm.sdk.platformtools.b0.e(string);
                Result.Companion companion2 = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, "")));
            }
        } else {
            StringBuilder sb6 = new StringBuilder("MmecGetProductTagLinkReq failed, err code = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            sb6.append(", errType = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb6.append(", errMsg = ");
            sb6.append(fVar != null ? fVar.f66522c : null);
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveShareProductDialog", sb6.toString(), null);
            String string2 = fVar != null ? fVar.f66522c : null;
            if (string2 == null) {
                string2 = context.getResources().getString(R.string.leh);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
            }
            Result.Companion companion3 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, string2)));
        }
        return oh5.f0.f319900a;
    }
}
