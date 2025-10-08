package c72;

import android.content.res.Resources;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20056e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, int i16) {
        super(1);
        this.f20055d = h0Var;
        this.f20056e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        e80.c2 status = (e80.c2) obj;
        kotlin.jvm.internal.o.g(status, "status");
        h0 h0Var = this.f20055d;
        String str = h0Var.f20064b;
        StringBuilder sb6 = new StringBuilder("launchStickerOperationContainer StickerItemBehaviorStatus: ");
        sb6.append(status);
        sb6.append(",stickerType:");
        int i16 = this.f20056e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(status, e80.b2.f219638c)) {
            e80.a1 a1Var = h0Var.f20065c;
            if (a1Var != null) {
                e80.a1.a(a1Var, null, 1, null);
            }
        } else {
            boolean zB = kotlin.jvm.internal.o.b(status, e80.v1.f219706c);
            x xVar = h0Var.f20063a;
            if (zB) {
                xVar.b4("click item");
                h0Var.a();
                xVar.l4(i16, "");
            } else {
                ((f1) ((oh5.n) xVar.B).getValue()).a(i16, status);
            }
        }
        return oh5.f0.f319900a;
    }
}
