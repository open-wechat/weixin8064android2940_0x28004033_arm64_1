package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import b45.u5;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.SnsfillEventInfoEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity;
import com.tencent.mm.plugin.sns.ui.fm;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import dl.d4;
import dl.gx;
import gf5.jx;
import h21.b5;
import h21.m3;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import mt3.p1;
import mt3.q1;
import mt3.s1;
import nt0.i2;
import nt0.k2;
import nt0.w1;
import pa0.m4;
import rg0.j1;
import tw4.t4;
import tw4.u7;
import vj.k9;
import vz1.r1;
import wq4.a96;
import wq4.al0;
import wq4.bm0;
import wq4.d8;
import wq4.em0;
import wq4.ev6;
import wq4.lm0;
import wq4.m1;
import wq4.mv5;
import wq4.q84;
import wq4.r50;
import wq4.rh4;
import wq4.sl0;
import wq4.t26;
import wq4.tl0;
import wq4.u26;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes4.dex */
public class c implements t4, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final String f159748d;

    /* renamed from: e */
    public View f159749e;

    /* renamed from: f */
    public String f159750f;

    /* renamed from: g */
    public TimeLineObject f159751g;

    /* renamed from: h */
    public final Activity f159752h;

    /* renamed from: i */
    public final int f159753i;

    /* renamed from: m */
    public final k4 f159754m;

    /* renamed from: n */
    public r3 f159755n;

    /* renamed from: o */
    public mt3.a1 f159756o;

    public c(Activity activity, int i16, k4 k4Var) {
        String str = "MicroMsg.TimeLineMMMenuItemSelectedListener-" + hashCode();
        this.f159748d = str;
        this.f159752h = activity;
        this.f159753i = i16;
        this.f159754m = k4Var;
        m2.j(str, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    public static /* synthetic */ Activity a(c cVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        Activity activity = cVar.f159752h;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        return activity;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("addListener", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        m2.j(this.f159748d, "addListener", null);
        j1.i();
        j1.n().f345592b.a(218, this);
        SnsMethodCalculate.markEndTimeMs("addListener", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void c(View view, String str, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("bindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        this.f159749e = view;
        this.f159750f = str;
        this.f159751g = timeLineObject;
        SnsMethodCalculate.markEndTimeMs("bindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("favoriteAppBrand", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        TimeLineObject timeLineObject = this.f159751g;
        ev6 ev6Var = timeLineObject.weappInfo;
        String string = null;
        if (timeLineObject == null || ev6Var == null) {
            m2.e(this.f159748d, "favoriteAppBrand weappInfo null", null);
            SnsMethodCalculate.markEndTimeMs("favoriteAppBrand", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(ev6Var.f398540d);
        wk0 wk0Var = new wk0();
        wk0Var.f413500d = ev6Var.f398540d;
        if (b5VarDa != null) {
            wk0Var.f413501e = b5VarDa.field_appId;
        }
        wk0Var.f413505i = ev6Var.f398541e;
        wk0Var.f413502f = ev6Var.f398543g;
        wk0Var.f413507n = ev6Var.f398542f;
        wk0Var.f413510q = ev6Var.f398546m;
        wk0Var.f413511r = ev6Var.f398547n;
        zk0 zk0Var = new zk0();
        zk0Var.k0(19);
        r50 r50Var = this.f159751g.ContentObj;
        if (r50Var != null) {
            string = r50Var.f408748f;
            LinkedList linkedList = r50Var.f408750h;
            if (linkedList == null || linkedList.isEmpty()) {
                zk0Var.B0(true);
            } else {
                q84 q84Var = (q84) this.f159751g.ContentObj.f408750h.get(0);
                String str = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
                zk0Var.V = str;
                zk0Var.W = str;
            }
        } else {
            zk0Var.B0(true);
        }
        boolean zK0 = x8.K0(string);
        Activity activity = this.f159752h;
        if (zK0) {
            string = (b5VarDa == null || x8.K0(b5VarDa.field_nickname)) ? activity.getString(R.string.a00) : b5VarDa.field_nickname;
        }
        zk0Var.R0(string);
        zk0Var.p0(string);
        zk0Var.h0(r1.d(zk0Var.toString(), 19));
        bm0 bm0Var = new bm0();
        bm0Var.e(w1.s());
        bm0Var.c(System.currentTimeMillis());
        bm0Var.g(2);
        tl0 tl0Var = new tl0();
        tl0Var.f410838f.add(zk0Var);
        tl0Var.b(wk0Var);
        tl0Var.o(bm0Var);
        tl0Var.p(string);
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = activity;
        d4Var.f212560d = string;
        d4Var.f212561e = string;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 19;
        doFavoriteEvent.e();
        SnsMethodCalculate.markEndTimeMs("favoriteAppBrand", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() {
        /*
            Method dump skipped, instructions count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.c.e():void");
    }

    public void f() {
        String str;
        String str2;
        boolean z16;
        r50 r50Var;
        rh4 rh4Var;
        d8 d8Var;
        SnsMethodCalculate.markStartTimeMs("favoriteMusic", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsInfo snsInfoJ1 = l4.ic().J1(this.f159750f);
        if (this.f159751g.ContentObj.f408750h.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("favoriteMusic", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        q84 q84Var = (q84) this.f159751g.ContentObj.f408750h.get(0);
        if (snsInfoJ1 == null || q84Var == null) {
            m2.s(this.f159748d, "favorite music fail, snsinfo or mediaobj is null", null);
            SnsMethodCalculate.markEndTimeMs("favoriteMusic", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        TimeLineObject timeLineObject = this.f159751g;
        SnsMethodCalculate.markStartTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        d4 d4Var = doFavoriteEvent.f51437g;
        if (q84Var == null || snsInfoJ1 == null || snsInfoJ1.localid == 0) {
            str = "favoriteMusic";
            str2 = "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener";
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or snsId error or media is null", null);
            d4Var.f212568l = R.string.cac;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        } else if (l4.Fd()) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, sns core is invalid", null);
            d4Var.f212568l = R.string.cau;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            str = "favoriteMusic";
            str2 = "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener";
        } else {
            String str3 = String.format("%s#%s", pw3.x0.t0(snsInfoJ1.field_snsId), q84Var.f408099d);
            tl0 tl0Var = new tl0();
            bm0 bm0Var = new bm0();
            m2.j("MicroMsg.Sns.GetFavDataSource", "fav sns music, from %s", snsInfoJ1.getUserName());
            bm0Var.e(snsInfoJ1.getUserName());
            bm0Var.j(w1.s());
            bm0Var.g(2);
            str = "favoriteMusic";
            str2 = "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener";
            bm0Var.c(snsInfoJ1.getCreateTime() * 1000);
            bm0Var.d(snsInfoJ1.getSnsId() + "");
            bm0Var.i(str3);
            if (timeLineObject != null && (d8Var = timeLineObject.AppInfo) != null) {
                bm0Var.b(d8Var.f397209d);
            }
            zk0 zk0Var = new zk0();
            zk0Var.j0(str3);
            zk0Var.L0(q84Var.f408102g);
            zk0Var.M0(q84Var.f408112q);
            zk0Var.N0(snsInfoJ1.getTimeLine().ContentObj.f408749g);
            if (timeLineObject == null || (rh4Var = timeLineObject.ContentObj.f408762w) == null || !w6.k(rh4Var.getString(13))) {
                z16 = false;
            } else {
                zk0Var.W = timeLineObject.ContentObj.f408762w.getString(13);
                z16 = true;
            }
            String str4 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
            if (w6.k(str4)) {
                zk0Var.W = str4;
                z16 = true;
            }
            if (!z16) {
                zk0Var.B0(true);
                zk0Var.s0(q84Var.f408104i);
                lm0 lm0Var = new lm0();
                lm0Var.p(q84Var.f408104i);
                tl0Var.s(lm0Var);
            }
            zk0Var.G0(q84Var.P);
            zk0Var.H0(q84Var.Q);
            zk0Var.k0(7);
            zk0Var.R0(q84Var.f408108o);
            zk0Var.p0(q84Var.f408101f);
            zk0Var.A0(true);
            if (timeLineObject != null && (r50Var = timeLineObject.ContentObj) != null && r50Var.f408762w != null) {
                al0 al0Var = new al0();
                al0Var.C = timeLineObject.ContentObj.f408762w;
                zk0Var.A1 = al0Var;
            }
            tl0Var.f410838f.add(zk0Var);
            tl0Var.o(bm0Var);
            d4Var.f212557a = tl0Var;
            d4Var.f212559c = 7;
            dy3.a.h(zk0Var, snsInfoJ1);
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        }
        d4Var.f212565i = this.f159752h;
        d4Var.f212569m = 25;
        doFavoriteEvent.e();
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    public void g() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("favoriteMusicAlbum", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        a96 a96Var = this.f159751g.ContentObj.A;
        String str = this.f159748d;
        if (a96Var == null) {
            m2.s(str, "favorite music fail, tingAlbumShareObject is null", null);
            SnsMethodCalculate.markEndTimeMs("favoriteMusicAlbum", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        jx jxVarU = x74.d.u(a96Var.f394558e);
        if (jxVarU != null) {
            ((m4) ((k9) bv4.n0.c(k9.class))).getClass();
            Activity activity = this.f159752h;
            kotlin.jvm.internal.o.g(activity, "activity");
            new r74.v().b(activity, jxVarU, 25);
        } else {
            m2.e(str, "favoriteMusicAlbum categoryItem null", null);
        }
        SnsMethodCalculate.markEndTimeMs("favoriteMusicAlbum", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void h() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("favoriteMusicMv", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsInfo snsInfoJ1 = l4.ic().J1(this.f159750f);
        if (this.f159751g.ContentObj.f408750h.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("favoriteMusicMv", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        q84 q84Var = (q84) this.f159751g.ContentObj.f408750h.get(0);
        if (snsInfoJ1 == null || q84Var == null) {
            m2.s(this.f159748d, "favorite music fail, snsinfo or mediaobj is null", null);
            SnsMethodCalculate.markEndTimeMs("favoriteMusicMv", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        TimeLineObject timeLineObject = this.f159751g;
        r50 r50Var = timeLineObject.ContentObj;
        if (r50Var.f408747e == 47) {
            qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
            String str = q84Var.P;
            if (str == null) {
                str = "";
            }
            ((s74.m0) tVar).fa(str, new h(this, doFavoriteEvent, snsInfoJ1, q84Var));
        } else {
            dy3.a.j(doFavoriteEvent, snsInfoJ1, q84Var, timeLineObject, r50Var.f408762w, null);
            Activity activity = this.f159752h;
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = activity;
            d4Var.f212569m = 25;
            doFavoriteEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("favoriteMusicMv", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("favoriteProduct", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        if (this.f159751g == null) {
            SnsMethodCalculate.markEndTimeMs("favoriteProduct", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        TimeLineObject timeLineObject = this.f159751g;
        SnsMethodCalculate.markStartTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        d4 d4Var = doFavoriteEvent.f51437g;
        if (timeLineObject == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or tlObj is null", null);
            d4Var.f212568l = R.string.cac;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        } else {
            tl0 tl0Var = new tl0();
            bm0 bm0Var = new bm0();
            sl0 sl0Var = new sl0();
            bm0Var.e(timeLineObject.UserName);
            bm0Var.j(w1.s());
            bm0Var.g(2);
            boolean z16 = x8.f182599a;
            bm0Var.c(System.currentTimeMillis());
            d8 d8Var = timeLineObject.AppInfo;
            if (d8Var != null) {
                bm0Var.b(d8Var.f397209d);
            }
            r50 r50Var = timeLineObject.ContentObj;
            if (r50Var != null) {
                sl0Var.g(r50Var.f408748f);
                sl0Var.d(timeLineObject.ContentObj.f408746d);
                LinkedList linkedList = timeLineObject.ContentObj.f408750h;
                if (linkedList != null && !linkedList.isEmpty()) {
                    q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
                    sl0Var.i(q84Var.f408122v);
                    sl0Var.e(q84Var.f408120u);
                    sl0Var.f(q84Var.f408104i);
                }
            }
            d4Var.f212560d = sl0Var.f409983d;
            d4Var.f212561e = sl0Var.f409985f;
            d4Var.f212557a = tl0Var;
            d4Var.f212559c = 10;
            tl0Var.o(bm0Var);
            tl0Var.m(sl0Var);
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        }
        d4Var.f212565i = this.f159752h;
        d4Var.f212569m = 26;
        doFavoriteEvent.e();
        SnsMethodCalculate.markEndTimeMs("favoriteProduct", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("favoriteTV", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        if (this.f159751g == null) {
            SnsMethodCalculate.markEndTimeMs("favoriteTV", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        TimeLineObject timeLineObject = this.f159751g;
        SnsMethodCalculate.markStartTimeMs("fillEventInfoTV", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        d4 d4Var = doFavoriteEvent.f51437g;
        if (timeLineObject == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or tlObj is null", null);
            d4Var.f212568l = R.string.cac;
            SnsMethodCalculate.markEndTimeMs("fillEventInfoTV", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        } else {
            tl0 tl0Var = new tl0();
            bm0 bm0Var = new bm0();
            em0 em0Var = new em0();
            bm0Var.e(timeLineObject.UserName);
            bm0Var.j(w1.s());
            bm0Var.g(8);
            boolean z16 = x8.f182599a;
            bm0Var.c(System.currentTimeMillis());
            d8 d8Var = timeLineObject.AppInfo;
            if (d8Var != null) {
                bm0Var.b(d8Var.f397209d);
            }
            r50 r50Var = timeLineObject.ContentObj;
            if (r50Var != null) {
                em0Var.g(r50Var.f408748f);
                em0Var.d(timeLineObject.ContentObj.f408746d);
                LinkedList linkedList = timeLineObject.ContentObj.f408750h;
                if (linkedList != null && !linkedList.isEmpty()) {
                    q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
                    em0Var.e(q84Var.f408120u);
                    em0Var.f(q84Var.f408104i);
                }
            }
            d4Var.f212560d = em0Var.f398288d;
            d4Var.f212561e = em0Var.f398290f;
            d4Var.f212557a = tl0Var;
            d4Var.f212559c = 15;
            tl0Var.o(bm0Var);
            tl0Var.r(em0Var);
            SnsMethodCalculate.markEndTimeMs("fillEventInfoTV", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        }
        d4Var.f212565i = this.f159752h;
        d4Var.f212569m = 27;
        doFavoriteEvent.e();
        SnsMethodCalculate.markEndTimeMs("favoriteTV", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void k() throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("favoriteUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        TimeLineObject timeLineObject = this.f159751g;
        String str = timeLineObject.ContentObj.f408749g;
        String str2 = timeLineObject.AppInfo.f397209d;
        Activity activity = this.f159752h;
        String strL = pp.l(activity, str, str2);
        boolean zK0 = x8.K0(strL);
        String str3 = this.f159748d;
        if (zK0) {
            m2.s(str3, "favorite url fail, url is null", null);
            SnsMethodCalculate.markEndTimeMs("favoriteUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(this.f159750f);
        String strEncode = "";
        d4 d4Var = doFavoriteEvent.f51437g;
        if (snsInfoB != null) {
            String strA = k2.a("" + snsInfoB.field_snsId);
            i2 i2VarC = k2.d().c(strA, true);
            i2VarC.i("prePublishId", "sns_" + pw3.x0.t0(snsInfoB.field_snsId));
            i2VarC.i("preUsername", snsInfoB.field_userName);
            i2VarC.i("preChatName", "");
            i2VarC.i("url", strL);
            i2VarC.i("preMsgIndex", 0);
            i2VarC.i("sendAppMsgScene", 1);
            i2VarC.i("adExtStr", snsInfoB.getTimeLine().statExtStr);
            d4Var.f212564h = strA;
        }
        SnsInfo snsInfoJ1 = l4.ic().J1(this.f159750f);
        if (snsInfoJ1 != null && this.f159751g.ContentObj.f408747e == 18) {
            s1.d(q1.AdUrl, p1.Fav, mt3.r1.Samll, 0, snsInfoJ1, this.f159753i);
        }
        if (!x8.K0(this.f159751g.canvasInfo)) {
            m(activity, snsInfoJ1.getLocalid());
            SnsMethodCalculate.markEndTimeMs("favoriteUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        if (snsInfoJ1.isAd()) {
            int i16 = this.f159753i;
            SnsAdClick snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfoB.field_snsId, 11, 0);
            pw3.l0.e(snsAdClick, this.f159756o, snsInfoJ1, 11);
            pw3.x0.x0(snsAdClick);
        }
        dy3.a.c(doFavoriteEvent, strL, this.f159750f);
        d4Var.f212565i = activity;
        d4Var.f212569m = 28;
        doFavoriteEvent.e();
        if (doFavoriteEvent.f51438h.f212683a == 0) {
            long jI1 = x8.i1();
            if (!x8.K0(strL)) {
                try {
                    strEncode = URLEncoder.encode(strL, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    m2.n(str3, e16, "", new Object[0]);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13378, strEncode, Long.valueOf(jI1), 3, 2, 1);
            }
        }
        SnsMethodCalculate.markEndTimeMs("favoriteUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public final void l() {
        r50 r50Var;
        int i16;
        SnsMethodCalculate.markStartTimeMs("favoriteVideoCard", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        TimeLineObject timeLineObject = this.f159751g;
        if (timeLineObject != null && (r50Var = timeLineObject.ContentObj) != null && ((i16 = r50Var.f408747e) == 28 || i16 == 59 || i16 == 50)) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            TimeLineObject timeLineObject2 = this.f159751g;
            SnsMethodCalculate.markStartTimeMs("fillEventFinderFeedInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            d4 d4Var = doFavoriteEvent.f51437g;
            if (timeLineObject2 == null) {
                m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, tlObj is null", null);
                d4Var.f212568l = R.string.cad;
                SnsMethodCalculate.markEndTimeMs("fillEventFinderFeedInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            } else {
                String str = String.format("%s", timeLineObject2.Id);
                tl0 tl0Var = new tl0();
                bm0 bm0Var = new bm0();
                zk0 zk0Var = new zk0();
                bm0Var.e(timeLineObject2.UserName);
                bm0Var.j(w1.s());
                bm0Var.g(2);
                bm0Var.c(timeLineObject2.CreateTime * 1000);
                bm0Var.d(timeLineObject2.Id + "");
                bm0Var.i(str);
                zk0Var.j0(str);
                dy3.a.i(zk0Var, timeLineObject2);
                zk0Var.k0(20);
                if (timeLineObject2.ContentObj.f408762w != null) {
                    al0 al0Var = new al0();
                    al0Var.C = timeLineObject2.ContentObj.f408762w;
                    zk0Var.A1 = al0Var;
                }
                zk0Var.B0(true);
                zk0Var.A0(true);
                tl0Var.f410838f.add(zk0Var);
                tl0Var.o(bm0Var);
                tl0Var.g(timeLineObject2.ContentObj.f408754o);
                d4Var.f212557a = tl0Var;
                d4Var.f212559c = 20;
                SnsMethodCalculate.markEndTimeMs("fillEventFinderFeedInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            }
            d4Var.f212565i = this.f159752h;
            doFavoriteEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("favoriteVideoCard", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void m(Context context, String str) {
        String str2;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("favouriteAdNativeLandingPages", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("favouriteAdNativeLandingPages", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        TimeLineObject timeLine = snsInfoJ1.getTimeLine();
        if (snsInfoJ1.isAd()) {
            AdSnsInfo adSnsInfo = snsInfoJ1.getAdSnsInfo();
            String strA = mx3.z0.a(snsInfoJ1);
            if (!x8.K0(strA)) {
                adSnsInfo.field_adxml = strA;
            }
            str2 = adSnsInfo.field_adxml;
        } else {
            str2 = timeLine.canvasInfo;
        }
        Map mapC = da.c(str2, gl.m.COL_ADXML, null);
        if (mapC == null) {
            SnsMethodCalculate.markEndTimeMs("favouriteAdNativeLandingPages", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        boolean zContainsKey = mapC.containsKey(".adxml.adCanvasInfo");
        Activity activity = this.f159752h;
        if (!zContainsKey) {
            tw4.e1.i(activity, R.string.cam, 0);
            SnsMethodCalculate.markEndTimeMs("favouriteAdNativeLandingPages", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        String strA2 = k2.a("" + snsInfoJ1.field_snsId);
        String str3 = (String) mapC.get(".adxml.adCanvasInfo.shareTitle");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) mapC.get(".adxml.adCanvasInfo.shareWebUrl");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) mapC.get(".adxml.adCanvasInfo.shareDesc");
        String str6 = str5 != null ? str5 : "";
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        SnsfillEventInfoEvent snsfillEventInfoEvent = new SnsfillEventInfoEvent();
        gx gxVar = snsfillEventInfoEvent.f52192g;
        gxVar.f212969b = str;
        gxVar.f212970c = doFavoriteEvent;
        gxVar.f212968a = str4;
        snsfillEventInfoEvent.e();
        boolean z16 = snsfillEventInfoEvent.f52193h.f213094a;
        d4 d4Var = doFavoriteEvent.f51437g;
        if (!z16) {
            if (d4Var.f212568l == 0) {
                d4Var.f212568l = R.string.cak;
            }
            tw4.e1.i(activity, d4Var.f212568l, 0);
            SnsMethodCalculate.markEndTimeMs("favouriteAdNativeLandingPages", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        d4Var.f212564h = strA2;
        d4Var.f212560d = str3;
        d4Var.f212561e = str6;
        tl0 tl0Var = d4Var.f212557a;
        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null && linkedList.size() > 0 && tl0Var.f410838f.get(0) != null) {
            ((zk0) tl0Var.f410838f.get(0)).c0(str2);
            if (x8.K0(((zk0) tl0Var.f410838f.get(0)).f416077d)) {
                ((zk0) tl0Var.f410838f.get(0)).R0(d4Var.f212560d);
            }
            if (x8.K0(((zk0) tl0Var.f410838f.get(0)).f416081f)) {
                ((zk0) tl0Var.f410838f.get(0)).p0(d4Var.f212561e);
            }
            bm0 bm0Var = new bm0();
            bm0Var.e(timeLine.UserName);
            bm0Var.j(w1.s());
            bm0Var.g(2);
            bm0Var.c(System.currentTimeMillis());
            tl0Var.o(bm0Var);
        }
        d4Var.f212565i = activity;
        d4Var.f212569m = 28;
        doFavoriteEvent.e();
        SnsMethodCalculate.markEndTimeMs("favouriteAdNativeLandingPages", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void n(Context context, String str) throws UnsupportedEncodingException {
        String strL;
        String str2;
        DoFavoriteEvent doFavoriteEvent;
        d4 d4Var;
        String str3;
        int i16;
        String strEncode;
        SnsMethodCalculate.markStartTimeMs("favouriteCardUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
            strL = null;
        } else {
            strL = snsInfoJ1.getAdInfoLink();
            if (x8.K0(strL)) {
                strL = snsInfoJ1.getAdLink();
            }
        }
        boolean zK0 = x8.K0(strL);
        Activity activity = this.f159752h;
        if (zK0) {
            TimeLineObject timeLineObject = this.f159751g;
            strL = pp.l(activity, timeLineObject.ContentObj.f408749g, timeLineObject.AppInfo.f397209d);
        }
        String str4 = strL;
        boolean zK02 = x8.K0(str4);
        String str5 = this.f159748d;
        if (zK02) {
            m2.s(str5, "favorite url fail, url is null", null);
            SnsMethodCalculate.markEndTimeMs("favouriteCardUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent2 = new DoFavoriteEvent();
        SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(this.f159750f);
        int i17 = 1;
        d4 d4Var2 = doFavoriteEvent2.f51437g;
        if (snsInfoB != null) {
            String strA = k2.a("" + snsInfoB.field_snsId);
            i2 i2VarC = k2.d().c(strA, true);
            StringBuilder sb6 = new StringBuilder("sns_");
            str2 = str5;
            doFavoriteEvent = doFavoriteEvent2;
            sb6.append(pw3.x0.t0(snsInfoB.field_snsId));
            i2VarC.i("prePublishId", sb6.toString());
            i2VarC.i("preUsername", snsInfoB.field_userName);
            i2VarC.i("preChatName", "");
            i2VarC.i("url", str4);
            i2VarC.i("preMsgIndex", 0);
            i17 = 1;
            i2VarC.i("sendAppMsgScene", 1);
            i2VarC.i("adExtStr", snsInfoB.getTimeLine().statExtStr);
            d4Var2.f212564h = strA;
        } else {
            str2 = str5;
            doFavoriteEvent = doFavoriteEvent2;
        }
        if (snsInfoJ1 == null || !(this.f159751g.ContentObj.f408747e == 18 || snsInfoJ1.isAd())) {
            d4Var = d4Var2;
            str3 = "";
            i16 = i17;
        } else {
            d4Var = d4Var2;
            str3 = "";
            i16 = 1;
            s1.d(q1.AdUrl, p1.Fav, mt3.r1.Samll, 0, snsInfoJ1, this.f159753i);
            if (this.f159751g != null) {
                int i18 = this.f159753i;
                SnsAdClick snsAdClick = new SnsAdClick(i18, i18 == 0 ? 1 : 2, snsInfoB.field_snsId, 11, 0);
                pw3.l0.e(snsAdClick, this.f159756o, snsInfoJ1, 11);
                pw3.x0.x0(snsAdClick);
            }
        }
        if (!x8.K0(this.f159751g.canvasInfo)) {
            m(activity, snsInfoJ1.getLocalid());
            SnsMethodCalculate.markEndTimeMs("favouriteCardUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        DoFavoriteEvent doFavoriteEvent3 = doFavoriteEvent;
        dy3.a.c(doFavoriteEvent3, str4, this.f159750f);
        d4Var.f212565i = activity;
        d4Var.f212569m = 28;
        doFavoriteEvent3.e();
        if (doFavoriteEvent3.f51438h.f212683a == 0) {
            long jI1 = x8.i1();
            if (!x8.K0(str4)) {
                try {
                    strEncode = URLEncoder.encode(str4, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    m2.n(str2, e16, str3, new Object[0]);
                    strEncode = str3;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13378, strEncode, Long.valueOf(jI1), 3, 2, Integer.valueOf(i16));
            }
        }
        SnsMethodCalculate.markEndTimeMs("favouriteCardUrl", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void o(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("favouriteSight", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("favouriteSight", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        if (snsInfoJ1.isAd()) {
            s1.d(q1.Sight, p1.Fav, mt3.r1.Samll, 0, snsInfoJ1, this.f159753i);
            int i16 = this.f159753i;
            SnsAdClick snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfoJ1.field_snsId, 11, 0);
            pw3.l0.e(snsAdClick, this.f159756o, snsInfoJ1, 11);
            pw3.x0.x0(snsAdClick);
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        dy3.a.e(doFavoriteEvent, snsInfoJ1);
        Activity activity = this.f159752h;
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = activity;
        d4Var.f212569m = 29;
        doFavoriteEvent.e();
        SnsMethodCalculate.markEndTimeMs("favouriteSight", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    /* JADX WARN: Code restructure failed: missing block: B:415:0x037e, code lost:
    
        if (r44.getItemId() != 29) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0390, code lost:
    
        if (r44.getItemId() != 29) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0392, code lost:
    
        r8 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0396, code lost:
    
        r38 = 7;
     */
    @Override // tw4.t4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMMMenuItemSelected(android.view.MenuItem r44, int r45) throws java.security.NoSuchAlgorithmException, java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 3024
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.c.onMMMenuItemSelected(android.view.MenuItem, int):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Exception {
        String str2;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        Object[] objArr = new Object[3];
        boolean z16 = false;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Integer.valueOf(n1Var != null ? n1Var.getType() : -1);
        String str3 = this.f159748d;
        m2.j(str3, "onSceneEnd errType=%d, errCode=%d, sceneType=%d", objArr);
        if (n1Var instanceof q2) {
            r3 r3Var = this.f159755n;
            if (r3Var == null) {
                m2.j(str3, "onSceneEnd: delProgressDialog null", null);
            } else if (r3Var.isShowing()) {
                z16 = true;
            } else {
                m2.j(str3, "onSceneEnd: delProgressDialog not showing", null);
            }
            if (z16) {
                m2.j(str3, "delProgressDialog dismiss", null);
                this.f159755n.dismiss();
                q2 q2Var = (q2) n1Var;
                int iO = q2Var.O();
                if (iO == 4 || iO == 6) {
                    Activity activity = this.f159752h;
                    if (i16 == 0 && i17 == 0) {
                        u7.i(activity, activity.getResources().getString(R.string.md7), R.raw.icons_filled_done);
                        SnsMethodCalculate.markStartTimeMs("getCommentUsername", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                        mv5 mv5Var = q2Var.f154829i;
                        if (mv5Var == null) {
                            SnsMethodCalculate.markEndTimeMs("getCommentUsername", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                            str2 = "";
                        } else {
                            String str4 = mv5Var.f405204d;
                            SnsMethodCalculate.markEndTimeMs("getCommentUsername", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                            str2 = str4;
                        }
                        if (!x8.D0(str2, w1.s())) {
                            com.tencent.mm.plugin.sns.storage.q1 q1VarO0 = l4.Qb().O0(q2Var.P(), q2Var.M(), q2Var.O() == 6 ? 10 : 9);
                            if (q1VarO0 != null) {
                                q1VarO0.D0();
                                l4.Qb().update(q1VarO0.systemRowid, q1VarO0);
                            }
                        }
                    } else {
                        u7.i(activity, activity.getResources().getString(R.string.md6), R.raw.icons_outlined_error);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void p(Context context) {
        String str;
        int width;
        int height;
        SnsMethodCalculate.markStartTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsInfo snsInfoJ1 = l4.ic().J1(this.f159750f);
        String str2 = this.f159748d;
        if (snsInfoJ1 == null) {
            m2.s(str2, "mute play video but sns info is null.", null);
            SnsMethodCalculate.markEndTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        if (snsInfoJ1.isAd()) {
            m2.s(str2, "mute play video but it is ad", null);
            SnsMethodCalculate.markEndTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        if (snsInfoJ1.getTimeLine() == null || snsInfoJ1.getTimeLine().ContentObj == null || x8.L0(snsInfoJ1.getTimeLine().ContentObj.f408750h)) {
            m2.s(str2, "mute play video but media is null", null);
            SnsMethodCalculate.markEndTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        q84 q84Var = (q84) snsInfoJ1.getTimeLine().ContentObj.f408750h.get(0);
        if (q84Var == null) {
            m2.s(str2, "mute paly video but media is null", null);
            SnsMethodCalculate.markEndTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        if (w6.k(strD + pw3.x0.T(q84Var))) {
            str = strD + pw3.x0.W(q84Var);
        } else {
            str = "";
        }
        if (w6.k(strD + pw3.x0.a0(q84Var))) {
            str = strD + pw3.x0.c0(q84Var);
        }
        int[] iArr = new int[2];
        View view = this.f159749e;
        if (view != null) {
            view.getLocationInWindow(iArr);
            width = this.f159749e.getWidth();
            height = this.f159749e.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        if (q84Var.f408100e == 8) {
            m2.j(str2, "click to play fake sns video", null);
            Intent intent = new Intent();
            if (snsInfoJ1.getTimeLine().videoTemplate == null) {
                intent.setClassName(context, "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoActivity");
            } else {
                intent.setClassName(context, "com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoActivity");
            }
            intent.putExtra("intent_video_is_preview", false);
            intent.putExtra("intent_video_is_mute_play", true);
            intent.putExtra("intent_video_sns_local_id", r2.m(this.f159750f));
            intent.putExtra("intent_video_sns_create_time", snsInfoJ1.getCreateTime());
            if (this.f159749e != null) {
                intent.putExtra("intent_left", iArr[0]);
                intent.putExtra("intent_top", iArr[1]);
                intent.putExtra("intent_width", width);
                intent.putExtra("intent_height", height);
            }
            intent.putExtra("intent_video_thumb_path", str);
            Activity activity = this.f159752h;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimeLineMMMenuItemSelectedListener", "mutePlayVideo", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/sns/ui/listener/TimeLineMMMenuItemSelectedListener", "mutePlayVideo", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            SnsMethodCalculate.markEndTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("intent_thumbpath", str);
        intent2.putExtra("intent_localid", this.f159750f);
        intent2.putExtra("intent_from_scene", this.f159753i);
        intent2.putExtra("intent_ismute", true);
        uy3.l lVar = uy3.l.f376931a;
        m1 m1Var = this.f159751g.actionInfo.f407899m;
        intent2.putExtra("intent_third_sdk_msg", lVar.b(m1Var.f404578d, m1Var.f404580f));
        intent2.putExtra("intent_publish_id", pw3.x0.s0(snsInfoJ1.field_snsId));
        Activity activity2 = this.f159752h;
        intent2.putExtra("intent_bottom_height", nk.c(activity2));
        if (context instanceof SnsTimeLineUI) {
            intent2.putExtra("sns_video_scene", 1);
        } else if (context instanceof SnsCommentDetailUI) {
            intent2.putExtra("sns_video_scene", 5);
        } else if (context instanceof SnsUploadUI) {
            intent2.putExtra("sns_video_scene", 6);
        }
        if (this.f159749e != null) {
            intent2.putExtra("img_gallery_left", iArr[0]);
            intent2.putExtra("img_gallery_top", iArr[1]);
            intent2.putExtra("img_gallery_width", width);
            intent2.putExtra("img_gallery_height", height);
        }
        if (!fz3.d.f234378a.c(snsInfoJ1.getTimeLine()) || snsInfoJ1.isAd()) {
            intent2.setClass(activity2, SnsOnlineVideoActivity.class);
            Activity activity3 = this.f159752h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(activity3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimeLineMMMenuItemSelectedListener", "mutePlayVideo", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity3.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity3, "com/tencent/mm/plugin/sns/ui/listener/TimeLineMMMenuItemSelectedListener", "mutePlayVideo", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.overridePendingTransition(0, 0);
        } else {
            w64.l lVar2 = w64.l.f389427a;
            String str3 = q84Var.f408099d;
            intent2.putExtra("intent_fromplayingvideo", str3 != null ? w64.l.f389430d.containsKey(str3) : false);
            SnsFlexibleVideoActivity.f158575e.a(activity2, intent2);
        }
        SnsMethodCalculate.markEndTimeMs("mutePlayVideo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void q(int i16, int i17, Intent intent) {
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        String str = this.f159748d;
        if (i17 == -1) {
            if (i16 == 15) {
                SnsInfo snsInfoJ1 = l4.ic().J1(this.f159750f);
                q84 q84Var = (q84) this.f159751g.ContentObj.f408750h.get(0);
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                String stringExtra2 = intent.getStringExtra("custom_send_text");
                String str2 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
                Iterator it = x8.P1(stringExtra.split(",")).iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (snsInfoJ1.isAd()) {
                        String str4 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.T(q84Var);
                        TimeLineObject timeLine = snsInfoJ1.getTimeLine();
                        ADXml adXml = snsInfoJ1.getAdXml();
                        u26 u26Var = new u26();
                        u26Var.f411250e = q84Var.A;
                        u26Var.f411249d = q84Var.f408126x;
                        if (timeLine.ContentObj.f408747e == 15) {
                            SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
                            if (this.f159753i == 2) {
                                adInfo = snsInfoJ1.getAtAdInfo();
                                SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
                            } else {
                                adInfo = snsInfoJ1.getAdInfo();
                                SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
                            }
                            u26Var.f411255m = adInfo.uxInfo;
                            u26Var.f411256n = timeLine.Id;
                        } else {
                            t26 t26Var = timeLine.streamvideo;
                            u26Var.f411255m = t26Var.f410423m;
                            u26Var.f411256n = t26Var.f410424n;
                        }
                        u26Var.f411253h = timeLine.ContentDesc;
                        u26Var.f411254i = x8.K0(q84Var.B) ? q84Var.f408104i : q84Var.B;
                        if (adXml != null && adXml.attachShareLinkIsHidden == 0) {
                            u26Var.f411252g = adXml.attachShareLinkUrl;
                            u26Var.f411251f = adXml.attachShareLinkWording;
                        }
                        int iU = pw3.x0.U(str4);
                        m2.j(str, "send adsight to %s, videopath %s, thumbpath %s url: %s time: %d, duration: %s", str3, str4, str2, q84Var.f408126x, Integer.valueOf(q84Var.A), Integer.valueOf(iU));
                        ((u5) p53.s1.a()).Ka(this.f159752h, str3, str4, str2, 43, iU, u26Var, false, false, timeLine.statExtStr, null, null);
                        ((u5) p53.s1.a()).ma(stringExtra2, str3);
                        int i18 = this.f159753i;
                        pw3.x0.x0(new SnsAdClick(i18, i18 == 0 ? 1 : 2, snsInfoJ1.field_snsId, 12, 0));
                        boolean zE4 = d3.E4(str3);
                        s1.d(q1.Sight, zE4 ? p1.Chatroom : p1.Chat, mt3.r1.Samll, zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str3) : 0, snsInfoJ1, this.f159753i);
                        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
                        return;
                    }
                    String str5 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.T(q84Var);
                    int iU2 = pw3.x0.U(str5);
                    m2.j(str, "send sight to %s, videopath %s, thumbpath %s url: %s time: %d, duration: %s", str3, str5, str2, q84Var.f408126x, Integer.valueOf(q84Var.A), Integer.valueOf(iU2));
                    ((u5) p53.s1.a()).Na(this.f159752h, str3, str5, str2, 43, iU2, false, false, this.f159751g.statExtStr, null);
                    ((u5) p53.s1.a()).ma(stringExtra2, str3);
                }
                Activity activity = this.f159752h;
                com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            }
        } else if (i16 == 15) {
            SnsInfo snsInfoJ12 = l4.ic().J1(this.f159750f);
            if (snsInfoJ12 == null) {
                m2.s(str, "menuitemselected and snsinfo is null %s", this.f159750f);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
                return;
            } else {
                int i19 = this.f159753i;
                pw3.x0.x0(new SnsAdClick(i19, i19 == 0 ? 1 : 2, snsInfoJ12.field_snsId, 13, 0));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public void r() {
        SnsMethodCalculate.markStartTimeMs("removeListener", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        m2.j(this.f159748d, "removeListener", null);
        j1.i();
        j1.n().f345592b.s(218, this);
        SnsMethodCalculate.markEndTimeMs("removeListener", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
    }

    public final String s(String str) {
        SnsMethodCalculate.markStartTimeMs("tryGetAdText", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        View view = this.f159749e;
        if (view != null && (view.getTag(R.id.r0u) instanceof fm)) {
            fm fmVar = (fm) this.f159749e.getTag(R.id.r0u);
            if (fmVar.f158582g && !x8.K0(fmVar.f158583h)) {
                String str2 = fmVar.f158583h;
                SnsMethodCalculate.markEndTimeMs("tryGetAdText", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
                return str2;
            }
        }
        SnsMethodCalculate.markEndTimeMs("tryGetAdText", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        return str;
    }

    public final String t() {
        r6 r6VarF;
        SnsMethodCalculate.markStartTimeMs("tryGetTranslatedContent", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        View view = this.f159749e;
        if (view != null && (view instanceof SnsPostDescPreloadTextView)) {
            SnsMethodCalculate.markEndTimeMs("tryGetTranslatedContent", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return null;
        }
        if (view == null || !(view.getTag() instanceof fm) || !((fm) this.f159749e.getTag()).c() || (r6VarF = s6.f(l4.ic().J1(this.f159750f).getSnsId())) == null) {
            SnsMethodCalculate.markEndTimeMs("tryGetTranslatedContent", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            return null;
        }
        String str = r6VarF.f154887b;
        SnsMethodCalculate.markEndTimeMs("tryGetTranslatedContent", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        return str;
    }
}
