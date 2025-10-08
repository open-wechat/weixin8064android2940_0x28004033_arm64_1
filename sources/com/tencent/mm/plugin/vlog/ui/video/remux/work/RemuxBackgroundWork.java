package com.tencent.mm.plugin.vlog.ui.video.remux.work;

import android.content.Context;
import android.os.Parcel;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import sc4.e;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/video/remux/work/RemuxBackgroundWork;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RemuxBackgroundWork extends CoroutineWorker {

    /* renamed from: o */
    public final String f166050o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemuxBackgroundWork(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        o.g(context, "context");
        o.g(workerParameters, "workerParameters");
        this.f166050o = "MicroMsg.RemuxBackgroundWork";
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l i(com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork r2, java.lang.String r3) {
        /*
            if (r3 == 0) goto Le
            r2.getClass()
            int r0 = r3.length()
            if (r0 != 0) goto Lc
            goto Le
        Lc:
            r0 = 0
            goto Lf
        Le:
            r0 = 1
        Lf:
            java.lang.String r2 = r2.f166050o
            r1 = 0
            if (r0 == 0) goto L21
            java.lang.String r3 = "before start work, workTagId is 0"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r1)
            oh5.l r2 = new oh5.l
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.<init>(r3, r1)
            goto L42
        L21:
            rc4.e r0 = rc4.e.f344350a
            gl.p0 r0 = r0.d(r3)
            if (r0 != 0) goto L3b
            java.lang.String r0 = "no find work in db >> "
            java.lang.String r3 = r0.concat(r3)
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r1)
            oh5.l r2 = new oh5.l
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.<init>(r3, r1)
            goto L42
        L3b:
            oh5.l r2 = new oh5.l
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.<init>(r3, r0)
        L42:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork.i(com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork, java.lang.String):oh5.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void j(com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork r40, int r41, int r42, java.lang.String r43, gl.p0 r44) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork.j(com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork, int, int, java.lang.String, gl.p0):void");
    }

    public static final VideoTransPara k(RemuxBackgroundWork remuxBackgroundWork, byte[] bArr) {
        m2.j(remuxBackgroundWork.f166050o, "getVideoParamFromByte", null);
        Parcel parcelObtain = Parcel.obtain();
        o.f(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        VideoTransPara videoTransParaCreateFromParcel = VideoTransPara.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        o.d(videoTransParaCreateFromParcel);
        return videoTransParaCreateFromParcel;
    }

    @Override // androidx.work.CoroutineWorker
    public Object h(Continuation continuation) {
        return l.g(p1.f293216c, new e(this, null), continuation);
    }
}
