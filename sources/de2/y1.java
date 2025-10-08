package de2;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.p5;

/* loaded from: classes3.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.a f210570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(k4 k4Var, td2.a aVar) {
        super(0);
        this.f210569d = k4Var;
        this.f210570e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f210569d.f389171b;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = appCompatActivity.findViewById(R.id.evz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new p5((ViewGroup) viewFindViewById, this.f210570e);
    }
}
