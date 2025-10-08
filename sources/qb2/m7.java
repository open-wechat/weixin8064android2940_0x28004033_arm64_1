package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f334639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(Context context) {
        super(0);
        this.f334639d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334639d;
        tw4.u7.makeText(context, context.getResources().getString(R.string.f47413db0), 0).show();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "checkAppBrand:" + context.getResources().getString(R.string.f47413db0), null);
        return oh5.f0.f319900a;
    }
}
