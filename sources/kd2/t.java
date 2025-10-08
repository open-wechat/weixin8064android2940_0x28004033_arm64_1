package kd2;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import kotlin.Result;

/* loaded from: classes.dex */
public final class t implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f288487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288488b;

    public t(g0 g0Var, kotlinx.coroutines.q qVar) {
        this.f288487a = g0Var;
        this.f288488b = qVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("FACE_VERIFY_RESULT", 0)) : null;
        m2.j(this.f288487a.f288471d, "face verify result:" + numValueOf, null);
        kotlinx.coroutines.q qVar = this.f288488b;
        if (i16 == -1 && numValueOf != null && numValueOf.intValue() == 1) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
    }
}
