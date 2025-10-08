package p42;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.FinderRedDotImageLoadFailStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a80;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class r implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.g0 f324332a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.g0 f324333b;

    /* renamed from: c */
    public final /* synthetic */ String f324334c;

    /* renamed from: d */
    public final /* synthetic */ String f324335d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f324336e;

    /* renamed from: f */
    public final /* synthetic */ ra f324337f;

    /* renamed from: g */
    public final /* synthetic */ kr2 f324338g;

    public r(kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.g0 g0Var2, String str, String str2, kotlin.jvm.internal.h0 h0Var, ra raVar, kr2 kr2Var) {
        this.f324332a = g0Var;
        this.f324333b = g0Var2;
        this.f324334c = str;
        this.f324335d = str2;
        this.f324336e = h0Var;
        this.f324337f = raVar;
        this.f324338g = kr2Var;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        kotlin.jvm.internal.g0 g0Var = this.f324332a;
        long j16 = g0Var.f292780d;
        long jElapsedRealtime = 0;
        if (j16 > 0) {
            long j17 = this.f324333b.f292780d;
            jElapsedRealtime = j17 > 0 ? j17 - j16 : SystemClock.elapsedRealtime() - g0Var.f292780d;
        }
        kotlin.jvm.internal.h0 h0Var = this.f324336e;
        if (z16) {
            return;
        }
        oc0 oc0Var = oc0.f120146a;
        boolean zBooleanValue = ((Boolean) g20.f(g20.f119691a, a20.f118939a, "DSL\u7ea2\u70b9\u56fe\u7247\u4e0b\u8f7d\u5931\u8d25\u4e0a\u62a5\u5f00\u5173", iw1.c0.clicfg_finder_dsl_reddot_render_load_pic_fail_report_switch, Boolean.TRUE, false, a80.f119341d, 8, null)).booleanValue();
        StringBuilder sb6 = new StringBuilder("notifyImageLoadResult url=");
        String url = this.f324335d;
        sb6.append(url);
        sb6.append(" (");
        sb6.append((String) h0Var.f292782d);
        sb6.append(") fail timeCost=");
        sb6.append(jElapsedRealtime);
        sb6.append(",reportFail=");
        sb6.append(zBooleanValue);
        m2.e(this.f324334c, sb6.toString(), null);
        if (zBooleanValue) {
            String field_tips_uuid = this.f324337f.field_tips_uuid;
            kotlin.jvm.internal.o.f(field_tips_uuid, "field_tips_uuid");
            String str = this.f324338g.f403377i;
            if (str == null) {
                str = "";
            }
            int i16 = (int) jElapsedRealtime;
            kotlin.jvm.internal.o.g(url, "url");
            FinderRedDotImageLoadFailStruct finderRedDotImageLoadFailStruct = new FinderRedDotImageLoadFailStruct();
            finderRedDotImageLoadFailStruct.f54854d = finderRedDotImageLoadFailStruct.b("redDotPath", str, true);
            finderRedDotImageLoadFailStruct.f54855e = finderRedDotImageLoadFailStruct.b("redDotTipsUuid", field_tips_uuid, true);
            finderRedDotImageLoadFailStruct.f54856f = finderRedDotImageLoadFailStruct.b("loadFailUrl", url, true);
            finderRedDotImageLoadFailStruct.f54857g = i16;
            finderRedDotImageLoadFailStruct.k();
            ((f3) bv4.n0.c(f3.class)).Dg(finderRedDotImageLoadFailStruct);
        }
    }
}
