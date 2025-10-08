package com.tencent.mm.plugin.fts.ui.widget;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes15.dex */
public class g0 implements r0 {

    /* renamed from: a */
    public String f129931a = "";

    /* renamed from: b */
    public String f129932b = "";

    /* renamed from: c */
    public final /* synthetic */ j0 f129933c;

    public g0(j0 j0Var) {
        this.f129933c = j0Var;
    }

    public void a(int i16, int i17, int i18) {
        j0 j0Var = this.f129933c;
        j0Var.f129941c = false;
        c();
        if (i16 == 12) {
            j0Var.f129940b.c(false, true, this.f129931a);
        } else {
            j0Var.f129940b.c(false, false, this.f129931a);
        }
    }

    public final void b() {
        if (this.f129931a.length() > 0) {
            this.f129931a = this.f129931a.replaceAll("\u3002", " ").replaceAll("\\.", " ").replaceAll("\uff0c", " ").replaceAll(",", " ").trim();
        }
        j0 j0Var = this.f129933c;
        j0Var.f129943e.setText(this.f129931a);
        j0Var.f129944f.setVisibility(0);
        j0Var.f129940b.b(this.f129931a);
    }

    public final void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        j0 j0Var = this.f129933c;
        j0Var.f129947i = jCurrentTimeMillis;
        long j16 = j0Var.f129946h;
        if (j16 <= 0) {
            j16 = j0Var.f129947i;
        }
        j0Var.f129946h = j16;
        int i16 = x8.K0(this.f129931a) ? 2 : 1;
        long j17 = j0Var.f129946h;
        long j18 = j0Var.f129945g;
        long j19 = j17 - j18;
        long j26 = j0Var.f129947i - j18;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16346, Integer.valueOf(i16), Long.valueOf(es2.p.f223687c), Long.valueOf(j19), Long.valueOf(j26));
        m2.j("MicroMsg.FTSVoiceInputHelper", "16346 actionType:%s, searchId:%s, voiceTime:%s, tranTime:%s", Integer.valueOf(i16), Long.valueOf(es2.p.f223687c), Long.valueOf(j19), Long.valueOf(j26));
        j0Var.f129945g = 0L;
        j0Var.f129946h = 0L;
        j0Var.f129947i = 0L;
    }
}
