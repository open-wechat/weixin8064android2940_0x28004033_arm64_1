package uk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.s;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.v1;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f373584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i16) {
        super(0);
        this.f373584d = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarG = v1.g();
        l lVar = l.f373586a;
        StringBuilder sb6 = new StringBuilder("_tmpl_download_time_");
        int i16 = this.f373584d;
        sb6.append(i16);
        s.c(r4VarG, sb6.toString());
        p1.k(i16);
        return f0.f319900a;
    }
}
