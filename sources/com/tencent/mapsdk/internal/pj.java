package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public class pj extends pk implements it {
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = 2;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public int N;
    protected float S = 1.0f;
    protected float T = 1.0f;
    protected float U = 1.0f;
    protected float V = 0.0f;
    protected float W = 0.0f;
    protected float X = 0.0f;

    /* renamed from: a, reason: collision with root package name */
    private a f32065a;

    /* renamed from: b, reason: collision with root package name */
    private b f32066b;

    public interface a {
        boolean b();

        String c();

        Bitmap d();
    }

    public interface b {
        void a();
    }

    public final synchronized void a(a aVar) {
        this.f32065a = aVar;
    }

    public void b(int i16) {
        this.N = i16;
        this.S = 1.0f;
        this.T = 1.0f;
        this.U = 1.0f;
        this.V = 0.0f;
        this.W = 0.0f;
    }

    private int a() {
        return this.N;
    }

    @Override // com.tencent.mapsdk.internal.it
    public final void a(int i16, Object obj) {
        if (i16 == 1) {
            this.S = ((Number) obj).floatValue();
            return;
        }
        if (i16 == 2) {
            fu fuVar = (fu) obj;
            this.T = (float) fuVar.f30905a;
            this.U = (float) fuVar.f30906b;
        } else if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            this.X = ((Number) obj).floatValue();
        } else {
            fu fuVar2 = (fu) obj;
            this.V = (float) fuVar2.f30905a;
            this.W = (float) fuVar2.f30906b;
        }
    }
}
