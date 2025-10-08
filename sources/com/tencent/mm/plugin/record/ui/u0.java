package com.tencent.mm.plugin.record.ui;

import android.app.Dialog;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f146265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f146266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f146267f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Dialog f146268g;

    public u0(RecordMsgDetailUI recordMsgDetailUI, String str, String str2, i8 i8Var, Dialog dialog) {
        this.f146265d = str;
        this.f146266e = str2;
        this.f146267f = i8Var;
        this.f146268g = dialog;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        oh3.g2.M(this.f146265d, this.f146266e, this.f146267f, false);
        x3.h(new t0(this));
    }

    public String toString() {
        return super.toString() + "|onActivityResult";
    }
}
