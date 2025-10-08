package qb2;

import android.content.Context;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;

/* loaded from: classes3.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f6 f334354d = new f6();

    public f6() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new MagicRewardView(context, null);
    }
}
