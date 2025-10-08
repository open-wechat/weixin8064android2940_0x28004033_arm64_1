package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(k4 k4Var) {
        super(1);
        this.f210320d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        AppCompatActivity appCompatActivity = this.f210320d.f389171b;
        u7.makeText(appCompatActivity, appCompatActivity.getString(R.string.dms), 0).show();
        return oh5.f0.f319900a;
    }
}
