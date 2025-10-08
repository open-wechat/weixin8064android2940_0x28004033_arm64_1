package com.tencent.mm.mj_template.maas.uic;

import android.content.Intent;
import android.os.Bundle;
import android.view.Surface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.autogen.mmdata.rpt.MaasRecommendReportStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import fi5.d;
import ho4.j0;
import ho4.k0;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import ls0.l7;
import ms0.b;
import ms0.j;
import oh5.f0;
import oh5.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import os0.c1;
import os0.e;
import os0.e0;
import os0.f1;
import os0.g1;
import os0.h;
import os0.h1;
import os0.i1;
import os0.k;
import os0.l;
import os0.n2;
import os0.q2;
import os0.r2;
import os0.w0;
import os0.x;
import os0.y0;
import pf.c0;
import pf.p;
import pf.w;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import q90.b5;
import r90.t4;
import rg0.j1;
import tw4.e1;
import uh5.a;
import uh5.f;
import vr0.i;
import wk5.i0;
import xf.c;

/* loaded from: classes6.dex */
public final class MaasSdkUIC extends UIComponent implements l {
    public volatile di5.l A;
    public volatile boolean B;
    public boolean C;
    public final e0 D;
    public boolean E;
    public boolean F;
    public String G;
    public boolean H;
    public final IListener I;

    /* renamed from: J */
    public j0 f65676J;

    /* renamed from: d */
    public l7 f65677d;

    /* renamed from: e */
    public h f65678e;

    /* renamed from: f */
    public k f65679f;

    /* renamed from: g */
    public final androidx.lifecycle.j0 f65680g;

    /* renamed from: h */
    public final androidx.lifecycle.j0 f65681h;

    /* renamed from: i */
    public final androidx.lifecycle.j0 f65682i;

    /* renamed from: m */
    public final x f65683m;

    /* renamed from: n */
    public String f65684n;

    /* renamed from: o */
    public boolean f65685o;

    /* renamed from: p */
    public boolean f65686p;

    /* renamed from: q */
    public boolean f65687q;

    /* renamed from: r */
    public String f65688r;

    /* renamed from: s */
    public String f65689s;

    /* renamed from: t */
    public final Object f65690t;

    /* renamed from: u */
    public final Map f65691u;

    /* renamed from: v */
    public List f65692v;

    /* renamed from: w */
    public e f65693w;

    /* renamed from: x */
    public MJTime f65694x;

    /* renamed from: y */
    public boolean f65695y;

