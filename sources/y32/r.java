package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.indictor.FinderMediaGestureIndicator2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class r implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final TouchableLayout f429289a;

    /* renamed from: b, reason: collision with root package name */
    public final AppBarLayout f429290b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f429291c;

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f429292d;

    /* renamed from: e, reason: collision with root package name */
    public final TouchableLayout f429293e;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f429294f;

    /* renamed from: g, reason: collision with root package name */
    public final FrameLayout f429295g;

    /* renamed from: h, reason: collision with root package name */
    public final RecyclerView f429296h;

    /* renamed from: i, reason: collision with root package name */
    public final WxRefreshLayout f429297i;

    /* renamed from: j, reason: collision with root package name */
    public final AppCompatSeekBar f429298j;

    public r(TouchableLayout touchableLayout, AppBarLayout appBarLayout, WeImageView weImageView, FrameLayout frameLayout, FinderImgFeedMusicTag finderImgFeedMusicTag, TouchableLayout touchableLayout2, n0 n0Var, WeImageView weImageView2, FinderFullSeekBarLayout finderFullSeekBarLayout, PAGView pAGView, FinderMediaGestureIndicator2 finderMediaGestureIndicator2, ImageView imageView, RoundLinearLayout roundLinearLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, RecyclerView recyclerView, WxRefreshLayout wxRefreshLayout, AppCompatSeekBar appCompatSeekBar) {
        this.f429289a = touchableLayout;
        this.f429290b = appBarLayout;
        this.f429291c = weImageView;
        this.f429292d = frameLayout;
        this.f429293e = touchableLayout2;
        this.f429294f = frameLayout2;
        this.f429295g = frameLayout3;
        this.f429296h = recyclerView;
        this.f429297i = wxRefreshLayout;
        this.f429298j = appCompatSeekBar;
    }

    public static r a(View view) {
        int i16 = R.id.f39970a25;
        AppBarLayout appBarLayout = (AppBarLayout) q5.b.a(view, R.id.f39970a25);
        if (appBarLayout != null) {
            i16 = R.id.aa8;
            WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.aa8);
            if (weImageView != null) {
                i16 = R.id.agi;
                FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.agi);
                if (frameLayout != null) {
                    i16 = R.id.agy;
                    FinderImgFeedMusicTag finderImgFeedMusicTag = (FinderImgFeedMusicTag) q5.b.a(view, R.id.agy);
                    if (finderImgFeedMusicTag != null) {
                        TouchableLayout touchableLayout = (TouchableLayout) view;
                        i16 = R.id.g1y;
                        View viewA = q5.b.a(view, R.id.g1y);
                        if (viewA != null) {
                            int i17 = R.id.e_d;
                            FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewA, R.id.e_d);
                            if (frameLayout2 != null) {
                                LinearLayout linearLayout = (LinearLayout) viewA;
                                i17 = R.id.kp5;
                                FrameLayout frameLayout3 = (FrameLayout) q5.b.a(viewA, R.id.kp5);
                                if (frameLayout3 != null) {
                                    i17 = R.id.mhl;
                                    WeImageView weImageView2 = (WeImageView) q5.b.a(viewA, R.id.mhl);
                                    if (weImageView2 != null) {
                                        i17 = R.id.mhm;
                                        FrameLayout frameLayout4 = (FrameLayout) q5.b.a(viewA, R.id.mhm);
                                        if (frameLayout4 != null) {
                                            n0 n0Var = new n0(linearLayout, frameLayout2, linearLayout, frameLayout3, weImageView2, frameLayout4);
                                            int i18 = R.id.g99;
                                            WeImageView weImageView3 = (WeImageView) q5.b.a(view, R.id.g99);
                                            if (weImageView3 != null) {
                                                i18 = R.id.ghd;
                                                FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) q5.b.a(view, R.id.ghd);
                                                if (finderFullSeekBarLayout != null) {
                                                    i18 = R.id.h6j;
                                                    PAGView pAGView = (PAGView) q5.b.a(view, R.id.h6j);
                                                    if (pAGView != null) {
                                                        i18 = R.id.h8n;
                                                        FinderMediaGestureIndicator2 finderMediaGestureIndicator2 = (FinderMediaGestureIndicator2) q5.b.a(view, R.id.h8n);
                                                        if (finderMediaGestureIndicator2 != null) {
                                                            i18 = R.id.i19;
                                                            ImageView imageView = (ImageView) q5.b.a(view, R.id.i19);
                                                            if (imageView != null) {
                                                                i18 = R.id.i1_;
                                                                RoundLinearLayout roundLinearLayout = (RoundLinearLayout) q5.b.a(view, R.id.i1_);
                                                                if (roundLinearLayout != null) {
                                                                    i18 = R.id.jdk;
                                                                    FrameLayout frameLayout5 = (FrameLayout) q5.b.a(view, R.id.jdk);
                                                                    if (frameLayout5 != null) {
                                                                        i18 = R.id.kwd;
                                                                        FrameLayout frameLayout6 = (FrameLayout) q5.b.a(view, R.id.kwd);
                                                                        if (frameLayout6 != null) {
                                                                            i18 = R.id.lq8;
                                                                            RecyclerView recyclerView = (RecyclerView) q5.b.a(view, R.id.lq8);
                                                                            if (recyclerView != null) {
                                                                                i18 = R.id.lr8;
                                                                                WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) q5.b.a(view, R.id.lr8);
                                                                                if (wxRefreshLayout != null) {
                                                                                    i18 = R.id.p08;
                                                                                    AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) q5.b.a(view, R.id.p08);
                                                                                    if (appCompatSeekBar != null) {
                                                                                        return new r(touchableLayout, appBarLayout, weImageView, frameLayout, finderImgFeedMusicTag, touchableLayout, n0Var, weImageView3, finderFullSeekBarLayout, pAGView, finderMediaGestureIndicator2, imageView, roundLinearLayout, frameLayout5, frameLayout6, recyclerView, wxRefreshLayout, appCompatSeekBar);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i16 = i18;
                                        }
                                    }
                                }
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i17)));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429289a;
    }
}
