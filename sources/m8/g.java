package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class g implements h {

    /* renamed from: a, reason: collision with root package name */
    public final List f303138a;

    /* renamed from: b, reason: collision with root package name */
    public final g8.o[] f303139b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f303140c;

    /* renamed from: d, reason: collision with root package name */
    public int f303141d;

    /* renamed from: e, reason: collision with root package name */
    public int f303142e;

    /* renamed from: f, reason: collision with root package name */
    public long f303143f;

    public g(List list) {
        this.f303138a = list;
        this.f303139b = new g8.o[list.size()];
    }

    @Override // m8.h
    public void a(j9.p pVar) {
        boolean z16;
        boolean z17;
        if (this.f303140c) {
            if (this.f303141d == 2) {
                if (pVar.f278623c - pVar.f278622b == 0) {
                    z17 = false;
                } else {
                    if (pVar.m() != 32) {
                        this.f303140c = false;
                    }
                    this.f303141d--;
                    z17 = this.f303140c;
                }
                if (!z17) {
                    return;
                }
            }
            if (this.f303141d == 1) {
                if (pVar.f278623c - pVar.f278622b == 0) {
                    z16 = false;
                } else {
                    if (pVar.m() != 0) {
                        this.f303140c = false;
                    }
                    this.f303141d--;
                    z16 = this.f303140c;
                }
                if (!z16) {
                    return;
                }
            }
            int i16 = pVar.f278622b;
            int i17 = pVar.f278623c - i16;
            for (g8.o oVar : this.f303139b) {
                pVar.w(i16);
                oVar.d(pVar, i17);
            }
            this.f303142e += i17;
        }
    }

    @Override // m8.h
    public void b() {
        this.f303140c = false;
    }

    @Override // m8.h
    public void c() {
        if (this.f303140c) {
            for (g8.o oVar : this.f303139b) {
                oVar.c(this.f303143f, 1, this.f303142e, 0, null);
            }
            this.f303140c = false;
        }
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        if (z16) {
            this.f303140c = true;
            this.f303143f = j16;
            this.f303142e = 0;
            this.f303141d = 2;
        }
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        int i16 = 0;
        while (true) {
            g8.o[] oVarArr = this.f303139b;
            if (i16 >= oVarArr.length) {
                return;
            }
            d0 d0Var = (d0) this.f303138a.get(i16);
            g0Var.a();
            g0Var.b();
            g8.o oVarK = gVar.k(g0Var.f303147d, 3);
            g0Var.b();
            oVarK.a(Format.d(g0Var.f303148e, MimeTypes.APPLICATION_DVBSUBS, null, -1, Collections.singletonList(d0Var.f303121b), d0Var.f303120a, null));
            oVarArr[i16] = oVarK;
            i16++;
        }
    }
}
