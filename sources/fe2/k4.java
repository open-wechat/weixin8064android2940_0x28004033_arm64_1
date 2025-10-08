package fe2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class k4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228135d;

    public k4(l5 l5Var) {
        this.f228135d = l5Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l5 l5Var = this.f228135d;
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "value " + zBooleanValue + ", hasShown " + ((zd2.v0) l5Var.c(zd2.v0.class)).S, null);
        if (zBooleanValue && !((zd2.v0) l5Var.c(zd2.v0.class)).S) {
            AppCompatActivity appCompatActivity = l5Var.f389182b;
            u7.e(appCompatActivity, appCompatActivity.getResources().getString(R.string.d2w), R.raw.icons_outlined_person_tie);
            ((zd2.v0) l5Var.c(zd2.v0.class)).S = true;
        }
        return oh5.f0.f319900a;
    }
}
