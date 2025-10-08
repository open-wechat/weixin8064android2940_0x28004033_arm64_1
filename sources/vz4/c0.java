package vz4;

import android.app.Activity;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.l5;

/* loaded from: classes7.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f387612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f387613f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rn0.q f387614g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i8 f387615h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(nx4.c cVar, com.tencent.mm.pluginsdk.model.app.m mVar, String str, rn0.q qVar, i8 i8Var) {
        super(2);
        this.f387611d = cVar;
        this.f387612e = mVar;
        this.f387613f = str;
        this.f387614g = qVar;
        this.f387615h = i8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        TextView sourceTv = (TextView) obj;
        ImageView sourceIv = (ImageView) obj2;
        kotlin.jvm.internal.o.g(sourceTv, "sourceTv");
        kotlin.jvm.internal.o.g(sourceIv, "sourceIv");
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        nx4.c cVar = this.f387611d;
        Activity activityG = cVar.g();
        com.tencent.mm.pluginsdk.model.app.m mVar = this.f387612e;
        String strBa = ((cs.c) i0Var).Ba(activityG, mVar, this.f387613f);
        rn0.q qVar = this.f387614g;
        if (qVar.f347435i == 19) {
            sourceTv.setText(cVar.g().getResources().getString(R.string.hfo, strBa));
        } else {
            sourceTv.setText(strBa);
        }
        sourceTv.setVisibility(0);
        sourceTv.setCompoundDrawables(null, null, null, null);
        sourceIv.setVisibility(0);
        if (mVar == null || !mVar.k()) {
            l5.o(cVar, sourceTv, qVar.f347415d);
        } else {
            nx4.c cVar2 = this.f387611d;
            rn0.q qVar2 = this.f387614g;
            String str = mVar.field_packageName;
            i8 i8Var = this.f387615h;
            l5.m(cVar2, sourceTv, i8Var, qVar2, str, i8Var.P0());
        }
        sourceIv.setImageResource(R.drawable.f38032nu);
        l5.q(cVar, sourceIv, qVar.f347415d);
        return oh5.f0.f319900a;
    }
}
