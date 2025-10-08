package qb2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f334718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f334719f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(e4 e4Var, View view, int i16) {
        super(0);
        this.f334717d = e4Var;
        this.f334718e = view;
        this.f334719f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        e4 e4Var = this.f334717d;
        ArrayList arrayList = e4Var.f334294e;
        int i16 = this.f334719f;
        Integer numValueOf = Integer.valueOf(i16);
        View view = this.f334718e;
        arrayList.add(new oh5.l(view, numValueOf));
        com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "cache view:" + view.getClass().getSimpleName() + " visibility:" + i16, null);
        return oh5.f0.f319900a;
    }
}
