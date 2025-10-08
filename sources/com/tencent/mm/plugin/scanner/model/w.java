package com.tencent.mm.plugin.scanner.model;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.ReleaseDealQBarStrEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.qbar.ScanIdentifyReportInfo;
import dl.pq;
import dl.s3;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import wq4.q70;
import wq4.uk;

/* loaded from: classes9.dex */
public class w extends com.tencent.mm.sdk.event.n {

    /* renamed from: i, reason: collision with root package name */
    public static String f149732i;

    /* renamed from: m, reason: collision with root package name */
    public static Activity f149733m;

    /* renamed from: n, reason: collision with root package name */
    public static go3.p f149734n;

    /* renamed from: d, reason: collision with root package name */
    public go3.f f149735d;

    /* renamed from: e, reason: collision with root package name */
    public final wn3.h f149736e;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f149737f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f149738g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f149739h;

    public w() {
        super(0);
        this.f149736e = new v(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f149737f = new IListener<DealQBarStrEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.model.ExternRequestDealQBarStrHandler$2
            {
                this.__eventId = 1907055527;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws UnsupportedEncodingException {
                DealQBarStrEvent dealQBarStrEvent = (DealQBarStrEvent) iEvent;
                if (dealQBarStrEvent != null) {
                    w.b();
                    s3 s3Var = dealQBarStrEvent.f51426g;
                    w.f149732i = s3Var.f214053a;
                    w.f149733m = s3Var.f214054b;
                    if (s3Var.f214064l == null) {
                        s3Var.f214064l = new Bundle();
                    }
                    s3Var.f214064l.putInt("result_image_height", s3Var.f214071s);
                    s3Var.f214064l.putInt("result_image_width", s3Var.f214070r);
                    ArrayList arrayList = s3Var.f214069q;
                    if (arrayList == null || arrayList.size() != 4) {
                        s3Var.f214064l.putFloatArray("result_normalize_rect", new float[]{0.0f, 0.0f, 1.0f, 1.0f});
                    } else {
                        s3Var.f214064l.putFloatArray("result_normalize_rect", new float[]{((Float) s3Var.f214069q.get(0)).floatValue(), ((Float) s3Var.f214069q.get(1)).floatValue(), ((Float) s3Var.f214069q.get(2)).floatValue(), ((Float) s3Var.f214069q.get(3)).floatValue()});
                    }
                    s3Var.f214064l.putString("result_image_path", s3Var.f214065m);
                    s3Var.f214064l.putInt("result_image_source", 2);
                    Activity activity = w.f149733m;
                    if (activity instanceof MMActivity) {
                        ((MMActivity) activity).getLifecycle().a(new androidx.lifecycle.x(this) { // from class: com.tencent.mm.plugin.scanner.model.ExternRequestDealQBarStrHandler$2.1
                            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                            public void onDestroy() {
                                Activity activity2 = w.f149733m;
                                if (activity2 == null) {
                                    return;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExternRequestDealQBarStrHandler", "auto release for %s", activity2.getClass().getName());
                                ReleaseDealQBarStrEvent releaseDealQBarStrEvent = new ReleaseDealQBarStrEvent();
                                releaseDealQBarStrEvent.f52020g.f213867a = w.f149733m;
                                releaseDealQBarStrEvent.e();
                            }
                        });
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExternRequestDealQBarStrHandler", "request deal qbar, activity:%s, str:%s, codeType %d, codeVersion: %s, from : %d", w.f149733m, w.f149732i, Integer.valueOf(s3Var.f214055c), Integer.valueOf(s3Var.f214056d), Integer.valueOf(s3Var.f214059g));
                    ScanIdentifyReportInfo scanIdentifyReportInfo = new ScanIdentifyReportInfo(s3Var.f214065m, s3Var.f214066n, s3Var.f214067o);
                    boolean zB = com.tencent.mm.plugin.scanner.i1.b(s3Var.f214055c);
                    w wVar = this.f149429d;
                    if (zB) {
                        go3.p pVar = new go3.p();
                        w.f149734n = pVar;
                        pVar.f255003z = s3Var.f214057e;
                        pVar.A = s3Var.f214062j;
                        pVar.B = s3Var.f214063k;
                        String str = s3Var.f214058f;
                        Bundle bundle = s3Var.f214064l;
                        if (bundle != null && bundle.getString("stat_send_msg_user") != null) {
                            w.f149734n.E = s3Var.f214064l.getString("stat_send_msg_user");
                        }
                        int i16 = s3Var.f214059g;
                        int i17 = i16 < 0 ? 2 : i16;
                        int i18 = s3Var.f214061i;
                        if (i18 > 0) {
                            w.f149734n.D = i18;
                        }
                        if (i17 == 3) {
                            w.f149734n.C = s3Var.f214060h;
                        }
                        w.f149734n.g(w.f149733m, w.f149732i, i17, i18, "", s3Var.f214055c, s3Var.f214056d, wVar.f149736e, null, s3Var.f214064l, false, -1, false, scanIdentifyReportInfo, s3Var.f214068p);
                    } else {
                        go3.f fVar = new go3.f(scanIdentifyReportInfo);
                        wVar.f149735d = fVar;
                        Activity activity2 = w.f149733m;
                        wn3.h hVar = wVar.f149736e;
                        int i19 = s3Var.f214055c;
                        String str2 = w.f149732i;
                        int i26 = s3Var.f214056d;
                        Bundle bundle2 = s3Var.f214064l;
                        q70 q70Var = s3Var.f214068p;
                        if (!x8.K0(str2)) {
                            fVar.f254889e = activity2;
                            fVar.f254890f = bundle2;
                            fVar.f254900s = hVar;
                            fVar.f254898q = false;
                            tn3.c.a(new un3.e(0, 0, str2, i19, 0, q70Var != null ? q70Var.f408080e : null, scanIdentifyReportInfo));
                            k0 k0Var = new k0(i19, str2, i26, 2, 0, (uk) null);
                            rg0.j1.d().a(1061, fVar);
                            rg0.j1.d().g(k0Var);
                            fVar.d(activity2.getString(R.string.hq_), new go3.c(fVar, k0Var));
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExternRequestDealQBarStrHandler", "event is null or not a DealQBarStrEvent instance", null);
                }
                return false;
            }
        };
        this.f149738g = new IListener<CancelDealQBarStrEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.scanner.model.ExternRequestDealQBarStrHandler$3
            {
                this.__eventId = 1615476289;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CancelDealQBarStrEvent cancelDealQBarStrEvent = (CancelDealQBarStrEvent) iEvent;
                if (cancelDealQBarStrEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExternRequestDealQBarStrHandler", "event is null or not a CancelDealQBarStrEvent instance", null);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExternRequestDealQBarStrHandler", "cancel deal qbar, activity:%s, str:%s", w.f149733m, w.f149732i);
                dl.q1 q1Var = cancelDealQBarStrEvent.f51372g;
                if (q1Var.f213891b == w.f149733m && q1Var.f213890a.equals(w.f149732i)) {
                    w.b();
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExternRequestDealQBarStrHandler", "not same as string that are dealing", null);
                return false;
            }
        };
        this.f149739h = new IListener<ReleaseDealQBarStrEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.model.ExternRequestDealQBarStrHandler$4
            {
                this.__eventId = -1623890066;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ReleaseDealQBarStrEvent releaseDealQBarStrEvent = (ReleaseDealQBarStrEvent) iEvent;
                if (releaseDealQBarStrEvent == null) {
                    return false;
                }
                pq pqVar = releaseDealQBarStrEvent.f52020g;
                if (pqVar.f213867a != w.f149733m) {
                    return false;
                }
                w.f149733m = null;
                go3.p pVar = w.f149734n;
                if (pVar != null && pVar.j() == pqVar.f213867a) {
                    go3.p pVar2 = w.f149734n;
                    WeakReference weakReference = pVar2.f254984d;
                    if (weakReference != null) {
                        weakReference.clear();
                        pVar2.f254984d = null;
                    }
                    ProgressDialog progressDialog = pVar2.f254998u;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    pVar2.f254998u = null;
                }
                go3.f fVar = this.f149430d.f149735d;
                if (fVar == null || fVar.f254889e != pqVar.f213867a) {
                    return false;
                }
                fVar.f254889e = null;
                ProgressDialog progressDialog2 = fVar.f254888d;
                if (progressDialog2 != null) {
                    progressDialog2.dismiss();
                }
                fVar.f254888d = null;
                return false;
            }
        };
    }

    public static void b() {
        go3.p pVar = f149734n;
        if (pVar != null) {
            pVar.d();
            f149734n = null;
        }
        f149733m = null;
        f149732i = null;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (iEvent instanceof DealQBarStrEvent) {
            return this.f149737f.callback((DealQBarStrEvent) iEvent);
        }
        if (iEvent instanceof CancelDealQBarStrEvent) {
            return this.f149738g.callback((CancelDealQBarStrEvent) iEvent);
        }
        if (iEvent instanceof ReleaseDealQBarStrEvent) {
            return this.f149739h.callback((ReleaseDealQBarStrEvent) iEvent);
        }
        return false;
    }
}
