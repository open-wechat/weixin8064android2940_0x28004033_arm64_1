package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Vector;

/* loaded from: classes13.dex */
public class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public String[] f181171d;

    /* renamed from: e, reason: collision with root package name */
    public String f181172e;

    /* renamed from: f, reason: collision with root package name */
    public String f181173f;

    /* renamed from: g, reason: collision with root package name */
    public int f181174g;

    /* renamed from: h, reason: collision with root package name */
    public int f181175h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i4 f181176i;

    public f4(i4 i4Var, x3 x3Var) {
        this.f181176i = i4Var;
    }

    public final Bitmap a(String str) {
        if (str == null) {
            return null;
        }
        if (this.f181175h <= 0 || this.f181174g <= 0) {
            Vector vector = yy0.w0.f440505a;
            return yy0.v0.b(str);
        }
        this.f181176i.getClass();
        String str2 = str + "_" + this.f181174g + "_" + this.f181175h;
        int i16 = this.f181174g;
        int i17 = this.f181175h;
        Vector vector2 = yy0.w0.f440505a;
        Bitmap bitmapC = yy0.v0.c(str2, i16, i17);
        if (bitmapC != null) {
            return bitmapC;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        Bitmap bitmapO = (90 == iA || 270 == iA) ? com.tencent.mm.sdk.platformtools.x.O(str, this.f181174g, this.f181175h, true) : com.tencent.mm.sdk.platformtools.x.O(str, this.f181175h, this.f181174g, true);
        if (bitmapO == null) {
            return bitmapO;
        }
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, iA);
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 100, Bitmap.CompressFormat.PNG, str2, false);
            return bitmapS0;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImageEngine", e16, "", new Object[0]);
            return bitmapS0;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapD = null;
        if (this.f181176i.f181251a) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageEngine", "on load image jog, isQuit, return", null);
            return;
        }
        synchronized (this.f181176i.f181252b) {
            if (this.f181176i.f181255e.get(this.f181173f) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageEngine", "check before decode, no match wait to render view, renderKey is %s, return", this.f181173f);
                return;
            }
            if (this.f181171d != null) {
                int i16 = 0;
                while (true) {
                    String[] strArr = this.f181171d;
                    if (i16 >= strArr.length) {
                        break;
                    }
                    if (i16 == 0) {
                        bitmapD = a(strArr[0]);
                        if (bitmapD != null) {
                            this.f181176i.f181257g.put(this.f181173f, bitmapD);
                            break;
                        }
                        i16++;
                    } else {
                        String strC = i4.c(strArr[i16], this.f181172e, this.f181174g, this.f181175h);
                        Bitmap bitmapA = (Bitmap) this.f181176i.f181257g.get(strC);
                        if (bitmapA == null) {
                            bitmapA = a(this.f181171d[i16]);
                        }
                        if (bitmapA != null) {
                            this.f181176i.f181257g.put(strC, bitmapA);
                            bitmapD = bitmapA;
                            break;
                        } else {
                            bitmapD = bitmapA;
                            i16++;
                        }
                    }
                }
            }
            if (bitmapD == null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f181172e) && (bitmapD = yy0.w0.d(this.f181176i.d(this.f181173f, this.f181172e, this.f181174g, this.f181175h))) != null) {
                this.f181176i.f181257g.put(this.f181173f, bitmapD);
            }
            if (bitmapD != null) {
                synchronized (this.f181176i.f181252b) {
                    ImageView imageView = (ImageView) this.f181176i.f181255e.get(this.f181173f);
                    if (imageView != null) {
                        this.f181176i.f181256f.remove(imageView);
                        e4 e4Var = this.f181176i.f181259i;
                        LinkedList linkedList = e4Var.f181146b;
                        h4 h4Var = (h4) (linkedList.isEmpty() ? e4Var.a() : linkedList.removeFirst());
                        h4Var.f181218d = imageView;
                        h4Var.f181219e = bitmapD;
                        this.f181176i.f181254d.post(h4Var);
                    }
                    this.f181176i.f181255e.remove(this.f181173f);
                }
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f181176i.f181260j.f181147c;
            q3Var.sendMessage(q3Var.obtainMessage(1, this));
        }
    }
}
