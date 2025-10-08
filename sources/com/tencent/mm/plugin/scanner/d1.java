package com.tencent.mm.plugin.scanner;

/* loaded from: classes6.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f149385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanCodeSheetItemLogic f149386e;

    public d1(ScanCodeSheetItemLogic scanCodeSheetItemLogic, String str) {
        this.f149386e = scanCodeSheetItemLogic;
        this.f149385d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((rd5.t0) rd5.t0.f344539d).B(new c1(this));
    }
}
