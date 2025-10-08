package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public abstract class iw implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    ArrayList<a> f31367a = null;

    public interface a {
        void a();

        void a(iw iwVar);

        void b();

        void b(iw iwVar);
    }

    private ArrayList<a> i() {
        return this.f31367a;
    }

    private void j() {
        ArrayList<a> arrayList = this.f31367a;
        if (arrayList != null) {
            arrayList.clear();
            this.f31367a = null;
        }
    }

    public void a() {
    }

    public abstract void a(long j16);

    public abstract void a(Interpolator interpolator);

    public abstract iw b(long j16);

    public void b() {
    }

    public void c() {
    }

    public abstract long d();

    public abstract long e();

    public abstract boolean f();

    public boolean g() {
        return f();
    }

    @Override // 
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public iw clone() {
        try {
            iw iwVar = (iw) super.clone();
            ArrayList<a> arrayList = this.f31367a;
            if (arrayList != null) {
                iwVar.f31367a = new ArrayList<>();
                int size = arrayList.size();
                for (int i16 = 0; i16 < size; i16++) {
                    iwVar.f31367a.add(arrayList.get(i16));
                }
            }
            return iwVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final void a(a aVar) {
        if (this.f31367a == null) {
            this.f31367a = new ArrayList<>();
        }
        this.f31367a.add(aVar);
    }

    public final void b(a aVar) {
        ArrayList<a> arrayList = this.f31367a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(aVar);
        if (this.f31367a.size() == 0) {
            this.f31367a = null;
        }
    }
}
