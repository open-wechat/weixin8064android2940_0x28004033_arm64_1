package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class mu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f159954d;

    /* renamed from: e, reason: collision with root package name */
    public int f159955e;

    /* renamed from: f, reason: collision with root package name */
    public final int f159956f;

    /* renamed from: g, reason: collision with root package name */
    public final int f159957g;

    /* renamed from: h, reason: collision with root package name */
    public final WeakReference f159958h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f159959i;

    public mu(int i16, int i17, int i18, WrapScollview wrapScollview) {
        this.f159954d = i16;
        this.f159956f = i17;
        this.f159957g = i18;
        this.f159958h = new WeakReference(wrapScollview);
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
        if (this.f159959i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI.ManualScrollCursorTask", "had run, skip", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
            return;
        }
        WeakReference weakReference = this.f159958h;
        WrapScollview wrapScollview = (weakReference == null || weakReference.get() == null) ? null : (WrapScollview) weakReference.get();
        if (wrapScollview == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI.ManualScrollCursorTask", "scrollview null, skip", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
            return;
        }
        this.f159959i = true;
        int i16 = this.f159955e - this.f159957g;
        int i17 = this.f159954d;
        int i18 = this.f159956f;
        int i19 = i17 > i16 ? i17 - i16 : i17 <= i18 ? i17 - i18 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI.ManualScrollCursorTask", "run: need scrollDelta:%d, cursorRawY:%d, unableShowTopY:%d, unableShowBottomY:%d, footerBarTopRawY:%d", Integer.valueOf(i19), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(this.f159955e));
        wrapScollview.setScrollDeltaOnFocusLocationChange(i19);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
    }
}
