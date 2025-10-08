package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.og;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class mb extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public String f189757d;

    /* renamed from: e, reason: collision with root package name */
    public String f189758e;

    /* renamed from: f, reason: collision with root package name */
    public final int f189759f;

    /* renamed from: g, reason: collision with root package name */
    public RelativeLayout f189760g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f189761h;

    /* renamed from: i, reason: collision with root package name */
    public og f189762i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f189763m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(Context context, String filePath, String fileExt, int i16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        this.f189757d = filePath;
        this.f189758e = fileExt;
        this.f189759f = i16;
        LayoutInflater.from(context).inflate(R.layout.ci_, this);
        this.f189760g = (RelativeLayout) findViewById(R.id.mb_);
        this.f189761h = (RelativeLayout) findViewById(R.id.mbc);
        this.f189762i = new og(context, this.f189757d, this.f189758e, i16, null, 16, null);
        a();
        b();
    }

    public final void a() {
        RelativeLayout relativeLayout = this.f189761h;
        if (relativeLayout != null) {
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
            k83.n3 n3Var = k83.o3.f287539e;
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (n3Var.a(context) != 90) {
                Context context2 = getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                if (n3Var.a(context2) != 270) {
                    og ogVar = this.f189762i;
                    if (ogVar != null) {
                        Context context3 = ogVar.f196285a;
                        ogVar.f196289e = LayoutInflater.from(context3).inflate(R.layout.cib, relativeLayout);
                        ogVar.a(context3);
                        return;
                    }
                    return;
                }
            }
            og ogVar2 = this.f189762i;
            if (ogVar2 != null) {
                Context context4 = ogVar2.f196285a;
                ogVar2.f196289e = LayoutInflater.from(context4).inflate(R.layout.cic, relativeLayout);
                ogVar2.a(context4);
            }
        }
    }

    public final void b() {
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout relativeLayout = this.f189760g;
        if (relativeLayout == null || (layoutParams = relativeLayout.getLayoutParams()) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        k83.n3 n3Var = k83.o3.f287539e;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (n3Var.a(context) != 90) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            if (n3Var.a(context2) != 270) {
                layoutParams2.bottomMargin = k83.i1.f287446r;
                layoutParams2.setMarginEnd(0);
                return;
            }
        }
        layoutParams2.bottomMargin = 0;
        layoutParams2.setMarginEnd(k83.i1.f287446r);
    }

    public final void c() {
        og ogVar = this.f189762i;
        if (ogVar != null) {
            com.tencent.mm.ui.widget.dialog.c4 c4Var = ogVar.f196295k;
            if (c4Var != null) {
                c4Var.cancel();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = ogVar.f196296l;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.multitalk.model.e3.sa().f141365q1;
            if (j0Var != null) {
                j0Var.removeObserver(ogVar.f196297m);
            }
            androidx.lifecycle.j0 j0Var2 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141365q1;
            if (j0Var2 != null) {
                Context context = ogVar.f196285a;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                j0Var2.removeObservers((MMActivity) context);
            }
        }
    }

    public final void d() {
        String str = this.f189757d;
        String str2 = this.f189758e;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (r6Var.m() && r6Var.x()) {
            com.tencent.xweb.q1 q1Var = com.tencent.xweb.q1.ReaderView;
            int i16 = this.f189759f;
            if (i16 != 3 && i16 == 4) {
                q1Var = com.tencent.xweb.q1.ListView;
            }
            com.tencent.xweb.q1 q1Var2 = q1Var;
            HashMap map = new HashMap();
            map.put("extra_param_disable_scale", "false");
            map.put("extra_param_bg_color", String.valueOf(Color.parseColor("#ededed")));
            map.put("extra_param_disable_finish_activity", "true");
            map.put("extra_param_set_max_scale", "3");
            map.put("extra_param_disable_password", "true");
            map.put("extra_param_download_text_color", "-16777216");
            map.put("extra_param_can_download_when_plugin_error", "true");
            map.put("extra_param_open_file_scene", "13");
            k83.n3 n3Var = k83.o3.f287539e;
            String strQ = com.tencent.mm.vfs.w6.q(str);
            kotlin.jvm.internal.o.f(strQ, "getFileMD5String(...)");
            n3Var.b(strQ, null);
            String strValueOf = String.valueOf(hashCode() + System.currentTimeMillis());
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            RelativeLayout relativeLayout = this.f189760g;
            kotlin.jvm.internal.o.e(relativeLayout, "null cannot be cast to non-null type android.view.ViewGroup");
            com.tencent.xweb.r1.c(str, str2, strValueOf, true, map, q1Var2, (Activity) context, relativeLayout, new kb(this), new lb(this));
        }
    }

    public final String getFileExt() {
        return this.f189758e;
    }

    public final String getFilePath() {
        return this.f189757d;
    }

    public final RelativeLayout getPluginControlLayout() {
        return this.f189761h;
    }

    public final og getProfilePluginUi() {
        return this.f189762i;
    }

    public final RelativeLayout getReaderContentLayout() {
        return this.f189760g;
    }

    public final void setFileExt(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f189758e = str;
    }

    public final void setFilePath(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f189757d = str;
    }

    public final void setPluginControlLayout(RelativeLayout relativeLayout) {
        this.f189761h = relativeLayout;
    }

    public final void setProfilePluginUi(og ogVar) {
        this.f189762i = ogVar;
    }

    public final void setReaderContentLayout(RelativeLayout relativeLayout) {
        this.f189760g = relativeLayout;
    }
}
