package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;
import wq4.hu1;
import wq4.ny2;
import wq4.zw2;
import wq4.zz1;

/* loaded from: classes3.dex */
public final class so extends d72.b implements gi3.c, d72.e {

    /* renamed from: m, reason: collision with root package name */
    public ImageView f113144m;

    /* renamed from: n, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f113145n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.assist.y1 f113146o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f113145n = kotlinx.coroutines.y0.b();
    }

    public static final void N3(so soVar, String str, String str2) {
        View viewF3 = soVar.F3(R.id.f41296fg5);
        soVar.f113144m = viewF3 != null ? (ImageView) viewF3.findViewById(R.id.ewg) : null;
        if (viewF3 != null) {
            viewF3.setOnClickListener(new eo(soVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", "scene:" + str + ", url: " + str2, null);
        ImageView imageView = soVar.f113144m;
        if (imageView != null) {
            if (!com.tencent.mm.vfs.w6.k(str2 == null ? "" : str2)) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.e().c(new oe2.z3(str2, com.tencent.mm.plugin.finder.storage.f40.f119622f), imageView, p1Var.h(oe2.o1.f319024J));
            } else {
                md2.k4 k4Var = md2.k4.f304092a;
                if (str2 == null) {
                    str2 = "";
                }
                k4Var.Q(imageView, str2, Math.min(imageView.getWidth(), 500), Math.min(imageView.getHeight(), 500));
            }
        }
    }

    public static final void O3(so soVar, String str) {
        zw2 zw2Var;
        String string;
        soVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", "setCoverUrl url:" + str, null);
        y62.ta taVar = (y62.ta) soVar.controller(y62.ta.class);
        if (taVar != null) {
            taVar.T3(zz1.kActionType_SetLiveRoomCoverImg);
        }
        String str2 = "";
        if (!md2.k4.f304092a.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) soVar.business(zd2.z0.class)).f444362f).getValue())) {
            ((kotlinx.coroutines.flow.g3) ((zd2.z0) soVar.business(zd2.z0.class)).f444369p).i(str);
            xd2.g.f422657a.f(str, "");
            return;
        }
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) soVar.business(zd2.z0.class)).f444373t).i(str);
        xd2.g gVar = xd2.g.f422657a;
        ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) soVar.business(zd2.z0.class)).f444365i).getValue();
        if (ny2Var != null && (zw2Var = (zw2) ny2Var.getCustom(1)) != null && (string = zw2Var.getString(0)) != null) {
            str2 = string;
        }
        gVar.f(str, str2);
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, gi3.b bVar) {
        return false;
    }

    public final String P3() {
        String str = md2.k4.f304092a.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444362f).getValue()) ? (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444373t).getValue() : (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444369p).getValue();
        return str == null ? "" : str;
    }

    public final void Q3(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("sence", 1);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 7L, jSONObject.toString(), null, 4, null);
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

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        Uri data;
        if (i16 != 10010 && i16 != 10011) {
            if (i16 != 100111) {
                return;
            }
            if (i17 == -1) {
                kotlinx.coroutines.l.d(this.f113145n, null, null, new go(intent, this, null), 3, null);
                return;
            }
            com.tencent.mm.plugin.finder.assist.y1 y1Var = this.f113146o;
            if (y1Var != null) {
                y1Var.b(i17);
                return;
            }
            return;
        }
        if (i17 != -1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
            Q3(i16 == 10011 ? 4 : 5);
            return;
        }
        String path = (intent == null || (data = intent.getData()) == null) ? null : data.getPath();
        if (com.tencent.mm.sdk.platformtools.x8.K0(path)) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context contextB3 = B3();
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
            String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
            ((i70.e) oVar).getClass();
            path = com.tencent.mm.pluginsdk.ui.tools.g7.b(contextB3, intent, str);
        }
        String str2 = path;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", "filePath[" + str2 + "] " + intent, null);
        if (str2 == null || str2.length() == 0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
            return;
        }
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            com.tencent.mm.plugin.finder.assist.y1 y1Var2 = new com.tencent.mm.plugin.finder.assist.y1(mMActivityA3, 100111);
            this.f113146o = y1Var2;
            com.tencent.mm.plugin.finder.assist.y1.a(y1Var2, str2, com.tencent.mm.plugin.finder.assist.y1.f97190h.a(), 0.75f, B3().getResources().getColor(R.color.a3c), true, false, 32, null);
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(i16 == 10011 ? yc2.o1.f434186f : yc2.o1.f434187g);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new lo(this, null), 3, null);
        ld2.u.p(this, null, null, new no(this, null), 3, null);
        ld2.u.p(this, null, null, new po(this, null), 3, null);
        ld2.u.p(this, null, null, new ro(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f113144m = null;
    }
}
