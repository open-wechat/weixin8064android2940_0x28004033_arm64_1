package qb2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.live.plugin.tn;
import java.util.List;
import wq4.uh1;

/* loaded from: classes3.dex */
public interface dd {
    static /* synthetic */ void a(dd ddVar, long j16, long j17, int i16, long j18, int i17, i62.f fVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAnchorStatusWithOpFlag");
        }
        ((e4) ddVar).k0(j16, j17, i16, j18, (i18 & 16) != 0 ? 0 : i17, (i18 & 32) != 0 ? null : fVar);
    }

    static /* synthetic */ void b(dd ddVar, long j16, long j17, int i16, int i17, boolean z16, i62.f fVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAnchorStatus");
        }
        ((e4) ddVar).j0(j16, j17, i16, (i18 & 8) != 0 ? 0 : i17, (i18 & 16) != 0 ? false : z16, (i18 & 32) != 0 ? null : fVar);
    }

    static /* synthetic */ void c(dd ddVar, Context context, long j16, long j17, String str, int i16, int i17, g gVar, String str2, int i18, com.tencent.mm.protobuf.g gVar2, List list, String str3, String str4, String str5, byte[] bArr, tn tnVar, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPostGift");
        }
        ((e4) ddVar).F(context, j16, j17, str, i16, i17, gVar, str2, (i19 & 256) != 0 ? 0 : i18, (i19 & 512) != 0 ? null : gVar2, list, (i19 & 2048) != 0 ? null : str3, (i19 & 4096) != 0 ? null : str4, (i19 & 8192) != 0 ? null : str5, (i19 & 16384) != 0 ? null : bArr, (i19 & 32768) != 0 ? null : tnVar);
    }

    static /* synthetic */ void d(dd ddVar, int i16, di5.s sVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doCloseLive");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        ((e4) ddVar).t(i16, sVar);
    }

    static /* synthetic */ void e(dd ddVar, Context context, Intent intent, Integer num, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoWebViewWithoutMiniWindow");
        }
        if ((i16 & 4) != 0) {
            num = null;
        }
        ((e4) ddVar).U(context, intent, num);
    }

    static /* synthetic */ void f(dd ddVar, long j16, long j17, String str, int i16, di5.p pVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doGetGiftList");
        }
        ((e4) ddVar).z(j16, j17, str, i16, (i17 & 16) != 0 ? null : pVar);
    }

    static /* synthetic */ void g(dd ddVar, String str, int i16, com.tencent.mm.protobuf.g gVar, boolean z16, long j16, uh1 uh1Var, di5.p pVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doGetFinderLiveContact");
        }
        ((e4) ddVar).y(str, i16, gVar, (i17 & 8) != 0 ? false : z16, (i17 & 16) != 0 ? 500L : j16, (i17 & 32) != 0 ? null : uh1Var, pVar);
    }

    static /* synthetic */ af4.k h(dd ddVar, FragmentActivity fragmentActivity, int i16, int i17, di5.l lVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showRechargeFoodsDialog");
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        return ((e4) ddVar).n0(fragmentActivity, i16, i17, lVar);
    }

    static /* synthetic */ void i(dd ddVar, Activity activity, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: chooseVisitorRoleImpl");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        ((e4) ddVar).q(activity, z16);
    }
}