    /* renamed from: z */
    public final MJMovieSession.OnMediaTimeChange f65696z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaasSdkUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        p0 p0Var = p0.f327427d;
        this.f65678e = new h("TemplateRecommendv2", false, true, -1, false, p0Var, 0, false, null, false);
        this.f65680g = new androidx.lifecycle.j0();
        this.f65681h = new androidx.lifecycle.j0(p0Var);
        this.f65682i = new androidx.lifecycle.j0(p0Var);
        this.f65683m = new x();
        this.f65684n = "";
        this.f65685o = true;
        this.f65686p = true;
        this.f65688r = "";
        this.f65689s = "";
        this.f65690t = new Object();
        this.f65691u = new LinkedHashMap();
        this.f65692v = p0Var;
        this.f65694x = MJTime.ZeroTime;
        this.f65695y = true;
        this.f65696z = new g1(this);
        this.D = new e0(this);
        this.G = "";
        this.I = new IListener<VoipCallingStatusEvent>(this) { // from class: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC$voipCallEventListener$1

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ MaasSdkUIC f65698e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f65697d);
                this.f65698e = this;
                this.__eventId = 1965200980;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipCallingStatusEvent event = (VoipCallingStatusEvent) iEvent;
                o.g(event, "event");
                if (j1.a()) {
                    AppCompatActivity appCompatActivity = this.f65697d;
                    if (!appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed()) {
                        int i16 = event.f52283g.f214197d;
                        MaasSdkUIC maasSdkUIC = this.f65698e;
                        if (i16 == 11) {
                            kotlinx.coroutines.l.d(maasSdkUIC.getMainScope(), null, null, new q2(maasSdkUIC, null), 3, null);
                        } else if (i16 == 7) {
                            kotlinx.coroutines.l.d(maasSdkUIC.getMainScope(), null, null, new r2(maasSdkUIC, null), 3, null);
                        }
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static final List B3(MaasSdkUIC maasSdkUIC) {
        MJMovieSession mJMovieSession;
        l7 l7Var = maasSdkUIC.f65677d;
        p0 p0Var = p0.f327427d;
        if (l7Var == null || (mJMovieSession = l7Var.f299793a) == null) {
            return p0Var;
        }
        e0 e0Var = maasSdkUIC.D;
        List<MJMusicInfo> listJ3 = e0Var.f321848f && ((Boolean) ((n) e0Var.f321849g).getValue()).booleanValue() ? maasSdkUIC.J3() : mJMovieSession.getCurrentTemplateMusicInfos();
        return listJ3 == null ? p0Var : listJ3;
    }

    public static final Object C3(MaasSdkUIC maasSdkUIC, di5.l lVar, Continuation continuation) {
        boolean z16 = maasSdkUIC.B;
        f0 f0Var = f0.f319900a;
        if (z16) {
            m2.j("MaasMultiTemplate.MaasSdkUIC", "execute now", null);
            Object objInvoke = lVar.invoke(continuation);
            return objInvoke == a.f373049d ? objInvoke : f0Var;
        }
        m2.j("MaasMultiTemplate.MaasSdkUIC", "execute delay", null);
        maasSdkUIC.A = lVar;
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object D3(com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.D3(com.tencent.mm.mj_template.maas.uic.MaasSdkUIC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void E3(MaasSdkUIC maasSdkUIC) {
        List list = maasSdkUIC.D.f321846d;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((MJTemplateInfo) next).getTemplateDescVersion() != 0) {
                arrayList.add(next);
            }
        }
        p0 p0Var = p0.f327427d;
        m2.j("MaasMultiTemplate.MaasSdkUIC", "recommendResult: template.size:" + arrayList.size() + ",categories.size:0", null);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            MJTemplateInfo template = (MJTemplateInfo) it5.next();
            ys0.o oVar = ys0.o.f439136a;
            o.g(template, "template");
            m2.j("MicroMsg.Maas.CreationSameInfoHolder", "cacheMJTemplate:" + template.getTemplateID() + ", " + template.getTemplateDescVersion() + ", " + template.getTemplateDescURL() + ", " + template.getThumbnailURL(), null);
            ys0.o.f439145j.put(template.getTemplateID(), template);
        }
        maasSdkUIC.f65681h.postValue(arrayList);
        maasSdkUIC.f65682i.postValue(p0Var);
        kotlinx.coroutines.l.d(maasSdkUIC.getLifecycleScope(), null, null, new h1(maasSdkUIC, arrayList, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object R3(com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r7, ls0.l7 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof os0.q1
            if (r0 == 0) goto L13
            r0 = r9
            os0.q1 r0 = (os0.q1) r0
            int r1 = r0.f322016f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f322016f = r1
            goto L18
        L13:
            os0.q1 r0 = new os0.q1
            r0.<init>(r9)
        L18:
            r4 = r0
            java.lang.Object r9 = r4.f322015e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f322016f
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r7 = r4.f322014d
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r7 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L67
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "performCreation delay task executed maasPreview "
            r9.<init>(r1)
            boolean r1 = r7.f65695y
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            r1 = 0
            java.lang.String r3 = "MaasMultiTemplate.MaasSdkUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r1)
            boolean r9 = r7.f65695y
            if (r9 != 0) goto L56
            r7.h4()
            goto L7d
        L56:
            r9 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r4.f322014d = r7
            r4.f322016f = r2
            r1 = r8
            r2 = r9
            java.lang.Object r9 = ls0.l7.p(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L67
            return r0
        L67:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            if (r8 == 0) goto L73
            r7.h4()
            goto L7d
        L73:
            os0.k r7 = r7.f65679f
            if (r7 == 0) goto L7d
            java.lang.String r8 = "start play error"
            r7.f(r8)
        L7d:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.R3(com.tencent.mm.mj_template.maas.uic.MaasSdkUIC, ls0.l7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F3(java.lang.String r10, di5.l r11, di5.p r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.F3(java.lang.String, di5.l, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G3(java.lang.String r21, ls0.e r22, float r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.G3(java.lang.String, ls0.e, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object I3(Continuation continuation) {
        r rVar = new r(f.b(continuation), 1);
        rVar.j();
        long jCurrentTimeMillis = System.currentTimeMillis();
        rVar.l(new w0(kotlinx.coroutines.l.d(getMainScope(), null, null, new y0(this, rVar, "263", jCurrentTimeMillis, null), 3, null), "263", jCurrentTimeMillis));
        Object objI = rVar.i();
        a aVar = a.f373049d;
        return objI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    public final List J3() {
        MJMovieSession mJMovieSession;
        l7 l7Var = this.f65677d;
        p0 p0Var = p0.f327427d;
        if (l7Var == null || (mJMovieSession = l7Var.f299793a) == null) {
            return p0Var;
        }
        MJTemplateInfo currentTemplateInfo = mJMovieSession.getCurrentTemplateInfo();
        String templateID = currentTemplateInfo != null ? currentTemplateInfo.getTemplateID() : null;
        if (templateID == null) {
            templateID = "";
        }
        List<MJMusicInfo> currentTemplateMusicInfos = mJMovieSession.getCurrentTemplateMusicInfos();
        MJMusicInfo mJMusicInfo = currentTemplateMusicInfos != null ? (MJMusicInfo) n0.Y(currentTemplateMusicInfos, 0) : null;
        e0 e0Var = this.D;
        e0Var.getClass();
        ?? r06 = (List) ((LinkedHashMap) e0Var.f321853k.D.f321850h).get(templateID);
        if (r06 != 0) {
            p0Var = r06;
        }
        List listT0 = n0.T0(p0Var);
        if (mJMusicInfo != null) {
            ((ArrayList) listT0).add(0, mJMusicInfo);
        }
        if (mJMusicInfo != null) {
            mJMusicInfo.getSongName();
        }
        MJMusicInfo mJMusicInfo2 = (MJMusicInfo) n0.i0(listT0);
        if (mJMusicInfo2 != null) {
            mJMusicInfo2.getSongName();
        }
        ((ArrayList) listT0).size();
        return listT0;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object K3(ls0.b0 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.K3(ls0.b0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public List L3() {
        MJMovieSession mJMovieSession;
        List<MJLyricInfo> currentLyricInfos;
        l7 l7Var = this.f65677d;
        if (l7Var == null || (mJMovieSession = l7Var.f299793a) == null || (currentLyricInfos = mJMovieSession.getCurrentLyricInfos()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d0.q(currentLyricInfos, 10));
        Iterator<T> it = currentLyricInfos.iterator();
        while (it.hasNext()) {
            arrayList.add(((MJLyricInfo) it.next()).getContent());
        }
        return arrayList;
    }

    public long M3() {
        MJMovieSession mJMovieSession;
        MJTime playbackDuration;
        l7 l7Var = this.f65677d;
        if (l7Var != null && (mJMovieSession = l7Var.f299793a) != null && (playbackDuration = mJMovieSession.getPlaybackDuration()) != null) {
            Double dValueOf = Double.valueOf(playbackDuration.toMilliseconds());
            if (!(!Double.isNaN(dValueOf.doubleValue()))) {
                dValueOf = null;
            }
            if (dValueOf != null) {
                return d.c(dValueOf.doubleValue());
            }
        }
        return 0L;
    }

    public final String N3(String str, String str2) {
        String str3 = (String) ((LinkedHashMap) this.f65691u).get(str + '-' + str2);
        return str3 == null ? str2 == null ? str : str2 : str3;
    }

    public kotlinx.coroutines.q2 O3(Boolean bool, Boolean bool2) {
        return kotlinx.coroutines.l.d(getMainScope(), null, null, new c1(this, bool != null ? bool.booleanValue() : this.F, bool2 != null ? bool2.booleanValue() : this.E, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x00f1 -> B:129:0x00f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.P3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0145 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q3(kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.Q3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0013  */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object S3(com.tencent.mm.mj_template.sns.compose.widget.l5 r8, wr0.o r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.S3(com.tencent.mm.mj_template.sns.compose.widget.l5, wr0.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object T3(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof os0.v1
            if (r0 == 0) goto L13
            r0 = r7
            os0.v1 r0 = (os0.v1) r0
            int r1 = r0.f322068h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f322068h = r1
            goto L18
        L13:
            os0.v1 r0 = new os0.v1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f322066f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f322068h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r1 = r0.f322065e
            ls0.l7 r1 = (ls0.l7) r1
            java.lang.Object r0 = r0.f322064d
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r0 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            ls0.l7 r7 = r6.f65677d
            if (r7 == 0) goto L96
            boolean r2 = r7.i()
            if (r2 != 0) goto L5f
            r0.f322064d = r6
            r0.f322065e = r7
            r0.f322068h = r3
            java.lang.Object r0 = r7.q(r0)
            if (r0 != r1) goto L52
            return r1
        L52:
            r1 = r7
            r7 = r0
            r0 = r6
        L55:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L96
            r7 = r1
            goto L60
        L5f:
            r0 = r6
        L60:
            boolean r1 = r0.C
            if (r1 == 0) goto L6d
            java.lang.String r1 = r0.f65688r
            java.lang.String r2 = r0.f65689s
            java.lang.String r1 = r0.N3(r1, r2)
            goto L6e
        L6d:
            r1 = r4
        L6e:
            r7.getClass()
            ls0.g6 r2 = new ls0.g6
            r2.<init>(r7, r1)
            ls0.j6 r1 = new ls0.j6
            r1.<init>(r7)
            r3 = 0
            java.lang.String r5 = "222"
            kotlinx.coroutines.flow.j r1 = ls0.pc.b(r5, r2, r1, r3)
            os0.x1 r2 = new os0.x1
            r2.<init>(r0, r7, r4)
            kotlinx.coroutines.flow.h0 r3 = new kotlinx.coroutines.flow.h0
            r3.<init>(r1, r2)
            os0.y1 r1 = new os0.y1
            r1.<init>(r0, r7, r4)
            kotlinx.coroutines.flow.h0 r4 = new kotlinx.coroutines.flow.h0
            r4.<init>(r3, r1)
        L96:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.T3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object U3(java.lang.String r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.U3(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object V3(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.V3(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean W3() {
        if (this.f65676J == null) {
            this.f65676J = ((k0) bv4.n0.c(k0.class)).ig(ho4.f0.f263794c, null);
        }
        j0 j0Var = this.f65676J;
        if (j0Var != null && ((io4.e) j0Var).f271784c) {
            return true;
        }
        if (j0Var != null) {
            m mVarC = bv4.n0.c(k0.class);
            o.f(mVarC, "getService(...)");
            ((k0) mVarC).nh(j0Var);
        }
        j0 j0VarIg = ((k0) bv4.n0.c(k0.class)).ig(ho4.f0.f263794c, null);
        this.f65676J = j0VarIg;
        return j0VarIg != null && ((io4.e) j0VarIg).f271784c;
    }

    public boolean X3(String aiModelType, List paths) throws JSONException {
        o.g(aiModelType, "aiModelType");
        o.g(paths, "paths");
        l7 l7Var = this.f65677d;
        if (l7Var == null) {
            return false;
        }
        m2.j("MicroMsg.MaasMovieSessionManager", "setAssetsByAIModelType start:".concat(aiModelType), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(d0.q(paths, 10));
        Iterator it = paths.iterator();
        while (it.hasNext()) {
            arrayList.add(new MJAssetInfo(xf.a.Filepath, (String) it.next(), c.Image));
        }
        MJError assetsByAIModelType = l7Var.f299793a.setAssetsByAIModelType(aiModelType, arrayList);
        if (assetsByAIModelType != null) {
            b.b(b.f306467a, "264", assetsByAIModelType, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
        }
        m2.j("MicroMsg.MaasMovieSessionManager", "setAssetsByAIModelType " + aiModelType + ", ret:" + assetsByAIModelType, null);
        return assetsByAIModelType == null;
    }

    public void Y3(String templateId, String str) {
        o.g(templateId, "templateId");
        m2.j("MaasMultiTemplate.MaasSdkUIC", "set templateId: " + templateId + ", musicId: " + str, null);
        this.f65684n = templateId;
        if (str == null) {
            str = "";
        }
        this.f65688r = str;
        this.f65689s = "";
    }

    public void a4(String templateId, String str, String str2) {
        o.g(templateId, "templateId");
        m2.j("MaasMultiTemplate.MaasSdkUIC", "set templateId: " + templateId + ", musicId: " + str + ", feedID: " + str2, null);
        this.f65684n = templateId;
        if (str == null) {
            str = "";
        }
        this.f65688r = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f65689s = str2;
    }

    public void b4() throws JSONException {
        pf.n nVarF;
        int i16;
        int i17;
        l7 l7Var = this.f65677d;
        if (l7Var == null || (nVarF = l7Var.f()) == null) {
            return;
        }
        j jVar = j.f306493a;
        MaasRecommendReportStruct maasRecommendReportStruct = j.f306494b;
        maasRecommendReportStruct.f56118e = System.currentTimeMillis();
        String exportTemplateId = nVarF.getExportTemplateId();
        o.f(exportTemplateId, "getExportTemplateId(...)");
        maasRecommendReportStruct.f56128o = maasRecommendReportStruct.b("savetid", i0.r(exportTemplateId, ",", ";", false), true);
        String exportMusicId = nVarF.getExportMusicId();
        o.f(exportMusicId, "getExportMusicId(...)");
        maasRecommendReportStruct.f56129p = maasRecommendReportStruct.b("savesid", i0.r(exportMusicId, ",", ";", false), true);
        String exportMusicSongName = nVarF.getExportMusicSongName();
        o.f(exportMusicSongName, "getExportMusicSongName(...)");
        maasRecommendReportStruct.f56137x = maasRecommendReportStruct.b("song_name", i0.r(exportMusicSongName, ",", ";", false), true);
        p exportMusicSourceType = nVarF.getExportMusicSourceType();
        o.f(exportMusicSourceType, "getExportMusicSourceType(...)");
        int iOrdinal = exportMusicSourceType.ordinal();
        maasRecommendReportStruct.f56136w = iOrdinal != 0 ? (iOrdinal == 1 || iOrdinal != 3) ? 2 : 1 : 0;
        maasRecommendReportStruct.f56120g = nVarF.getAssetsCount();
        List<pf.e> assetsList = nVarF.getAssetsList();
        o.f(assetsList, "getAssetsList(...)");
        JSONArray jSONArray = new JSONArray();
        for (pf.e eVar : assetsList) {
            JSONObject jSONObject = new JSONObject();
            if (eVar.getMediaType() == pf.k.IMAGE) {
                jSONObject.put("mediaType", "image");
                JSONArray jSONArray2 = new JSONArray();
                List<Integer> imageClassExceedsList = eVar.getImageClassExceedsList();
                if (imageClassExceedsList != null) {
                    for (Integer num : imageClassExceedsList) {
                        o.d(num);
                        jSONArray2.put(num.intValue());
                    }
                }
                jSONObject.put("visTag", jSONArray2);
                JSONArray jSONArray3 = new JSONArray();
                List<Integer> imageClassExceedsList2 = eVar.getImageClassExceedsList();
                if (imageClassExceedsList2 != null) {
                    for (Integer num2 : imageClassExceedsList2) {
                        o.d(num2);
                        jSONArray3.put(num2.intValue());
                    }
                }
                jSONObject.put("cred", jSONArray3);
            } else {
                if (eVar.getMediaType() == pf.k.VIDEO) {
                    jSONObject.put("mediaType", "video");
                } else if (eVar.getMediaType() == pf.k.LIVE_PHOTO) {
                    jSONObject.put("mediaType", "livephoto");
                }
                JSONArray jSONArray4 = new JSONArray();
                List<Integer> videoClassVisualLabelsList = eVar.getVideoClassVisualLabelsList();
                if (videoClassVisualLabelsList != null) {
                    for (Integer num3 : videoClassVisualLabelsList) {
                        o.d(num3);
                        jSONArray4.put(num3.intValue());
                    }
                }
                jSONObject.put("visTag", jSONArray4);
                JSONArray jSONArray5 = new JSONArray();
                List<Integer> videoClassVisualExceedsList = eVar.getVideoClassVisualExceedsList();
                if (videoClassVisualExceedsList != null) {
                    for (Integer num4 : videoClassVisualExceedsList) {
                        o.d(num4);
                        jSONArray5.put(num4.intValue());
                    }
                }
                jSONObject.put("cred", jSONArray5);
                JSONArray jSONArray6 = new JSONArray();
                List<Integer> videoClassAudioLabelsList = eVar.getVideoClassAudioLabelsList();
                if (videoClassAudioLabelsList != null) {
                    for (Integer num5 : videoClassAudioLabelsList) {
                        o.d(num5);
                        jSONArray6.put(num5.intValue());
                    }
                }
                jSONObject.put("audTag", jSONArray6);
            }
            jSONObject.put("aspectRatio", eVar.getAspectRatio());
            jSONObject.put("duration", eVar.getDurationMs());
            jSONObject.put("duration_before_edit", eVar.getDurationMs());
            jSONObject.put("aiTag", eVar.getAiTags());
            jSONObject.put("isOverThreshold", eVar.getIsOverThreshold() ? 1 : 0);
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        o.f(string, "toString(...)");
        maasRecommendReportStruct.f56121h = maasRecommendReportStruct.b("mediadetail", i0.r(string, ",", ";", false), true);
        TreeMap treeMap = j.f306497e;
        boolean z16 = !treeMap.isEmpty();
        List list = j.f306500h;
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Collection collectionValues = treeMap.values();
            o.f(collectionValues, "<get-values>(...)");
            List<w> templateActionsList = nVarF.getTemplateActionsList();
            o.f(templateActionsList, "getTemplateActionsList(...)");
            for (w wVar : templateActionsList) {
                String previewTemplateId = wVar.getPreviewTemplateId();
                if (!collectionValues.contains(previewTemplateId)) {
                    arrayList.add(wVar);
                } else if (((ArrayList) list).contains(previewTemplateId)) {
                    arrayList.add(wVar);
                    if (!linkedHashSet.contains(previewTemplateId)) {
                        o.d(previewTemplateId);
                        linkedHashSet.add(previewTemplateId);
                        arrayList2.add(wVar);
                    }
                } else {
                    arrayList2.add(wVar);
                }
            }
            MaasRecommendReportStruct maasRecommendReportStruct2 = j.f306494b;
            maasRecommendReportStruct2.f56124k = maasRecommendReportStruct2.b("previewseq", jVar.d(arrayList), true);
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((w) it.next()).getPreviewTemplateId());
            }
            String strE0 = n0.e0(arrayList3, ";", "[", "]", 0, null, null, 56, null);
            MaasRecommendReportStruct maasRecommendReportStruct3 = j.f306494b;
            maasRecommendReportStruct3.C = maasRecommendReportStruct3.b("double_previewseq", strE0, true);
            String str = j.f306494b.C;
        } else {
            MaasRecommendReportStruct maasRecommendReportStruct4 = j.f306494b;
            List templateActionsList2 = nVarF.getTemplateActionsList();
            o.f(templateActionsList2, "getTemplateActionsList(...)");
            maasRecommendReportStruct4.f56124k = maasRecommendReportStruct4.b("previewseq", jVar.d(templateActionsList2), true);
        }
        String str2 = j.f306494b.f56124k;
        o.f(str2, "getPreviewseq(...)");
        i0.r(str2, ";", ",", false);
        maasRecommendReportStruct.f56134u = maasRecommendReportStruct.b("creation_id", nVarF.getTemplateRecommendation().getCreationId(), true);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(nVarF.getTemplateRecommendation().getRequestId());
        if (bigIntegerValueOf.signum() < 0) {
            bigIntegerValueOf = bigIntegerValueOf.add(BigInteger.ONE.shiftLeft(64));
        }
        String string2 = bigIntegerValueOf.toString();
        o.f(string2, "toString(...)");
        maasRecommendReportStruct.f56132s = maasRecommendReportStruct.b("request_id", string2, true);
        maasRecommendReportStruct.f56131r = maasRecommendReportStruct.b("projectClassification", nVarF.getTemplateRecommendation().getProjectClassification(), true);
        String sceneTag = nVarF.getTemplateRecommendation().getSceneTag();
        o.f(sceneTag, "getSceneTag(...)");
        maasRecommendReportStruct.f56130q = maasRecommendReportStruct.b("scenetag", i0.r(sceneTag, ",", ";", false), true);
        maasRecommendReportStruct.f56133t = maasRecommendReportStruct.b("session_id", ((b5) ((t4) bv4.n0.c(t4.class))).aa(), true);
        if (((ArrayList) list).contains(nVarF.getExportTemplateId())) {
            i16 = 4;
        } else {
            c0 exportTemplateSourceType = nVarF.getExportTemplateSourceType();
            o.f(exportTemplateSourceType, "getExportTemplateSourceType(...)");
            int iOrdinal2 = exportTemplateSourceType.ordinal();
            if (iOrdinal2 == 0) {
                i16 = 0;
            } else {
                if (iOrdinal2 != 1) {
                    i17 = (iOrdinal2 == 2 || iOrdinal2 == 3) ? 2 : 1;
                    i16 = 0;
                }
                i16 = i17;
            }
        }
        j.f306494b.f56138y = i16;
        String attachmentsJson = nVarF.getTemplateRecommendation().getAttachmentsJson();
        maasRecommendReportStruct.f56139z = maasRecommendReportStruct.b("sdkinfo", attachmentsJson != null ? i0.r(attachmentsJson, ",", ";", false) : null, true);
        List list2 = j.f306505m;
        JSONArray jSONArray7 = new JSONArray();
        Iterator it5 = ((ArrayList) list2).iterator();
        while (it5.hasNext()) {
            ms0.h hVar = (ms0.h) it5.next();
            String strE02 = n0.e0(hVar.f306490d, "#", null, null, 0, null, null, 62, null);
            boolean z17 = hVar.f306488b;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("edit_medialist", strE02);
            jSONObject2.put("result", hVar.f306489c);
            jSONObject2.put("click_go_miaojian", z17 ? 1 : 0);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("tid", hVar.f306487a);
            jSONObject3.put("edit_info", jSONObject2);
            jSONArray7.put(jSONObject3);
        }
        String string3 = jSONArray7.toString();
        o.f(string3, "toString(...)");
        maasRecommendReportStruct.D = maasRecommendReportStruct.b("editseq", i0.r(string3, ",", ";", false), true);
        m2.j("MicroMsg.Maas.MaasReport25621", "setReportData savetid=" + j.f306494b.f56128o + ", session_id=" + j.f306494b.f56133t, null);
    }

    public void c4(boolean z16, boolean z17) {
        m2.j("MaasMultiTemplate.MaasSdkUIC", "setMovieOption() called with: musicMuted = " + z16 + ", originMuted = " + z17, null);
        this.E = z17;
        this.F = z16;
        if (W3()) {
            l7 l7Var = this.f65677d;
            if (l7Var != null) {
                l7Var.l(z16, z17);
                return;
            }
            return;
        }
        l7 l7Var2 = this.f65677d;
        if (l7Var2 != null) {
            l7Var2.l(true, true);
        }
    }

    public void d4(Surface surface) {
        m2.j("MaasMultiTemplate.MaasSdkUIC", "setRenderSurface: ", null);
        l7 l7Var = this.f65677d;
        if (l7Var != null) {
            l7Var.f299793a.setSurface(surface);
        }
        this.B = surface != null;
        if (surface != null) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new os0.m2(this, null), 3, null);
        }
    }

    public void e4(boolean z16) {
        m2.j("MaasMultiTemplate.MaasSdkUIC", "setSingleMusicMode: " + z16, null);
        this.C = z16;
    }

    public void f4(int i16) {
        e1.D(getContext(), "", is4.a.r(getContext(), i16), is4.a.r(getContext(), R.string.hhl), false, n2.f321976d);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g4(boolean r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof os0.o2
            if (r0 == 0) goto L13
            r0 = r11
            os0.o2 r0 = (os0.o2) r0
            int r1 = r0.f321987g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f321987g = r1
            goto L18
        L13:
            os0.o2 r0 = new os0.o2
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f321985e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f321987g
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r9 = r0.f321984d
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r9 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto La3
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.f321984d
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r9 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L82
        L40:
            kotlin.ResultKt.throwOnFailure(r11)
            r8.E = r10
            r8.F = r9
            boolean r11 = r8.W3()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "switchMovieOption() called with: musicMuted = "
            r2.<init>(r6)
            r2.append(r9)
            java.lang.String r6 = ", originMuted = "
            r2.append(r6)
            r2.append(r10)
            java.lang.String r6 = "  gainFocus:"
            r2.append(r6)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r6 = 0
            java.lang.String r7 = "MaasMultiTemplate.MaasSdkUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r6)
            if (r11 != 0) goto L93
            ls0.l7 r9 = r8.f65677d
            if (r9 == 0) goto L8c
            r0.f321984d = r8
            r0.f321987g = r5
            java.lang.Object r11 = r9.r(r5, r5, r0)
            if (r11 != r1) goto L81
            return r1
        L81:
            r9 = r8
        L82:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            if (r10 != r5) goto L8d
            r4 = r5
            goto L8d
        L8c:
            r9 = r8
        L8d:
            if (r4 == 0) goto Lb3
            r9.h4()
            goto Lb3
        L93:
            ls0.l7 r11 = r8.f65677d
            if (r11 == 0) goto Lad
            r0.f321984d = r8
            r0.f321987g = r3
            java.lang.Object r11 = r11.r(r9, r10, r0)
            if (r11 != r1) goto La2
            return r1
        La2:
            r9 = r8
        La3:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            if (r10 != r5) goto Lae
            r4 = r5
            goto Lae
        Lad:
            r9 = r8
        Lae:
            if (r4 == 0) goto Lb3
            r9.h4()
        Lb3:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.g4(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void h4() {
        MJMovieSession mJMovieSession;
        l7 l7Var = this.f65677d;
        if (((l7Var == null || (mJMovieSession = l7Var.f299793a) == null) ? null : mJMovieSession.getCurrentMovieOptions()) == null) {
            m2.s("MaasMultiTemplate.MaasSdkUIC", "updateMovieOption: current movieOption is null", null);
            return;
        }
        l7 l7Var2 = this.f65677d;
        if (l7Var2 == null || l7Var2.f299793a == null) {
            return;
        }
        x xVar = this.f65683m;
        xVar.f322079e.postValue(Boolean.valueOf(this.F));
        xVar.f322080f.postValue(Boolean.valueOf(this.E));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) throws JSONException {
        super.onBeforeFinish(intent);
        m2.j("MaasMultiTemplate.MaasSdkUIC", "release onBeforeFinish", null);
        b4();
        l7 l7Var = this.f65677d;
        if (l7Var != null) {
            l7Var.k();
        }
        this.f65677d = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int i16;
        m2.j("MaasMultiTemplate.MaasSdkUIC", "onCreate: ", null);
        int intExtra = getIntent().getIntExtra("key_maas_entrance", 0);
        if (intExtra == 1 || intExtra == 2) {
            i16 = 1;
        } else {
            i16 = 3;
            if (intExtra != 3) {
                i16 = 4;
                if (intExtra != 4 && intExtra != 5) {
                    if (intExtra == 7) {
                        i16 = 5;
                    } else if (intExtra != 10) {
                        i16 = 200;
                        if (intExtra != 200) {
                            if (intExtra != 100) {
                                i16 = 101;
                                if (intExtra != 101) {
                                    i16 = 300;
                                }
                            } else {
                                i16 = 100;
                            }
                        }
                    } else {
                        i16 = 6;
                    }
                }
            }
        }
        m2.j("MicroMsg.MaasMovieSessionManager", "setReportScene: " + i16 + ", field: " + ms0.a.f306466b, null);
        ms0.a.f306466b = i16;
        j jVar = j.f306493a;
        int i17 = ms0.a.f306466b >= 100 ? 1 : 2;
        m2.j("MicroMsg.Maas.MaasReport25621", "start " + i17, null);
        j.f306495c = true;
        ((ArrayList) j.f306496d).clear();
        ((ArrayList) j.f306501i).clear();
        j.f306498f = p0.f327427d;
        MaasRecommendReportStruct maasRecommendReportStruct = new MaasRecommendReportStruct();
        maasRecommendReportStruct.f56117d = System.currentTimeMillis();
        maasRecommendReportStruct.f56119f = i17;
        j.f306494b = maasRecommendReportStruct;
        ms0.f fVar = ms0.f.f306478a;
        ms0.f.f306480c.f56079q = getIntent().getIntExtra("key_maas_entrance", 0);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new os0.e1(this, null), 3, null);
        this.I.alive();
        j.f306494b.E = getIntent().getIntExtra("key_is_user_manual_switch_template_view", 0) > 0 ? 1 : 0;
        j.f306494b.F = (int) getIntent().getLongExtra("key_entrance_event_type", 0L);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        MJMovieSession mJMovieSession;
        m2.j("MaasMultiTemplate.MaasSdkUIC", "onDestroy:", null);
        kotlinx.coroutines.y0.e(getMainScope(), null, 1, null);
        i iVar = i.f385618a;
        ((LinkedHashMap) i.f385619b).clear();
        l7 l7Var = this.f65677d;
        if (l7Var != null && (mJMovieSession = l7Var.f299793a) != null) {
            mJMovieSession.setOnPlaybackMediaTimeDidChange(null);
        }
        b4();
        l7 l7Var2 = this.f65677d;
        if (l7Var2 != null) {
            l7Var2.k();
        }
        this.f65677d = null;
        m2.j("MicroMsg.MaasMovieSessionManager", "setReportScene: 0, field: " + ms0.a.f306466b, null);
        ms0.a.f306466b = 0;
        this.I.dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        m2.j("MaasMultiTemplate.MaasSdkUIC", "onPause: ", null);
        if (!this.f65695y) {
            m2.j("MaasMultiTemplate.MaasSdkUIC", "onPause: cancel pause, maasPreview is " + this.f65695y, null);
            return;
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new f1(this, null), 3, null);
        j0 j0Var = this.f65676J;
        if (j0Var != null) {
            m mVarC = bv4.n0.c(k0.class);
            o.f(mVarC, "getService(...)");
            ((k0) mVarC).nh(j0Var);
        }
        this.f65676J = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        m2.j("MaasMultiTemplate.MaasSdkUIC", "onResume: hasRenderSurface " + this.B, null);
        if (!this.f65695y) {
            m2.j("MaasMultiTemplate.MaasSdkUIC", "onResume: cancel resume, maasPreview is " + this.f65695y, null);
        } else if (this.B) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new i1(this, null), 3, null);
        } else {
            m2.j("MaasMultiTemplate.MaasSdkUIC", "onResume: delay", null);
            this.A = new os0.j1(this, null);
        }
    }
}
