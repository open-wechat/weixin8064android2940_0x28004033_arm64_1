package b92;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f13348e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(KTVInteractiveWidget kTVInteractiveWidget, Context context) {
        super(0);
        this.f13347d = kTVInteractiveWidget;
        this.f13348e = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new p(this.f13347d, this.f13348e);
    }
}
