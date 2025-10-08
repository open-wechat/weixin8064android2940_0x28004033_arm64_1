package com.tencent.mm.plugin.finder.view.snscover;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverNoFadeImageView;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w0;
import dz0.w6;
import eo.c;
import eo.g;
import gl.d4;
import iw3.f;
import iw3.i;
import iw3.j;
import iw3.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mz.m;
import nz.r;
import oe2.d1;
import oe2.l1;
import oe2.o1;
import oe2.p1;
import oe2.p4;
import oh5.h;
import oo2.b0;
import oo2.c0;
import oo2.e0;
import oo2.f0;
import oo2.g0;
import oo2.h0;
import oo2.i0;
import oo2.j0;
import oo2.k0;
import oo2.u;
import oo2.w;
import oo2.x;
import oo2.y;
import ph5.n0;
import pp2.f5;
import q90.n4;
import q90.t4;
import q90.x4;
import r64.a;
import r90.i4;
import r90.l4;
import r90.r4;
import wq4.q04;
import y64.b;
import y64.v;

@Metadata(d1 = {"\u0000\u00b2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001kB\u000f\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\bi\u0010jJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0011H\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u0015\u001a\u00020\fH\u0002J\b\u0010\u0016\u001a\u00020\fH\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u001d\u001a\u00020\u0006H\u0002J\b\u0010\u001e\u001a\u00020\u0006H\u0002J\b\u0010\u001f\u001a\u00020\fH\u0002J\u0010\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0016J\u0012\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010'\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\fH\u0016J\b\u0010)\u001a\u00020\fH\u0016J\b\u0010*\u001a\u00020\fH\u0016J\b\u0010+\u001a\u00020\"H\u0016J\b\u0010,\u001a\u00020\fH\u0016J\b\u0010-\u001a\u00020\fH\u0016J\b\u0010.\u001a\u00020\fH\u0016J\b\u0010/\u001a\u00020\"H\u0016J\u0010\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016J\u0012\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u00107\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0016R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b;\u0010<R#\u0010C\u001a\n >*\u0004\u0018\u00010=0=8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR#\u0010H\u001a\n >*\u0004\u0018\u00010D0D8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR#\u0010M\u001a\n >*\u0004\u0018\u00010I0I8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010LR#\u0010R\u001a\n >*\u0004\u0018\u00010N0N8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010@\u001a\u0004\bP\u0010QR#\u0010U\u001a\n >*\u0004\u0018\u00010N0N8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bS\u0010@\u001a\u0004\bT\u0010QR#\u0010Z\u001a\n >*\u0004\u0018\u00010V0V8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bW\u0010@\u001a\u0004\bX\u0010YR#\u0010_\u001a\n >*\u0004\u0018\u00010[0[8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\\\u0010@\u001a\u0004\b]\u0010^R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bg\u0010h\u00a8\u0006l"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/snscover/SnsFinderVideoBackPreview;", "Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview;", "Liw3/f;", "Leo/c;", "Liw3/h;", "coverInfo", "", "coverInfoValid", "Landroid/content/Context;", "context", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", "finder", "Loh5/f0;", "loadDetailAndPlayVideo", "createFinderPlayView", "needPlay", "updateFinderObject", "Liw3/g;", "loadLocalThumb", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTPEffectVideoLayout;", "createVideoLayout", "playVideo", "pauseVideo", "Lcom/tencent/mm/plugin/finder/storage/FeedData;", "finderItem", "Loe2/l1;", "createThumbInfo", "Lr64/a;", "createTPMediaInfo", "enablePlay", "isTimelineUI", "updateVideoMute", "mute", "setMute", "", "focusChange", "onChange", "snsCoverInfo", "loadCover", "onPreOpen", "onPostOpen", "onPreClose", "onPostClose", "getLayoutId", "onResume", "onPause", "onDestroy", "getType", "Liw3/k;", "snsCoverStatusProvider", "setCoverFoldStatusProvider", d4.COL_FINDEROBJECT, "loadFinderObject", "Liw3/a;", "action", "onHitSnsSpring2024Action", "", "TAG", "Ljava/lang/String;", "playView", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTPEffectVideoLayout;", "Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "kotlin.jvm.PlatformType", "thumbView$delegate", "Loh5/g;", "getThumbView", "()Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "thumbView", "Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverNoFadeImageView;", "foldThumbView$delegate", "getFoldThumbView", "()Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverNoFadeImageView;", "foldThumbView", "Landroid/widget/ImageView;", "avatarView$delegate", "getAvatarView", "()Landroid/widget/ImageView;", "avatarView", "Landroid/widget/TextView;", "authorNameView$delegate", "getAuthorNameView", "()Landroid/widget/TextView;", "authorNameView", "finderDesc$delegate", "getFinderDesc", "finderDesc", "Landroid/widget/FrameLayout;", "jumpFinderViewFl$delegate", "getJumpFinderViewFl", "()Landroid/widget/FrameLayout;", "jumpFinderViewFl", "Landroid/widget/LinearLayout;", "avatarFl$delegate", "getAvatarFl", "()Landroid/widget/LinearLayout;", "avatarFl", "Liw3/k;", "Leo/g;", "audioHelper", "Leo/g;", "isMute", "Z", "Loo2/f;", "finderDetailLoader", "Loo2/f;", "<init>", "(Landroid/content/Context;)V", "oo2/v", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsFinderVideoBackPreview extends AbsSnsBackPreview implements f, c {
    private final String TAG;
    private byte _hellAccFlag_;
    private final g audioHelper;

    /* renamed from: authorNameView$delegate, reason: from kotlin metadata */
    private final oh5.g authorNameView;

    /* renamed from: avatarFl$delegate, reason: from kotlin metadata */
    private final oh5.g avatarFl;

    /* renamed from: avatarView$delegate, reason: from kotlin metadata */
    private final oh5.g avatarView;

    /* renamed from: finderDesc$delegate, reason: from kotlin metadata */
    private final oh5.g finderDesc;
    private final oo2.f finderDetailLoader;

    /* renamed from: foldThumbView$delegate, reason: from kotlin metadata */
    private final oh5.g foldThumbView;
    private boolean isMute;

    /* renamed from: jumpFinderViewFl$delegate, reason: from kotlin metadata */
    private final oh5.g jumpFinderViewFl;
    private MMTPEffectVideoLayout playView;
    private k snsCoverStatusProvider;

    /* renamed from: thumbView$delegate, reason: from kotlin metadata */
    private final oh5.g thumbView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsFinderVideoBackPreview(Context context) {
        super(context);
        o.g(context, "context");
        this.TAG = "Finder.SnsFinderVideoBackPreview[" + hashCode() + ']';
        this.thumbView = h.a(new k0(this));
        this.foldThumbView = h.a(new g0(this));
        this.avatarView = h.a(new y(this));
        this.authorNameView = h.a(new w(this));
        this.finderDesc = h.a(new f0(this));
        this.jumpFinderViewFl = h.a(new h0(this));
        this.avatarFl = h.a(new x(this));
        g gVar = new g(context);
        this.audioHelper = gVar;
        ImageView avatarView = getAvatarView();
        o.f(avatarView, "<get-avatarView>(...)");
        TextView authorNameView = getAuthorNameView();
        o.f(authorNameView, "<get-authorNameView>(...)");
        TextView finderDesc = getFinderDesc();
        o.f(finderDesc, "<get-finderDesc>(...)");
        LinearLayout avatarFl = getAvatarFl();
        o.f(avatarFl, "<get-avatarFl>(...)");
        FrameLayout jumpFinderViewFl = getJumpFinderViewFl();
        o.f(jumpFinderViewFl, "<get-jumpFinderViewFl>(...)");
        this.finderDetailLoader = new oo2.f(avatarView, authorNameView, finderDesc, avatarFl, jumpFinderViewFl);
        gVar.f222309c = this;
        getFoldThumbView().setImageBitmap(null);
        getThumbView().setSourceDecodeCallback(new u(this));
    }

    private final boolean coverInfoValid(iw3.h coverInfo) {
        LinkedList<FinderMedia> media;
        if (coverInfo == null) {
            return false;
        }
        FinderObjectDesc objectDesc = ((s1) coverInfo).getFinderObject().getObjectDesc();
        return ((objectDesc == null || (media = objectDesc.getMedia()) == null) ? 0 : media.size()) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createFinderPlayView(Context context, FinderObject finderObject) {
        if (this.playView != null) {
            onDestroy();
            removeView(this.playView);
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayoutCreateVideoLayout = createVideoLayout(context, finderObject);
        if (mMTPEffectVideoLayoutCreateVideoLayout == null) {
            return;
        }
        this.playView = mMTPEffectVideoLayoutCreateVideoLayout;
        addView(mMTPEffectVideoLayoutCreateVideoLayout, 0);
    }

    private final a createTPMediaInfo(FeedData finderItem) {
        q04 q04Var = (q04) n0.X(finderItem.getMediaList());
        if (q04Var == null) {
            m2.e(this.TAG, "finderItem null mediaList", null);
            return null;
        }
        p4 p4VarC = ej2.h.f221756a.c(finderItem.getId(), q04Var, false);
        String strM = p4VarC.m();
        String path = p4VarC.getPath();
        String url = p4VarC.getUrl();
        String strI = p4VarC.i();
        String strH = p4VarC.h();
        long integer = q04Var.getInteger(3);
        String strG = p4VarC.g();
        l1 l1Var = new l1(q04Var, f40.f119622f, null, null, 12, null);
        String path2 = l1Var.getPath();
        String strM2 = l1Var.M();
        String strL = l1Var.l();
        a aVar = new a(strM, path, url, (int) q04Var.getFloat(4), (int) q04Var.getFloat(5));
        aVar.f342868d = strH;
        aVar.f342867c = strI;
        aVar.f342871g = integer;
        aVar.f342866b = strG;
        aVar.f342874j = path2;
        aVar.f342872h = strM2;
        aVar.f342873i = strL;
        return aVar;
    }

    private final l1 createThumbInfo(FeedData finderItem) {
        q04 q04Var = (q04) n0.X(finderItem.getMediaList());
        if (q04Var != null) {
            return new d1(q04Var, f40.f119622f, null, 4, null);
        }
        return null;
    }

    private final MMTPEffectVideoLayout createVideoLayout(Context context, FinderObject finder) {
        FeedData feedDataB = FeedData.Companion.b(FinderItem.Companion.a(finder, finder.getObjectType()));
        a aVarCreateTPMediaInfo = createTPMediaInfo(feedDataB);
        if (aVarCreateTPMediaInfo == null) {
            m2.e(this.TAG, "createTPMediaInfo return null", null);
            return null;
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = new MMTPEffectVideoLayout(context, false);
        mMTPEffectVideoLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        mMTPEffectVideoLayout.f();
        mMTPEffectVideoLayout.setMediaInfo(aVarCreateTPMediaInfo);
        mMTPEffectVideoLayout.getEffectManager().d();
        mMTPEffectVideoLayout.setKeepScreenOn(true);
        b player = mMTPEffectVideoLayout.getPlayer();
        if (player != null) {
            ((v) player).f432468k = true;
        }
        b player2 = mMTPEffectVideoLayout.getPlayer();
        if (player2 != null) {
            ((v) player2).A(true);
        }
        b player3 = mMTPEffectVideoLayout.getPlayer();
        if (player3 != null) {
            ((v) player3).C(false);
        }
        mMTPEffectVideoLayout.getEffectRenderReport().f316977b = 1;
        l1 l1VarCreateThumbInfo = createThumbInfo(feedDataB);
        if (l1VarCreateThumbInfo != null) {
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(l1VarCreateThumbInfo, p1Var.h(o1.f319025d));
            b0 b0Var = new b0(this);
            cVarB.getClass();
            cVarB.f247285d = b0Var;
            cVarB.a();
        }
        mMTPEffectVideoLayout.setOnFirstFrameAvailable(new c0(this));
        mMTPEffectVideoLayout.setOnSurfaceDestroyListener(new e0(this));
        return mMTPEffectVideoLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean enablePlay() {
        k kVar = this.snsCoverStatusProvider;
        return ((kVar != null && kVar.getStatus().f274829a && isTimelineUI()) || this.playView == null) ? false : true;
    }

    private final TextView getAuthorNameView() {
        return (TextView) this.authorNameView.getValue();
    }

    private final LinearLayout getAvatarFl() {
        return (LinearLayout) this.avatarFl.getValue();
    }

    private final ImageView getAvatarView() {
        return (ImageView) this.avatarView.getValue();
    }

    private final TextView getFinderDesc() {
        return (TextView) this.finderDesc.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SnsCoverNoFadeImageView getFoldThumbView() {
        return (SnsCoverNoFadeImageView) this.foldThumbView.getValue();
    }

    private final FrameLayout getJumpFinderViewFl() {
        return (FrameLayout) this.jumpFinderViewFl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SnsCoverFadeImageView getThumbView() {
        return (SnsCoverFadeImageView) this.thumbView.getValue();
    }

    private final boolean isTimelineUI() {
        j status;
        k kVar = this.snsCoverStatusProvider;
        return (kVar == null || (status = kVar.getStatus()) == null || status.f274830b) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDetailAndPlayVideo(Context context, FinderObject finderObject) {
        ah0.v.V(new i0(context, this, finderObject));
    }

    private final void loadLocalThumb(iw3.g gVar) {
        SnsCoverFadeImageView thumbView = getThumbView();
        o.f(thumbView, "<get-thumbView>(...)");
        s1 s1Var = (s1) gVar;
        String userName = s1Var.getUserName();
        o.f(userName, "getUserName(...)");
        Long lD0 = s1Var.D0();
        o.f(lD0, "getSnsObjId(...)");
        long jLongValue = lD0.longValue();
        String strE0 = s1Var.E0();
        int i16 = SnsCoverFadeImageView.f154205g;
        thumbView.p(userName, jLongValue, strE0, false);
        ah0.v.V(new j0(this));
    }

    private final void pauseVideo() {
        b player;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
            b.h(player, false, false, 3, null);
        }
        this.audioHelper.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playVideo() {
        i snsCoverReporter;
        b player;
        getFoldThumbView().setVisibility(8);
        updateVideoMute();
        if (!this.isMute) {
            this.audioHelper.b();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        b player2 = mMTPEffectVideoLayout != null ? mMTPEffectVideoLayout.getPlayer() : null;
        if (player2 != null) {
            ((v) player2).f432468k = true;
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.playView;
        if (mMTPEffectVideoLayout2 != null && (player = mMTPEffectVideoLayout2.getPlayer()) != null) {
            ((v) player).O();
        }
        k kVar = this.snsCoverStatusProvider;
        if (kVar == null || (snsCoverReporter = kVar.getSnsCoverReporter()) == null) {
            return;
        }
        ((ow3.a) snsCoverReporter).e();
    }

    private final void setMute(boolean z16) {
        b player;
        m2.j(this.TAG, "setMute:" + z16, null);
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
            ((v) player).C(z16);
        }
        if (z16) {
            this.audioHelper.a();
        } else {
            this.audioHelper.b();
        }
    }

    private final void updateFinderObject(iw3.h hVar, boolean z16) {
        if (!z16) {
            i4 i4Var = (i4) bv4.n0.c(i4.class);
            s1 s1Var = (s1) hVar;
            s1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getLastFinderCheckTimeMs", "com.tencent.mm.plugin.sns.storage.SnsCover");
            Long lValueOf = Long.valueOf(s1Var.field_finderCheckTime);
            SnsMethodCalculate.markEndTimeMs("getLastFinderCheckTimeMs", "com.tencent.mm.plugin.sns.storage.SnsCover");
            o.f(lValueOf, "getLastFinderCheckTimeMs(...)");
            if (!((n4) i4Var).da(lValueOf.longValue())) {
                return;
            }
        }
        s1 s1Var2 = (s1) hVar;
        FinderObject finderObject = s1Var2.getFinderObject();
        oo2.v vVar = new oo2.v(this, s1Var2, z16);
        FinderObject finderObjectYg = ((w6) ((f5) bv4.n0.c(f5.class))).Yg(finderObject.getId(), finderObject.getObjectNonceId(), 123, true, false, "", vVar);
        if (finderObjectYg != null) {
            l4 l4VarMa = ((t4) ((r90.p4) bv4.n0.c(r90.p4.class))).ma();
            String userName = s1Var2.getUserName();
            o.f(userName, "getUserName(...)");
            Long lD0 = s1Var2.D0();
            o.f(lD0, "getSnsObjId(...)");
            ((v1) l4VarMa).g1(userName, lD0.longValue(), finderObjectYg);
            if (z16) {
                Context context = getContext();
                o.f(context, "getContext(...)");
                loadDetailAndPlayVideo(context, finderObjectYg);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void updateVideoMute() {
        /*
            r2 = this;
            iw3.k r0 = r2.snsCoverStatusProvider
            if (r0 == 0) goto L21
            iw3.j r0 = r0.getStatus()
            boolean r0 = r0.f274829a
            if (r0 != 0) goto L1b
            boolean r0 = gp.b.y()
            if (r0 != 0) goto L1b
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 0
            boolean r0 = gp.b.F(r0, r1)
            if (r0 == 0) goto L1c
        L1b:
            r1 = 1
        L1c:
            r2.isMute = r1
            r2.setMute(r1)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview.updateVideoMute():void");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getLayoutId() {
        return R.layout.cr_;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getType() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void loadCover(iw3.g gVar) {
        i snsCoverReporter;
        iw3.h hVar = gVar instanceof iw3.h ? (iw3.h) gVar : null;
        if (hVar == null) {
            return;
        }
        String str = this.TAG;
        StringBuilder sb6 = new StringBuilder("finder obj id:");
        s1 s1Var = (s1) hVar;
        sb6.append(Long.valueOf(s1Var.getFinderObject().getId()));
        m2.j(str, sb6.toString(), null);
        loadLocalThumb(hVar);
        boolean zCoverInfoValid = coverInfoValid(hVar);
        if (zCoverInfoValid) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            loadDetailAndPlayVideo(context, s1Var.getFinderObject());
        }
        updateFinderObject(hVar, !zCoverInfoValid);
        k kVar = this.snsCoverStatusProvider;
        if (kVar != null && (snsCoverReporter = kVar.getSnsCoverReporter()) != null) {
            String info = w0.a(s1Var.getFinderObject().getId());
            SnsMethodCalculate.markStartTimeMs("addFinderInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
            o.g(info, "info");
            SnsCoverReportStruct snsCoverReportStruct = ((ow3.a) snsCoverReporter).f322758a;
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57607l = snsCoverReportStruct.b("FinderInfo", wk5.i0.r(info, ",", ";", false), true);
            }
            SnsMethodCalculate.markEndTimeMs("addFinderInfo", "com.tencent.mm.plugin.sns.cover.report.SnsCoverPageReporter");
        }
        r4 r4Var = (r4) bv4.n0.c(r4.class);
        r rVar = (r) bv4.n0.c(r.class);
        long id6 = s1Var.getFinderObject().getId();
        ((m) rVar).getClass();
        String strS = fx1.b.s(id6);
        ((x4) r4Var).getClass();
        SnsMethodCalculate.markStartTimeMs("setFinderFeedID", "com.tencent.mm.feature.sns.SnsReportHelperService");
        SnsCoverActionStruct snsCoverActionStructC = l0.f155111l0.C();
        snsCoverActionStructC.f57594h = snsCoverActionStructC.b("FinderFeedID", strS, true);
        SnsMethodCalculate.markEndTimeMs("setFinderFeedID", "com.tencent.mm.feature.sns.SnsReportHelperService");
    }

    @Override // iw3.f
    public void loadFinderObject(FinderObject finderObject) {
        if (finderObject != null) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            createFinderPlayView(context, finderObject);
            if (this.playView != null) {
                playVideo();
            }
        }
    }

    @Override // eo.c
    public void onChange(int i16) {
        m2.j(this.TAG, "onChange " + i16, null);
        if (i16 != -1) {
            return;
        }
        pauseVideo();
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onDestroy() {
        b player;
        b player2;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
        if (mMTPEffectVideoLayout != null && (player2 = mMTPEffectVideoLayout.getPlayer()) != null) {
            player2.stop();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.playView;
        if (mMTPEffectVideoLayout2 != null && (player = mMTPEffectVideoLayout2.getPlayer()) != null) {
            player.recycle();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.playView;
        if (mMTPEffectVideoLayout3 != null) {
            mMTPEffectVideoLayout3.g();
        }
        this.audioHelper.a();
        g gVar = this.audioHelper;
        if (gVar.f222309c == this) {
            gVar.f222309c = null;
        }
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview
    public void onHitSnsSpring2024Action(iw3.a action) {
        o.g(action, "action");
        super.onHitSnsSpring2024Action(action);
        int iOrdinal = action.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            }
            this.finderDetailLoader.b();
            return;
        }
        View viewFindViewById = findViewById(R.id.f41025ec0);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/snscover/SnsFinderVideoBackPreview", "onHitSnsSpring2024Action", "(Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview$Spring2024CoverAction;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/snscover/SnsFinderVideoBackPreview", "onHitSnsSpring2024Action", "(Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview$Spring2024CoverAction;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onPause() {
        pauseVideo();
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostClose() {
        if (isTimelineUI()) {
            pauseVideo();
        } else {
            setMute(true);
        }
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostOpen() {
        playVideo();
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPreClose() {
        m2.j(this.TAG, "[onPreClose]", null);
        this.finderDetailLoader.a();
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPreOpen() {
        m2.j(this.TAG, "[onPreOpen]", null);
        oo2.f fVar = this.finderDetailLoader;
        fVar.f321188a.setVisibility(0);
        fVar.f321189b.setVisibility(0);
        fVar.f321190c.setVisibility(0);
        fVar.f321191d.setVisibility(0);
        getFoldThumbView().setVisibility(4);
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onResume() {
        b player;
        if (enablePlay()) {
            MMTPEffectVideoLayout mMTPEffectVideoLayout = this.playView;
            boolean z16 = false;
            if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
                if (((v) player).f432462e == 6) {
                    z16 = true;
                }
            }
            if (z16) {
                playVideo();
            }
        }
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void setCoverFoldStatusProvider(k snsCoverStatusProvider) {
        o.g(snsCoverStatusProvider, "snsCoverStatusProvider");
        super.setCoverFoldStatusProvider(snsCoverStatusProvider);
        this.snsCoverStatusProvider = snsCoverStatusProvider;
    }
}
