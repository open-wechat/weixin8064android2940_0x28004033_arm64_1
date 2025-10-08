package com.tencent.mm.plugin.finder.profile;

import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import to2.d1;

/* loaded from: classes2.dex */
public final class h extends jd0 {

    /* renamed from: a */
    public final Activity f116460a;

    /* renamed from: b */
    public final boolean f116461b;

    /* renamed from: c */
    public final int f116462c;

    /* renamed from: d */
    public final boolean f116463d;

    /* renamed from: e */
    public final boolean f116464e;

    /* renamed from: f */
    public final boolean f116465f;

    /* renamed from: g */
    public final int f116466g;

    public /* synthetic */ h(Activity activity, boolean z16, int i16, boolean z17, boolean z18, int i17, kotlin.jvm.internal.i iVar) {
        this(activity, z16, i16, (i17 & 8) != 0 ? false : z17, (i17 & 16) != 0 ? false : z18);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new FinderProfileLayoutConfig$getItemConvertFactory$1(this, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public m2 c() {
        return this.f116466g == 3 ? new f(this) : new g();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, this.f116466g);
        gridLayoutManager.setItemPrefetchEnabled(true);
        return gridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f116465f ? ((d1) d05.z.f207384a.a(context).a(d1.class)).f366190g : ((d1) d05.z.f207384a.a(context).a(d1.class)).f366189f;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h(android.app.Activity r2, boolean r3, int r4, boolean r5, boolean r6) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r2, r0)
            r1.<init>()
            r1.f116460a = r2
            r1.f116461b = r3
            r1.f116462c = r4
            r1.f116463d = r5
            r1.f116464e = r6
            r2 = 2
            if (r4 == 0) goto L17
            if (r4 != r2) goto L33
        L17:
            r3 = 1
            if (r5 != 0) goto L34
            com.tencent.mm.plugin.finder.storage.a20 r4 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r4 = com.tencent.mm.plugin.finder.storage.a20.K7
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            o32.g r4 = (o32.g) r4
            java.lang.Object r4 = r4.p()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 != r3) goto L33
            goto L34
        L33:
            r3 = 0
        L34:
            r1.f116465f = r3
            if (r3 == 0) goto L39
            r2 = 3
        L39:
            r1.f116466g = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.h.<init>(android.app.Activity, boolean, int, boolean, boolean):void");
    }
}
