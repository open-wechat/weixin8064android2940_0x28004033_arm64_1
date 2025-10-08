package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cw3.c0;
import java.lang.ref.WeakReference;
import qu3.f2;
import rq3.t;

/* loaded from: classes.dex */
class JsApiOpenAdCanvas$JsApiOpenAdCanvasTask<Service extends l> extends MainProcessTask {
    public static final Parcelable.Creator<JsApiOpenAdCanvas$JsApiOpenAdCanvasTask> CREATOR = new d();

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f74301f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f74302g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74303h;

    /* renamed from: i, reason: collision with root package name */
    public String f74304i;

    /* renamed from: m, reason: collision with root package name */
    public int f74305m;

    /* renamed from: n, reason: collision with root package name */
    public int f74306n;

    /* renamed from: o, reason: collision with root package name */
    public int f74307o;

    /* renamed from: p, reason: collision with root package name */
    public String f74308p;

    /* renamed from: q, reason: collision with root package name */
    public String f74309q;

    /* renamed from: r, reason: collision with root package name */
    public String f74310r;

    /* renamed from: s, reason: collision with root package name */
    public String f74311s;

    public JsApiOpenAdCanvas$JsApiOpenAdCanvasTask(e eVar, Service service, int i16, String str, int i17, int i18, String str2, String str3, int i19, String str4) {
        this.f74301f = new WeakReference(eVar);
        this.f74302g = new WeakReference(service);
        this.f74303h = i16;
        this.f74304i = str;
        this.f74305m = i17;
        this.f74306n = i18;
        this.f74308p = str2;
        ((t) ((c0) n0.c(c0.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        String strA = f2.a(str3, 28);
        SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        this.f74309q = strA;
        this.f74307o = i19;
        this.f74311s = str4;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74304i = parcel.readString();
        this.f74305m = parcel.readInt();
        this.f74306n = parcel.readInt();
        this.f74308p = parcel.readString();
        this.f74309q = parcel.readString();
        this.f74310r = parcel.readString();
        this.f74307o = parcel.readInt();
        this.f74311s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        e eVar = (e) this.f74301f.get();
        l lVar = (l) this.f74302g.get();
        if (eVar == null || lVar == null) {
            m2.e("MicroMsg.JsApiOpenAdCanvas", "hy: lost context!!", null);
            return;
        }
        String str = this.f74310r;
        int i16 = this.f74305m;
        int i17 = this.f74303h;
        if (i16 == 0) {
            Intent intent = new Intent();
            if (str == null) {
                str = "";
            }
            intent.putExtra("sns_landing_pages_xml", str);
            intent.putExtra("sns_landing_pages_pageid", x8.E1(this.f74304i));
            intent.putExtra("sns_landig_pages_from_source", 28);
            intent.putExtra("sns_landing_pages_extra", this.f74308p);
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
            intent.putExtra("sns_landing_pages_no_store", this.f74306n);
            intent.putExtra("sns_landing_pages_ad_info", this.f74309q);
            intent.putExtra("sns_landing_is_native_sight_ad", this.f74307o == 1);
            intent.putExtra("sns_landing_page_canvas_dynamicinfo", this.f74311s);
            eVar.E(lVar, intent, i17);
        } else if (i16 == 1) {
            lVar.a(i17, eVar.o("ok"));
        } else {
            lVar.a(i17, eVar.o("fail"));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ot4.d.b(new c(this), "JsApiOpenAdCanvas");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74304i);
        parcel.writeInt(this.f74305m);
        parcel.writeInt(this.f74306n);
        parcel.writeString(this.f74308p);
        parcel.writeString(this.f74309q);
        parcel.writeString(this.f74310r);
        parcel.writeInt(this.f74307o);
        parcel.writeString(this.f74311s);
    }

    public JsApiOpenAdCanvas$JsApiOpenAdCanvasTask(Parcel parcel) {
        q(parcel);
    }
}
