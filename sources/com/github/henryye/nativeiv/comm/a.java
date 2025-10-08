package com.github.henryye.nativeiv.comm;

import android.graphics.Bitmap;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import v7.b;
import v7.c;

/* loaded from: classes8.dex */
public class a implements b {

    /* renamed from: a */
    public final NativeImageJni f25702a;

    /* renamed from: b */
    public final HashMap f25703b = new HashMap();

    public a() {
        NativeImageJni nativeImageJni = new NativeImageJni();
        this.f25702a = nativeImageJni;
        nativeImageJni.c();
    }

    @Override // v7.b
    public boolean a(InputStream inputStream, Bitmap.Config config, c cVar) {
        return cVar == c.PNG || cVar == c.JPG;
    }

    @Override // v7.b
    public IBitmap b() {
        return new NativeImage(this.f25702a, this);
    }

    @Override // v7.b
    public void destroy() {
        this.f25702a.b();
        LinkedList linkedList = new LinkedList();
        synchronized (this) {
            Iterator it = this.f25703b.values().iterator();
            while (it.hasNext()) {
                linkedList.push((NativeImage) it.next());
            }
            this.f25703b.clear();
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            ((NativeImage) it5.next()).recycle();
        }
        linkedList.clear();
    }
}
