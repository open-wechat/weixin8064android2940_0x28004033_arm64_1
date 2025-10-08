package dg3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoAuthMainUI;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f211173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity appCompatActivity) {
        super(0);
        this.f211173d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f211173d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoAuthMainUI");
        return (NewBizInfoAuthMainUI) appCompatActivity;
    }
}
