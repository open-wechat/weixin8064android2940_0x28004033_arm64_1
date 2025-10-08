package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class o1 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f146237a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146238b;

    public o1(RecordMsgImageUI recordMsgImageUI, String str) {
        this.f146238b = recordMsgImageUI;
        this.f146237a = str;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        m2.j("MicroMsg.ShowImageUI", "save video now video path %s out path %s", this.f146237a, str2);
        RecordMsgImageUI recordMsgImageUI = this.f146238b;
        co.a.makeText(recordMsgImageUI.getContext(), recordMsgImageUI.getString(R.string.k7b, mt4.c.c(str2)), 1).show();
        mt4.c.f(str2, recordMsgImageUI.getContext());
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        m2.j("MicroMsg.ShowImageUI", "save video now video path %s out path %s", this.f146237a, str2);
        RecordMsgImageUI recordMsgImageUI = this.f146238b;
        co.a.makeText(recordMsgImageUI.getContext(), recordMsgImageUI.getString(R.string.k7a), 1).show();
    }
}
