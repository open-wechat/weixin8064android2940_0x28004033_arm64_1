package com.tencent.mm.plugin.finder.view.snscover;

import ah0.v;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverActionStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w0;
import com.tencent.tav.core.AssetExtension;
import dz0.w6;
import eo.c;
import eo.g;
import gl.d4;
import gp.b;
import iw3.f;
import iw3.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mz.m;
import oh5.n;
import oo2.i;
import oo2.j;
import oo2.p;
import oo2.q;
import oo2.r;
import oo2.s;
import oo2.t;
import org.json.JSONException;
import org.json.JSONObject;
import ow3.a;
import pp2.f5;
import q90.n4;
import q90.t4;
import q90.x4;
import r90.i4;
import r90.l4;
import r90.p4;
import r90.r4;
import rd5.t0;
import uf2.d;
import uf2.h;
import wq4.bb2;
import wq4.bd2;
import wq4.q04;

@Metadata(d1 = {"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010a\u001a\u00020`\u00a2\u0006\u0004\bb\u0010cJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0006\u0010 \u001a\u00020\u0006J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\u0006H\u0016J\b\u0010%\u001a\u00020\u001aH\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016J\b\u0010(\u001a\u00020\u0006H\u0016J\b\u0010)\u001a\u00020\u001aH\u0016J\u0010\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016J\u0012\u0010-\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0016R\u0014\u00102\u001a\u0002018\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b4\u00105R#\u0010<\u001a\n 7*\u0004\u0018\u000106068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R#\u0010A\u001a\n 7*\u0004\u0018\u00010=0=8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010@R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b+\u0010BR#\u0010G\u001a\n 7*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010FR#\u0010L\u001a\n 7*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u00109\u001a\u0004\bJ\u0010KR#\u0010O\u001a\n 7*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u00109\u001a\u0004\bN\u0010KR#\u0010T\u001a\n 7*\u0004\u0018\u00010P0P8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bQ\u00109\u001a\u0004\bR\u0010SR#\u0010Y\u001a\n 7*\u0004\u0018\u00010U0U8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bV\u00109\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b^\u0010_\u00a8\u0006d"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/snscover/SnsFinderImageBackView;", "Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview;", "Liw3/f;", "Leo/c;", "Liw3/h;", "coverInfo", "Loh5/f0;", "loadLocalThumb", "", "coverInfoValid", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", d4.COL_FINDEROBJECT, "initDetailAndPlay", "setupBannerInfo", "Luf2/h;", "recreateMusicPlayer", "resetBanner", "Lwq4/bb2;", "getMusicInfo", "needPlay", "updateFinderObject", "isNeedMute", AssetExtension.SCENE_PLAY, "pause", "isTimelineUI", "enablePlay", "", "focusChange", "onChange", "Liw3/g;", "snsCoverInfo", "loadCover", "initBanner", "onPreClose", "onPreOpen", "onPostOpen", "onPostClose", "getLayoutId", "onResume", "onPause", "onDestroy", "getType", "Liw3/k;", "snsCoverStatusProvider", "setCoverFoldStatusProvider", "loadFinderObject", "Liw3/a;", "action", "onHitSnsSpring2024Action", "", "TAG", "Ljava/lang/String;", "musicPlayer", "Luf2/h;", "Lcom/tencent/mm/plugin/finder/view/snscover/SnsFinderImageBanner;", "kotlin.jvm.PlatformType", "banner$delegate", "Loh5/g;", "getBanner", "()Lcom/tencent/mm/plugin/finder/view/snscover/SnsFinderImageBanner;", "banner", "Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "thumbView$delegate", "getThumbView", "()Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "thumbView", "Liw3/k;", "Landroid/widget/ImageView;", "avatarView$delegate", "getAvatarView", "()Landroid/widget/ImageView;", "avatarView", "Landroid/widget/TextView;", "authorNameView$delegate", "getAuthorNameView", "()Landroid/widget/TextView;", "authorNameView", "finderDesc$delegate", "getFinderDesc", "finderDesc", "Landroid/widget/FrameLayout;", "jumpFinderView$delegate", "getJumpFinderView", "()Landroid/widget/FrameLayout;", "jumpFinderView", "Landroid/widget/LinearLayout;", "avatarFl$delegate", "getAvatarFl", "()Landroid/widget/LinearLayout;", "avatarFl", "Leo/g;", "audioHelper", "Leo/g;", "Loo2/f;", "finderDetailLoader", "Loo2/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsFinderImageBackView extends AbsSnsBackPreview implements f, c {
    private final String TAG;
    private byte _hellAccFlag_;
    private final g audioHelper;

    /* renamed from: authorNameView$delegate, reason: from kotlin metadata */
    private final oh5.g authorNameView;

    /* renamed from: avatarFl$delegate, reason: from kotlin metadata */
    private final oh5.g avatarFl;

    /* renamed from: avatarView$delegate, reason: from kotlin metadata */
    private final oh5.g avatarView;

    /* renamed from: banner$delegate, reason: from kotlin metadata */
    private final oh5.g banner;

    /* renamed from: finderDesc$delegate, reason: from kotlin metadata */
    private final oh5.g finderDesc;
    private final oo2.f finderDetailLoader;

    /* renamed from: jumpFinderView$delegate, reason: from kotlin metadata */
    private final oh5.g jumpFinderView;
    private h musicPlayer;
    private k snsCoverStatusProvider;

    /* renamed from: thumbView$delegate, reason: from kotlin metadata */
    private final oh5.g thumbView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsFinderImageBackView(Context context) {
        super(context);
        o.g(context, "context");
        this.TAG = "SnsFinder.ImageView";
        this.banner = oh5.h.a(new j(this));
        this.thumbView = oh5.h.a(new s(this));
        this.avatarView = oh5.h.a(new i(this));
        this.authorNameView = oh5.h.a(new oo2.g(this));
        this.finderDesc = oh5.h.a(new oo2.k(this));
        this.jumpFinderView = oh5.h.a(new p(this));
        this.avatarFl = oh5.h.a(new oo2.h(this));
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
        FrameLayout jumpFinderView = getJumpFinderView();
        o.f(jumpFinderView, "<get-jumpFinderView>(...)");
        this.finderDetailLoader = new oo2.f(avatarView, authorNameView, finderDesc, avatarFl, jumpFinderView);
        gVar.f222309c = this;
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
    public final boolean enablePlay() {
        k kVar = this.snsCoverStatusProvider;
        return (kVar != null && kVar.getStatus().f274829a && isTimelineUI()) ? false : true;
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

    private final SnsFinderImageBanner getBanner() {
        return (SnsFinderImageBanner) this.banner.getValue();
    }

    private final TextView getFinderDesc() {
        return (TextView) this.finderDesc.getValue();
    }

    private final FrameLayout getJumpFinderView() {
        return (FrameLayout) this.jumpFinderView.getValue();
    }

    private final bb2 getMusicInfo(FinderObject finderObject) {
        bd2 feedBgmInfo;
        FinderObjectDesc objectDesc = FinderItem.Companion.a(finderObject, finderObject.getObjectType()).getFeedObject().getObjectDesc();
        if (objectDesc == null || (feedBgmInfo = objectDesc.getFeedBgmInfo()) == null) {
            return null;
        }
        return (bb2) feedBgmInfo.getCustom(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SnsCoverFadeImageView getThumbView() {
        return (SnsCoverFadeImageView) this.thumbView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initDetailAndPlay(FinderObject finderObject) {
        ((t0) t0.f344539d).B(new oo2.o(this, finderObject));
    }

    private final boolean isNeedMute() {
        iw3.j status;
        k kVar = this.snsCoverStatusProvider;
        return (kVar != null && (status = kVar.getStatus()) != null && status.f274829a) || b.y() || b.F(getContext(), false);
    }

    private final boolean isTimelineUI() {
        iw3.j status;
        k kVar = this.snsCoverStatusProvider;
        return (kVar == null || (status = kVar.getStatus()) == null || status.f274830b) ? false : true;
    }

    private final void loadLocalThumb(iw3.h hVar) {
        SnsCoverFadeImageView thumbView = getThumbView();
        o.f(thumbView, "<get-thumbView>(...)");
        s1 s1Var = (s1) hVar;
        String userName = s1Var.getUserName();
        o.f(userName, "getUserName(...)");
        Long lD0 = s1Var.D0();
        o.f(lD0, "getSnsObjId(...)");
        long jLongValue = lD0.longValue();
        String strE0 = s1Var.E0();
        int i16 = SnsCoverFadeImageView.f154205g;
        thumbView.p(userName, jLongValue, strE0, false);
        v.V(new q(this));
    }

    private final void pause() {
        m2.j(this.TAG, "pause", null);
        h hVar = this.musicPlayer;
        if (hVar != null) {
            hVar.pause();
        }
        getBanner().setAutoPlay(false);
        this.audioHelper.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void play() {
        m2.j(this.TAG, AssetExtension.SCENE_PLAY, null);
        getBanner().setAutoPlay(true);
        if (isNeedMute()) {
            return;
        }
        this.audioHelper.b();
        h hVar = this.musicPlayer;
        if (hVar != null) {
            hVar.play();
        }
    }

    private final h recreateMusicPlayer(FinderObject finderObject) {
        bb2 musicInfo = getMusicInfo(finderObject);
        if (musicInfo == null) {
            return null;
        }
        String string = musicInfo.getString(5);
        if (!(!(string == null || string.length() == 0))) {
            musicInfo = null;
        }
        if (musicInfo == null) {
            return null;
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((o32.g) ((n) a20.f119191qc).getValue()).p()).booleanValue() ? new uf2.g(context, musicInfo) : new d(context, musicInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetBanner(FinderObject finderObject) {
        LinkedList<q04> mediaList;
        c2 adapter = getBanner().getAdapter();
        uw4.d dVar = adapter instanceof uw4.d ? (uw4.d) adapter : null;
        if (dVar == null || (mediaList = FinderItem.Companion.a(finderObject, finderObject.getObjectType()).getMediaList()) == null) {
            return;
        }
        dVar.f376499d = mediaList;
        dVar.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupBannerInfo(FinderObject finderObject) {
        h hVar = this.musicPlayer;
        if (hVar != null) {
            if (hVar != null) {
                hVar.release();
            }
            resetBanner(finderObject);
        }
        this.musicPlayer = recreateMusicPlayer(finderObject);
        initBanner();
        v.b(this, new r(this, finderObject));
    }

    private final void updateFinderObject(iw3.h hVar, boolean z16) {
        if (!z16) {
            i4 i4Var = (i4) n0.c(i4.class);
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
        FinderObject finderObjectYg = ((w6) ((f5) n0.c(f5.class))).Yg(finderObject.getId(), finderObject.getObjectNonceId(), 123, true, false, "", new t(this, s1Var2, z16));
        if (finderObjectYg != null) {
            l4 l4VarMa = ((t4) ((p4) n0.c(p4.class))).ma();
            String userName = s1Var2.getUserName();
            o.f(userName, "getUserName(...)");
            Long lD0 = s1Var2.D0();
            o.f(lD0, "getSnsObjId(...)");
            ((v1) l4VarMa).g1(userName, lD0.longValue(), finderObjectYg);
            if (z16) {
                initDetailAndPlay(finderObjectYg);
            }
        }
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getLayoutId() {
        return R.layout.cr9;
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public int getType() {
        return 4;
    }

    public final void initBanner() {
        getBanner().getRecyclerView().setHasFixedSize(false);
        getBanner().setAdapter(new oo2.n(this));
        getBanner().setAutoPlay(false);
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void loadCover(iw3.g gVar) throws JSONException {
        iw3.i snsCoverReporter;
        o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.cover.api.ISnsCoverInfoExt");
        String str = this.TAG;
        StringBuilder sb6 = new StringBuilder("finder obj id:");
        s1 s1Var = (s1) ((iw3.h) gVar);
        sb6.append(Long.valueOf(s1Var.getFinderObject().getId()));
        m2.j(str, sb6.toString(), null);
        loadLocalThumb(s1Var);
        boolean zCoverInfoValid = coverInfoValid(s1Var);
        if (zCoverInfoValid) {
            initDetailAndPlay(s1Var.getFinderObject());
        }
        updateFinderObject(s1Var, !zCoverInfoValid);
        JSONObject jSONObject = new JSONObject();
        Long lD0 = s1Var.D0();
        o.f(lD0, "getSnsObjId(...)");
        jSONObject.put("snsid", lD0.longValue());
        jSONObject.put("url", s1Var.y0());
        jSONObject.put("finderid", w0.a(s1Var.getFinderObject().getId()));
        k kVar = this.snsCoverStatusProvider;
        if (kVar != null && (snsCoverReporter = kVar.getSnsCoverReporter()) != null) {
            ((a) snsCoverReporter).b(jSONObject.toString());
        }
        r4 r4Var = (r4) n0.c(r4.class);
        nz.r rVar = (nz.r) n0.c(nz.r.class);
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
            setupBannerInfo(finderObject);
            play();
        }
    }

    @Override // eo.c
    public void onChange(int i16) {
        m2.j(this.TAG, "focusChange " + i16, null);
        if (i16 != -1) {
            return;
        }
        pause();
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onDestroy() {
        m2.j(this.TAG, "[onDestroy]", null);
        h hVar = this.musicPlayer;
        if (hVar != null) {
            hVar.release();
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
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/snscover/SnsFinderImageBackView", "onHitSnsSpring2024Action", "(Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview$Spring2024CoverAction;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/snscover/SnsFinderImageBackView", "onHitSnsSpring2024Action", "(Lcom/tencent/mm/plugin/sns/cover/api/AbsSnsBackPreview$Spring2024CoverAction;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onPause() {
        pause();
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostClose() {
        iw3.j status;
        m2.j(this.TAG, "[onPreClose]", null);
        h hVar = this.musicPlayer;
        if (hVar != null) {
            hVar.pause();
        }
        k kVar = this.snsCoverStatusProvider;
        if ((kVar == null || (status = kVar.getStatus()) == null || status.f274830b) ? false : true) {
            getBanner().setAutoPlay(false);
        }
    }

    @Override // com.tencent.mm.feature.sns.api.ICoverStatusChanged
    public void onPostOpen() {
        m2.j(this.TAG, "[onPostOpen]", null);
        play();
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
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void onResume() {
        if (!isTimelineUI() || (isTimelineUI() && enablePlay())) {
            play();
        }
    }

    @Override // com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview, com.tencent.mm.plugin.sns.cover.api.IAbsSnsBackPreview
    public void setCoverFoldStatusProvider(k snsCoverStatusProvider) {
        o.g(snsCoverStatusProvider, "snsCoverStatusProvider");
        super.setCoverFoldStatusProvider(snsCoverStatusProvider);
        this.snsCoverStatusProvider = snsCoverStatusProvider;
        getThumbView().setSnsCoverReporter(snsCoverStatusProvider.getSnsCoverReporter());
    }
}
