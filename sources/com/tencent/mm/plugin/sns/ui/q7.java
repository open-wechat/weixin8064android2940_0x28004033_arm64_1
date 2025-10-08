package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class q7 implements k04.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o7 f160346a;

    public q7(o7 o7Var) {
        this.f160346a = o7Var;
    }

    @Override // k04.d
    public void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.PicWidget$2");
        o7 o7Var = this.f160346a;
        w7 w7Var = o7Var.f160086g;
        w7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        if (i16 != i17 && w7Var.f160895a.size() > i16) {
            String str = (String) w7Var.f160895a.remove(i16);
            if (i17 < w7Var.f160895a.size()) {
                w7Var.f160895a.add(i17, str);
            } else {
                w7Var.f160895a.add(str);
            }
            SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        } else {
            SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        }
        o7Var.f159994d.getIntent().putExtra("sns_kemdia_path_list", o7Var.f160086g.d());
        SnsMethodCalculate.markEndTimeMs("moveItem", "com.tencent.mm.plugin.sns.ui.PicWidget$2");
    }

    @Override // k04.d
    public void removeItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.PicWidget$2");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "removeItem: pos:%d", Integer.valueOf(i16));
        o7 o7Var = this.f160346a;
        w7 w7Var = o7Var.f160086g;
        w7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        if (w7Var.f160895a.size() > i16) {
            w7Var.f160895a.remove(i16);
        }
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        MMActivity mMActivity = o7Var.f159994d;
        if (mMActivity instanceof SnsUploadUI) {
            ((SnsUploadUI) mMActivity).i7();
        }
        o7Var.f159994d.getIntent().putExtra("sns_kemdia_path_list", o7Var.f160086g.d());
        o7Var.f159994d.getIntent().putExtra("sns_kemdia_path", "");
        ((k04.s) o7Var.f160087h).f(o7Var.f160086g.c());
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.PicWidget$2");
    }
}
