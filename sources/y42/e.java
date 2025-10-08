package y42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import t42.j7;

/* loaded from: classes2.dex */
public final class e extends r {
    @Override // y42.r
    public void A(c75.s0 holder, View jumpView, l0 infoEx, p cache, String str) {
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(cache, "cache");
        super.A(holder, jumpView, infoEx, cache, str);
        if (cache instanceof t0) {
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            t0 t0Var = (t0) cache;
            y("reportAdExpose", (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject.getId(), t0Var);
            B(jumpView, t0Var);
            d dVar = new d(this, jumpView, t0Var, holder, str);
            if (t0Var.f429713m == 0) {
                jumpView.post(dVar);
            } else {
                dVar.run();
            }
            Runnable runnable = this.f429684l;
            jumpView.removeCallbacks(runnable);
            jumpView.postDelayed(runnable, 1000L);
        }
    }

    public final void B(View view, t0 t0Var) {
        if (t0Var.f429713m <= 0 || t0Var.f429714n <= 0) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            Integer numValueOf2 = Integer.valueOf(view.getHeight());
            t0Var.f429713m = numValueOf.intValue();
            t0Var.f429714n = numValueOf2.intValue();
        }
    }

    @Override // y42.r
    public void w() {
        Context context;
        String str;
        p pVar = this.f429681i;
        t0 t0Var = pVar instanceof t0 ? (t0) pVar : null;
        if (t0Var == null || (context = this.f429680h) == null) {
            return;
        }
        kotlin.jvm.internal.o.d(context);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null || (str = jzVar.f126832o) == null) {
            str = "";
        }
        String str2 = str;
        Context context2 = this.f429680h;
        kotlin.jvm.internal.o.d(context2);
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        long j16 = ((j7) zVar.a((AppCompatActivity) context2).a(j7.class)).f361025y;
        String str3 = this.f429682j;
        int i16 = kotlin.jvm.internal.o.b(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str3) ? 2 : kotlin.jvm.internal.o.b("TWO_FLOW", str3) ? 4 : kotlin.jvm.internal.o.b("single_comment", str3) ? 5 : 1;
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((f3) mVarC).Vf(str2, true, false, t0Var.f429664f, t0Var.f429713m, t0Var.f429714n, (8640 & 64) != 0 ? 0 : 0, (8640 & 128) != 0 ? 0 : 0, (8640 & 256) != 0 ? 0 : 0, (8640 & 512) != 0 ? "" : t0Var.f429668j, (8640 & 1024) != 0 ? 0L : t0Var.f429667i, j16, (8640 & 4096) != 0 ? 0 : i16, (8640 & 8192) != 0 ? 0.0f : 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    @Override // y42.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(c75.s0 r30, android.view.View r31, y42.l0 r32, y42.p r33, int r34, int r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.e.z(c75.s0, android.view.View, y42.l0, y42.p, int, int, java.lang.String):void");
    }
}
