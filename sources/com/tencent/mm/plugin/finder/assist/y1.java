package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import dz0.na;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class y1 {

    /* renamed from: h */
    public static final x1 f97190h = new x1(null);

    /* renamed from: a */
    public final Activity f97191a;

    /* renamed from: b */
    public final int f97192b;

    /* renamed from: c */
    public float f97193c;

    /* renamed from: d */
    public int f97194d;

    /* renamed from: e */
    public boolean f97195e;

    /* renamed from: f */
    public final int f97196f;

    /* renamed from: g */
    public final int f97197g;

    public y1(Activity activity, int i16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f97191a = activity;
        this.f97192b = i16;
        this.f97193c = 0.5625f;
        this.f97194d = activity.getResources().getColor(R.color.a3c);
        this.f97196f = 10012;
        this.f97197g = 10013;
    }

    public static void a(y1 y1Var, String inputPath, String outputPath, float f16, int i16, boolean z16, boolean z17, int i17, Object obj) {
        boolean z18 = (i17 & 16) != 0 ? false : z16;
        boolean z19 = (i17 & 32) != 0 ? true : z17;
        y1Var.getClass();
        kotlin.jvm.internal.o.g(inputPath, "inputPath");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        y1Var.f97193c = f16;
        y1Var.f97194d = i16;
        y1Var.f97195e = z18;
        na naVar = (na) bv4.n0.c(na.class);
        int i18 = y1Var.f97192b;
        ((j0) naVar).getClass();
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(inputPath, outputPath);
        recordConfigProviderB.f146474z = z19;
        recordConfigProviderB.F = 11;
        Bundle bundle = new Bundle();
        bundle.putFloat("crop_fix_ratio", f16);
        bundle.putInt("button_custom_color", i16);
        bundle.putBoolean("can_show_preview", z18);
        recordConfigProviderB.M = bundle;
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        recordConfigProviderB.a(1, "com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout");
        gi3.e.f247261c.f247262a = null;
        gi3.i.f247264a.f(y1Var.f97191a, i18, R.anim.ea, R.anim.e6, recordConfigProviderB, 1, 1);
    }

    public final void b(int i16) {
        int i17 = this.f97197g;
        gi3.i iVar = gi3.i.f247264a;
        Activity activity = this.f97191a;
        x1 x1Var = f97190h;
        if (i16 == i17) {
            com.tencent.mm.sdk.platformtools.m2.j("CoverResultHelper", "go_crop", null);
            na naVar = (na) bv4.n0.c(na.class);
            int i18 = this.f97192b;
            String inputPath = x1Var.a();
            String outputPath = x1Var.a();
            float f16 = this.f97193c;
            int i19 = this.f97194d;
            boolean z16 = this.f97195e;
            ((j0) naVar).getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            kotlin.jvm.internal.o.g(inputPath, "inputPath");
            kotlin.jvm.internal.o.g(outputPath, "outputPath");
            RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(inputPath, outputPath);
            Bundle bundle = new Bundle();
            bundle.putFloat("crop_fix_ratio", f16);
            bundle.putInt("button_custom_color", i19);
            bundle.putBoolean("can_show_preview", z16);
            recordConfigProviderB.M = bundle;
            Boolean bool = Boolean.TRUE;
            recordConfigProviderB.f146473y = true;
            recordConfigProviderB.f146474z = false;
            ((w00.e) bv4.n0.c(w00.e.class)).getClass();
            recordConfigProviderB.a(1, "com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout");
            VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
            videoCaptureReportInfo.f146476d = 17;
            recordConfigProviderB.I = videoCaptureReportInfo;
            recordConfigProviderB.F = 11;
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            HashMap map = (HashMap) uICustomParam.f61692h;
            map.put("plugin_filter", bool);
            map.put("plugin_poi", bool);
            map.put("plugin_tip", bool);
            map.put("plugin_menu", bool);
            map.put("plugin_music", bool);
            recordConfigProviderB.f146463o = uICustomParam;
            iVar.f(activity, i18, R.anim.ea, R.anim.e6, recordConfigProviderB, 1, 1);
            return;
        }
        if (i16 == this.f97196f) {
            com.tencent.mm.sdk.platformtools.m2.j("CoverResultHelper", "go_edit", null);
            na naVar2 = (na) bv4.n0.c(na.class);
            int i26 = this.f97192b;
            String inputPath2 = x1Var.a();
            String outputPath2 = x1Var.a();
            float f17 = this.f97193c;
            int i27 = this.f97194d;
            ((j0) naVar2).getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            kotlin.jvm.internal.o.g(inputPath2, "inputPath");
            kotlin.jvm.internal.o.g(outputPath2, "outputPath");
            RecordConfigProvider recordConfigProviderB2 = RecordConfigProvider.b(inputPath2, outputPath2);
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("crop_fix_ratio", f17);
            bundle2.putInt("button_custom_color", i27);
            recordConfigProviderB2.M = bundle2;
            Boolean bool2 = Boolean.TRUE;
            recordConfigProviderB2.f146473y = true;
            recordConfigProviderB2.f146474z = false;
            ((w00.e) bv4.n0.c(w00.e.class)).getClass();
            recordConfigProviderB2.a(1, "com.tencent.mm.plugin.finder.edit.FinderFixPhotoEditPluginLayout");
            VideoCaptureReportInfo videoCaptureReportInfo2 = new VideoCaptureReportInfo();
            videoCaptureReportInfo2.f146476d = 17;
            recordConfigProviderB2.I = videoCaptureReportInfo2;
            recordConfigProviderB2.F = 11;
            UICustomParam uICustomParam2 = new UICustomParam((go.a) null);
            HashMap map2 = (HashMap) uICustomParam2.f61692h;
            map2.put("plugin_filter", bool2);
            map2.put("plugin_poi", bool2);
            map2.put("plugin_tip", bool2);
            map2.put("plugin_menu", bool2);
            map2.put("plugin_music", bool2);
            map2.put("plugin_photo_crop", bool2);
            recordConfigProviderB2.f146463o = uICustomParam2;
            iVar.f(activity, i26, R.anim.ea, R.anim.e6, recordConfigProviderB2, 1, 1);
        }
    }
}
