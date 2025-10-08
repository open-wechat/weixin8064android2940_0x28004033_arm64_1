package dz0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextPaint;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import wq4.a02;
import wq4.al2;
import wq4.f14;

/* loaded from: classes3.dex */
public interface pa extends bv4.m {
    static /* synthetic */ void Mf(pa paVar, Context context, f14 f14Var, j11.w0 w0Var, c75.s0 s0Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchJumpV1");
        }
        if ((i16 & 8) != 0) {
            s0Var = null;
        }
        ((d2) paVar).fa(context, f14Var, w0Var, s0Var);
    }

    static void O8(pa paVar, al2 contextObj, String finderUser, int i16, long j16, boolean z16, String str, a02 a02Var, Integer num, Integer num2, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: followAsync");
        }
        long j17 = (i17 & 8) != 0 ? 0L : j16;
        boolean z17 = (i17 & 16) != 0 ? false : z16;
        String participantFinderUsername = (i17 & 32) != 0 ? "" : str;
        a02 a02Var2 = (i17 & 64) != 0 ? null : a02Var;
        Integer num3 = (i17 & 128) != 0 ? 0 : num;
        Integer num4 = (i17 & 256) != 0 ? -1 : num2;
        com.tencent.mm.protobuf.g gVar3 = (i17 & 512) != 0 ? null : gVar;
        com.tencent.mm.protobuf.g gVar4 = (i17 & 1024) != 0 ? null : gVar2;
        ((d2) paVar).getClass();
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(finderUser, "finderUser");
        kotlin.jvm.internal.o.g(participantFinderUsername, "participantFinderUsername");
        sf2.x1.d(sf2.x1.f355650a, contextObj, finderUser, i16, j17, z17, participantFinderUsername, a02Var2, num3, num4 != null ? num4.intValue() : -1, gVar3, gVar4, 0, null, 6144, null);
    }

    static /* synthetic */ CharSequence Ub(pa paVar, Context context, TextPaint textPaint, CharSequence charSequence, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNickName");
        }
        if ((i17 & 8) != 0) {
            i16 = a20.f118939a.R0();
        }
        return ((d2) paVar).Ia(context, textPaint, charSequence, i16);
    }

    static void Y6(pa paVar, Context context, FinderJumpInfo info, j11.w0 w0Var, int i16, c75.s0 s0Var, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchJump");
        }
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        if ((i17 & 16) != 0) {
            s0Var = null;
        }
        ((d2) paVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        l0Var.f429623m = w0Var;
        if ((w0Var != null ? w0Var.R : null) == h21.e3.POPUP) {
            l0Var.f429624n = 1;
        }
        t2Var.f(context, l0Var, i16, s0Var);
    }

    static /* synthetic */ qp2.j c3(pa paVar, long j16, String str, int i16, int i17, String str2, boolean z16, com.tencent.mm.protobuf.g gVar, ld0 ld0Var, long j17, String str3, boolean z17, boolean z18, String str4, al2 al2Var, int i18, String str5, int i19, Object obj) {
        if (obj == null) {
            return ((d2) paVar).da(j16, str, i16, i17, str2, (i19 & 32) != 0 ? false : z16, (i19 & 64) != 0 ? null : gVar, (i19 & 128) != 0 ? null : ld0Var, (i19 & 256) != 0 ? 0L : j17, (i19 & 512) != 0 ? "" : str3, (i19 & 1024) != 0 ? true : z17, (i19 & 2048) != 0 ? false : z18, (i19 & 4096) != 0 ? "" : str4, al2Var, (i19 & 16384) != 0 ? 6 : i18, (i19 & 32768) != 0 ? "" : str5);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiGetFinderFeedComment");
    }

    static String m8(pa paVar, String str, String str2, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWxDisplayName");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        ((d2) paVar).getClass();
        return k12.b.f285577e.i3(str, str2, z16);
    }

    static void o5(pa paVar, MMActivity context, long j16, String str, int i16, int i17, String feedUsername, boolean z16, com.tencent.mm.protobuf.g gVar, ld0 ld0Var, long j17, String str2, boolean z17, boolean z18, String str3, al2 al2Var, boolean z19, int i18, di5.l lVar, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiGetFinderFeedComment");
        }
        boolean z26 = (i19 & 64) != 0 ? false : z16;
        com.tencent.mm.protobuf.g gVar2 = (i19 & 128) != 0 ? null : gVar;
        ld0 ld0Var2 = (i19 & 256) != 0 ? null : ld0Var;
        long j18 = (i19 & 512) != 0 ? 0L : j17;
        String username = (i19 & 1024) != 0 ? "" : str2;
        boolean z27 = (i19 & 2048) != 0 ? true : z17;
        boolean z28 = (i19 & 4096) != 0 ? false : z18;
        String encryptedObjectId = (i19 & 8192) != 0 ? "" : str3;
        boolean z29 = (32768 & i19) != 0 ? true : z19;
        int i26 = (i19 & 65536) != 0 ? 6 : i18;
        ((d2) paVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        new g32.w3(j16, str, i16, i17, feedUsername, z26, gVar2, ld0Var2, j18, username, z27, z28, encryptedObjectId, al2Var, i26, null, z29, null, null, "", null, null, 0, 0, null, null, 66486272, null).j().s(new r1(lVar)).m(context);
    }

    static /* synthetic */ String q4(pa paVar, String str, String str2, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDisplayName");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return ((d2) paVar).ma(str, str2, z16);
    }

    static void t5(pa paVar, Context context, Intent intent, long j16, String str, int i16, int i17, boolean z16, int i18, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initIntentParams");
        }
        long j17 = (i18 & 4) != 0 ? 0L : j16;
        String str2 = (i18 & 8) != 0 ? null : str;
        int i19 = (i18 & 16) != 0 ? 0 : i16;
        int i26 = (i18 & 32) != 0 ? 0 : i17;
        boolean z17 = (i18 & 64) != 0 ? false : z16;
        ((d2) paVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        fz.e(jz.f126821y1, context, intent, j17, str2, i19, i26, z17, 0, 128, null);
    }

    static void v3(pa paVar, int i16, di5.l callback, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiGetFinderPrepareUser");
        }
        if ((i17 & 2) != 0) {
            callback = oa.f217316d;
        }
        ((d2) paVar).getClass();
        kotlin.jvm.internal.o.g(callback, "callback");
        k12.b.f285577e.i0(i16).j();
    }

    static void vd(pa paVar, Context context, String finderUserName, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showUserInfoConfirmDialog");
        }
        if ((i16 & 16) != 0) {
            onDismissListener = null;
        }
        DialogInterface.OnDismissListener onDismissListener2 = onDismissListener;
        if ((i16 & 32) != 0) {
            z16 = false;
        }
        ((d2) paVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        FinderBottomCustomDialogHelper.INSTANCE.showUserInfoConfirmDialog(context, finderUserName, onClickListener, onClickListener2, onDismissListener2, z16);
    }
}
