package de2;

import com.tencent.mm.plugin.finder.assist.z8;
import com.tencent.mm.plugin.finder.live.plugin.ka;
import com.tencent.mm.plugin.finder.live.plugin.s9;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f210313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        super(0);
        this.f210313d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        z8 z8Var = z8.f97262a;
        f fVar = this.f210313d;
        z8Var.b(fVar.f389186a, z8.f97267f > 0 ? 1 : 0, 0, "anchorEnd", "0-vBitrate:" + sh0.w.f356156c);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveStatisticsReport", "anchorStatisticsReport reset", null);
        z8.f97263b = 0L;
        z8.f97264c = 0L;
        z8.f97265d = 0L;
        z8.f97266e = 0L;
        z8.f97267f = 0L;
        z8.f97269h = 0;
        z8.f97268g = 1;
        td2.a aVar = fVar.f389172c;
        if (aVar != null) {
            k4 k4Var = aVar.f363687e;
            s9 s9Var = k4Var.f210434h;
            if (s9Var != null) {
                s9Var.K0(8);
            }
            ka kaVar = k4Var.R;
            if (kaVar != null) {
                kaVar.K0(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
