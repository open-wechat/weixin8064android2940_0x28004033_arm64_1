package vf2;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f381343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f381343d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TabLayout) this.f381343d.findViewById(R.id.nv8);
    }
}
