package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w0 implements cd0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f87497a;

    public w0(o1 o1Var) {
        this.f87497a = o1Var;
    }

    @Override // cd0.h
    public Object a(Context context, String str, String str2, Map map, Continuation continuation) {
        m2.j(this.f87497a.f87245d, "hybrid push route=" + str2, null);
        if (kotlin.jvm.internal.o.b(str, "roam_backup") && kotlin.jvm.internal.o.b(str2, "qrScan")) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("CLICK_ENTER_SCAN", true);
            if (!gp.b.i(context, true, bundle) && !gp.b.v(context) && !gp.b.c(context, true) && !gp.b.o(context, true)) {
                Intent intent = new Intent();
                intent.putExtra("key_scan_report_enter_scene", 18);
                intent.putExtra("BaseScanUI_select_scan_mode", 8);
                oq4.l.j(context, "scanner", ".ui.BaseScanUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
