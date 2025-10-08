package com.tencent.mm.plugin.finder.music;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.plugin.finder.view.w2;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import d80.f2;
import dm.g;
import e80.x0;
import e80.y0;
import f12.o2;
import fk2.k2;
import ii3.q0;
import jb0.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l00.e;
import oe2.s4;
import org.chromium.base.BaseSwitches;
import rg0.j1;
import tf2.h;
import tf2.i;
import tf2.j;
import tf2.k;
import tf2.k0;
import tf2.l;
import tf2.n;
import tf2.p;
import tf2.q;
import tf2.r;
import tf2.s;
import tf2.t;
import tf2.u;
import tw4.u7;
import up4.a;
import vi2.p4;
import wq4.ic2;
import wq4.sr2;
import xm2.oa;
import xp2.d;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001b\b\u0016\u0012\u0006\u0010i\u001a\u00020h\u0012\b\u0010k\u001a\u0004\u0018\u00010j\u00a2\u0006\u0004\bl\u0010mB#\b\u0016\u0012\u0006\u0010i\u001a\u00020h\u0012\b\u0010k\u001a\u0004\u0018\u00010j\u0012\u0006\u0010n\u001a\u00020@\u00a2\u0006\u0004\bl\u0010oR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00107\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010W\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010[\u001a\u00020H8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010J\u001a\u0004\bY\u0010L\"\u0004\bZ\u0010NR\"\u0010_\u001a\u00020@8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010B\u001a\u0004\b]\u0010D\"\u0004\b^\u0010FR$\u0010g\u001a\u0004\u0018\u00010`8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f\u00a8\u0006p"}, d2 = {"Lcom/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lxm2/oa;", "Lcom/tencent/mm/modelbase/u0;", "Ltf2/k0;", "Lcom/tencent/mm/plugin/finder/video/FinderVideoViewForTopic;", BaseSwitches.V, "Lcom/tencent/mm/plugin/finder/video/FinderVideoViewForTopic;", "getVideoView", "()Lcom/tencent/mm/plugin/finder/video/FinderVideoViewForTopic;", "setVideoView", "(Lcom/tencent/mm/plugin/finder/video/FinderVideoViewForTopic;)V", "videoView", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "w", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "getOriginFeed", "()Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "setOriginFeed", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "originFeed", "Lwq4/sr2;", "x", "Lwq4/sr2;", "getFinderBgmInfo", "()Lwq4/sr2;", "setFinderBgmInfo", "(Lwq4/sr2;)V", "finderBgmInfo", "Loe2/p4;", "y", "Loe2/p4;", "getMedia", "()Loe2/p4;", "setMedia", "(Loe2/p4;)V", "media", "", "z", "Z", "isFirstClickPlay", "()Z", "setFirstClickPlay", "(Z)V", "Lcom/tencent/mm/ui/widget/dialog/r3;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tencent/mm/ui/widget/dialog/r3;", "getDialog", "()Lcom/tencent/mm/ui/widget/dialog/r3;", "setDialog", "(Lcom/tencent/mm/ui/widget/dialog/r3;)V", "dialog", "B", "getDownloadFinish", "setDownloadFinish", "downloadFinish", "Lii3/q0;", "C", "Lii3/q0;", "getAudioInfo", "()Lii3/q0;", "setAudioInfo", "(Lii3/q0;)V", "audioInfo", "", "D", "I", "getType", "()I", "setType", "(I)V", "type", "", ExifInterface.LONGITUDE_EAST, "Ljava/lang/String;", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "Lcom/tencent/mm/plugin/finder/music/FinderImgFeedMusicTag;", "F", "Lcom/tencent/mm/plugin/finder/music/FinderImgFeedMusicTag;", "getBgmPlayBtn", "()Lcom/tencent/mm/plugin/finder/music/FinderImgFeedMusicTag;", "setBgmPlayBtn", "(Lcom/tencent/mm/plugin/finder/music/FinderImgFeedMusicTag;)V", "bgmPlayBtn", "G", "getAudioPath", "setAudioPath", "audioPath", "H", "getTabType", "setTabType", "tabType", "Landroid/view/View$OnClickListener;", "K", "Landroid/view/View$OnClickListener;", "getCurrentListener", "()Landroid/view/View$OnClickListener;", "setCurrentListener", "(Landroid/view/View$OnClickListener;)V", "currentListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFollowTopicHeaderView extends ConstraintLayout implements oa, u0, k0 {
    public static final /* synthetic */ int R = 0;

    /* renamed from: A, reason: from kotlin metadata */
    public r3 dialog;

    /* renamed from: B, reason: from kotlin metadata */
    public volatile boolean downloadFinish;

    /* renamed from: C, reason: from kotlin metadata */
    public q0 audioInfo;

    /* renamed from: D, reason: from kotlin metadata */
    public int type;

    /* renamed from: E, reason: from kotlin metadata */
    public String filePath;

    /* renamed from: F, reason: from kotlin metadata */
    public FinderImgFeedMusicTag bgmPlayBtn;

    /* renamed from: G, reason: from kotlin metadata */
    public String audioPath;

    /* renamed from: H, reason: from kotlin metadata */
    public int tabType;
    public ic2 I;

    /* renamed from: J, reason: collision with root package name */
    public p4 f114509J;

    /* renamed from: K, reason: from kotlin metadata */
    public View.OnClickListener currentListener;
    public final View.OnClickListener L;
    public final View.OnClickListener M;
    public final View.OnClickListener N;
    public final View.OnClickListener P;
    public final View.OnClickListener Q;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public FinderVideoViewForTopic videoView;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public FinderItem originFeed;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public sr2 finderBgmInfo;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public oe2.p4 media;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public boolean isFirstClickPlay;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowTopicHeaderView(Context context) throws Resources.NotFoundException {
        super(context);
        o.g(context, "context");
        this.isFirstClickPlay = true;
        this.filePath = "";
        this.audioPath = "";
        this.L = new s(this);
        this.M = new q(this);
        this.N = new r(this);
        this.P = new p(this);
        this.Q = new h(this);
        C(context);
    }

    public final void A(s4 s4Var) throws Throwable {
        sr2 sr2Var = this.finderBgmInfo;
        if (sr2Var != null) {
            String string = sr2Var.getString(2);
            if (string == null || string.length() == 0) {
                j9 j9Var = j9.f96800a;
                String string2 = sr2Var.getString(3);
                if (string2 == null) {
                    string2 = "emptyid_" + System.currentTimeMillis();
                }
                o.d(string2);
                String strD = j9Var.d(string2);
                if (E(strD)) {
                    m2.j("FinderFollowTopicHeaderView", "audio length = " + ((a.f(strD) / 1024.0f) / 1024.0f) + 'M', null);
                    this.audioPath = strD;
                    return;
                }
                m2.j("FinderFollowTopicHeaderView", "audio:" + strD + " track no exist", null);
                if (!((o2) ((v) n0.c(v.class))).sa(s4Var.getPath(), strD)) {
                    m2.j("FinderFollowTopicHeaderView", "[SimpleAudioExtractor] false", null);
                    co.a.makeText(getContext(), R.string.cxq, 0).show();
                    this.downloadFinish = false;
                    View viewFindViewById = findViewById(R.id.gac);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.Q);
                    }
                    g0.INSTANCE.B(1530L, 0L, 1L);
                    return;
                }
                m2.j("FinderFollowTopicHeaderView", "[SimpleAudioExtractor] true", null);
                m2.j("FinderFollowTopicHeaderView", "audio length = " + ((a.f(strD) / 1024.0f) / 1024.0f) + 'M', null);
                ((f2) ((y0) n0.c(y0.class))).getClass();
                x0 x0VarA = MultiMediaVideoChecker.f147146a.a(strD);
                if (x0VarA != null && x0VarA.f219713d != 0) {
                    this.audioPath = strD;
                    return;
                }
                m2.j("FinderFollowTopicHeaderView", "no audio track", null);
                this.downloadFinish = false;
                View viewFindViewById2 = findViewById(R.id.gac);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(this.Q);
                }
            }
        }
    }

    @Override // xm2.oa
    public void B(int i16, int i17, s4 video) {
        o.g(video, "video");
        m2.j("FinderFollowTopicHeaderView", "[onProgressDownload] offset:" + i16 + ',' + i17, null);
    }

    public final void C(Context context) throws Resources.NotFoundException {
        ad.b(context).inflate(R.layout.f44911aj1, (ViewGroup) this, true);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.f36490c9);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
        this.videoView = (FinderVideoViewForTopic) findViewById(R.id.p0x);
        oj.o0(((TextView) findViewById(R.id.gag)).getPaint(), 0.8f);
        j1.d().a(7289, this);
        this.f114509J = new p4((AppCompatActivity) context);
        k2.N(k2.f230402a, findViewById(R.id.gac), "shoot_one", 0, null, null, 28, null);
    }

    @Override // xm2.oa
    public void D(int i16, s4 video, g gVar) throws Throwable {
        o.g(video, "video");
        m2.j("FinderFollowTopicHeaderView", "[onFinishDownload] videoPath = " + video.getPath(), null);
        this.downloadFinish = i16 == 0;
        if (!this.downloadFinish) {
            co.a.makeText(getContext(), R.string.cxq, 0).show();
            g0.INSTANCE.B(1530L, 1L, 1L);
            return;
        }
        if (this.finderBgmInfo != null) {
            A(video);
            r3 r3Var = this.dialog;
            if (r3Var != null && r3Var.isShowing()) {
                r3 r3Var2 = this.dialog;
                if (r3Var2 != null) {
                    r3Var2.dismiss();
                }
                ah0.v.V(new i(this));
            }
            m2.j("FinderFollowTopicHeaderView", "[onFinishDownload] ret = " + i16 + ",fileExist = " + a.b(video.getPath()) + ",fileSize = " + a.f(video.getPath()), null);
        }
    }

    public final boolean E(String str) {
        return a.b(str) && a.f(str) > 0;
    }

    public void F() {
        String stringExtra;
        r3 r3Var;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent == null || (stringExtra = intent.getStringExtra("KEY_FOLLOW_ID")) == null) {
            stringExtra = "";
        }
        boolean z16 = false;
        int intExtra = intent != null ? intent.getIntExtra("key_from_comment_scene", 0) : 0;
        if (intent != null) {
            intent.putExtra("key_ref_feed_id", ah0.v.Y(stringExtra));
        }
        if (intent != null) {
            intent.putExtra("key_ref_comment_scene", intExtra);
        }
        k2 k2Var = k2.f230402a;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        k2.M(k2Var, context2, 41, null, 0L, 0, 28, null);
        m mVarC = n0.c(e.class);
        o.f(mVarC, "getService(...)");
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        int iW4 = e.W4((e) mVarC, context3, null, 2, null);
        if (iW4 == 1) {
            u7.makeText(getContext(), R.string.erh, 0).show();
            return;
        }
        if (iW4 == 2) {
            w2 w2Var = new w2(getContext());
            w2Var.f(R.layout.f44912aj2);
            w2Var.f125216f.findViewById(R.id.b5d).setOnClickListener(new t(w2Var));
            w2Var.f125216f.findViewById(R.id.f40608cm1).setOnClickListener(new u(this, w2Var));
            w2Var.i();
            return;
        }
        if (iW4 == 4) {
            u7.makeText(getContext(), R.string.chi, 0).show();
            return;
        }
        if (iW4 == 5) {
            u7.makeText(getContext(), R.string.f3m, 0).show();
            return;
        }
        if (!this.downloadFinish) {
            r3 r3Var2 = this.dialog;
            if (r3Var2 == null) {
                this.dialog = r3.g(getContext(), getContext().getString(R.string.cxo), true, 2, null);
                return;
            }
            if (r3Var2 != null && !r3Var2.isShowing()) {
                z16 = true;
            }
            if (!z16 || (r3Var = this.dialog) == null) {
                return;
            }
            r3Var.show();
            return;
        }
        if (d.f425846a.a("post")) {
            return;
        }
        k2Var.V(k2Var.i(getContext(), 6, false));
        p4 p4Var = this.f114509J;
        if (p4Var != null && !p4Var.D3(new j(this), new k(this))) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        String str = j1.b().j() + '_' + System.currentTimeMillis();
        k2Var.S(str, null);
        m mVarC2 = n0.c(w00.e.class);
        o.f(mVarC2, "getService(...)");
        Context context4 = getContext();
        o.f(context4, "getContext(...)");
        i1 i1VarN5 = w00.e.n5((w00.e) mVarC2, context4, null, 6, 2, null);
        i1VarN5.f198461i = l.f364222d;
        i1VarN5.f198469q = new tf2.m(this, str);
        i1VarN5.f198453d = n.f364227d;
        i1VarN5.u();
    }

    public final q0 getAudioInfo() {
        return this.audioInfo;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final FinderImgFeedMusicTag getBgmPlayBtn() {
        return this.bgmPlayBtn;
    }

    public final View.OnClickListener getCurrentListener() {
        return this.currentListener;
    }

    public final r3 getDialog() {
        return this.dialog;
    }

    public final boolean getDownloadFinish() {
        return this.downloadFinish;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final sr2 getFinderBgmInfo() {
        return this.finderBgmInfo;
    }

    public final oe2.p4 getMedia() {
        return this.media;
    }

    public final FinderItem getOriginFeed() {
        return this.originFeed;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public final int getType() {
        return this.type;
    }

    public final FinderVideoViewForTopic getVideoView() {
        return this.videoView;
    }

    @Override // xm2.oa
    public void m(s4 video) {
        o.g(video, "video");
        m2.j("FinderFollowTopicHeaderView", "[onStartDownload]", null);
    }

    @Override // xm2.oa
    public void o(String mediaId, int i16, int i17) {
        o.g(mediaId, "mediaId");
        m2.j("FinderFollowTopicHeaderView", "[checkVideoDataAvailable]", null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = false;
        if (n1Var != null && n1Var.getType() == 7289) {
            z16 = true;
        }
        if (z16) {
            v0 reqResp = n1Var.getReqResp();
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            Object obj = oVar != null ? oVar.f66621b.f66604a : null;
            ic2 ic2Var = obj instanceof ic2 ? (ic2) obj : null;
            p4 p4Var = this.f114509J;
            if (p4Var != null) {
                p4Var.onSceneEnd(i16, i17, str, n1Var);
            }
            if (i16 == 0 && i17 == 0) {
                this.I = ic2Var;
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        WeImageView weImageView;
        super.onWindowFocusChanged(z16);
        if (z16) {
            return;
        }
        if ((o.b(this.currentListener, this.M) || o.b(this.currentListener, this.P)) && (weImageView = (WeImageView) findViewById(R.id.ftl)) != null) {
            weImageView.performClick();
        }
    }

    @Override // xm2.oa
    public void q(s4 video, dm.n nVar, g gVar) {
        o.g(video, "video");
        m2.j("FinderFollowTopicHeaderView", "[onStopDownload]", null);
    }

    public final void setAudioInfo(q0 q0Var) {
        this.audioInfo = q0Var;
    }

    public final void setAudioPath(String str) {
        o.g(str, "<set-?>");
        this.audioPath = str;
    }

    public final void setBgmPlayBtn(FinderImgFeedMusicTag finderImgFeedMusicTag) {
        this.bgmPlayBtn = finderImgFeedMusicTag;
    }

    public final void setCurrentListener(View.OnClickListener onClickListener) {
        this.currentListener = onClickListener;
    }

    public final void setDialog(r3 r3Var) {
        this.dialog = r3Var;
    }

    public final void setDownloadFinish(boolean z16) {
        this.downloadFinish = z16;
    }

    public final void setFilePath(String str) {
        o.g(str, "<set-?>");
        this.filePath = str;
    }

    public final void setFinderBgmInfo(sr2 sr2Var) {
        this.finderBgmInfo = sr2Var;
    }

    public final void setFirstClickPlay(boolean z16) {
        this.isFirstClickPlay = z16;
    }

    public final void setMedia(oe2.p4 p4Var) {
        this.media = p4Var;
    }

    public final void setOriginFeed(FinderItem finderItem) {
        this.originFeed = finderItem;
    }

    public final void setTabType(int i16) {
        this.tabType = i16;
    }

    public final void setType(int i16) {
        this.type = i16;
    }

    public final void setVideoView(FinderVideoViewForTopic finderVideoViewForTopic) {
        this.videoView = finderVideoViewForTopic;
    }

    @Override // xm2.oa
    public void z(int i16, int i17, s4 video, boolean z16) {
        o.g(video, "video");
        m2.j("FinderFollowTopicHeaderView", "[onMoovReadyDownload]", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowTopicHeaderView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        o.g(context, "context");
        this.isFirstClickPlay = true;
        this.filePath = "";
        this.audioPath = "";
        this.L = new s(this);
        this.M = new q(this);
        this.N = new r(this);
        this.P = new p(this);
        this.Q = new h(this);
        C(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowTopicHeaderView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.isFirstClickPlay = true;
        this.filePath = "";
        this.audioPath = "";
        this.L = new s(this);
        this.M = new q(this);
        this.N = new r(this);
        this.P = new p(this);
        this.Q = new h(this);
        C(context);
    }
}
