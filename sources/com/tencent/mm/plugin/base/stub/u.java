package com.tencent.mm.plugin.base.stub;

import android.app.Activity;
import android.net.Uri;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.i1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.kl;
import dl.s3;
import java.net.URLDecoder;
import java.util.Objects;
import nt0.n8;
import wq4.oc6;

/* loaded from: classes9.dex */
public class u implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f88379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f88380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f88381f;

    public u(i1 i1Var, Activity activity, Runnable runnable) {
        this.f88379d = i1Var;
        this.f88380e = activity;
        this.f88381f = runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (this.f88379d != n1Var) {
            return;
        }
        n8.e().s(1200, this);
        m2.j("MicroMsg.WXBizLogic", "dealWithHandleScanResult translateLink: errType = %d; errCode = %d; errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Activity activity = this.f88380e;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.WXBizLogic", "dealWithHandleScanResult: translate failed", null);
            e0.a(activity);
            return;
        }
        oc6 oc6Var = (oc6) ((i1) n1Var).f67205e.f66621b.f66604a;
        String str2 = oc6Var == null ? null : oc6Var.f406473f;
        m2.j("MicroMsg.WXBizLogic", "dealWithHandleScanResult respUriStr=%s", str2);
        try {
            Uri uri = Uri.parse(str2);
            if (uri == null) {
                m2.e("MicroMsg.WXBizLogic", "dealWithHandleScanResult: respUri null", null);
                e0.a(activity);
                return;
            }
            String queryParameter = uri.getQueryParameter("result");
            if (queryParameter == null) {
                m2.e("MicroMsg.WXBizLogic", "dealWithHandleScanResult: no result from TranslateLink resp", null);
                Objects.requireNonNull(activity);
                activity.runOnUiThread(new u$$a(activity));
                return;
            }
            String strDecode = URLDecoder.decode(queryParameter);
            m2.j("MicroMsg.WXBizLogic", "dealWithHandleScanResult: result=%s", strDecode);
            DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
            s3 s3Var = dealQBarStrEvent.f51426g;
            s3Var.f214054b = activity;
            s3Var.f214053a = strDecode;
            s3Var.f214055c = 19;
            s3Var.f214059g = 3;
            s3Var.f214061i = 42;
            s3Var.f214060h = uri.getQueryParameter("appid");
            s3Var.f214064l = activity.getIntent().getBundleExtra("_stat_obj");
            dealQBarStrEvent.e();
            Runnable runnable = this.f88381f;
            if (runnable != null) {
                runnable.run();
            }
            final androidx.lifecycle.y yVar = activity instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) activity : com.tencent.mm.app.b0.f50648d;
            new IListener<NotifyDealQBarStrResultEvent>(yVar) { // from class: com.tencent.mm.plugin.base.stub.WXBizLogic$1$1
                {
                    this.__eventId = 1280295539;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
                    u uVar = this.f88248d;
                    Activity activity2 = uVar.f88380e;
                    kl klVar = notifyDealQBarStrResultEvent.f51885g;
                    if (activity2 != klVar.f213422b) {
                        return false;
                    }
                    Integer numValueOf = Integer.valueOf(klVar.f213423c);
                    kl klVar2 = notifyDealQBarStrResultEvent.f51885g;
                    m2.j("MicroMsg.WXBizLogic", "dealWithHandleScanResult: NotifyDealQBarStrResultEvent.callback(%d, %s)", numValueOf, klVar2.f213424d);
                    int i18 = klVar2.f213423c;
                    if (i18 != 0 && i18 != 1 && i18 != 2 && i18 != 3) {
                        return false;
                    }
                    Activity activity3 = uVar.f88380e;
                    Objects.requireNonNull(activity3);
                    activity3.runOnUiThread(new u$$a(activity3));
                    dead();
                    return false;
                }
            }.alive();
        } catch (Exception e16) {
            m2.e("MicroMsg.WXBizLogic", "dealWithHandleScanResult: respUri parse exp=%s", e16);
            e0.a(activity);
        }
    }
}
