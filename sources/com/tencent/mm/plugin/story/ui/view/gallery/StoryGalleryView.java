package com.tencent.mm.plugin.story.ui.view.gallery;

import ah0.v;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v1;
import bv4.n0;
import c24.l;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.api.AbsStoryGallery;
import com.tencent.mm.plugin.story.ui.layout.AvatarLayoutManager;
import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import com.tencent.mm.vfs.w6;
import di5.a;
import g24.e;
import g24.g;
import g24.x;
import j24.a1;
import j24.b0;
import j24.d;
import j24.d0;
import j24.e0;
import j24.f;
import j24.f0;
import j24.g0;
import j24.h0;
import j24.i0;
import j24.j2;
import j24.k1;
import j24.o0;
import j24.o1;
import j24.p;
import j24.p0;
import j24.q;
import j24.q0;
import j24.r0;
import j24.s0;
import j24.t0;
import j24.u0;
import j24.u1;
import j24.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o35.a0;
import ph5.c0;
import q14.h;
import q14.k;
import rg0.j1;
import v14.b;
import v14.c;
import v14.j;
import xv.z;
import y45.n;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002D\u0006J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010R\u0017\u0010\u0018\u001a\u00020\u00138\u0006\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR'\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 8\u0006\u00a2\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u00105\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00109\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104R\u0016\u0010:\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b:\u0010'R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b<\u0010=R\"\u0010?\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010'\u001a\u0004\b?\u0010)\"\u0004\b@\u0010+R\"\u0010B\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010'\u001a\u0004\bB\u0010)\"\u0004\bC\u0010+\u00a8\u0006E"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView;", "Lcom/tencent/mm/plugin/story/api/AbsStoryGallery;", "", "dataSeed", "Loh5/f0;", "setDataInternal", "Lj24/r0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setGalleryScaleListener", "setDataSeed", "Lq14/h;", "setStoryBrowseUIListener", "", "position", "setCurrentVItem", "setCurrentHItem", "", "canScale", "setCanDragScale", "Lq14/k;", "d", "Lq14/k;", "getGalleryType", "()Lq14/k;", "galleryType", "e", "I", "getExpectPos", "()I", "expectPos", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "getCheckedFavList", "()Ljava/util/ArrayList;", "checkedFavList", "g", "Z", "getDeleteWhenFirstEmpty", "()Z", "setDeleteWhenFirstEmpty", "(Z)V", "deleteWhenFirstEmpty", "", "value", "h", "Ljava/lang/String;", "getChatRoom", "()Ljava/lang/String;", "setChatRoom", "(Ljava/lang/String;)V", "chatRoom", "i", "getSessionId", "setSessionId", "sessionId", "mIsActive", "Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryHolderView;", "holderView", "Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryHolderView;", "p0", "isNeedReset", "setNeedReset", "x0", "isFirstPost", "setFirstPost", "j24/q0", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryGalleryView extends AbsStoryGallery {

    /* renamed from: l1 */
    public static final /* synthetic */ int f162191l1 = 0;
    public l A;
    public boolean B;
    public h C;
    public boolean D;
    public boolean E;
    public final View F;
    public boolean G;
    public boolean H;
    public r0 I;

    /* renamed from: J */
    public final a0 f162192J;
    public final a K;
    public final GalleryVerticalControlView L;
    public d M;
    public r3 N;
    public final j2 P;
    public final p Q;
    public boolean R;
    public final di5.p S;
    public final a1 T;
    public int U;
    public boolean V;
    public z14.h W;

    /* renamed from: d, reason: from kotlin metadata */
    public final k galleryType;

    /* renamed from: e, reason: from kotlin metadata */
    public final int expectPos;

    /* renamed from: f, reason: from kotlin metadata */
    public final ArrayList checkedFavList;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean deleteWhenFirstEmpty;

    /* renamed from: h, reason: from kotlin metadata */
    public String chatRoom;
    private final GalleryHolderView holderView;

    /* renamed from: i, reason: from kotlin metadata */
    public String sessionId;

    /* renamed from: m */
    public final TextView f162199m;
    private boolean mIsActive;

    /* renamed from: n */
    public StoryGalleryItemView f162200n;

    /* renamed from: o */
    public final FrameLayout f162201o;

    /* renamed from: p */
    public RecyclerView f162202p;

    /* renamed from: p0, reason: from kotlin metadata */
    public boolean isNeedReset;

    /* renamed from: q */
    public GalleryHorizontalControlView f162204q;

    /* renamed from: r */
    public x f162205r;

    /* renamed from: s */
    public final v1 f162206s;

    /* renamed from: t */
    public final w f162207t;

    /* renamed from: u */
    public int f162208u;

    /* renamed from: v */
    public int f162209v;

    /* renamed from: w */
    public float f162210w;

    /* renamed from: x */
    public final j24.k f162211x;

    /* renamed from: x0, reason: from kotlin metadata */
    public boolean isFirstPost;

    /* renamed from: y */
    public final GalleryRecyclerView f162213y;

    /* renamed from: y0 */
    public final Runnable f162214y0;

    /* renamed from: z */
    public final ArrayList f162215z;

    static {
        new q0(null);
    }

    public /* synthetic */ StoryGalleryView(Context context, k kVar, int i16, boolean z16, ArrayList arrayList, int i17, i iVar) {
        this(context, kVar, (i17 & 4) != 0 ? 0 : i16, (i17 & 8) != 0 ? false : z16, (i17 & 16) != 0 ? new ArrayList() : arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:719:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:836:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:842:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:847:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:853:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x082d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void s(com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView r35, int r36, android.view.View r37) {
        /*
            Method dump skipped, instructions count: 2115
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView.s(com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView, int, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setDataInternal(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView.setDataInternal(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void t(com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView r6, int r7, androidx.recyclerview.widget.RecyclerView r8, com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView r9) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView.t(com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView, int, androidx.recyclerview.widget.RecyclerView, com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView):void");
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void a(PullDownListView pullDownListView) {
        f fVar = new f();
        fVar.f276297c = this;
        fVar.f276296b = pullDownListView;
        a0 a0Var = this.f162192J;
        a0Var.getClass();
        a0Var.f316375k.add(fVar);
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void b() {
        l lVar = this.A;
        if (lVar != null) {
            lVar.f();
        }
        y();
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public boolean c() {
        boolean z16;
        d24.d.f207627a.a(10);
        StoryGalleryItemView storyGalleryItemView = this.f162200n;
        boolean z17 = true;
        if (storyGalleryItemView == null) {
            z16 = false;
        } else if (s14.f.f351463b.f()) {
            StoryMsgView storyMsgView = storyGalleryItemView.msgView;
            if (storyMsgView.f162126i.getVisibility() == 0) {
                if (storyMsgView.commentInputView.getInputType() != -1) {
                    storyMsgView.commentInputView.b();
                } else if (storyMsgView.commentInputView.getVisibility() == 0 && storyMsgView.f162132r) {
                    storyMsgView.commentInputView.setVisibility(8);
                } else {
                    storyMsgView.a();
                }
                z16 = true;
            }
            z16 = false;
        } else {
            StoryCommentView storyCommentView = storyGalleryItemView.commentView;
            int i16 = storyCommentView.f162081u;
            if (i16 == 1 || i16 == 3 || i16 == 5) {
                storyCommentView.f(2);
                z16 = true;
            }
            z16 = false;
        }
        if (z16 || !this.mIsActive) {
            return z16;
        }
        h hVar = this.C;
        if (hVar != null) {
            hVar.Y0();
        }
        if (!z16 && !this.mIsActive) {
            z17 = false;
        }
        return z17;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return this.mIsActive;
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void d(int i16) {
        if (this.galleryType == k.SelfTabGallery && this.holderView.getVisibility() == 0) {
            GalleryHolderView galleryHolderView = this.holderView;
            galleryHolderView.getClass();
            float fMin = Math.min(1.0f, Math.abs(i16) / Math.abs(galleryHolderView.initMargin));
            LinearLayout linearLayout = galleryHolderView.f162150d;
            linearLayout.setAlpha(1 - fMin);
            galleryHolderView.f162152f.setAlpha(fMin);
            linearLayout.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0087  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void e() {
        Object next;
        StringBuilder sb6 = new StringBuilder("LogStory, onDestroy ");
        sb6.append(hashCode());
        sb6.append(" galleryType:");
        sb6.append(this.galleryType);
        sb6.append(" videoViewMgr ");
        j2 j2Var = this.P;
        sb6.append(j2Var);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        LinkedList linkedList = j.f377858a;
        LinkedList linkedList2 = j.f377858a;
        Iterator it = linkedList2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (o.b(this, ((WeakReference) next).get())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        WeakReference weakReference = (WeakReference) next;
        if (weakReference != null) {
            linkedList2.remove(weakReference);
        }
        m2.j("MicroMsg.GalleryMgr", "GalleryMgr unregister " + this + ' ' + linkedList2.size(), null);
        if (linkedList2.size() <= 1) {
            c cVar = new c();
            j.f377859b = cVar;
            v.K("cleanCacheFiles", true, new b(cVar));
        }
        l lVar = this.A;
        if (lVar != null) {
            lVar.d();
        }
        StoryGalleryItemView storyGalleryItemView = this.f162200n;
        if (storyGalleryItemView != null && !s14.f.f351463b.f()) {
            StoryCommentView storyCommentView = storyGalleryItemView.commentView;
            storyCommentView.f162067d.a();
            storyCommentView.F.clear();
            storyCommentView.B.clear();
            i24.a aVar = storyCommentView.f162084x;
            if (aVar != null) {
                aVar.dismiss();
            }
        }
        if (j2Var != null) {
            m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "onUIDestroy " + j2Var.hashCode(), null);
            j2Var.f276337g = false;
            j2Var.c(null, true);
            j2Var.f276336f = null;
            j2Var.f276331a = null;
            if (j2Var.f276339i) {
                j2Var.f276338h.a();
                j2Var.f276339i = false;
            }
            j2Var.f276342l.dead();
        }
        u1 u1Var = u1.f276415a;
        m2.o("MicroMsg.StoryVideoPreloadMgr", "cancelAllPreloadTask", new Object[0]);
        Map map = u1.f276420f;
        for (String str : map.keySet()) {
            m2.j("MicroMsg.StoryVideoPreloadMgr", "cancelAllPreloadTask " + str, null);
            ((wv.l) ((z) n0.c(z.class))).ga(str);
        }
        map.clear();
        u1.f276421g.clear();
        u1.f276425k = new o1(new ArrayList(), 0, 0, null, false, 16, null);
        u1.f276423i.clear();
        x14.l lVar2 = x14.l.f419421d;
        di5.p listener = this.S;
        o.g(listener, "listener");
        x14.l.f419432r.remove(listener);
        u1 u1Var2 = u1.f276415a;
        int recentAverageSpeed = CdnLogic.getRecentAverageSpeed(2);
        m2.j("MicroMsg.StoryGalleryView", "onDestroy speed " + recentAverageSpeed + ' ', null);
        d24.b bVar = d24.b.f207609a;
        long j16 = d24.b.f207612d;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        m2.j("MicroMsg.StoryBrowseDetailIDKeyStat", "cur speed " + recentAverageSpeed + " cur: " + jCurrentTimeMillis, null);
        if (jCurrentTimeMillis > 5000) {
            if (recentAverageSpeed < 10) {
                bVar.b(998L, 82L, 1L);
            } else if (recentAverageSpeed < 100) {
                bVar.b(998L, 83L, 1L);
            } else if (recentAverageSpeed < 200) {
                bVar.b(998L, 89L, 1L);
            } else if (recentAverageSpeed < 250) {
                bVar.b(998L, 84L, 1L);
            } else if (recentAverageSpeed < 450) {
                bVar.b(998L, 85L, 1L);
            } else if (recentAverageSpeed < 900) {
                bVar.b(998L, 86L, 1L);
            } else if (recentAverageSpeed < 1350) {
                bVar.b(998L, 87L, 1L);
            } else if (recentAverageSpeed < 1800) {
                bVar.b(998L, 88L, 1L);
            }
        }
        p pVar = this.Q;
        x3.l(pVar.f276385f);
        pVar.f276380a.removeView(pVar.f276386g);
        pVar.f276381b.U0(pVar.f276384e);
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void f(int i16) {
        if (this.galleryType == k.SelfTabGallery && this.holderView.getVisibility() == 0) {
            GalleryHolderView galleryHolderView = this.holderView;
            galleryHolderView.getClass();
            float fMin = 1 - Math.min(Math.abs(i16) / is4.a.b(galleryHolderView.getContext(), 16), 1.0f);
            galleryHolderView.f162152f.setAlpha(fMin);
            galleryHolderView.f162155i = fMin;
        }
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void g(int i16) {
        if (this.galleryType == k.SelfTabGallery && this.holderView.getVisibility() == 0) {
            GalleryHolderView galleryHolderView = this.holderView;
            galleryHolderView.getClass();
            float fMin = Math.min(Math.abs(i16) / Math.abs(galleryHolderView.initMargin), 1.0f);
            LinearLayout linearLayout = galleryHolderView.f162150d;
            linearLayout.setAlpha(fMin);
            galleryHolderView.f162152f.setAlpha(1 - fMin);
            linearLayout.setVisibility(0);
        }
    }

    public final String getChatRoom() {
        return this.chatRoom;
    }

    public final ArrayList<Long> getCheckedFavList() {
        return this.checkedFavList;
    }

    public final boolean getDeleteWhenFirstEmpty() {
        return this.deleteWhenFirstEmpty;
    }

    public final int getExpectPos() {
        return this.expectPos;
    }

    public final k getGalleryType() {
        return this.galleryType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void h() {
        StringBuilder sb6 = new StringBuilder("LogStory: onPause ");
        sb6.append(hashCode());
        sb6.append(" galleryType:");
        sb6.append(this.galleryType);
        sb6.append(" videoViewMgr ");
        j2 j2Var = this.P;
        sb6.append(j2Var);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        l lVar = this.A;
        if (lVar != null) {
            lVar.j();
        }
        if (j2Var != null) {
            m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "onUIPause " + j2Var.hashCode(), null);
            j2Var.c(null, true);
            if (j2Var.f276339i) {
                j2Var.f276338h.a();
                j2Var.f276339i = false;
            }
        }
        StoryGalleryItemView storyGalleryItemView = this.f162200n;
        if (storyGalleryItemView != null && !s14.f.f351463b.f()) {
            StoryCommentView storyCommentView = storyGalleryItemView.commentView;
            storyCommentView.getClass();
            m2.j("MicroMsg.StoryCommentView", "LogStory: pause", null);
            storyCommentView.f162067d.a();
        }
        d dVar = this.M;
        if (dVar != null) {
            dVar.dismiss();
        }
        d24.d.f207627a.a(11);
        x14.l lVar2 = x14.l.f419421d;
        w6.S(x14.l.f419423f, x14.l.f419426i.toByteArray());
        y();
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void i() {
        ArrayList arrayList = this.f162215z;
        if (arrayList.size() == 1 && ((ArrayList) arrayList.get(0)).isEmpty()) {
            x();
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.F, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.addListener(new t0(this));
            objectAnimatorOfFloat.start();
        }
        if (this.galleryType == k.SelfTabGallery && this.holderView.getVisibility() == 0) {
            GalleryHolderView galleryHolderView = this.holderView;
            galleryHolderView.getClass();
            AnimatorSet animatorSet = new AnimatorSet();
            TextView textView = galleryHolderView.f162152f;
            float[] fArr = {textView.getAlpha(), galleryHolderView.f162155i};
            LinearLayout linearLayout = galleryHolderView.f162150d;
            animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "alpha", fArr), ObjectAnimator.ofFloat(linearLayout, "alpha", linearLayout.getAlpha(), 0.0f));
            animatorSet.setDuration(100L);
            animatorSet.start();
        }
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void j() {
        x();
        if (this.galleryType == k.SelfTabGallery && this.holderView.getVisibility() == 0) {
            GalleryHolderView galleryHolderView = this.holderView;
            galleryHolderView.getClass();
            AnimatorSet animatorSet = new AnimatorSet();
            TextView textView = galleryHolderView.f162152f;
            float[] fArr = {textView.getAlpha(), 0.0f};
            LinearLayout linearLayout = galleryHolderView.f162150d;
            animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "alpha", fArr), ObjectAnimator.ofFloat(linearLayout, "alpha", linearLayout.getAlpha(), 1.0f));
            animatorSet.setDuration(100L);
            animatorSet.start();
        }
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void k() {
        StoryGalleryItemView storyGalleryItemView;
        StoryVideoView storyVideoView;
        StringBuilder sb6 = new StringBuilder("LogStory: onResume ");
        sb6.append(hashCode());
        sb6.append(", galleryType:");
        sb6.append(this.galleryType);
        sb6.append(" videoViewMgr ");
        j2 j2Var = this.P;
        sb6.append(j2Var);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        l lVar = this.A;
        if (lVar != null) {
            lVar.k();
        }
        z14.h hVar = this.W;
        if (hVar != null) {
            hVar.a();
        }
        z14.h hVar2 = this.W;
        if (hVar2 != null) {
            hVar2.b();
        }
        if (j2Var != null && (storyVideoView = j2Var.f276331a) != null) {
            storyVideoView.g();
        }
        StoryGalleryItemView storyGalleryItemView2 = this.f162200n;
        if (storyGalleryItemView2 != null && !s14.f.f351463b.f()) {
            StoryCommentView storyCommentView = storyGalleryItemView2.commentView;
            storyCommentView.getClass();
            m2.j("MicroMsg.StoryCommentView", "LogStory: resume", null);
            if (storyCommentView.f162072i.getVisibility() == 0 && storyCommentView.f162081u == 2) {
                CommentsContainer commentsContainer = storyCommentView.f162067d;
                if (commentsContainer.isPause) {
                    commentsContainer.c();
                }
            }
        }
        boolean z16 = x8.f182599a;
        d24.c.f207617b = System.currentTimeMillis();
        d24.b bVar = d24.b.f207609a;
        System.currentTimeMillis();
        if (!this.mIsActive || (storyGalleryItemView = this.f162200n) == null) {
            return;
        }
        storyGalleryItemView.b();
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void l() {
        m2.j("MicroMsg.StoryGalleryView", "LogStory, onStart " + hashCode() + " galleryType:" + this.galleryType, null);
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void m() {
        m2.j("MicroMsg.StoryGalleryView", "LogStory, onStop:" + hashCode(), null);
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void n(boolean z16) {
        l lVar;
        StringBuilder sb6 = new StringBuilder("LogStory: onSwitchImageMode videoViewMgr ");
        j2 j2Var = this.P;
        sb6.append(j2Var);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        this.f162213y.setActive(false);
        this.mIsActive = false;
        if (this.isNeedReset && this.D && (lVar = this.A) != null) {
            lVar.f();
        }
        StoryGalleryItemView storyGalleryItemView = this.f162200n;
        if (storyGalleryItemView != null) {
            if (s14.f.f351463b.f()) {
                StoryMsgView storyMsgView = storyGalleryItemView.msgView;
                storyMsgView.f162128n.setVisibility(8);
                if (storyMsgView.f162126i.getVisibility() != 8) {
                    storyMsgView.a();
                }
            } else {
                StoryCommentView storyCommentView = storyGalleryItemView.commentView;
                storyCommentView.f(2);
                storyCommentView.I = false;
                storyCommentView.d();
            }
        }
        if (j2Var != null) {
            j2Var.e(true, z16);
        }
        setEnabled(false);
        l lVar2 = this.A;
        if (lVar2 != null) {
            lVar2.g(0);
        }
        if (this.galleryType == k.SelfTabGallery && this.holderView.getVisibility() == 0) {
            GalleryHolderView galleryHolderView = this.holderView;
            galleryHolderView.f162150d.setVisibility(4);
            galleryHolderView.f162152f.setVisibility(0);
        }
        z(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x017a  */
    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView.o(boolean, boolean):void");
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void p() throws Resources.NotFoundException {
        y2 y2Var = this.galleryType == k.ProfileGallery ? y2.USERINFO_STORY_PULL_DOWN_PROFILE_FIRST_BOOLEAN_SYNC : null;
        if (y2Var == null || j1.u().d().o(y2Var, false)) {
            return;
        }
        TextView textView = this.f162199m;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        nk.j(getContext());
        marginLayoutParams.topMargin = -getTop();
        textView.setLayoutParams(marginLayoutParams);
        textView.setVisibility(0);
        String string = getResources().getString(R.string.jn7);
        o.f(string, "getString(...)");
        int currentTextColor = textView.getCurrentTextColor();
        Context context = a3.f181960a;
        Drawable drawableE = gk.e(context, R.raw.story_downward_arrow, currentTextColor);
        drawableE.setBounds(0, 0, is4.a.b(context, 14), is4.a.b(context, 20));
        n nVar = new n(drawableE, 1);
        SpannableString spannableString = new SpannableString("#" + ((Object) string));
        spannableString.setSpan(nVar, 0, 1, 17);
        textView.setText(spannableString);
    }

    public final void setCanDragScale(boolean z16) {
    }

    public final void setChatRoom(String str) {
        this.chatRoom = str;
        this.L.setChatRoom(str);
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void setCurrentHItem(int i16) {
        RecyclerView recyclerView = this.f162202p;
        if (recyclerView != null) {
            recyclerView.post(new j24.j1(this, i16));
        }
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void setCurrentVItem(int i16) {
        GalleryRecyclerView galleryRecyclerView = this.f162213y;
        if (galleryRecyclerView != null) {
            galleryRecyclerView.post(new k1(i16, this));
        }
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void setDataSeed(Object obj) {
        k kVar = k.SelfGallery;
        k kVar2 = this.galleryType;
        this.D = kVar2 == kVar || kVar2 == k.SelfTabGallery || kVar2 == k.HistoryGallery || kVar2 == k.FavSelfStoryGallery;
        setDataInternal(obj);
    }

    public final void setDeleteWhenFirstEmpty(boolean z16) {
        this.deleteWhenFirstEmpty = z16;
    }

    public final void setFirstPost(boolean z16) {
        this.isFirstPost = z16;
    }

    public final void setGalleryScaleListener(r0 listener) {
        o.g(listener, "listener");
        this.I = listener;
        k kVar = k.MultiUserGallery;
        a0 a0Var = this.f162192J;
        k kVar2 = this.galleryType;
        if (kVar2 == kVar || kVar2 == k.HistoryGallery || kVar2 == k.FavSelfStoryGallery || kVar2 == k.FavOtherStoryGallery) {
            j24.h hVar = new j24.h();
            hVar.f276315a = this;
            a0Var.getClass();
            a0Var.f316375k.add(hVar);
        }
        q qVar = new q(this, listener);
        a0Var.getClass();
        a0Var.f316375k.add(qVar);
    }

    public final void setNeedReset(boolean z16) {
        this.isNeedReset = z16;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    @Override // com.tencent.mm.plugin.story.api.AbsStoryGallery
    public void setStoryBrowseUIListener(h hVar) {
        if (hVar != null) {
            this.C = hVar;
        }
    }

    public final void u(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
        } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(14);
        }
    }

    public final void v(int i16, int i17) {
        ArrayList arrayList = this.f162215z;
        if (arrayList.size() <= i16 || ((ArrayList) arrayList.get(i16)).size() <= i17) {
            return;
        }
        m2.o("MicroMsg.StoryGalleryView", "checkDoPreloadBeforeEnterGallery", new Object[0]);
        if (((ArrayList) arrayList.get(i16)).size() <= i17 || x8.K0(((z14.f) ((ArrayList) arrayList.get(i16)).get(i17)).f441069e.f441080f.f413919f)) {
            return;
        }
        m2.j("MicroMsg.StoryGalleryView", "checkDoPreloadBeforeEnterGallery, add [" + i16 + ',' + i17 + "] item", null);
        u1.b(u1.f276415a, c0.d(((z14.f) ((ArrayList) arrayList.get(i16)).get(i17)).f441069e), 0, 2, null);
    }

    public void w() {
        boolean zW = oj.w();
        FrameLayout frameLayout = this.f162201o;
        if (zW) {
            int i16 = nk.b(getContext()).y;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = (int) (i16 * 0.5625f);
            layoutParams.height = i16;
            u(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
        }
        GalleryRecyclerView galleryRecyclerView = this.f162213y;
        galleryRecyclerView.getLayoutParams().width = frameLayout.getLayoutParams().width;
        galleryRecyclerView.getLayoutParams().height = frameLayout.getLayoutParams().height;
        GalleryVerticalControlView galleryVerticalControlView = this.L;
        galleryVerticalControlView.getLayoutParams().width = frameLayout.getLayoutParams().width;
        ViewGroup.LayoutParams layoutParams3 = galleryVerticalControlView.getLayoutParams();
        o.f(layoutParams3, "getLayoutParams(...)");
        u(layoutParams3);
    }

    public final void x() {
        d24.d dVar = d24.d.f207627a;
        d24.d.f207630d.f58003j = System.currentTimeMillis();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.F, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new u0(this));
        objectAnimatorOfFloat.start();
    }

    public final void y() {
        StringBuilder sb6 = new StringBuilder("reset ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        sb6.append(" isFirstPost : ");
        sb6.append(this.isFirstPost);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        if (this.isFirstPost && this.mIsActive) {
            n(false);
        }
        if (this.isFirstPost) {
            j1.u().d().x(y2.USERINFO_STORY_POST_FIRST_TO_AUTOPLAY_BOOLEAN_SYNC, Boolean.FALSE);
            this.isFirstPost = false;
        }
    }

    public final void z(boolean z16) {
        m2.j("MicroMsg.StoryGalleryView", "toggleActiveState " + z16, null);
        StoryGalleryItemView storyGalleryItemView = this.f162200n;
        if (storyGalleryItemView != null) {
            if (s14.f.f351463b.f()) {
                StoryMsgView storyMsgView = storyGalleryItemView.msgView;
                storyMsgView.getClass();
                storyMsgView.f162128n.setVisibility(z16 ? 0 : 8);
            } else {
                StoryCommentView storyCommentView = storyGalleryItemView.commentView;
                storyCommentView.getClass();
                m2.j("MicroMsg.StoryCommentView", "toggleActiveState " + z16, null);
                if (z16) {
                    storyCommentView.e();
                } else {
                    storyCommentView.d();
                }
            }
        }
        GalleryVerticalControlView galleryVerticalControlView = this.L;
        if (z16) {
            galleryVerticalControlView.setVisibility(0);
        } else {
            galleryVerticalControlView.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryGalleryView(Context context, k galleryType, int i16, boolean z16, ArrayList checkedFavList) {
        Object obj;
        c cVar;
        super(context);
        o.g(context, "context");
        o.g(galleryType, "galleryType");
        o.g(checkedFavList, "checkedFavList");
        this.galleryType = galleryType;
        this.expectPos = i16;
        this.checkedFavList = checkedFavList;
        this.f162207t = new w();
        this.f162208u = -1;
        this.f162209v = -1;
        this.f162215z = new ArrayList();
        this.R = true;
        m2.j("MicroMsg.StoryGalleryView", " StoryGalleryView " + galleryType, null);
        this.P = new j2();
        this.f162206s = new w();
        this.f162192J = new a0(context);
        View.inflate(context, R.layout.cwo, this);
        View viewFindViewById = findViewById(R.id.noa);
        o.f(viewFindViewById, "findViewById(...)");
        GalleryRecyclerView galleryRecyclerView = (GalleryRecyclerView) viewFindViewById;
        this.f162213y = galleryRecyclerView;
        View viewFindViewById2 = findViewById(R.id.no4);
        o.f(viewFindViewById2, "findViewById(...)");
        this.F = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.no0);
        o.f(viewFindViewById3, "findViewById(...)");
        GalleryHolderView galleryHolderView = (GalleryHolderView) viewFindViewById3;
        this.holderView = galleryHolderView;
        View viewFindViewById4 = findViewById(R.id.nns);
        o.f(viewFindViewById4, "findViewById(...)");
        GalleryVerticalControlView galleryVerticalControlView = (GalleryVerticalControlView) viewFindViewById4;
        this.L = galleryVerticalControlView;
        View viewFindViewById5 = findViewById(R.id.nnr);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f162201o = (FrameLayout) viewFindViewById5;
        ViewGroup.LayoutParams layoutParams = galleryVerticalControlView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int i17 = layoutParams2.topMargin;
        layoutParams2.setMargins(0, oj.u(context, false) ? i17 + oj.p(context) : i17, 0, 0);
        galleryVerticalControlView.setLayoutParams(layoutParams2);
        View viewFindViewById6 = findViewById(R.id.npo);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f162199m = (TextView) viewFindViewById6;
        galleryVerticalControlView.setOnAllFav(d0.f276278d);
        galleryVerticalControlView.f162170r = galleryType;
        int iOrdinal = galleryType.ordinal();
        RecyclerView recyclerView = galleryVerticalControlView.f162163h;
        FrameLayout frameLayout = galleryVerticalControlView.f162164i;
        ImageView imageView = galleryVerticalControlView.f162167o;
        ImageView imageView2 = galleryVerticalControlView.f162165m;
        switch (iOrdinal) {
            case 2:
            case 3:
                imageView2.setVisibility(8);
                break;
            case 4:
                galleryVerticalControlView.f162171s = new e();
                Context context2 = galleryVerticalControlView.getContext();
                o.f(context2, "getContext(...)");
                galleryVerticalControlView.f162172t = new AvatarLayoutManager(context2, 1);
                imageView2.setVisibility(8);
                ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                layoutParams4.setMarginStart(is4.a.b(galleryVerticalControlView.getContext(), 64));
                layoutParams4.setMarginEnd(is4.a.b(galleryVerticalControlView.getContext(), 20));
                layoutParams4.addRule(17, galleryVerticalControlView.f162160e.getId());
                layoutParams4.addRule(21);
                break;
            case 5:
                galleryVerticalControlView.f162171s = new g();
                Context context3 = galleryVerticalControlView.getContext();
                o.f(context3, "getContext(...)");
                galleryVerticalControlView.f162172t = new AvatarLayoutManager(context3, 1);
                imageView2.bringToFront();
                ViewGroup.LayoutParams layoutParams5 = frameLayout.getLayoutParams();
                o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                layoutParams6.setMarginStart(0);
                layoutParams6.setMarginEnd(0);
                layoutParams6.removeRule(17);
                layoutParams6.removeRule(21);
                layoutParams6.addRule(13);
                ViewGroup.LayoutParams layoutParams7 = recyclerView.getLayoutParams();
                o.e(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams7).height = is4.a.b(galleryVerticalControlView.getContext(), 96);
                break;
            case 7:
                frameLayout.setVisibility(8);
                imageView2.bringToFront();
                if (z16) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
                ViewGroup.LayoutParams layoutParams8 = imageView.getLayoutParams();
                o.e(layoutParams8, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) layoutParams8;
                layoutParams9.removeRule(21);
                layoutParams9.addRule(16, imageView2.getId());
                layoutParams9.setMarginEnd(is4.a.b(galleryVerticalControlView.getContext(), 4));
                break;
            case 8:
                frameLayout.setVisibility(8);
                imageView2.setVisibility(8);
                if (!z16) {
                    imageView.setVisibility(8);
                    break;
                } else {
                    imageView.setVisibility(0);
                    break;
                }
            case 9:
                frameLayout.setVisibility(8);
                imageView.setVisibility(8);
                imageView2.setVisibility(8);
                galleryVerticalControlView.f162169q.setVisibility(0);
                break;
        }
        recyclerView.setLayoutManager(galleryVerticalControlView.f162172t);
        recyclerView.setAdapter(galleryVerticalControlView.f162171s);
        recyclerView.setFocusable(false);
        galleryHolderView.setOnClickListener(new e0(this));
        j24.k kVar = new j24.k(galleryRecyclerView);
        this.f162211x = kVar;
        galleryRecyclerView.setAdapter(kVar);
        galleryRecyclerView.setFocusable(false);
        galleryRecyclerView.setOnRowSelected(new f0(this));
        galleryRecyclerView.setOnScrollCallback(new g0(this));
        kVar.f276345e = new h0(this);
        galleryVerticalControlView.setOnClose(new i0(this));
        galleryVerticalControlView.setOnMenu(new j24.n0(this, context));
        z(false);
        galleryVerticalControlView.setOnCheckedFav(new o0(this, context));
        galleryVerticalControlView.setOnClickRangeIcon(p0.f276387d);
        this.K = new b0(this);
        LinkedList linkedList = j.f377858a;
        m2.j("MicroMsg.GalleryMgr", "GalleryMgr register " + this, null);
        LinkedList linkedList2 = j.f377858a;
        Iterator it = linkedList2.iterator();
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (o.b(this, ((WeakReference) next).get())) {
                    obj = next;
                }
            } else {
                obj = null;
            }
        }
        if (((WeakReference) obj) == null) {
            linkedList2.add(new WeakReference(this));
        }
        if (linkedList2.size() > 0 && (cVar = j.f377859b) != null) {
            m2.j("MicroMsg.GalleryMgr", "cancel", null);
            cVar.f377845a = false;
        }
        this.Q = new p(this, this.f162213y, this.f162207t);
        j24.c0 c0Var = new j24.c0(this);
        this.S = c0Var;
        x14.l lVar = x14.l.f419421d;
        LinkedList linkedList3 = x14.l.f419432r;
        if (!linkedList3.contains(c0Var)) {
            linkedList3.add(c0Var);
        }
        d24.d dVar = d24.d.f207627a;
        d24.d.f207630d.f57997d = w4.d(context);
        this.T = new a1(this, context);
        this.U = -1;
        this.f162214y0 = new s0(this);
    }
}
