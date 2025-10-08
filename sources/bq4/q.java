package bq4;

import android.content.Context;
import android.content.Intent;
import bs.v;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.c4;
import oh5.f0;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f17441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f17442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f17443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f17444g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(c4 c4Var, Context context, Intent intent, s sVar) {
        super(0);
        this.f17441d = c4Var;
        this.f17442e = context;
        this.f17443f = intent;
        this.f17444g = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f17441d.dismiss();
        ((as.a) ((v) n0.c(v.class))).sa(this.f17442e, this.f17443f);
        a aVar = this.f17444g.f17410b;
        if (aVar != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
        }
        return f0.f319900a;
    }
}
