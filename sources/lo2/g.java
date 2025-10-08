package lo2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import di5.l;
import j42.a1;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.n;
import ph5.c1;
import rd5.t0;
import rd5.u0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f298913a;

    /* renamed from: b, reason: collision with root package name */
    public FinderThumbPlayerProxy f298914b;

    /* renamed from: c, reason: collision with root package name */
    public BaseFinderFeed f298915c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f298916d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f298917e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f298918f;

    /* renamed from: g, reason: collision with root package name */
    public l f298919g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f298920h;

    /* renamed from: i, reason: collision with root package name */
    public de5.c f298921i;

    public g(Context context) {
        o.g(context, "context");
        this.f298913a = context;
    }

    public static final float a(g gVar, boolean z16) {
        long j16;
        FinderThumbPlayerProxy finderThumbPlayerProxy = gVar.f298914b;
        long videoDurationMs = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getVideoDurationMs() : 0L;
        if (videoDurationMs == 0) {
            return 0.0f;
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = gVar.f298914b;
        long currentPlayMs = finderThumbPlayerProxy2 != null ? finderThumbPlayerProxy2.getCurrentPlayMs() : 0L;
        if (z16) {
            j16 = videoDurationMs - currentPlayMs < 10000 ? videoDurationMs - 10000 : 10000 + currentPlayMs;
        } else {
            j16 = currentPlayMs >= 10000 ? currentPlayMs - 10000 : 0L;
        }
        return j16 / videoDurationMs;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public static final void b(g gVar, long j16, long j17, long j18) {
        gVar.getClass();
        long jMax = Math.max(0L, j17);
        FinderThumbPlayerProxy finderThumbPlayerProxy = gVar.f298914b;
        if (finderThumbPlayerProxy != null) {
            float f16 = jMax;
            finderThumbPlayerProxy.w(f16 / 1000.0f, false, 3);
            WeImageView weImageView = gVar.f298916d;
            if (weImageView != null) {
                weImageView.setVisibility(4);
            }
            a1.v(finderThumbPlayerProxy);
            l lVar = gVar.f298919g;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(f16 / j18));
            }
            e(gVar, 0L, new e(gVar), 1, null);
            m2.j("FinderSeekHelper", "fast seekTo " + jMax + " currentMs " + j16, null);
        }
    }

    public static void e(g gVar, long j16, di5.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            a20 a20Var = a20.f118939a;
            j16 = ((Number) ((o32.g) ((n) a20.Mc).getValue()).p()).intValue();
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        if (j16 > 0) {
            de5.c cVar = gVar.f298921i;
            if (cVar != null) {
                cVar.cancel(false);
            }
            u0 u0Var = t0.f344539d;
            f fVar = new f(gVar, aVar);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            gVar.f298921i = t0Var.z(fVar, j16, false);
            return;
        }
        WeImageView weImageView = gVar.f298917e;
        if (weImageView != null) {
            weImageView.setVisibility(4);
        }
        WeImageView weImageView2 = gVar.f298918f;
        if (weImageView2 != null) {
            weImageView2.setVisibility(4);
        }
        de5.c cVar2 = gVar.f298921i;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        gVar.f298921i = null;
    }

    public final void c(WeImageView weImageView, WeImageView weImageView2, WeImageView weImageView3, l lVar, di5.a aVar) {
        this.f298916d = weImageView;
        this.f298919g = lVar;
        this.f298920h = aVar;
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((n) a20.Lc).getValue()).p()).booleanValue()) {
            this.f298917e = weImageView2;
            if (weImageView2 != null) {
                weImageView2.setOnClickListener(new a(this));
            }
            this.f298918f = weImageView3;
            if (weImageView3 != null) {
                weImageView3.setOnClickListener(new b(this));
            }
            Context context = this.f298913a;
            o.g(context, "context");
            boolean z16 = context instanceof MMFragmentActivity;
            jz jzVar = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("behaviour_session_id", al2VarJ3 != null ? al2VarJ3.getString(0) : null);
            lVarArr[1] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            jz jzVar2 = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            lVarArr[2] = new oh5.l("comment_scene", jzVar2 != null ? Integer.valueOf(jzVar2.J3().getInteger(5)) : null);
            Map mapJ = c1.j(lVarArr);
            kq1.a aVar2 = (kq1.a) ((v) n0.c(v.class));
            aVar2.xd(weImageView2, 40, 1, false);
            aVar2.pe(weImageView2, "feed_play_forward_button");
            aVar2.Xd(weImageView2, mapJ);
            aVar2.da(weImageView2, new c(this));
            kq1.a aVar3 = (kq1.a) ((v) n0.c(v.class));
            aVar3.xd(weImageView3, 40, 1, false);
            aVar3.pe(weImageView3, "feed_play_back_button");
            aVar3.Xd(weImageView3, mapJ);
            aVar3.da(weImageView3, new d(this));
        }
    }

    public final float d() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f298914b;
        if (finderThumbPlayerProxy == null) {
            return 0.0f;
        }
        long videoDurationMs = finderThumbPlayerProxy.getVideoDurationMs();
        if (videoDurationMs == 0) {
            return 0.0f;
        }
        return finderThumbPlayerProxy.getCurrentPlayMs() / videoDurationMs;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = r3.f298915c
            r1 = 0
            if (r0 == 0) goto L13
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r0.getFeedObject()
            if (r0 == 0) goto L13
            boolean r0 = r0.isLongVideo()
            r2 = 1
            if (r0 != r2) goto L13
            goto L14
        L13:
            r2 = r1
        L14:
            if (r2 != 0) goto L17
            return
        L17:
            de5.c r0 = r3.f298921i
            if (r0 == 0) goto L1e
            r0.cancel(r1)
        L1e:
            r0 = 0
            r3.f298921i = r0
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = r3.f298917e
            if (r0 != 0) goto L26
            goto L29
        L26:
            r0.setVisibility(r1)
        L29:
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = r3.f298918f
            if (r0 != 0) goto L2e
            goto L31
        L2e:
            r0.setVisibility(r1)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lo2.g.f():void");
    }
}
