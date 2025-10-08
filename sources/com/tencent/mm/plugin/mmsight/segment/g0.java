package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes13.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f140218a = new q3();

    /* renamed from: b, reason: collision with root package name */
    public final int f140219b = 4;

    /* renamed from: c, reason: collision with root package name */
    public final q3[] f140220c;

    /* renamed from: d, reason: collision with root package name */
    public int f140221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140222e;

    public g0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140222e = recyclerThumbSeekBarExtend;
        q3[] q3VarArr = new q3[4];
        this.f140220c = q3VarArr;
        new LinkedBlockingDeque();
        int length = q3VarArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            this.f140220c[i16] = new q3("RecyclerThumbSeekBar_SimpleImageLoader_" + i16);
        }
        this.f140221d = 0;
    }
}
