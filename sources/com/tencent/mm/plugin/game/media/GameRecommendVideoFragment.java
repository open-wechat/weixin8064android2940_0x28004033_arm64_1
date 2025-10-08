package com.tencent.mm.plugin.game.media;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.game.report.l;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.game.chatroom.view.flow.FlowView;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rv2.e2;
import rv2.f2;
import rv2.f4;
import rv2.g2;
import rv2.h2;
import rv2.h4;
import rv2.i2;
import vd0.a;
import wu0.f;
import xu2.b;
import yt2.e0;
import yt2.f0;
import yt2.k;
import yt2.v;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/media/GameRecommendVideoFragment;", "Landroidx/fragment/app/Fragment;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class GameRecommendVideoFragment extends HellAndroidXFragment {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f131632n = 0;

    /* renamed from: d, reason: collision with root package name */
    public final e0 f131633d;

    /* renamed from: e, reason: collision with root package name */
    public final int f131634e;

    /* renamed from: f, reason: collision with root package name */
    public final int f131635f;

    /* renamed from: g, reason: collision with root package name */
    public final String f131636g;

    /* renamed from: h, reason: collision with root package name */
    public b f131637h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f131638i;

    /* renamed from: m, reason: collision with root package name */
    public final g f131639m;

    public GameRecommendVideoFragment(e0 videoAlbumItem, int i16, int i17) {
        o.g(videoAlbumItem, "videoAlbumItem");
        this.f131633d = videoAlbumItem;
        this.f131634e = i16;
        this.f131635f = i17;
        this.f131636g = "MicroMsg.GameHaoWanGalleryView.GameRecommendVideoFragment";
        this.f131639m = h.a(e2.f349806d);
    }

    public final void N(boolean z16, int i16) {
        Context context = getContext();
        int i17 = this.f131634e + 504;
        int i18 = z16 ? 2 : 1;
        k kVar = this.f131633d.f439377f;
        l.d(context, 87, 8762, i17, i18, i16, kVar != null ? kVar.f439437d : null, this.f131635f, 0, null, null, a.a(7, new HashMap()));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.bbm, viewGroup, false);
        int i16 = R.id.azf;
        Button button = (Button) q5.b.a(viewInflate, R.id.azf);
        if (button != null) {
            i16 = R.id.hog;
            ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.hog);
            if (imageView != null) {
                i16 = R.id.ll_;
                GameVideoView gameVideoView = (GameVideoView) q5.b.a(viewInflate, R.id.ll_);
                if (gameVideoView != null) {
                    i16 = R.id.lla;
                    FixAspectRatioRelativeLayout fixAspectRatioRelativeLayout = (FixAspectRatioRelativeLayout) q5.b.a(viewInflate, R.id.lla);
                    if (fixAspectRatioRelativeLayout != null) {
                        i16 = R.id.f43599om4;
                        TextView textView = (TextView) q5.b.a(viewInflate, R.id.f43599om4);
                        if (textView != null) {
                            i16 = R.id.om7;
                            TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.om7);
                            if (textView2 != null) {
                                i16 = R.id.p0k;
                                FlowView flowView = (FlowView) q5.b.a(viewInflate, R.id.p0k);
                                if (flowView != null) {
                                    RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) viewInflate;
                                    this.f131637h = new b(roundCornerRelativeLayout, button, imageView, gameVideoView, fixAspectRatioRelativeLayout, textView, textView2, flowView);
                                    o.f(roundCornerRelativeLayout, "getRoot(...)");
                                    return roundCornerRelativeLayout;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        b bVar = this.f131637h;
        o.d(bVar);
        bVar.f427678d.c();
        ((Handler) ((n) this.f131639m).getValue()).removeCallbacksAndMessages(null);
        this.f131637h = null;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        b bVar = this.f131637h;
        o.d(bVar);
        bVar.f427678d.e();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        b bVar = this.f131637h;
        o.d(bVar);
        bVar.f427678d.g();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        e0 e0Var = this.f131633d;
        v vVar = e0Var.f439388t;
        LinkedList linkedList = vVar != null ? vVar.f439493d : null;
        if (linkedList == null || linkedList.isEmpty()) {
            b bVar = this.f131637h;
            o.d(bVar);
            bVar.f427681g.setVisibility(8);
        } else {
            f4 f4Var = new f4();
            v vVar2 = e0Var.f439388t;
            f4Var.f322516d = vVar2 != null ? vVar2.f439493d : null;
            b bVar2 = this.f131637h;
            o.d(bVar2);
            bVar2.f427681g.setAdapter(f4Var);
        }
        f0 f0Var = e0Var.f439378g;
        if (f0Var != null) {
            m2.j(this.f131636g, "videoInfo = " + f0Var + "  playUrl = " + f0Var.f439398d + "  duration  = " + f0Var.f439403i, null);
            f fVar = new f();
            fVar.f417286g = h4.f349834a;
            fVar.f417281b = true;
            wu0.g gVarA = fVar.a();
            vu0.a aVarB = vu0.a.b();
            String str = f0Var.f439399e;
            b bVar3 = this.f131637h;
            o.d(bVar3);
            aVarB.k(str, bVar3.f427677c, gVarA, null, null);
            b bVar4 = this.f131637h;
            o.d(bVar4);
            k1 k1Var = k1.FILL;
            GameVideoView gameVideoView = bVar4.f427678d;
            gameVideoView.setScaleType(k1Var);
            gameVideoView.i(false, f0Var.f439398d, f0Var.f439403i);
            gameVideoView.setMute(true);
            gameVideoView.setLoop(false);
            gameVideoView.setIsShowBasicControls(false);
            gameVideoView.setPlayerListener(new f2(this, gameVideoView));
            b bVar5 = this.f131637h;
            o.d(bVar5);
            bVar5.f427680f.setText(f0Var.f439402h);
        }
        b bVar6 = this.f131637h;
        o.d(bVar6);
        bVar6.f427679e.setText(DateFormat.format(requireContext().getString(R.string.fcl), e0Var.f439376e * 1000));
        b bVar7 = this.f131637h;
        o.d(bVar7);
        bVar7.f427676b.setOnClickListener(new g2(this));
        b bVar8 = this.f131637h;
        o.d(bVar8);
        bVar8.f427678d.setOnClickListener(new h2(this));
        N(false, 1);
        N(false, 2);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        GameVideoView gameVideoView;
        b bVar;
        GameVideoView gameVideoView2;
        GameVideoView gameVideoView3;
        GameVideoView gameVideoView4;
        super.setUserVisibleHint(z16);
        if (!z16) {
            b bVar2 = this.f131637h;
            if (bVar2 == null || (gameVideoView = bVar2.f427678d) == null) {
                return;
            }
            gameVideoView.pause();
            return;
        }
        if (!this.f131638i) {
            b bVar3 = this.f131637h;
            if (bVar3 != null && (gameVideoView4 = bVar3.f427678d) != null) {
                gameVideoView4.start();
            }
            b bVar4 = this.f131637h;
            if (bVar4 != null && (gameVideoView3 = bVar4.f427678d) != null) {
                gameVideoView3.play();
            }
        }
        if (this.f131638i && (bVar = this.f131637h) != null && (gameVideoView2 = bVar.f427678d) != null) {
            gameVideoView2.play();
        }
        ((Handler) ((n) this.f131639m).getValue()).postDelayed(new i2(this), 500L);
    }
}
