package l83;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultitalkStatusIconLayout;
import nt0.w1;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Context f296653a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f296654b;

    /* renamed from: c, reason: collision with root package name */
    public final MultitalkStatusIconLayout f296655c;

    /* renamed from: d, reason: collision with root package name */
    public final MultitalkStatusIconLayout f296656d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f296657e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f296658f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.multitalk.ui.t f296659g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f296660h;

    /* renamed from: i, reason: collision with root package name */
    public int f296661i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f296662j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f296663k;

    /* renamed from: l, reason: collision with root package name */
    public final String f296664l;

    public p(Context context, com.tencent.mm.plugin.multitalk.ui.t defaultMemberInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(defaultMemberInfo, "defaultMemberInfo");
        this.f296653a = context;
        this.f296654b = new i0(context);
        this.f296655c = new MultitalkStatusIconLayout(context, null, 2, null);
        this.f296656d = new MultitalkStatusIconLayout(context, null, 2, null);
        this.f296657e = oh5.h.a(new j(this));
        this.f296658f = oh5.h.a(new n(this));
        this.f296659g = defaultMemberInfo;
        this.f296660h = oh5.h.a(new o(this));
        this.f296661i = -1;
        this.f296664l = w1.s();
        e(defaultMemberInfo, true);
    }

    public final int a() {
        return d().getResources().getDimensionPixelSize(R.dimen.f36528d9) + (this.f296663k ? d().getResources().getDimensionPixelSize(R.dimen.f36546dr) : 0) + d().getResources().getDimensionPixelSize(R.dimen.f36528d9) + (d().getResources().getDimensionPixelSize(R.dimen.f36550dv) * 2);
    }

    public final h b() {
        return (h) ((oh5.n) this.f296657e).getValue();
    }

    public final RelativeLayout c() {
        return (RelativeLayout) ((oh5.n) this.f296658f).getValue();
    }

    public final TextView d() {
        return (TextView) this.f296660h.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.plugin.multitalk.ui.t r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "memberInfo"
            kotlin.jvm.internal.o.g(r5, r0)
            com.tencent.mm.plugin.multitalk.ui.t r0 = r4.f296659g
            boolean r0 = kotlin.jvm.internal.o.b(r5, r0)
            if (r0 == 0) goto L10
            if (r6 != 0) goto L10
            return
        L10:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "update member info "
            r0.<init>(r1)
            java.lang.String r1 = r5.f141488b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.MT.MultiTalkAvatarHolder"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultitalkStatusIconLayout r0 = r4.f296655c
            r0.b(r5)
            com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultitalkStatusIconLayout r0 = r4.f296656d
            r0.a(r5)
            l83.i0 r0 = r4.f296654b
            if (r6 != 0) goto L50
            com.tencent.mm.plugin.multitalk.ui.t r6 = r4.f296659g
            boolean r2 = r6.f141490d
            boolean r3 = r5.f141490d
            if (r2 != r3) goto L50
            boolean r6 = r6.a()
            boolean r2 = r5.a()
            if (r6 != r2) goto L50
            com.tencent.mm.plugin.multitalk.ui.t r6 = r4.f296659g
            java.lang.String r6 = r6.f141488b
            boolean r6 = kotlin.jvm.internal.o.b(r6, r1)
            if (r6 != 0) goto L81
        L50:
            r0.d(r5)
            android.widget.TextView r6 = r4.d()
            java.lang.Class<r53.i3> r2 = r53.i3.class
            wg0.a r2 = rg0.j1.s(r2)
            r53.i3 r2 = (r53.i3) r2
            com.tencent.mm.plugin.messenger.foundation.u1 r2 = (com.tencent.mm.plugin.messenger.foundation.u1) r2
            com.tencent.mm.storage.o3 r2 = r2.fa()
            if (r2 == 0) goto L75
            r3 = 1
            com.tencent.mm.storage.d3 r2 = r2.n(r1, r3)
            if (r2 == 0) goto L75
            java.lang.String r2 = r2.k2()
            if (r2 == 0) goto L75
            goto L76
        L75:
            r2 = r1
        L76:
            r6.setText(r2)
            java.lang.String r6 = r4.f296664l
            boolean r6 = kotlin.jvm.internal.o.b(r1, r6)
            r4.f296663k = r6
        L81:
            r0.e(r5)
            r4.f296659g = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l83.p.e(com.tencent.mm.plugin.multitalk.ui.t, boolean):void");
    }
}
