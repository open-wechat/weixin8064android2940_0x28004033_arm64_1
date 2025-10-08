package p62;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.Iterator;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class y4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l8 f325239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f325240b;

    public y4(l8 l8Var, Continuation continuation) {
        this.f325239a = l8Var;
        this.f325240b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = true;
        boolean z17 = fVar != null && fVar.f66520a == 0;
        Continuation continuation = this.f325240b;
        l8 l8Var = this.f325239a;
        if (z17 && fVar.f66520a == 0) {
            Iterator it = ((dt1) fVar.f66523d).getList(1).iterator();
            while (it.hasNext()) {
                ns0 ns0Var = (ns0) it.next();
                StringBuilder sb6 = new StringBuilder("setCoverImage ret:");
                kotlin.jvm.internal.o.d(ns0Var);
                sb6.append(ah0.b0.g(ns0Var));
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", sb6.toString(), null);
                if (ns0Var.getInteger(0) == 11) {
                    if (ns0Var.getInteger(1) != 0) {
                        String string = ns0Var.getString(2);
                        if (string != null && string.length() != 0) {
                            z16 = false;
                        }
                        if (z16) {
                            string = l8Var.getContext().getResources().getString(R.string.dq_);
                        }
                        tw4.u7.i(l8Var.getContext(), string, R.raw.icons_filled_close);
                        Result.Companion companion = Result.INSTANCE;
                        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                    }
                    return oh5.f0.f319900a;
                }
            }
        } else {
            StringBuilder sb7 = new StringBuilder("mod cover image errType ");
            sb7.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb7.append(",errCode:");
            sb7.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            sb7.append(",errMsg:");
            sb7.append(fVar != null ? fVar.f66522c : null);
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", sb7.toString(), null);
            tw4.u7.i(l8Var.getContext(), l8Var.getContext().getResources().getString(R.string.dq_), R.raw.icons_filled_close);
        }
        Result.Companion companion3 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        return oh5.f0.f319900a;
    }
}
