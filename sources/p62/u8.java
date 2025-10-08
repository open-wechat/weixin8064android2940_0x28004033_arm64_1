package p62;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import qb2.ee;

/* loaded from: classes3.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x8 f325166d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(x8 x8Var) {
        super(1);
        this.f325166d = x8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ee item = (ee) obj;
        kotlin.jvm.internal.o.g(item, "item");
        x8 x8Var = this.f325166d;
        x8Var.getClass();
        aj0.c.e(x8Var.f325224f, aj0.b.f3781m2, null, 2, null);
        tb2.e eVar = x8Var.f325223e;
        if (((zd2.v0) eVar.a(zd2.v0.class)).a4()) {
            ((zd2.k2) eVar.a(zd2.k2.class)).f443869i.postValue(Boolean.FALSE);
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_SING_SONG_NAME", item.f334311a);
            x8Var.f325225g.f106920g.statusChange(aj0.b.M1, bundle);
        } else {
            Context context = x8Var.f325222d;
            tw4.u7.g(context, context.getResources().getString(R.string.d5j));
        }
        return oh5.f0.f319900a;
    }
}
