package lu2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.game.chatroom.view.n1;

/* loaded from: classes9.dex */
public final class g1 extends n1 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f300645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f300646g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f300647h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f1 f300648i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(b1 b1Var, boolean z16, Context context, f1 f1Var) {
        super(1, b1Var);
        this.f300645f = b1Var;
        this.f300646g = z16;
        this.f300647h = context;
        this.f300648i = f1Var;
    }

    @Override // p53.a
    public void a(View widget) {
        long j16;
        kotlin.jvm.internal.o.g(widget, "widget");
        if (this.f300646g) {
            return;
        }
        int iH = bu2.y.h(this.f300647h, this.f300645f.f300615c);
        if (iH == 1) {
            j16 = 6;
        } else if (iH == 2) {
            j16 = 7;
        } else if (iH != 3) {
            return;
        } else {
            j16 = 28;
        }
        f1 f1Var = this.f300648i;
        if (f1Var != null) {
            f1Var.b(j16);
        }
    }
}
