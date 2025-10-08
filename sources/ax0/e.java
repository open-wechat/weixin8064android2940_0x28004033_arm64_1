package ax0;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import kotlin.jvm.internal.o;
import yw0.n;
import yw0.p;

/* loaded from: classes7.dex */
public final class e implements n {

    /* renamed from: a, reason: collision with root package name */
    public Button f10208a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f10209b = oh5.h.a(a.f10203d);

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f10210c = oh5.h.a(b.f10204d);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f10211d = oh5.h.a(new c(this));

    /* renamed from: e, reason: collision with root package name */
    public f f10212e;

    @Override // yw0.n
    public View a(Context context) {
        o.g(context, "context");
        if (this.f10208a == null) {
            this.f10208a = new Button(context);
            c(null, this.f10212e);
        }
        Button button = this.f10208a;
        o.d(button);
        return button;
    }

    @Override // yw0.n
    public void b(p pVar) {
        f fVar = (f) pVar;
        f fVar2 = this.f10212e;
        this.f10212e = fVar;
        c(fVar2, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(ax0.f r22, ax0.f r23) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ax0.e.c(ax0.f, ax0.f):void");
    }

    @Override // yw0.n
    public p getViewModel() {
        return this.f10212e;
    }
}
