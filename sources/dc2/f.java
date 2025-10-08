package dc2;

import android.view.MenuItem;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import tw4.h4;
import wq4.kr2;

/* loaded from: classes.dex */
public final class f extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f209959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MenuItem menuItem) {
        super(2);
        this.f209959d = menuItem;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.plugin.finder.extension.reddot.a result = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        o.g(result, "result");
        boolean z16 = result.f99557a;
        MenuItem menuItem = this.f209959d;
        if (z16) {
            kr2 kr2Var = result.f99558b;
            if (!(kr2Var != null && kr2Var.f403372d == 6) || zBooleanValue) {
                h4 h4Var = (h4) menuItem;
                h4Var.f367651d = false;
                h4Var.f367652e = true;
            } else {
                h4 h4Var2 = (h4) menuItem;
                h4Var2.f367651d = true;
                h4Var2.f367652e = false;
            }
        } else {
            h4 h4Var3 = (h4) menuItem;
            h4Var3.f367651d = false;
            h4Var3.f367652e = false;
        }
        return f0.f319900a;
    }
}
