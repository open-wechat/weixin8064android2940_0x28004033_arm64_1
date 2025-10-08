package ck1;

import android.util.LruCache;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import tw4.o4;
import vj.s6;
import wq4.zi;

/* loaded from: classes7.dex */
public class g1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24473d;

    public g1(i1 i1Var) {
        this.f24473d = i1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        boolean z16;
        String str;
        s6 s6Var = (s6) bv4.n0.c(s6.class);
        i1 i1Var = this.f24473d;
        String str2 = i1Var.f24482d.f24487b;
        LruCache lruCache = ((nt0.h0) s6Var).f314241d;
        fu0.c cVar = (fu0.c) lruCache.get(str2);
        if (cVar == null) {
            cVar = new fu0.c();
            lruCache.put(str2, cVar);
        }
        cVar.a(str2);
        s6 s6Var2 = (s6) bv4.n0.c(s6.class);
        j1 j1Var = i1Var.f24482d;
        String str3 = j1Var.f24487b;
        ((nt0.h0) s6Var2).getClass();
        try {
            z16 = x2.Ia().x0(str3).field_hide_colleage_invite;
        } catch (Throwable unused) {
            z16 = true;
        }
        if (!z16) {
            s6 s6Var3 = (s6) bv4.n0.c(s6.class);
            String str4 = j1Var.f24487b;
            ((nt0.h0) s6Var3).getClass();
            try {
                bu0.m mVarX0 = x2.Ia().x0(str4);
                zi ziVar = new zi();
                ziVar.parseFrom(mVarX0.field_raw_attrs);
                str = ziVar.f416031f;
            } catch (Throwable unused2) {
                str = "";
            }
            if (x8.K0(str)) {
                g4Var.b(2, R.string.anz, R.raw.ofm_add_icon);
            } else {
                g4Var.g(2, str, R.raw.ofm_add_icon);
            }
        }
        g4Var.b(3, R.string.c1_, R.raw.actionbar_goto_disabled_biz_icon);
        g4Var.b(4, R.string.f45791cm, R.raw.actionbar_setting_white_icon);
    }
}
