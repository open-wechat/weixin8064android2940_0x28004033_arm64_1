package dz0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m6 implements com.tencent.mm.ui.widget.dialog.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f217277a;

    public m6(Continuation continuation) {
        this.f217277a = continuation;
    }

    public final void a(boolean z16, int[] iArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "#showWeCoinNotEnoughDialog result=" + z16 + ", text=" + iArr, null);
        this.f217277a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
    }
}
