package cg3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f23685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity appCompatActivity) {
        super(0);
        this.f23685d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f23685d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI");
        return (NewBizInfoSettingUI) appCompatActivity;
    }
}
