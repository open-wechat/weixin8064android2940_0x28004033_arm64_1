package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes13.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f140173a = new q3();

    /* renamed from: b, reason: collision with root package name */
    public final int f140174b = 4;

    /* renamed from: c, reason: collision with root package name */
    public final q3[] f140175c = new q3[4];

    /* renamed from: d, reason: collision with root package name */
    public int f140176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBar f140177e;

    public a0(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        this.f140177e = recyclerThumbSeekBar;
        this.f140176d = 0;
        new LinkedBlockingDeque();
        int i16 = 0;
        while (true) {
            q3[] q3VarArr = this.f140175c;
            if (i16 >= q3VarArr.length) {
                this.f140176d = 0;
                return;
            }
            q3VarArr[i16] = new q3("RecyclerThumbSeekBar_SimpleImageLoader_" + i16);
            i16++;
        }
    }
}
