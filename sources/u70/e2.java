package u70;

import android.view.View;
import tw4.d5;

/* loaded from: classes3.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f370462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f370463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(d5 d5Var, View view) {
        super(0);
        this.f370462d = d5Var;
        this.f370463e = view;
    }

    @Override // di5.a
    public Object invoke() {
        this.f370462d.showAsDropDown(this.f370463e);
        return oh5.f0.f319900a;
    }
}
