package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class i1 implements gi3.c {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f112032d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f112033e;

    /* renamed from: f, reason: collision with root package name */
    public final View f112034f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.viewmodel.f6 f112035g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f112036h;

    /* renamed from: i, reason: collision with root package name */
    public String f112037i;

    /* renamed from: m, reason: collision with root package name */
    public String f112038m;

    /* renamed from: n, reason: collision with root package name */
    public FinderMedia f112039n;

    /* renamed from: o, reason: collision with root package name */
    public String f112040o;

    /* renamed from: p, reason: collision with root package name */
    public String f112041p;

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.assist.y1 f112042q;

    public i1(Activity activity, ImageView coverIv, View replaceCoverIv, com.tencent.mm.plugin.finder.live.viewmodel.f6 callback) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(coverIv, "coverIv");
        kotlin.jvm.internal.o.g(replaceCoverIv, "replaceCoverIv");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f112032d = activity;
        this.f112033e = coverIv;
        this.f112034f = replaceCoverIv;
        this.f112035g = callback;
        this.f112036h = kotlinx.coroutines.y0.b();
        this.f112037i = "";
        this.f112038m = "";
        this.f112040o = "";
        this.f112041p = "";
        replaceCoverIv.setOnClickListener(new b1(this));
        this.f112042q = new com.tencent.mm.plugin.finder.assist.y1(activity, 100112);
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, gi3.b bVar) {
        return false;
    }

    public final void a(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("sence", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 7L, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "coverUrl"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "setCover liveCover:"
            java.lang.String r0 = r0.concat(r6)
            java.lang.String r1 = "Finder.FinderLivePostCoverWidget"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.String r0 = ""
            if (r7 != 0) goto L16
            r7 = r0
        L16:
            r5.f112040o = r7
            if (r8 != 0) goto L1c
            r7 = r0
            goto L1d
        L1c:
            r7 = r8
        L1d:
            r5.f112041p = r7
            if (r8 == 0) goto L37
            int r7 = r8.length()
            if (r7 <= 0) goto L29
            r7 = 1
            goto L2a
        L29:
            r7 = 0
        L2a:
            if (r7 == 0) goto L2d
            goto L2e
        L2d:
            r8 = r2
        L2e:
            if (r8 == 0) goto L37
            xd2.g r7 = xd2.g.f422657a
            xd2.e r7 = r7.d(r8)
            goto L38
        L37:
            r7 = r2
        L38:
            android.widget.ImageView r8 = r5.f112033e
            if (r7 == 0) goto L5c
            md2.k4 r6 = md2.k4.f304092a
            int r1 = r8.getWidth()
            r3 = 500(0x1f4, float:7.0E-43)
            int r1 = java.lang.Math.min(r1, r3)
            int r4 = r8.getHeight()
            int r3 = java.lang.Math.min(r4, r3)
            java.lang.String r7 = r7.f422651a
            r6.Q(r8, r7, r1, r3)
            r5.f112037i = r7
            r5.f112038m = r0
            r5.f112039n = r2
            goto L8d
        L5c:
            r5.f112038m = r6
            r5.f112039n = r2
            oe2.p1 r6 = oe2.p1.f319052a
            fj0.d r7 = r6.e()
            oe2.z3 r0 = new oe2.z3
            java.lang.String r1 = r5.f112038m
            com.tencent.mm.plugin.finder.storage.f40 r3 = com.tencent.mm.plugin.finder.storage.f40.f119622f
            r0.<init>(r1, r3)
            gj0.c r7 = r7.a(r0)
            oe2.o1 r0 = oe2.o1.f319025d
            ij0.i r6 = r6.h(r0)
            r7.h(r6)
            boolean r6 = r7 instanceof gj0.b
            if (r6 == 0) goto L83
            r2 = r7
            gj0.b r2 = (gj0.b) r2
        L83:
            if (r2 == 0) goto L8d
            com.tencent.mm.plugin.finder.live.widget.h1 r6 = new com.tencent.mm.plugin.finder.live.widget.h1
            r6.<init>(r5)
            r2.j(r8, r6)
        L8d:
            com.tencent.mm.plugin.finder.live.viewmodel.f6 r6 = r5.f112035g
            r6.onChange()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.i1.b(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra("key_extra_data", bundle);
        kotlin.jvm.internal.o.e(captureDataManager$CaptureVideoNormalModel, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("KSEGMENTMEDIAINFO", captureDataManager$CaptureVideoNormalModel);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo recordMediaReportInfo, Bundle bundle) {
    }
}
