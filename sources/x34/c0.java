package x34;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f419855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f419856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Bundle bundle, String str) {
        super(0);
        this.f419855d = bundle;
        this.f419856e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle = this.f419855d;
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, this.f419856e);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, a.class, b0.f419854d);
        return oh5.f0.f319900a;
    }
}
