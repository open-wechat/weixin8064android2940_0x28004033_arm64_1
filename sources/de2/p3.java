package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f210498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210499e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(String str, k4 k4Var) {
        super(1);
        this.f210498d = str;
        this.f210499e = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xd2.p pVar = (xd2.p) obj;
        String str = pVar.f422719a;
        String str2 = this.f210498d;
        if (kotlin.jvm.internal.o.b(str, str2)) {
            AppCompatActivity appCompatActivity = this.f210499e.f389171b;
            u7.makeText(appCompatActivity, appCompatActivity.getResources().getString(R.string.f47508do2, pVar.f422722d), 0).show();
        }
        return Boolean.valueOf(kotlin.jvm.internal.o.b(pVar.f422719a, str2));
    }
}
