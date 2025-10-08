package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.view.emoji.FinderEmojiPickView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u001c\b\u0016\u0012\u0006\u0010|\u001a\u00020{\u0012\b\u0010~\u001a\u0004\u0018\u00010}\u00a2\u0006\u0005\b\u007f\u0010\u0080\u0001B%\b\u0016\u0012\u0006\u0010|\u001a\u00020{\u0012\b\u0010~\u001a\u0004\u0018\u00010}\u0012\u0007\u0010\u0081\u0001\u001a\u00020\u0013\u00a2\u0006\u0005\b\u007f\u0010\u0082\u0001R.\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00101\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\"\u00105\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010)\u001a\u0004\b3\u0010+\"\u0004\b4\u0010-R\"\u00109\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u0010)\u001a\u0004\b7\u0010+\"\u0004\b8\u0010-R\"\u0010<\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b:\u0010+\"\u0004\b;\u0010-R$\u0010C\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010G\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bD\u0010)\u001a\u0004\bE\u0010+\"\u0004\bF\u0010-R\"\u0010K\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bH\u0010\r\u001a\u0004\bI\u0010\u000f\"\u0004\bJ\u0010\u0011R$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010W\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bT\u0010)\u001a\u0004\bU\u0010+\"\u0004\bV\u0010-R\"\u0010[\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010\u0015\u001a\u0004\bY\u0010\u0017\"\u0004\bZ\u0010\u0019R\"\u0010]\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010)\u001a\u0004\b]\u0010+\"\u0004\b^\u0010-R$\u0010f\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010j\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bg\u0010\u0015\u001a\u0004\bh\u0010\u0017\"\u0004\bi\u0010\u0019R$\u0010r\u001a\u0004\u0018\u00010k8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR*\u0010z\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010s8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y\u00a8\u0006\u0085\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderCommentDrawer;", "Lcom/tencent/mm/view/drawer/RecyclerViewDrawer;", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "value", "z", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "getFeedObj", "()Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "setFeedObj", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "feedObj", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "getRefCommentId", "()J", "setRefCommentId", "(J)V", "refCommentId", "", "B", "I", "getScene", "()I", "setScene", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "C", "getSceneForReply", "setSceneForReply", "sceneForReply", "Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$CloseDrawerCallback;", "D", "Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$CloseDrawerCallback;", "getOnCloseDrawerCallback", "()Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$CloseDrawerCallback;", "setOnCloseDrawerCallback", "(Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$CloseDrawerCallback;)V", "onCloseDrawerCallback", "", ExifInterface.LONGITUDE_EAST, "Z", "isSingleMode", "()Z", "setSingleMode", "(Z)V", "F", "getUseCache", "setUseCache", "useCache", "G", "getShowFooter", "setShowFooter", "showFooter", "H", "getCloseComment", "setCloseComment", "closeComment", "getOldVersion", "setOldVersion", "oldVersion", "Lcom/tencent/mm/plugin/finder/storage/ld0;", "Lcom/tencent/mm/plugin/finder/storage/ld0;", "getReplyCommentObj", "()Lcom/tencent/mm/plugin/finder/storage/ld0;", "setReplyCommentObj", "(Lcom/tencent/mm/plugin/finder/storage/ld0;)V", "replyCommentObj", "K", "getBlinkRefComment", "setBlinkRefComment", "blinkRefComment", "L", "getBlinkDuration", "setBlinkDuration", "blinkDuration", "Lcom/tencent/mm/plugin/finder/view/FinderCommentFooter;", "M", "Lcom/tencent/mm/plugin/finder/view/FinderCommentFooter;", "getFooter", "()Lcom/tencent/mm/plugin/finder/view/FinderCommentFooter;", "setFooter", "(Lcom/tencent/mm/plugin/finder/view/FinderCommentFooter;)V", "footer", "N", "getBanSwitch", "setBanSwitch", "banSwitch", "P", "getReason", "setReason", TPReportKeys.PlayerStep.PLAYER_REASON, "Q", "isOnlyShowDesc", "setOnlyShowDesc", "", "R", "Ljava/lang/String;", "getMemberProviderUsername", "()Ljava/lang/String;", "setMemberProviderUsername", "(Ljava/lang/String;)V", "memberProviderUsername", ExifInterface.LATITUDE_SOUTH, "getContactPreviewScene", "setContactPreviewScene", "contactPreviewScene", "Lcom/tencent/mm/plugin/finder/feed/b7;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/plugin/finder/feed/b7;", "getPresenter", "()Lcom/tencent/mm/plugin/finder/feed/b7;", "setPresenter", "(Lcom/tencent/mm/plugin/finder/feed/b7;)V", "presenter", "Lkotlin/Function0;", "U", "Ldi5/a;", "getInterceptClose", "()Ldi5/a;", "setInterceptClose", "(Ldi5/a;)V", "interceptClose", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/t4", "com/tencent/mm/plugin/finder/view/v4", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCommentDrawer extends RecyclerViewDrawer {
    public static final v4 V = new v4(null);

    /* renamed from: A */
    public long refCommentId;

    /* renamed from: B, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: C, reason: from kotlin metadata */
    public int sceneForReply;

    /* renamed from: D, reason: from kotlin metadata */
    public CommentDrawerContract.CloseDrawerCallback onCloseDrawerCallback;

    /* renamed from: E */
    public boolean isSingleMode;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean useCache;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean showFooter;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean closeComment;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean oldVersion;

    /* renamed from: J, reason: from kotlin metadata */
    public ld0 replyCommentObj;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean blinkRefComment;

    /* renamed from: L, reason: from kotlin metadata */
    public long blinkDuration;

    /* renamed from: M, reason: from kotlin metadata */
    public FinderCommentFooter footer;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean banSwitch;

    /* renamed from: P, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean isOnlyShowDesc;

    /* renamed from: R, reason: from kotlin metadata */
    public String memberProviderUsername;

    /* renamed from: S */
    public int contactPreviewScene;

    /* renamed from: T */
    public com.tencent.mm.plugin.finder.feed.b7 presenter;

    /* renamed from: U, reason: from kotlin metadata */
    public di5.a interceptClose;

    /* renamed from: y */
    public final Rect f123151y;

    /* renamed from: z, reason: from kotlin metadata */
    public FinderItem feedObj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommentDrawer(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123151y = new Rect();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.sceneForReply = a20.f118939a.W0();
        this.useCache = !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        this.showFooter = true;
        this.oldVersion = true;
        this.blinkDuration = 1000L;
    }

    public static void v(FinderCommentDrawer finderCommentDrawer, FinderItem feedObj, boolean z16, long j16, boolean z17, boolean z18, ld0 ld0Var, boolean z19, boolean z26, int i16, boolean z27, long j17, int i17, int i18, String str, int i19, int i26, Object obj) {
        int i27;
        int i28;
        boolean z28 = (i26 & 2) != 0 ? false : z16;
        long j18 = (i26 & 4) != 0 ? 0L : j16;
        boolean z29 = (i26 & 8) != 0 ? false : z17;
        boolean z36 = (i26 & 16) != 0 ? true : z18;
        ld0 ld0Var2 = (i26 & 32) != 0 ? null : ld0Var;
        boolean z37 = (i26 & 128) != 0 ? false : z26;
        int i29 = (i26 & 256) != 0 ? 0 : i16;
        boolean z38 = (i26 & 512) != 0 ? false : z27;
        long j19 = (i26 & 1024) != 0 ? 1000L : j17;
        int i36 = (i26 & 2048) != 0 ? 0 : i17;
        int i37 = (i26 & 4096) != 0 ? 0 : i18;
        String str2 = (i26 & 8192) != 0 ? null : str;
        int i38 = (i26 & 16384) != 0 ? 0 : i19;
        finderCommentDrawer.getClass();
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        ql3.f.INSTANCE.idkeyStat(1278L, 6L, 1L, false);
        Context context = finderCommentDrawer.getContext();
        int i39 = i37;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            i27 = i29;
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Zb(jzVar.f126830m, jzVar.f126832o, jzVar.f126836q, feedObj.getId(), i29 != 4 ? j18 == 0 ? 1 : 2 : 4);
        } else {
            i27 = i29;
        }
        if (!finderCommentDrawer.q()) {
            finderCommentDrawer.setFeedObj(feedObj);
            finderCommentDrawer.refCommentId = j18;
            finderCommentDrawer.isSingleMode = z28;
            finderCommentDrawer.replyCommentObj = ld0Var2;
            finderCommentDrawer.blinkRefComment = z29;
            finderCommentDrawer.blinkDuration = j19;
        }
        finderCommentDrawer.x(true);
        finderCommentDrawer.w();
        finderCommentDrawer.isOnlyShowDesc = z38;
        finderCommentDrawer.memberProviderUsername = str2;
        finderCommentDrawer.contactPreviewScene = i38;
        if (z38) {
            finderCommentDrawer.showFooter = false;
            finderCommentDrawer.setTopOffset((int) (finderCommentDrawer.getContext().getResources().getDisplayMetrics().heightPixels * 0.5d));
        } else {
            finderCommentDrawer.showFooter = z36;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawer", "CommentInvisibleDebug isOnlyShowDesc=" + z38 + " showFooter=" + finderCommentDrawer.showFooter, null);
        if (i36 > 0) {
            int iH = com.tencent.mm.ui.nk.h(finderCommentDrawer.getContext());
            int iG = com.tencent.mm.ui.nk.g(finderCommentDrawer.getContext());
            com.tencent.mm.plugin.finder.assist.j8 j8Var = com.tencent.mm.plugin.finder.assist.j8.f96799a;
            int iA = (j8Var.a() - iH) - iG;
            Context context2 = finderCommentDrawer.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
            View decorView = ((Activity) context2).getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            finderCommentDrawer.setTopOffset((decorView.getSystemUiVisibility() & 1024) > 0 ? j8Var.b(finderCommentDrawer.getContext()) - i36 : Math.min((int) (j8Var.a() * 0.4f), (iA - i36) + iH));
        }
        finderCommentDrawer.closeComment = false;
        finderCommentDrawer.oldVersion = feedObj.isOldVersion();
        finderCommentDrawer.banSwitch = z37;
        finderCommentDrawer.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String = i27;
        FinderCommentFooter finderCommentFooter = finderCommentDrawer.footer;
        if (finderCommentFooter != null) {
            finderCommentFooter.setBanSwitchScene(z37);
        }
        FinderCommentFooter finderCommentFooter2 = finderCommentDrawer.footer;
        FinderEmojiPickView quickPickEmoji = finderCommentFooter2 != null ? finderCommentFooter2.getQuickPickEmoji() : null;
        if (quickPickEmoji != null) {
            quickPickEmoji.setPickEmojiStr("");
        }
        FinderCommentFooter finderCommentFooter3 = finderCommentDrawer.footer;
        if (finderCommentFooter3 != null) {
            int i46 = FinderCommentFooter.G1;
            finderCommentFooter3.C(true);
        }
        if (feedObj.isCommentClose()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawer", "CommentInvisibleDebug isCommentClose=" + feedObj.isCommentClose() + " isSelf=" + j42.k.g(feedObj.field_username) + " isSingleMode=" + z28 + " showFooter=false", null);
            i28 = 1;
            finderCommentDrawer.closeComment = true;
            finderCommentDrawer.showFooter = false;
        } else {
            i28 = 1;
        }
        a20 a20Var = a20.f118939a;
        if (a20Var.Y0() > 0) {
            a20Var.u1(a20Var.Y0() - i28);
        }
        Context context3 = finderCommentDrawer.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        if (j42.s.e(context3) && finderCommentDrawer.sceneForReply == i28) {
            FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
            Context context4 = finderCommentDrawer.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            finderMsgContract.a(context4, 6);
        }
        if (!finderCommentDrawer.q()) {
            if (z28) {
                finderCommentDrawer.r(false, true, i39);
            } else {
                finderCommentDrawer.r(true, j18 == 0, i39);
            }
        }
        FrameLayout headerLayout = finderCommentDrawer.getHeaderLayout();
        headerLayout.post(new w4(finderCommentDrawer, i36, headerLayout));
    }

    @Override // com.tencent.mm.view.drawer.RecyclerViewDrawer, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) throws JSONException {
        kotlin.jvm.internal.o.g(event, "event");
        boolean z16 = this.isSingleMode;
        Rect rect = this.f123151y;
        if (z16) {
            View viewFindViewById = getFooterLayout().findViewById(R.id.c6x);
            rect.setEmpty();
            viewFindViewById.getGlobalVisibleRect(rect);
            if (rect.top > event.getY()) {
                if (event.getAction() == 2 || event.getAction() == 1 || event.getAction() == 3) {
                    u();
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

    public final long getBlinkDuration() {
        return this.blinkDuration;
    }

    public final boolean getBlinkRefComment() {
        return this.blinkRefComment;
    }

    public final boolean getCloseComment() {
        return this.closeComment;
    }

    public final int getContactPreviewScene() {
        return this.contactPreviewScene;
    }

    public final FinderItem getFeedObj() {
        return this.feedObj;
    }

    public final FinderCommentFooter getFooter() {
        return this.footer;
    }

    public final di5.a getInterceptClose() {
        return this.interceptClose;
    }

    public final String getMemberProviderUsername() {
        return this.memberProviderUsername;
    }

    public final boolean getOldVersion() {
        return this.oldVersion;
    }

    public final CommentDrawerContract.CloseDrawerCallback getOnCloseDrawerCallback() {
        return this.onCloseDrawerCallback;
    }

    public final com.tencent.mm.plugin.finder.feed.b7 getPresenter() {
        return this.presenter;
    }

    /* renamed from: getReason, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String;
    }

    public final long getRefCommentId() {
        return this.refCommentId;
    }

    public final ld0 getReplyCommentObj() {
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

    public final void setBanSwitch(boolean z16) {
        this.banSwitch = z16;
    }

    public final void setBlinkDuration(long j16) {
        this.blinkDuration = j16;
    }

    public final void setBlinkRefComment(boolean z16) {
        this.blinkRefComment = z16;
    }

    public final void setCloseComment(boolean z16) {
        this.closeComment = z16;
    }

    public final void setContactPreviewScene(int i16) {
        this.contactPreviewScene = i16;
    }

    public final void setFeedObj(FinderItem finderItem) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = j42.i0.F(finderItem != null ? finderItem.getFeedObject() : null);
        this.feedObj = finderItem;
    }

    public final void setFooter(FinderCommentFooter finderCommentFooter) {
        this.footer = finderCommentFooter;
    }

    public final void setInterceptClose(di5.a aVar) {
        this.interceptClose = aVar;
    }

    public final void setMemberProviderUsername(String str) {
        this.memberProviderUsername = str;
    }

    public final void setOldVersion(boolean z16) {
        this.oldVersion = z16;
    }

    public final void setOnCloseDrawerCallback(CommentDrawerContract.CloseDrawerCallback closeDrawerCallback) {
        this.onCloseDrawerCallback = closeDrawerCallback;
    }

    public final void setOnlyShowDesc(boolean z16) {
        this.isOnlyShowDesc = z16;
    }

    public final void setPresenter(com.tencent.mm.plugin.finder.feed.b7 b7Var) {
        this.presenter = b7Var;
    }

    public final void setReason(int i16) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String = i16;
    }

    public final void setRefCommentId(long j16) {
        this.refCommentId = j16;
    }

    public final void setReplyCommentObj(ld0 ld0Var) {
        this.replyCommentObj = ld0Var;
    }

    public final void setScene(int i16) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = i16;
    }

    public final void setSceneForReply(int i16) {
        this.sceneForReply = i16;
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

    public final void u() throws JSONException {
        if (q()) {
            if (this.isSingleMode) {
                n(false);
            } else {
                n(true);
            }
            View viewFindViewById = getHeaderLayout().findViewById(R.id.ear);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentDrawer", "closeDrawer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderCommentDrawer", "closeDrawer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar != null) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                int i16 = jzVar.f126830m;
                String str = jzVar.f126832o;
                String str2 = jzVar.f126836q;
                FinderItem finderItem = this.feedObj;
                f3Var.Zb(i16, str, str2, finderItem != null ? finderItem.getId() : 0L, 3);
            }
            com.tencent.mm.plugin.finder.feed.b7 b7Var = this.presenter;
            if (b7Var != null) {
                b7Var.s0();
            }
        }
    }

    public final void w() {
        a20 a20Var = a20.f118939a;
        boolean z16 = true;
        if (((Number) ((o32.g) ((oh5.n) a20.f119099ka).getValue()).p()).intValue() != 1 || (getContext() instanceof FinderHomeUI)) {
            return;
        }
        FinderItem finderItem = this.feedObj;
        List<com.tencent.mm.plugin.finder.assist.r9> topicList = finderItem != null ? finderItem.getTopicList() : null;
        if (topicList != null && !topicList.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawer", "preload hashTag search", null);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        mh4.l2.o();
    }

    public final void x(boolean z16) {
        FinderItem finderItem = this.feedObj;
        if (j42.i0.C(finderItem != null ? finderItem.getFeedObject() : null)) {
            this.sceneForReply = 1;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawer", "refreshSceneForReply isSelf", null);
        } else {
            a20 a20Var = a20.f118939a;
            int iW0 = a20Var.W0();
            this.sceneForReply = iW0;
            boolean z17 = iW0 == 2;
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_COMMENT_CHANGE_SCENE_BOOLEAN_SYNC;
            boolean zO = r2VarD.o(y2Var, false);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
            boolean z18 = ((bVarT != null ? bVarT.field_extFlag : 0) & 262144) != 0;
            boolean z19 = ((Number) ((o32.g) ((oh5.n) a20.f119247u8).getValue()).p()).intValue() == 1;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDrawer", "needForceChangeScene isWxScene:" + z17 + ", hasChange:" + zO + ", showAtWxProfile:" + z18 + ", open:" + z19, null);
            if (!zO && z17 && z18 && z19) {
                this.sceneForReply = 1;
                a20Var.t1(1);
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
            }
        }
        FinderCommentFooter finderCommentFooter = this.footer;
        if (finderCommentFooter != null) {
            finderCommentFooter.setScene(this.sceneForReply);
        }
        FinderCommentFooter finderCommentFooter2 = this.footer;
        if (finderCommentFooter2 != null) {
            FinderCommentFooter.y(finderCommentFooter2, z16, false, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommentDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123151y = new Rect();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.sceneForReply = a20.f118939a.W0();
        this.useCache = !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        this.showFooter = true;
        this.oldVersion = true;
        this.blinkDuration = 1000L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCommentDrawer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123151y = new Rect();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.sceneForReply = a20.f118939a.W0();
        this.useCache = !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        this.showFooter = true;
        this.oldVersion = true;
        this.blinkDuration = 1000L;
    }
}
