package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.finder.feed.h10;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.c30;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00018B\u001b\b\u0016\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u00a2\u0006\u0004\b4\u00105B#\b\u0016\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\u0006\u00106\u001a\u00020\u0007\u00a2\u0006\u0004\b4\u00107J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010/\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.\u00a8\u00069"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLikeDrawer;", "Lcom/tencent/mm/view/drawer/RecyclerViewDrawer;", "Lw65/d;", "Lcom/tencent/mm/ui/tools/z3;", "provider", "Loh5/f0;", "setKeyboardHeightProvider", "", "y", "I", "getScene", "()I", "setScene", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Ltn2/f;", "z", "Ltn2/f;", "getBuilder", "()Ltn2/f;", "setBuilder", "(Ltn2/f;)V", "builder", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "getFeedObj", "()Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "setFeedObj", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "feedObj", "Lcom/tencent/mm/protobuf/g;", "B", "Lcom/tencent/mm/protobuf/g;", "getLikeBuffer", "()Lcom/tencent/mm/protobuf/g;", "setLikeBuffer", "(Lcom/tencent/mm/protobuf/g;)V", "likeBuffer", "Ljava/util/LinkedList;", "Lwq4/c30;", "C", "Ljava/util/LinkedList;", "getCommentFriendInfoList", "()Ljava/util/LinkedList;", "setCommentFriendInfoList", "(Ljava/util/LinkedList;)V", "commentFriendInfoList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/pb", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLikeDrawer extends RecyclerViewDrawer {
    public static final pb D = new pb(null);

    /* renamed from: A */
    public FinderItem feedObj;

    /* renamed from: B, reason: from kotlin metadata */
    public com.tencent.mm.protobuf.g likeBuffer;

    /* renamed from: C, reason: from kotlin metadata */
    public LinkedList commentFriendInfoList;

    /* renamed from: y, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: z, reason: from kotlin metadata */
    public tn2.f builder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikeDrawer(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static /* synthetic */ void w(FinderLikeDrawer finderLikeDrawer, c75.s0 s0Var, FinderItem finderItem, com.tencent.mm.protobuf.g gVar, int i16, String str, LinkedList linkedList, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        int i18 = i16;
        if ((i17 & 16) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i17 & 32) != 0) {
            linkedList = null;
        }
        finderLikeDrawer.v(s0Var, finderItem, gVar, i18, str2, linkedList);
    }

    public final tn2.f getBuilder() {
        return this.builder;
    }

    public final LinkedList<c30> getCommentFriendInfoList() {
        return this.commentFriendInfoList;
    }

    public final FinderItem getFeedObj() {
        return this.feedObj;
    }

    public final com.tencent.mm.protobuf.g getLikeBuffer() {
        return this.likeBuffer;
    }

    /* renamed from: getScene, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
    }

    public final void setBuilder(tn2.f fVar) {
        this.builder = fVar;
    }

    public final void setCommentFriendInfoList(LinkedList<c30> linkedList) {
        this.commentFriendInfoList = linkedList;
    }

    public final void setFeedObj(FinderItem finderItem) {
        this.feedObj = finderItem;
    }

    public final void setKeyboardHeightProvider(com.tencent.mm.ui.tools.z3 z3Var) {
        getSquares().setKeyboardHeightProvider(z3Var);
    }

    public final void setLikeBuffer(com.tencent.mm.protobuf.g gVar) {
        this.likeBuffer = gVar;
    }

    public final void setScene(int i16) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = i16;
    }

    public final void u() {
        if (q()) {
            n(true);
        }
    }

    public final void v(c75.s0 s0Var, FinderItem finderItem, com.tencent.mm.protobuf.g gVar, int i16, String highLightUsername, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(highLightUsername, "highLightUsername");
        if (q()) {
            return;
        }
        this.feedObj = finderItem;
        this.likeBuffer = gVar;
        this.commentFriendInfoList = linkedList;
        tn2.f fVar = this.builder;
        h10 h10Var = fVar != null ? fVar.f365994d : null;
        com.tencent.mm.plugin.finder.feed.hd hdVar = h10Var instanceof com.tencent.mm.plugin.finder.feed.hd ? (com.tencent.mm.plugin.finder.feed.hd) h10Var : null;
        if (hdVar != null) {
            hdVar.f101042o = s0Var;
            hdVar.f101038h = highLightUsername;
        }
        tn2.f fVar2 = this.builder;
        Object obj = fVar2 != null ? fVar2.f365994d : null;
        com.tencent.mm.plugin.finder.feed.dh dhVar = obj instanceof com.tencent.mm.plugin.finder.feed.dh ? (com.tencent.mm.plugin.finder.feed.dh) obj : null;
        if (dhVar != null) {
            dhVar.f100704n = highLightUsername;
        }
        if (i16 > 0) {
            int iH = com.tencent.mm.ui.nk.h(getContext());
            int iG = com.tencent.mm.ui.nk.g(getContext());
            com.tencent.mm.plugin.finder.assist.j8 j8Var = com.tencent.mm.plugin.finder.assist.j8.f96799a;
            int iA = (j8Var.a() - iH) - iG;
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            View decorView = ((Activity) context).getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            setTopOffset((decorView.getSystemUiVisibility() & 1024) > 0 ? j8Var.b(getContext()) - i16 : Math.min((int) (j8Var.a() * 0.4f), (iA - i16) + iH));
        }
        r(true, true, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikeDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikeDrawer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
