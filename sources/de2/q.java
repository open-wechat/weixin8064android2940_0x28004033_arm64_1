package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(k4 k4Var) {
        super(0);
        this.f210500d = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f210500d.f389171b;
        u7.makeText(appCompatActivity, appCompatActivity.getResources().getString(R.string.doe), 0).show();
        return oh5.f0.f319900a;
    }
}
