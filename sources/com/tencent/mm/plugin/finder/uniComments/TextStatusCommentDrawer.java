package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawer;
import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010f\u001a\u00020e\u0012\b\u0010h\u001a\u0004\u0018\u00010g\u00a2\u0006\u0004\bi\u0010jB#\b\u0016\u0012\u0006\u0010f\u001a\u00020e\u0012\b\u0010h\u001a\u0004\u0018\u00010g\u0012\u0006\u0010k\u001a\u00020\u0012\u00a2\u0006\u0004\bi\u0010lR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010!\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010.\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"\"\u0004\b/\u0010$R\"\u00103\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\"\u00107\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u0010 \u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\"\u0010:\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010 \u001a\u0004\b8\u0010\"\"\u0004\b9\u0010$R\"\u0010=\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010I\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010 \u001a\u0004\bG\u0010\"\"\u0004\bH\u0010$R$\u0010Q\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010U\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bR\u0010 \u001a\u0004\bS\u0010\"\"\u0004\bT\u0010$R\"\u0010Y\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bV\u0010\u0014\u001a\u0004\bW\u0010\u0016\"\u0004\bX\u0010\u0018R\"\u0010[\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bZ\u0010 \u001a\u0004\b[\u0010\"\"\u0004\b\\\u0010$R*\u0010d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010c\u00a8\u0006m"}, d2 = {"Lcom/tencent/mm/plugin/finder/uniComments/TextStatusCommentDrawer;", "Lcom/tencent/mm/view/drawer/TextStatusRecyclerViewDrawer;", "Lem2/a;", "z", "Lem2/a;", "getFeedObj", "()Lem2/a;", "setFeedObj", "(Lem2/a;)V", "feedObj", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "getRefCommentId", "()J", "setRefCommentId", "(J)V", "refCommentId", "", "B", "I", "getScene", "()I", "setScene", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "C", "getSceneForReply", "setSceneForReply", "sceneForReply", "", "D", "Z", "isSelfProfile", "()Z", "setSelfProfile", "(Z)V", "Lcom/tencent/mm/plugin/finder/uniComments/c;", ExifInterface.LONGITUDE_EAST, "Lcom/tencent/mm/plugin/finder/uniComments/c;", "getOnCloseDrawerCallback", "()Lcom/tencent/mm/plugin/finder/uniComments/c;", "setOnCloseDrawerCallback", "(Lcom/tencent/mm/plugin/finder/uniComments/c;)V", "onCloseDrawerCallback", "F", "isSingleMode", "setSingleMode", "G", "getUseCache", "setUseCache", "useCache", "H", "getShowFooter", "setShowFooter", "showFooter", "getCloseComment", "setCloseComment", "closeComment", "getOldVersion", "setOldVersion", "oldVersion", "Lfm2/a;", "K", "Lfm2/a;", "getReplyCommentObj", "()Lfm2/a;", "setReplyCommentObj", "(Lfm2/a;)V", "replyCommentObj", "L", "getBlinkRefComment", "setBlinkRefComment", "blinkRefComment", "Lcom/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter;", "M", "Lcom/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter;", "getFooter", "()Lcom/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter;", "setFooter", "(Lcom/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter;)V", "footer", "N", "getBanSwitch", "setBanSwitch", "banSwitch", "P", "getReason", "setReason", TPReportKeys.PlayerStep.PLAYER_REASON, "Q", "isOnlyShowDesc", "setOnlyShowDesc", "Lkotlin/Function0;", "R", "Ldi5/a;", "getInterceptClose", "()Ldi5/a;", "setInterceptClose", "(Ldi5/a;)V", "interceptClose", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class TextStatusCommentDrawer extends TextStatusRecyclerViewDrawer {
    public static final /* synthetic */ int S = 0;

    /* renamed from: A */
    public long refCommentId;

    /* renamed from: B, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: C, reason: from kotlin metadata */
    public int sceneForReply;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isSelfProfile;

    /* renamed from: E */
    public c onCloseDrawerCallback;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isSingleMode;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean useCache;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean showFooter;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean closeComment;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean oldVersion;

    /* renamed from: K, reason: from kotlin metadata */
    public fm2.a replyCommentObj;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean blinkRefComment;

    /* renamed from: M, reason: from kotlin metadata */
    public TextStatusCommentFooter footer;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean banSwitch;

    /* renamed from: P, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean isOnlyShowDesc;

    /* renamed from: R, reason: from kotlin metadata */
    public di5.a interceptClose;

    /* renamed from: y */
    public final Rect f122338y;

    /* renamed from: z, reason: from kotlin metadata */
    public em2.a feedObj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusCommentDrawer(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f122338y = new Rect();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.sceneForReply = a20.f118939a.W0();
        this.showFooter = true;
        this.oldVersion = true;
    }

    @Override // com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawer, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        boolean z16 = this.isSingleMode;
        Rect rect = this.f122338y;
        if (z16) {
            View viewFindViewById = getFooterLayout().findViewById(R.id.c6x);
            rect.setEmpty();
            viewFindViewById.getGlobalVisibleRect(rect);
            if (rect.top > event.getY()) {
                if (event.getAction() == 2 || event.getAction() == 1 || event.getAction() == 3) {
                    h();
                } else if (event.getAction() == 0) {
                    super.dispatchTouchEvent(event);
                    return true;
                }
            }
        } else {
            View viewFindViewById2 = getHeaderLayout().findViewById(R.id.ear);
            rect.setEmpty();
            viewFindViewById2.getGlobalVisibleRect(rect);
            event.getActionMasked();
            event.getY();
            int i16 = rect.top;
            int i17 = rect.bottom;
            if (event.getY() < rect.top || event.getY() > rect.bottom) {
                viewFindViewById2.setPressed(false);
            } else if (event.getActionMasked() != 2) {
                return viewFindViewById2.dispatchTouchEvent(event);
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(event);
        if (this.isIntercept && event.getAction() == 0) {
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) context).hideVKB();
        }
        return zDispatchTouchEvent;
    }

    public final boolean getBanSwitch() {
        return this.banSwitch;
    }

    public final boolean getBlinkRefComment() {
        return this.blinkRefComment;
    }

    public final boolean getCloseComment() {
        return this.closeComment;
    }

    public final em2.a getFeedObj() {
        return this.feedObj;
    }

    public final TextStatusCommentFooter getFooter() {
        return this.footer;
    }

    public final di5.a getInterceptClose() {
        return this.interceptClose;
    }

    public final boolean getOldVersion() {
        return this.oldVersion;
    }

    public final c getOnCloseDrawerCallback() {
        return this.onCloseDrawerCallback;
    }

    /* renamed from: getReason, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String;
    }

    public final long getRefCommentId() {
        return this.refCommentId;
    }

    public final fm2.a getReplyCommentObj() {
        return this.replyCommentObj;
    }

    /* renamed from: getScene, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
    }

    public final int getSceneForReply() {
        return this.sceneForReply;
    }

    public final boolean getShowFooter() {
        return this.showFooter;
    }

    public final boolean getUseCache() {
        return this.useCache;
    }

    public final void h() {
        if (getVisibility() == 0) {
            boolean z16 = this.isSingleMode;
            TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = this.f200210h;
            if (z16) {
                textStatusRecyclerViewDrawerSquares.b(false);
            } else {
                textStatusRecyclerViewDrawerSquares.b(true);
            }
            View viewFindViewById = getHeaderLayout().findViewById(R.id.ear);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentDrawer", "closeDrawer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentDrawer", "closeDrawer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void k(boolean z16) {
        if (this.isSelfProfile) {
            this.sceneForReply = this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawer", "refreshSceneForReply isSelfProfile " + this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String, null);
        } else {
            this.sceneForReply = a20.f118939a.W0();
        }
        TextStatusCommentFooter textStatusCommentFooter = this.footer;
        if (textStatusCommentFooter != null) {
            textStatusCommentFooter.setScene(this.sceneForReply);
        }
        TextStatusCommentFooter textStatusCommentFooter2 = this.footer;
        if (textStatusCommentFooter2 != null) {
            textStatusCommentFooter2.k(z16);
        }
    }

    public final void setBanSwitch(boolean z16) {
        this.banSwitch = z16;
    }

    public final void setBlinkRefComment(boolean z16) {
        this.blinkRefComment = z16;
    }

    public final void setCloseComment(boolean z16) {
        this.closeComment = z16;
    }

    public final void setFeedObj(em2.a aVar) {
        this.feedObj = aVar;
    }

    public final void setFooter(TextStatusCommentFooter textStatusCommentFooter) {
        this.footer = textStatusCommentFooter;
    }

    public final void setInterceptClose(di5.a aVar) {
        this.interceptClose = aVar;
    }

    public final void setOldVersion(boolean z16) {
        this.oldVersion = z16;
    }

    public final void setOnCloseDrawerCallback(c cVar) {
        this.onCloseDrawerCallback = cVar;
    }

    public final void setOnlyShowDesc(boolean z16) {
        this.isOnlyShowDesc = z16;
    }

    public final void setReason(int i16) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String = i16;
    }

    public final void setRefCommentId(long j16) {
        this.refCommentId = j16;
    }

    public final void setReplyCommentObj(fm2.a aVar) {
        this.replyCommentObj = aVar;
    }

    public final void setScene(int i16) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = i16;
    }

    public final void setSceneForReply(int i16) {
        this.sceneForReply = i16;
    }

    public final void setSelfProfile(boolean z16) {
        this.isSelfProfile = z16;
    }

    public final void setShowFooter(boolean z16) {
        this.showFooter = z16;
    }

    public final void setSingleMode(boolean z16) {
        this.isSingleMode = z16;
    }

    public final void setUseCache(boolean z16) {
        this.useCache = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusCommentDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f122338y = new Rect();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.sceneForReply = a20.f118939a.W0();
        this.showFooter = true;
        this.oldVersion = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusCommentDrawer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f122338y = new Rect();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.sceneForReply = a20.f118939a.W0();
        this.showFooter = true;
        this.oldVersion = true;
    }
}
