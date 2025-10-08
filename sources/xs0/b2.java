package xs0;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.TextureView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.b7;
import com.tencent.mm.mj_template.sns.compose.widget.i5;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigFinderTemplateListType;
import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsTemplateListType;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import j1.p4;
import j1.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import ls0.g5;
import tw4.u7;
import wq4.gm6;

/* loaded from: classes6.dex */
public abstract class b2 extends UIComponent implements os0.k {
    public final oh5.g A;
    public kotlinx.coroutines.q2 B;
    public kotlinx.coroutines.q2 C;
    public final oh5.g D;
    public final oh5.g E;
    public final di5.a F;
    public final oh5.g G;
    public final oh5.g H;

    /* renamed from: d, reason: collision with root package name */
    public boolean f427295d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f427296e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f427297f;

    /* renamed from: g, reason: collision with root package name */
    public final List f427298g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f427299h;

    /* renamed from: i, reason: collision with root package name */
    public final j1.u2 f427300i;

    /* renamed from: m, reason: collision with root package name */
    public es0.b1 f427301m;

    /* renamed from: n, reason: collision with root package name */
    public vs0.a f427302n;

    /* renamed from: o, reason: collision with root package name */
    public final j1.u2 f427303o;

    /* renamed from: p, reason: collision with root package name */
    public final String f427304p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f427305q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f427306r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f427307s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f427308t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f427309u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f427310v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f427311w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f427312x;

    /* renamed from: y, reason: collision with root package name */
    public final j1.u2 f427313y;

