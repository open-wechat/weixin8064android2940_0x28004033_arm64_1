package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class t2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f189350a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f189351b;

    /* renamed from: c, reason: collision with root package name */
    public int f189352c;

    /* renamed from: d, reason: collision with root package name */
    public int f189353d;

    /* renamed from: e, reason: collision with root package name */
    public float f189354e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f189355f;

    public t2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f189350a = context;
        this.f189351b = new SparseArray();
        this.f189352c = -1;
        this.f189353d = -1;
        this.f189355f = true;
    }

    public static final Object a(t2 t2Var, di5.l func) {
        kotlin.jvm.internal.o.g(func, "func");
        if (t2Var != null) {
            h3 h3Var = (h3) t2Var.f189351b.get(t2Var.f189352c);
            if (h3Var != null) {
                return func.invoke(h3Var);
            }
        }
        return null;
    }

    public static final void b(t2 t2Var, di5.p func, Object obj) {
        kotlin.jvm.internal.o.g(func, "func");
        if (t2Var != null) {
            h3 h3Var = (h3) t2Var.f189351b.get(t2Var.f189352c);
            if (h3Var != null) {
                func.invoke(h3Var, obj);
            }
        }
    }

    public static final void c(t2 t2Var, di5.q func, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(func, "func");
        if (t2Var != null) {
            h3 h3Var = (h3) t2Var.f189351b.get(t2Var.f189352c);
            if (h3Var != null) {
                func.invoke(h3Var, obj, obj2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(di5.l reportFunc) {
        ph5.p0 p0Var;
        kotlin.jvm.internal.o.g(reportFunc, "reportFunc");
        h3 h3Var = (h3) this.f189351b.get(this.f189352c);
        if (h3Var != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("pic_video_close");
            arrayList.add("pic_video_save");
            arrayList.add("pic_video_three_dot");
            arrayList.add("pic_video_forward");
            arrayList.add("pic_video_wall");
            u2 u2Var = h3Var.f188983e;
            p0Var = arrayList;
            if (u2Var != null) {
                if (u2Var.f189377c) {
                    arrayList.add("video_speed");
                    arrayList.add("video_play_btn");
                } else {
                    if (u2Var.f189379e) {
                        arrayList.add("pic_video_read_origin");
                    }
                    if (u2Var.f189378d) {
                        arrayList.add("pic_video_miniapp");
                    }
                }
                p0Var = arrayList;
                if (u2Var.f189382h) {
                    arrayList.add("pic_video_full_image");
                    p0Var = arrayList;
                }
            }
        } else {
            p0Var = ph5.p0.f327427d;
        }
        Iterator<E> it = p0Var.iterator();
        while (it.hasNext()) {
            reportFunc.invoke(it.next());
        }
    }

    public final void e(float f16, boolean z16) {
        if (this.f189353d < 0) {
            this.f189353d = this.f189352c;
            this.f189354e = f16;
        }
        if (Math.abs(f16 - this.f189354e) > 0.95d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", "updatePageScrollInfo: skip " + this.f189354e + ", " + f16, null);
            return;
        }
        float f17 = z16 ? 1.0f - f16 : f16;
        int i16 = this.f189353d;
        SparseArray sparseArray = this.f189351b;
        h3 h3Var = (h3) sparseArray.get(i16);
        if (h3Var != null) {
            h3Var.f188979a.f215216a.setAlpha(Math.max((2 * f17) - 1.0f, 0.0f));
        }
        if (z16) {
            h3 h3Var2 = (h3) sparseArray.get(this.f189353d + 1);
            if (h3Var2 != null) {
                h3Var2.f188979a.f215216a.setAlpha(Math.max(1.0f - (f17 * 2), 0.0f));
            }
        } else {
            h3 h3Var3 = (h3) sparseArray.get(this.f189353d - 1);
            if (h3Var3 != null) {
                h3Var3.f188979a.f215216a.setAlpha(Math.max(1.0f - (f17 * 2), 0.0f));
            }
        }
        this.f189354e = f16;
    }
}
