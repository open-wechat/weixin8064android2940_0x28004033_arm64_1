package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f146380d;

    /* renamed from: e */
    public final /* synthetic */ int f146381e;

    /* renamed from: f */
    public final /* synthetic */ int f146382f;

    /* renamed from: g */
    public final /* synthetic */ RecordMsgFileUI f146383g;

    public w0(RecordMsgFileUI recordMsgFileUI, int i16, int i17, int i18) {
        this.f146383g = recordMsgFileUI;
        this.f146380d = i16;
        this.f146381e = i17;
        this.f146382f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecordMsgFileUI recordMsgFileUI = this.f146383g;
        recordMsgFileUI.f146071n.setProgress(this.f146380d);
        recordMsgFileUI.f146072o.setText(recordMsgFileUI.getString(R.string.ca2, x8.S(this.f146381e), x8.S(this.f146382f)));
    }
}