    /* renamed from: z, reason: collision with root package name */
    public final j1.u2 f427314z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f427296e = new ArrayList();
        oh5.i iVar = oh5.i.f319905f;
        this.f427297f = oh5.h.b(iVar, new r(this));
        this.f427298g = new ArrayList();
        Integer numValueOf = Integer.valueOf(v55.c1.f378898a.i(v55.y.RepairerConfig_Maas_SnsSpringStrategy_Int, -1));
        numValueOf = numValueOf.intValue() != -1 ? numValueOf : null;
        this.f427299h = !((numValueOf != null ? numValueOf.intValue() : ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsVideoTemplateMiaojianRecommendEnabled", 1)) == 1);
        this.f427300i = r4.c(null, null, 2, null);
        this.f427303o = r4.c(Boolean.FALSE, null, 2, null);
        StringBuilder sb6 = new StringBuilder();
        r7 r7Var = q7.f199827a;
        sb6.append(vj0.b.i0("TemplateExport").o());
        sb6.append('/');
        this.f427304p = sb6.toString();
        this.f427305q = oh5.h.a(s.f427462d);
        this.f427306r = oh5.h.b(iVar, new g0(this));
        this.f427307s = oh5.h.b(iVar, new a2(this));
        this.f427308t = oh5.h.b(iVar, new j0(this));
        this.f427309u = oh5.h.b(iVar, new p(this));
        this.f427310v = oh5.h.b(iVar, new v0(this));
        this.f427311w = oh5.h.b(iVar, new q0(this));
        this.f427312x = oh5.h.b(iVar, new x1(this));
        this.f427313y = r4.c(0, null, 2, null);
        this.f427314z = r4.c(Double.valueOf(0.0d), null, 2, null);
        this.A = oh5.h.b(iVar, t1.f427476d);
        this.D = oh5.h.b(iVar, new v1(this));
        this.E = oh5.h.b(iVar, new q(this));
        this.F = new w0(this);
        this.G = oh5.h.b(iVar, new o0(this));
        this.H = oh5.h.b(iVar, new h(this));
    }

    public static final int B3(b2 b2Var) {
        return ((Number) ((p4) b2Var.f427313y).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(xs0.b2 r7, com.tencent.mm.mj_template.sns.compose.widget.l5 r8, kotlin.coroutines.Continuation r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof xs0.a1
            if (r0 == 0) goto L16
            r0 = r9
            xs0.a1 r0 = (xs0.a1) r0
            int r1 = r0.f427288g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f427288g = r1
            goto L1b
        L16:
            xs0.a1 r0 = new xs0.a1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.f427286e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f427288g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r7 = r0.f427285d
            os0.l r7 = (os0.l) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6d
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            android.app.Activity r9 = r7.getContext()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.o.g(r9, r2)
            d05.z r2 = d05.z.f207384a
            boolean r5 = r9 instanceof androidx.appcompat.app.AppCompatActivity
            if (r5 == 0) goto L9e
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            d05.v r9 = r2.a(r9)
            java.lang.Class<os0.l> r2 = os0.l.class
            d05.c r9 = r9.c(r2)
            os0.l r9 = (os0.l) r9
            xs0.e1 r2 = new xs0.e1
            r2.<init>(r8, r7, r9, r3)
            r0.f427285d = r9
            r0.f427288g = r4
            r7 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r7 = kotlinx.coroutines.y3.c(r7, r2, r0)
            if (r7 != r1) goto L6a
            goto L9d
        L6a:
            r6 = r9
            r9 = r7
            r7 = r6
        L6d:
            r1 = r9
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 != 0) goto L7d
            r8 = 2131771783(0x7f104187, float:1.9174907E38)
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r7 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r7
            r7.f4(r8)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L9d
        L7d:
            com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct r7 = zr0.a.f447198a
            if (r7 != 0) goto L82
            goto L84
        L82:
            r7.f56106d = r4
        L84:
            if (r7 != 0) goto L87
            goto L94
        L87:
            r8 = 0
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "failReason"
            java.lang.String r8 = r7.b(r9, r8, r4)
            r7.f56114l = r8
        L94:
            com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct r7 = zr0.a.f447198a
            if (r7 == 0) goto L9b
            r7.k()
        L9b:
            zr0.a.f447198a = r3
        L9d:
            return r1
        L9e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.b2.C3(xs0.b2, com.tencent.mm.mj_template.sns.compose.widget.l5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void D3(b2 b2Var) {
        b2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "preloadMusic: ", null);
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        os0.x xVar = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65683m;
        List list = (List) xVar.f322077c.getValue();
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Template.TemplateControlUIC", "preloadMusic: music info list is null", null);
            return;
        }
        MJMusicInfo mJMusicInfo = (MJMusicInfo) xVar.f322078d.getValue();
        String musicID = mJMusicInfo != null ? mJMusicInfo.getMusicID() : null;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MJMusicInfo) it.next()).getMusicID());
        }
        int iIndexOf = arrayList.indexOf(musicID);
        g5.f299614a.A(ph5.p0.f327427d, arrayList.subList(Math.max(0, iIndexOf), Math.min(iIndexOf + 3, arrayList.size())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0235 A[PHI: r3 r9 r23
  0x0235: PHI (r3v1 com.tencent.mm.ui.MMActivity) = (r3v0 com.tencent.mm.ui.MMActivity), (r3v10 com.tencent.mm.ui.MMActivity) binds: [B:90:0x022b, B:88:0x0227] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r9v2 'scene' java.lang.String) = (r9v1 'scene' java.lang.String), (r9v11 'scene' java.lang.String) binds: [B:90:0x022b, B:88:0x0227] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r23v2 xs0.b2) = (r23v1 xs0.b2), (r23v8 xs0.b2) binds: [B:90:0x022b, B:88:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0238  */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void E3(xs0.b2 r23, kk3.o0 r24) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.b2.E3(xs0.b2, kk3.o0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object J3(xs0.b2 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.b2.J3(xs0.b2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // os0.k
    public Object E1(String str, Continuation continuation) {
        boolean zK0 = x8.K0(str);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zK0) {
            return f0Var;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Object objA = os0.g.a(((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).D, str, null, continuation, 2, null);
        return objA == uh5.a.f373049d ? objA : f0Var;
    }

    public abstract Object F3(String str, Continuation continuation);

    public abstract Object G3(Continuation continuation);

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I3(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof xs0.e
            if (r0 == 0) goto L13
            r0 = r8
            xs0.e r0 = (xs0.e) r0
            int r1 = r0.f427346g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f427346g = r1
            goto L18
        L13:
            xs0.e r0 = new xs0.e
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f427344e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f427346g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f427343d
            xs0.b2 r0 = (xs0.b2) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            java.lang.Object r2 = r0.f427343d
            xs0.b2 r2 = (xs0.b2) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4e
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f427343d = r7
            r0.f427346g = r4
            java.lang.Object r8 = r7.G3(r0)
            if (r8 != r1) goto L4d
            return r1
        L4d:
            r2 = r7
        L4e:
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L6f
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            xs0.f r6 = new xs0.f
            r6.<init>(r2, r8, r5)
            r0.f427343d = r2
            r0.f427346g = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r4, r6, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            r0 = r2
        L67:
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L6d
            r2 = r0
            goto L6f
        L6d:
            r5 = r8
            goto L7f
        L6f:
            com.tencent.mm.mj_template.sns.compose.widget.l7 r8 = r2.b4()
            ph5.p0 r0 = ph5.p0.f327427d
            r8.c(r0)
            java.lang.String r8 = "MicroMsg.Template.TemplateControlUIC"
            java.lang.String r0 = "get template list info error"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r0, r5)
        L7f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.b2.I3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract os0.e K3();

    public abstract os0.h L3();

    public TemplateClipMusicPickerComponentLayout M3() {
        return new TemplateClipMusicPickerComponentLayout(getContext(), null);
    }

    public EditorAudioView.a N3() {
        return null;
    }

    public abstract a O3();

    public abstract Object P3(Continuation continuation);

    public abstract b Q3();

    @Override // os0.k
    public void R0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "onMovieSessionCreated: ", null);
        TextureView textureView = new TextureView(getActivity());
        j1.u2 u2Var = this.f427300i;
        ((p4) u2Var).setValue(textureView);
        TextureView textureView2 = (TextureView) ((p4) u2Var).getValue();
        if (textureView2 != null) {
            textureView2.setVisibility(4);
        }
        TextureView textureView3 = (TextureView) ((p4) u2Var).getValue();
        if (textureView3 == null) {
            return;
        }
        textureView3.setSurfaceTextureListener(new z0(this));
    }

    public abstract String R3();

    public abstract int S3();

    public final as0.f0 T3() {
        return (as0.f0) this.f427306r.getValue();
    }

    public abstract b7 U3();

    public abstract es0.c V3();

    public abstract com.tencent.mm.mj_template.sns.compose.widget.t0 W3();

    public final os0.d X3() {
        return (os0.d) this.D.getValue();
    }

    public abstract boolean Y3();

    public final ls0.d a4() {
        return (ls0.d) this.f427312x.getValue();
    }

    public final l7 b4() {
        return (l7) this.f427307s.getValue();
    }

    public abstract boolean c4();

    public abstract boolean d4();

    public void e4(Throwable th6) {
        T3().dismiss();
    }

    @Override // os0.k
    public void f(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Template.TemplateControlUIC", "onSdkError:".concat(msg), null);
        T3().dismiss();
        u7.g(getContext(), getContext().getString(R.string.f46761aq3));
        getContext().finish();
    }

    public void f4(Throwable th6, String musicId) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
    }

    @Override // os0.k
    public void g1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "onPreview", null);
        T3().dismiss();
        TextureView textureView = (TextureView) ((p4) this.f427300i).getValue();
        if (textureView != null) {
            textureView.setVisibility(0);
        }
        ((p4) this.f427303o).setValue(Boolean.TRUE);
        n4();
    }

    public void g4(kk3.o0 launchType) {
        kotlin.jvm.internal.o.g(launchType, "launchType");
    }

    @Override // os0.k
    public Object h1(Continuation continuation) {
        a aVarO3;
        Object next;
        boolean zC4 = c4();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zC4 && (aVarO3 = O3()) != null) {
            Iterator it = b4().b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((l5) next).f65955a, aVarO3.f427283a)) {
                    break;
                }
            }
            l5 l5Var = (l5) next;
            if (l5Var != null && (l5Var instanceof j5)) {
                zr0.d.f447202a.a((j5) l5Var, getContext(), new d(this, l5Var));
            }
        }
        return f0Var;
    }

    public void h4(Throwable th6, String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
    }

    public void i4(String templateId, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
    }

    public void j4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "performExport", null);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new j1(this, null), 3, null);
    }

    public abstract void k4(ls0.b0 b0Var);

    public abstract void l4();

    @Override // os0.k
    public void m(float f16) throws Resources.NotFoundException {
        as0.f0 f0VarT3 = T3();
        String string = getResources().getString(R.string.gvr, Integer.valueOf(fi5.d.b(f16 * 100)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        f0VarT3.d(string);
    }

    public final void m4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "preloadTemplate: ", null);
        List listB = b4().b();
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            l5 l5Var = (l5) next;
            if (l5Var.f65957c && !wk5.n0.A(l5Var.f65955a, "@@", false, 2, null)) {
                z16 = true;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((l5) it5.next()).f65955a);
        }
        int iIndexOf = arrayList2.indexOf(b4().a());
        if (iIndexOf > 0) {
            ArrayList arrayList3 = new ArrayList();
            int i16 = iIndexOf - 1;
            int i17 = iIndexOf + 2;
            int size = arrayList2.size();
            if (i17 <= size) {
                size = i17;
            }
            arrayList3.addAll(arrayList2.subList(i16, size));
            if (i16 > 0) {
                int size2 = arrayList2.size();
                if (i16 > size2) {
                    i16 = size2;
                }
                arrayList3.addAll(arrayList2.subList(0, i16));
            }
            if (i17 < arrayList2.size()) {
                arrayList3.addAll(arrayList2.subList(i17, arrayList2.size()));
            }
            arrayList2 = arrayList3;
        }
        g5.f299614a.A(arrayList2, ph5.p0.f327427d);
    }

    public final void n4() {
        MJMovieSession mJMovieSession;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ls0.l7 l7Var = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65677d;
        Double videoAspectRatio = (l7Var == null || (mJMovieSession = l7Var.f299793a) == null) ? null : mJMovieSession.getVideoAspectRatio();
        double dDoubleValue = videoAspectRatio == null ? 1.0d : videoAspectRatio.doubleValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "refreshScreenRatio: " + dDoubleValue, null);
        ((p4) this.f427314z).setValue(Double.valueOf(dDoubleValue));
    }

    public final void o4(int i16) {
        if (this.f427295d) {
            return;
        }
        ms0.f fVar = ms0.f.f306478a;
        ms0.f.f306481d = kotlinx.coroutines.l.d(ms0.f.f306479b, null, null, new ms0.e(ms0.f.f306481d, i16, null), 3, null);
        this.f427295d = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        o4(1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        T3().e(false);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MMComposeView) this.f427297f.getValue()).setContent(q1.i.c(-712169128, true, new f0(this, (os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))));
        if (this.f427299h) {
            l4();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        ArrayList arrayList;
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("Template_Media_List");
        ArrayList mediaList = this.f427296e;
        if (parcelableArrayListExtra != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "media size :" + parcelableArrayListExtra.size(), null);
            int i16 = 0;
            for (Object obj : parcelableArrayListExtra) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "index:" + i16 + " path:" + ((GalleryItem$MediaItem) obj).f130043d, null);
                i16 = i17;
            }
            mediaList.addAll(parcelableArrayListExtra);
        }
        StringBuilder sb6 = new StringBuilder("showSpringStrategy:");
        boolean z16 = this.f427299h;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", sb6.toString(), null);
        super.onCreateBefore(bundle);
        d05.u uVar = d05.u.f207372a;
        os0.l lVar = (os0.l) uVar.b(getContext()).c(os0.l.class);
        os0.l lVar2 = (os0.l) uVar.b(getContext()).c(os0.l.class);
        q4(mediaList);
        MaasSdkUIC maasSdkUIC = (MaasSdkUIC) lVar2;
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        maasSdkUIC.f65692v = mediaList;
        maasSdkUIC.f65686p = false;
        os0.e provider = K3();
        kotlin.jvm.internal.o.g(provider, "provider");
        maasSdkUIC.f65693w = provider;
        maasSdkUIC.f65679f = this;
        os0.h params = L3();
        kotlin.jvm.internal.o.g(params, "params");
        maasSdkUIC.f65678e = params;
        boolean z17 = kotlin.jvm.internal.o.b(params.f321880a, "MomentsTemplateRecommendv2") && v55.c1.f378898a.g(new RepairerConfigSnsTemplateListType()) == 1;
        boolean z18 = kotlin.jvm.internal.o.b(maasSdkUIC.f65678e.f321880a, "TemplateRecommendv2") && v55.c1.f378898a.g(new RepairerConfigFinderTemplateListType()) == 1;
        if (z17 || z18) {
            boolean z19 = params.f321881b;
            boolean z26 = params.f321882c;
            int i18 = params.f321883d;
            boolean z27 = params.f321884e;
            int i19 = params.f321886g;
            boolean z28 = params.f321887h;
            List list = params.f321888i;
            arrayList = mediaList;
            boolean z29 = params.f321889j;
            List defaultTemplateIDs = params.f321885f;
            kotlin.jvm.internal.o.g(defaultTemplateIDs, "defaultTemplateIDs");
            maasSdkUIC.f65678e = new os0.h("alltemplaterecommend", z19, z26, i18, z27, defaultTemplateIDs, i19, z28, list, z29);
        } else {
            arrayList = mediaList;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "set homepage template from wechat backend", null);
            ((MaasSdkUIC) lVar).f65685o = false;
            kotlinx.coroutines.l.d(getMainScope(), null, null, new x0(this, null), 3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "set homepage template from maas", null);
            ((MaasSdkUIC) lVar).f65685o = true;
            ComponentCallbacks2 context = getContext();
            androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
            if (yVar != null) {
                ((MaasSdkUIC) ((os0.l) uVar.b(getContext()).c(os0.l.class))).f65681h.observe(yVar, new y0(this));
            }
        }
        hi3.k kVar = hi3.k.f261943a;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((GalleryItem$MediaItem) it.next()).f130043d);
        }
        kVar.b(arrayList3, 5, false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((p4) this.f427300i).setValue(null);
        i5 i5Var = j5.f65901m;
        j5.f65903o.clear();
        ((TemplateClipMusicPickerComponentLayout) ((ks0.e) ((os0.f) this.G.getValue())).f293858j.getValue()).i();
        o4(5);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            int iC = nk.c(getActivity());
            ((p4) this.f427313y).setValue(Integer.valueOf(iC));
        }
    }

    public void p4(List defaultTemplateList, gm6 gm6Var) {
        kotlin.jvm.internal.o.g(defaultTemplateList, "defaultTemplateList");
    }

    public void q4(ArrayList mediaList) {
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
    }

    public void r4(String curSelectedItemId, AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(curSelectedItemId, "curSelectedItemId");
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void s4(String curSelectedItemId, AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(curSelectedItemId, "curSelectedItemId");
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void t4(String curSelectedItemId, String str) {
        kotlin.jvm.internal.o.g(curSelectedItemId, "curSelectedItemId");
    }

    public final void u4(String content, boolean z16) {
        kotlin.jvm.internal.o.g(content, "content");
        as0.f0 f0VarT3 = T3();
        f0VarT3.d(content);
        f0VarT3.e(z16);
    }

    @Override // os0.k
    public Object y3(Continuation continuation) {
        return J3(this, continuation);
    }
}
