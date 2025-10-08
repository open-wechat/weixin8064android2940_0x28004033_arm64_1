package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.Map;
import kotlin.Metadata;
import x52.nl;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aB\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0019\u0010\u001bJ\u0016\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveGiftSendBtn;", "Landroid/widget/RelativeLayout;", "", "", "", "getReportSdkViewInfo", "Ljava/lang/Runnable;", "m", "Ljava/lang/Runnable;", "getSingleClickPagTask", "()Ljava/lang/Runnable;", "singleClickPagTask", "n", "Ljava/lang/String;", "getMCurGiftId", "()Ljava/lang/String;", "setMCurGiftId", "(Ljava/lang/String;)V", "mCurGiftId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveGiftSendBtn extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f109585d;

    /* renamed from: e, reason: collision with root package name */
    public final long f109586e;

    /* renamed from: f, reason: collision with root package name */
    public final View f109587f;

    /* renamed from: g, reason: collision with root package name */
    public final MMPAGView f109588g;

    /* renamed from: h, reason: collision with root package name */
    public final String f109589h;

    /* renamed from: i, reason: collision with root package name */
    public final String f109590i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Runnable singleClickPagTask;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String mCurGiftId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGiftSendBtn(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109585d = "FinderLiveGiftSendBtn";
        this.f109586e = 500L;
        this.f109589h = "assets://finder_live_gift_continue_click_short.pag";
        this.f109590i = "assets://finder_live_gift_single_click_short.pag";
        View.inflate(context, R.layout.as7, this);
        View viewFindViewById = findViewById(R.id.eyb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109587f = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.ey_);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        ((MMPAGView) viewFindViewById2).o(nl.f420402a.a(s65.x5.R1));
        kotlin.jvm.internal.o.f(viewFindViewById2, "apply(...)");
        this.f109588g = (MMPAGView) viewFindViewById2;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById, "finder_live_room_gift_again");
        this.singleClickPagTask = new g7(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getReportSdkViewInfo() {
        return ph5.c1.k(new oh5.l("live_gift_id", this.mCurGiftId));
    }

    public final void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109585d, "resetSendAgainPagPath " + str, null);
        MMPAGView mMPAGView = this.f109588g;
        if (kotlin.jvm.internal.o.b(mMPAGView.getPath(), str)) {
            return;
        }
        mMPAGView.setPath(str);
    }

    public final void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109585d, "showContinueClickSendAgaim longClick:" + z16, null);
        MMPAGView mMPAGView = this.f109588g;
        String path = mMPAGView.getPath();
        String str = this.f109589h;
        if (!kotlin.jvm.internal.o.b(path, str)) {
            if (mMPAGView.f()) {
                mMPAGView.n();
            }
            b(str);
            mMPAGView.setRepeatCount(1);
        }
        mMPAGView.setProgress(0.0d);
        mMPAGView.g();
        if (z16) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_gift_send_again", this.f109587f, getReportSdkViewInfo(), 25561);
        }
    }

    public final void d() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109585d, "showSingleClickSendAgian", null);
        MMPAGView mMPAGView = this.f109588g;
        String path = mMPAGView.getPath();
        String str = this.f109590i;
        if (!kotlin.jvm.internal.o.b(path, str)) {
            if (mMPAGView.f()) {
                mMPAGView.n();
            }
            b(str);
            mMPAGView.setRepeatCount(-1);
            mMPAGView.setProgress(0.0d);
        }
        if (mMPAGView.f()) {
            return;
        }
        mMPAGView.g();
    }

    public final String getMCurGiftId() {
        return this.mCurGiftId;
    }

    public final Runnable getSingleClickPagTask() {
        return this.singleClickPagTask;
    }

    public final void setMCurGiftId(String str) {
        this.mCurGiftId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveGiftSendBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
