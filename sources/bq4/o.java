package bq4;

import android.content.Context;
import android.content.Intent;
import bs.v;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.c4;
import oh5.f0;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f17433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f17434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f17435f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f17436g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c4 c4Var, Context context, Intent intent, s sVar) {
        super(0);
        this.f17433d = c4Var;
        this.f17434e = context;
        this.f17435f = intent;
        this.f17436g = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f17433d.dismiss();
        ((as.a) ((v) n0.c(v.class))).sa(this.f17434e, this.f17435f);
        a aVar = this.f17436g.f17410b;
        if (aVar != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
        }
        return f0.f319900a;
    }
}
