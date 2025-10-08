package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.IOException;

/* loaded from: classes13.dex */
public final class qd implements vj.s7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122011a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122012b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122013c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f122014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f122015e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f122016f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f122017g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Canvas f122018h;

    public qd(FinderSelectCoverUI finderSelectCoverUI, Bitmap bitmap, Bitmap bitmap2, int i16, int i17, long j16, boolean z16, Canvas canvas) {
        this.f122011a = finderSelectCoverUI;
        this.f122012b = bitmap;
        this.f122013c = bitmap2;
        this.f122014d = i16;
        this.f122015e = i17;
        this.f122016f = j16;
        this.f122017g = z16;
        this.f122018h = canvas;
    }

    @Override // vj.s7
    public void a(Exception exc) throws IOException {
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderSelectCoverUI", "gen title error", null);
        FinderSelectCoverUI finderSelectCoverUI = this.f122011a;
        Bitmap bitmap = this.f122012b;
        Bitmap bitmap2 = this.f122013c;
        int i16 = this.f122014d;
        int i17 = this.f122015e;
        long j16 = this.f122016f;
        Boolean boolValueOf = Boolean.valueOf(this.f122017g);
        int i18 = FinderSelectCoverUI.H1;
        finderSelectCoverUI.e7(bitmap, bitmap2, i16, i17, j16, null, boolValueOf);
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) throws IOException {
        if (bitmap == null) {
            return;
        }
        if (!z16) {
            int i16 = this.f122014d;
            int i17 = this.f122015e;
            Rect rect = new Rect(0, 0, i16, i17);
            if (bitmap.getHeight() < i17) {
                int height = (i16 - bitmap.getHeight()) / 2;
                rect.top = height;
                rect.bottom = height + bitmap.getHeight();
            }
            if (bitmap.getWidth() < i16) {
                int width = (i16 - bitmap.getWidth()) / 2;
                rect.left = width;
                rect.right = width + bitmap.getWidth();
            }
            this.f122018h.drawBitmap(bitmap, (Rect) null, rect, (Paint) null);
        }
        FinderSelectCoverUI finderSelectCoverUI = this.f122011a;
        finderSelectCoverUI.e7(this.f122012b, this.f122013c, this.f122014d, this.f122015e, this.f122016f, finderSelectCoverUI.Y, Boolean.valueOf(this.f122017g));
    }
}
