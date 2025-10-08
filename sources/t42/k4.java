package t42;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes2.dex */
public class k4 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361047v = "Finder.FeedJumperLiveNoticeObserver";

    /* renamed from: w, reason: collision with root package name */
    public IListener f361048w;

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? hj2.a.f262118h : hj2.a.f262125r;
    }

    @Override // b52.h
    public String j() {
        return this.f361047v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r18, final c75.s0 r19, android.view.View r20, final y42.l0 r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.k4.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void w(View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.w(jumpView, infoEx);
        IListener iListener = this.f361048w;
        if (iListener != null) {
            iListener.dead();
        }
    }
}
