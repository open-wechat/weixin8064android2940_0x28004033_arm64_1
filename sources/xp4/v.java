package xp4;

import android.graphics.Bitmap;
import java.io.InputStream;

/* loaded from: classes14.dex */
public final class v implements xu0.a {

    /* renamed from: a */
    public long f426157a;

    /* renamed from: b */
    public long f426158b;

    /* renamed from: c */
    public String f426159c;

    /* renamed from: e */
    public final int f426161e;

    /* renamed from: d */
    public int f426160d = -1;

    /* renamed from: f */
    public String f426162f = "";

    public v(int i16) {
        this.f426161e = i16;
        String.valueOf(hashCode());
    }

    public void a(Bitmap bitmap) {
        this.f426158b = System.currentTimeMillis();
        x xVar = x.f426171a;
        int i16 = this.f426161e;
        if (i16 == 1) {
            com.tencent.mm.pluginsdk.model.g0.a(com.tencent.mm.pluginsdk.model.g0.f179011a, 6, this.f426162f, 0L, 4, null);
        }
        if (this.f426160d == 2 && xVar.a(i16)) {
            if (bitmap != null) {
                bitmap.isRecycled();
            }
            boolean z16 = (bitmap == null || bitmap.isRecycled()) ? false : true;
            w.f426165a.b(this.f426159c, z16);
            String str = this.f426159c;
            long j16 = this.f426158b - this.f426157a;
            if (j16 >= 0) {
                int iC = xVar.c(str);
                if (iC == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 50L, j16);
                } else if (iC == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 21L, j16);
                } else if (iC == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 46L, j16);
                }
            }
            if (!xVar.d(this.f426159c) || z16) {
                return;
            }
            String str2 = this.f426162f;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            if (i16 == 1 || i16 == 2 || i16 == 3) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17492, str2, 2, 2, Integer.valueOf(i16));
            }
        }
    }

    public void b(String str, yu0.b bVar) {
        this.f426159c = bVar != null ? bVar.f439716e : null;
        this.f426160d = bVar != null ? bVar.f439713b : -1;
        this.f426157a = System.currentTimeMillis();
        x xVar = x.f426171a;
        boolean z16 = false;
        int i16 = this.f426161e;
        if (i16 == 1) {
            System.currentTimeMillis();
            com.tencent.mm.pluginsdk.model.g0.c(com.tencent.mm.pluginsdk.model.g0.f179011a, 6, str, 0L, 4, null);
        }
        if (this.f426160d == 2 && xVar.a(i16)) {
            z16 = true;
        }
        if (z16) {
            int iC = xVar.c(this.f426159c);
            if (iC == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 47L, 1L);
            } else if (iC == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 11L, 1L);
            } else {
                if (iC != 2) {
                    return;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 43L, 1L);
            }
        }
    }

    public void c(InputStream inputStream) {
        System.currentTimeMillis();
        if (x.f426171a.b(this.f426161e)) {
            System.currentTimeMillis();
            com.tencent.mm.pluginsdk.model.g0.a(com.tencent.mm.pluginsdk.model.g0.f179011a, 5, this.f426162f, 0L, 4, null);
        }
    }

    public void d(String str) {
        this.f426162f = str;
        System.currentTimeMillis();
        if (x.f426171a.b(this.f426161e)) {
            System.currentTimeMillis();
            com.tencent.mm.pluginsdk.model.g0.c(com.tencent.mm.pluginsdk.model.g0.f179011a, 5, str, 0L, 4, null);
        }
    }
}
