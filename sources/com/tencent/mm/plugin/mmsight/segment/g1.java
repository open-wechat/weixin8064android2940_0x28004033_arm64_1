package com.tencent.mm.plugin.mmsight.segment;

/* loaded from: classes3.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f140224e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SegmentClipWindow f140225f;

    public g1(SegmentClipWindow segmentClipWindow, int i16, int i17) {
        this.f140225f = segmentClipWindow;
        this.f140223d = i16;
        this.f140224e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SegmentClipWindow segmentClipWindow = this.f140225f;
        int i16 = this.f140223d;
        segmentClipWindow.f140134i = i16;
        segmentClipWindow.f140129d = Math.min(this.f140224e, segmentClipWindow.getWidth() - (i16 * 2));
        segmentClipWindow.invalidate();
    }
}
