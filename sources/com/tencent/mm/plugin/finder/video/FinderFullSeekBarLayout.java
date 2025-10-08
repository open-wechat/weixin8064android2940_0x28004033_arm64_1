package com.tencent.mm.plugin.finder.video;

import ah0.v;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.seek.FinderSeekBar;
import com.tencent.mm.plugin.finder.view.u;
import com.tencent.mm.plugin.finder.viewmodel.component.di;
import com.tencent.mm.plugin.finder.viewmodel.component.hd;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import de5.c;
import di5.a;
import fi5.d;
import fk2.p5;
import j42.a0;
import j42.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import nt0.kc;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import org.json.JSONException;
import org.json.JSONObject;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pp2.k4;
import rd5.t0;
import rd5.u0;
import s42.e;
import sf2.j5;
import sf2.r1;
import wq4.al2;
import wq4.v51;
import xm2.a1;
import xm2.a2;
import xm2.b1;
import xm2.b2;
import xm2.c1;
import xm2.c2;
import xm2.d1;
import xm2.d2;
import xm2.e1;
import xm2.e2;
import xm2.f1;
import xm2.f2;
import xm2.g1;
import xm2.g2;
import xm2.h1;
import xm2.i1;
import xm2.i2;
import xm2.j1;
import xm2.j2;
import xm2.k1;
import xm2.k2;
import xm2.l1;
import xm2.l2;
import xm2.m1;
import xm2.m9;
import xm2.n2;
import xm2.n9;
import xm2.o2;
import xm2.o9;
import xm2.p2;
import xm2.q2;
import xm2.r2;
import xm2.s1;
import xm2.u1;
import xm2.v1;
import xm2.w1;
import xm2.x1;
import xm2.y1;
import xm2.z0;
import xm2.z1;

@Metadata(d1 = {"\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u00cf\u0001B\u001f\b\u0016\u0012\b\u0010\u00c8\u0001\u001a\u00030\u00c7\u0001\u0012\b\u0010\u00ca\u0001\u001a\u00030\u00c9\u0001\u00a2\u0006\u0006\b\u00cb\u0001\u0010\u00cc\u0001B(\b\u0016\u0012\b\u0010\u00c8\u0001\u001a\u00030\u00c7\u0001\u0012\b\u0010\u00ca\u0001\u001a\u00030\u00c9\u0001\u0012\u0007\u0010\u00cd\u0001\u001a\u00020\u0019\u00a2\u0006\u0006\b\u00cb\u0001\u0010\u00ce\u0001J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0005J\b\u0010#\u001a\u00020\u0019H\u0016R\u001d\u0010)\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010.\u001a\u0004\u0018\u00010*8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u001b\u00102\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u00101R(\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0007038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0005038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0005038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u00107\"\u0004\bA\u00109R(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0007038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bB\u00105\u001a\u0004\bC\u00107\"\u0004\bD\u00109R*\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u00105\u001a\u0004\bG\u00107\"\u0004\bH\u00109R*\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bJ\u00105\u001a\u0004\bK\u00107\"\u0004\bL\u00109R\"\u0010S\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010V\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010]\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010YR\u001b\u0010b\u001a\u00020^8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b_\u0010&\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bd\u0010&\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u00020c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bh\u0010&\u001a\u0004\bi\u0010fR\u001b\u0010m\u001a\u00020c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bk\u0010&\u001a\u0004\bl\u0010fR\u001b\u0010q\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bn\u0010&\u001a\u0004\bo\u0010pR#\u0010u\u001a\n r*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bs\u0010&\u001a\u0004\bt\u0010pR\u001b\u0010x\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bv\u0010&\u001a\u0004\bw\u0010pR\u001b\u0010{\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\by\u0010&\u001a\u0004\bz\u0010pR\u001b\u0010~\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b|\u0010&\u001a\u0004\b}\u0010pR\u001d\u0010\u0081\u0001\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\r\n\u0004\b\u007f\u0010&\u001a\u0005\b\u0080\u0001\u0010pR\u001e\u0010\u0084\u0001\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0082\u0001\u0010&\u001a\u0005\b\u0083\u0001\u0010pR\u001e\u0010\u0087\u0001\u001a\u00020\u00118FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0085\u0001\u0010&\u001a\u0005\b\u0086\u0001\u0010pR\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0088\u00018FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0089\u0001\u0010&\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R%\u0010\u008f\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\bN\u0010U\u001a\u0005\b\u008d\u0001\u0010W\"\u0005\b\u008e\u0001\u0010YR \u0010\u0094\u0001\u001a\u00030\u0090\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0091\u0001\u0010&\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R!\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0095\u0001\u0010&\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R&\u0010\u009a\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0099\u0001\u0010U\u001a\u0005\b\u009a\u0001\u0010W\"\u0005\b\u009b\u0001\u0010YR&\u0010\u009d\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009c\u0001\u0010U\u001a\u0005\b\u009d\u0001\u0010W\"\u0005\b\u009e\u0001\u0010YR&\u0010\u00a0\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009f\u0001\u0010U\u001a\u0005\b\u00a0\u0001\u0010W\"\u0005\b\u00a1\u0001\u0010YR&\u0010\u00a5\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a2\u0001\u0010U\u001a\u0005\b\u00a3\u0001\u0010W\"\u0005\b\u00a4\u0001\u0010YR&\u0010\u00a7\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a6\u0001\u0010U\u001a\u0005\b\u00a7\u0001\u0010W\"\u0005\b\u00a8\u0001\u0010YR0\u0010\u00b0\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u00a9\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00aa\u0001\u0010\u00ab\u0001\u001a\u0006\b\u00ac\u0001\u0010\u00ad\u0001\"\u0006\b\u00ae\u0001\u0010\u00af\u0001R&\u0010\u00b4\u0001\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00b1\u0001\u0010N\u001a\u0005\b\u00b2\u0001\u0010P\"\u0005\b\u00b3\u0001\u0010RR\u001e\u0010\u00b7\u0001\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b5\u0001\u0010&\u001a\u0005\b\u00b6\u0001\u0010PR \u0010\u00ba\u0001\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b8\u0001\u0010&\u001a\u0005\b\u00b9\u0001\u0010pR \u0010\u00bd\u0001\u001a\u0004\u0018\u00010c8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00bb\u0001\u0010&\u001a\u0005\b\u00bc\u0001\u0010fR\"\u0010\u00c2\u0001\u001a\u0005\u0018\u00010\u00be\u00018FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00bf\u0001\u0010&\u001a\u0006\b\u00c0\u0001\u0010\u00c1\u0001R&\u0010\u00c6\u0001\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00c3\u0001\u0010N\u001a\u0005\b\u00c4\u0001\u0010P\"\u0005\b\u00c5\u0001\u0010R\u00a8\u0006\u00d0\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout;", "Landroid/widget/FrameLayout;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Lxm2/n9;", "Lcom/tencent/mm/plugin/finder/view/u;", "", "isPlaying", "Loh5/f0;", "setNewSeekBarStatus", "Landroid/widget/SeekBar;", "getRealSeekBar", "", "getSeekPercent", "getPlayerPercent", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setRecyclerView", "Landroid/view/View;", "getFloatPlayIcon", "getForwardIcon", "getRewindIcon", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "icon", "setFakeFloatPlayIcon", "setPlayingStatus", "", "target", "setProgress", "getCurrentProgress", "getMaxProgress", "Lxm2/m9;", "callback", "setSeekBarCallback", "isShow", "setPlayIconState", "getDragStyle", "Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;", "d", "Loh5/g;", "getNewSeekBarLayout", "()Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;", "newSeekBarLayout", "Lcom/tencent/mm/plugin/finder/video/FinderInterceptHorizontalLinearLayout;", "e", "getNewSeekBarTouchArea", "()Lcom/tencent/mm/plugin/finder/video/FinderInterceptHorizontalLinearLayout;", "newSeekBarTouchArea", "f", "getSeekBar", "()Landroid/widget/SeekBar;", "seekBar", "Lkotlin/Function0;", "g", "Ldi5/a;", "getOnResumePlayListener", "()Ldi5/a;", "setOnResumePlayListener", "(Ldi5/a;)V", "onResumePlayListener", "h", "getOnPauseClickListener", "setOnPauseClickListener", "onPauseClickListener", "i", "isPlayingCallback", "setPlayingCallback", "m", "getOnLongVideoBtnClickListener", "setOnLongVideoBtnClickListener", "onLongVideoBtnClickListener", "n", "getAdjustPositionCallback", "setAdjustPositionCallback", "adjustPositionCallback", "o", "isInScaleModeCallback", "setInScaleModeCallback", "p", "I", "getLastProgress", "()I", "setLastProgress", "(I)V", "lastProgress", "q", "Z", "isShareGuidePause", "()Z", "setShareGuidePause", "(Z)V", "r", "getRequestNotSeek", "setRequestNotSeek", "requestNotSeek", "Landroid/view/ViewGroup;", BaseSwitches.V, "getSeekLayout", "()Landroid/view/ViewGroup;", "seekLayout", "Landroid/widget/TextView;", "w", "getCurrentTimeTv", "()Landroid/widget/TextView;", "currentTimeTv", "x", "getAllTimeTv", "allTimeTv", "y", "getAllTimeLongTv", "allTimeLongTv", "z", "getLongVideoLayout", "()Landroid/view/View;", "longVideoLayout", "kotlin.jvm.PlatformType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getVideoMsgLayout", "videoMsgLayout", "B", "getAutoSeekHint", "autoSeekHint", "C", "getLongVideoOrientationTurnBtn", "longVideoOrientationTurnBtn", "D", "getVideoOrientationTurnBtn", "videoOrientationTurnBtn", ExifInterface.LONGITUDE_EAST, "getPlayCtrlBtn", "playCtrlBtn", "F", "getBulletBtn", "bulletBtn", "G", "getSubtitleBtn", "subtitleBtn", "Lcom/tencent/mm/plugin/finder/video/FinderFullDislikeEntryView;", "H", "getDislikeEntryLayout", "()Lcom/tencent/mm/plugin/finder/video/FinderFullDislikeEntryView;", "dislikeEntryLayout", "getHasHighlightInfo", "setHasHighlightInfo", "hasHighlightInfo", "Llo2/g;", "J", "getFastSeekHelper", "()Llo2/g;", "fastSeekHelper", "M", "getPauseIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "pauseIcon", "P", "isSeekBarTrackingTouch", "setSeekBarTrackingTouch", "Q", "isPendingExitMode", "setPendingExitMode", ExifInterface.GPS_DIRECTION_TRUE, "isFinderSelfScene", "setFinderSelfScene", "U", "getHidePrivateLike", "setHidePrivateLike", "hidePrivateLike", "y0", "isSeekMode", "setSeekMode", "Lde5/c;", "l1", "Lde5/c;", "getHideSeekbarTask", "()Lde5/c;", "setHideSeekbarTask", "(Lde5/c;)V", "hideSeekbarTask", "q1", "getAllSec", "setAllSec", "allSec", "s1", "getGuideConfig", "guideConfig", "t1", "getGuideLayout", "guideLayout", "u1", "getGuideTv", "guideTv", "Lorg/libpag/PAGView;", "v1", "getGuidePag", "()Lorg/libpag/PAGView;", "guidePag", "C1", "getBeforeDragStyle", "setBeforeDragStyle", "beforeDragStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xm2/y0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFullSeekBarLayout extends FrameLayout implements SeekBar.OnSeekBarChangeListener, n9, u {
    public static final /* synthetic */ int E1 = 0;

    /* renamed from: A */
    public final g videoMsgLayout;
    public boolean A1;

    /* renamed from: B, reason: from kotlin metadata */
    public final g autoSeekHint;
    public final int B1;

    /* renamed from: C, reason: from kotlin metadata */
    public final g longVideoOrientationTurnBtn;

    /* renamed from: C1, reason: from kotlin metadata */
    public int beforeDragStyle;

    /* renamed from: D, reason: from kotlin metadata */
    public final g videoOrientationTurnBtn;
    public final View.OnTouchListener D1;

    /* renamed from: E */
    public final g playCtrlBtn;

    /* renamed from: F, reason: from kotlin metadata */
    public final g bulletBtn;

    /* renamed from: G, reason: from kotlin metadata */
    public final g subtitleBtn;

    /* renamed from: H, reason: from kotlin metadata */
    public final g dislikeEntryLayout;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean hasHighlightInfo;

    /* renamed from: J, reason: from kotlin metadata */
    public final g fastSeekHelper;
    public boolean K;
    public boolean L;

    /* renamed from: M, reason: from kotlin metadata */
    public final g pauseIcon;
    public WeImageView N;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean isSeekBarTrackingTouch;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean isPendingExitMode;
    public WeImageView R;
    public BaseFinderFeed S;

    /* renamed from: T */
    public boolean isFinderSelfScene;

    /* renamed from: U, reason: from kotlin metadata */
    public boolean hidePrivateLike;
    public boolean V;
    public final Drawable W;

    /* renamed from: d, reason: from kotlin metadata */
    public final g newSeekBarLayout;

    /* renamed from: e, reason: from kotlin metadata */
    public final g newSeekBarTouchArea;

    /* renamed from: f, reason: from kotlin metadata */
    public final g seekBar;

    /* renamed from: g, reason: from kotlin metadata */
    public a onResumePlayListener;

    /* renamed from: h, reason: from kotlin metadata */
    public a onPauseClickListener;

    /* renamed from: i, reason: from kotlin metadata */
    public a isPlayingCallback;

    /* renamed from: l1, reason: from kotlin metadata */
    public c hideSeekbarTask;

    /* renamed from: m, reason: from kotlin metadata */
    public a onLongVideoBtnClickListener;

    /* renamed from: n, reason: from kotlin metadata */
    public a adjustPositionCallback;

    /* renamed from: o, reason: from kotlin metadata */
    public a isInScaleModeCallback;

    /* renamed from: p, reason: from kotlin metadata */
    public int lastProgress;

    /* renamed from: p0 */
    public final Drawable f122771p0;

    /* renamed from: p1 */
    public int f122772p1;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isShareGuidePause;

    /* renamed from: q1, reason: from kotlin metadata */
    public int allSec;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean requestNotSeek;

    /* renamed from: r1 */
    public boolean f122776r1;

    /* renamed from: s */
    public final boolean f122777s;

    /* renamed from: s1, reason: from kotlin metadata */
    public final g guideConfig;

    /* renamed from: t */
    public final int f122779t;

    /* renamed from: t1, reason: from kotlin metadata */
    public final g guideLayout;

    /* renamed from: u */
    public boolean f122781u;

    /* renamed from: u1, reason: from kotlin metadata */
    public final g guideTv;

    /* renamed from: v */
    public final g seekLayout;

    /* renamed from: v1, reason: from kotlin metadata */
    public final g guidePag;

    /* renamed from: w, reason: from kotlin metadata */
    public final g currentTimeTv;

    /* renamed from: w1 */
    public final String f122786w1;

    /* renamed from: x, reason: from kotlin metadata */
    public final g allTimeTv;

    /* renamed from: x0 */
    public m9 f122788x0;

    /* renamed from: x1 */
    public AnimatorSet f122789x1;

    /* renamed from: y, reason: from kotlin metadata */
    public final g allTimeLongTv;

    /* renamed from: y0, reason: from kotlin metadata */
    public boolean isSeekMode;

    /* renamed from: y1 */
    public AnimatorSet f122792y1;

    /* renamed from: z, reason: from kotlin metadata */
    public final g longVideoLayout;

    /* renamed from: z1 */
    public final Rect f122794z1;

    static {
        a3.f181960a.getResources().getDimension(R.dimen.db);
        a3.f181960a.getResources().getDimension(R.dimen.d7);
        a3.f181960a.getResources().getDimension(R.dimen.c9);
        new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFullSeekBarLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.newSeekBarLayout = h.a(new w1(this));
        this.newSeekBarTouchArea = h.a(new x1(this));
        this.seekBar = h.a(new f2(this));
        this.onResumePlayListener = a2.f424804d;
        this.onPauseClickListener = z1.f425313d;
        this.isPlayingCallback = s1.f425161d;
        this.onLongVideoBtnClickListener = y1.f425280d;
        this.lastProgress = -1;
        this.f122777s = ((Number) a20.f118939a.n0().p()).intValue() == 1;
        this.f122779t = ((Number) ((o32.g) ((n) a20.f119039g9).getValue()).p()).intValue();
        this.seekLayout = h.a(new g2(this));
        this.currentTimeTv = h.a(new e1(this));
        this.allTimeTv = h.a(new a1(this));
        this.allTimeLongTv = h.a(new z0(this));
        this.longVideoLayout = h.a(new u1(this));
        this.videoMsgLayout = h.a(new q2(this));
        this.autoSeekHint = h.a(new c1(this));
        this.longVideoOrientationTurnBtn = h.a(new v1(this));
        this.videoOrientationTurnBtn = h.a(new r2(this));
        this.playCtrlBtn = h.a(new d2(this));
        this.bulletBtn = h.a(new d1(this));
        this.subtitleBtn = h.a(new o2(this));
        this.dislikeEntryLayout = h.a(new f1(this));
        this.fastSeekHelper = h.a(new h1(this));
        this.L = true;
        this.pauseIcon = h.a(new c2(this));
        this.W = getResources().getDrawable(R.raw.icons_filled_play);
        this.f122771p0 = getResources().getDrawable(R.raw.icons_filled_pause);
        this.f122772p1 = -1;
        this.guideConfig = h.a(j1.f424980d);
        this.guideLayout = h.a(new k1(this));
        this.guideTv = h.a(new m1(this));
        this.guidePag = h.a(new l1(this));
        this.f122786w1 = "finder_new_seek_bar_guid_finger.pag";
        this.f122794z1 = new Rect();
        this.B1 = getContext().getResources().getDimensionPixelOffset(R.dimen.cz);
        this.beforeDragStyle = -1;
        this.D1 = new g1(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void C(com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout r23, boolean r24, long r25, boolean r27, int r28, java.lang.Object r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout.C(com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout, boolean, long, boolean, int, java.lang.Object):void");
    }

    public static void M(FinderFullSeekBarLayout finderFullSeekBarLayout, String source, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            source = "";
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        finderFullSeekBarLayout.getClass();
        o.g(source, "source");
        Context context = finderFullSeekBarLayout.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && mMActivity.isPaused()) {
            m2.s("Finder.FullSeekBarLayout", "[toggleSeekMode] Activity is paused!", null);
            return;
        }
        c cVar = finderFullSeekBarLayout.hideSeekbarTask;
        if (cVar != null) {
            cVar.cancel(false);
        }
        if (!finderFullSeekBarLayout.isSeekMode || finderFullSeekBarLayout.isPendingExitMode) {
            finderFullSeekBarLayout.f(source, z16);
        } else {
            finderFullSeekBarLayout.v("onSingleTapUp#isClickable=" + finderFullSeekBarLayout.getSeekLayout().isClickable());
        }
        if (finderFullSeekBarLayout.isSeekMode) {
            finderFullSeekBarLayout.announceForAccessibility(finderFullSeekBarLayout.getContext().getString(R.string.etf));
        } else {
            finderFullSeekBarLayout.announceForAccessibility(finderFullSeekBarLayout.getContext().getString(R.string.f29));
        }
        finderFullSeekBarLayout.isPendingExitMode = false;
    }

    public static final void a(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = finderFullSeekBarLayout.getNewSeekBarTouchArea();
        if (newSeekBarTouchArea != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(newSeekBarTouchArea, "alpha", 0.3f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(finderFullSeekBarLayout.getGuideLayout(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.addListener(new i1(finderFullSeekBarLayout));
            AnimatorSet animatorSet = finderFullSeekBarLayout.f122792y1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            finderFullSeekBarLayout.f122792y1 = animatorSet2;
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            AnimatorSet animatorSet3 = finderFullSeekBarLayout.f122792y1;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }

    private final TextView getAllTimeLongTv() {
        Object value = this.allTimeLongTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getAllTimeTv() {
        Object value = this.allTimeTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final View getAutoSeekHint() {
        Object value = this.autoSeekHint.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getCurrentTimeTv() {
        Object value = this.currentTimeTv.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final lo2.g getFastSeekHelper() {
        return (lo2.g) this.fastSeekHelper.getValue();
    }

    private final int getGuideConfig() {
        return ((Number) this.guideConfig.getValue()).intValue();
    }

    public final View getGuideLayout() {
        return (View) this.guideLayout.getValue();
    }

    private final View getLongVideoLayout() {
        Object value = this.longVideoLayout.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getLongVideoOrientationTurnBtn() {
        Object value = this.longVideoOrientationTurnBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final FinderFeedNewSeekBarLayout getNewSeekBarLayout() {
        return (FinderFeedNewSeekBarLayout) this.newSeekBarLayout.getValue();
    }

    private final WeImageView getPauseIcon() {
        return (WeImageView) this.pauseIcon.getValue();
    }

    public final float getPlayerPercent() {
        o9 videoView;
        m9 m9Var = this.f122788x0;
        FinderVideoLayout finderVideoLayout = m9Var instanceof FinderVideoLayout ? (FinderVideoLayout) m9Var : null;
        if (finderVideoLayout == null || (videoView = finderVideoLayout.getVideoView()) == null) {
            return 0.0f;
        }
        long videoDurationMs = videoView.getVideoDurationMs();
        if (videoDurationMs == 0) {
            return 0.0f;
        }
        return videoView.getCurrentPlayMs() / videoDurationMs;
    }

    private final SeekBar getRealSeekBar() {
        if (!G()) {
            return getSeekBar();
        }
        FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
        o.d(newSeekBarLayout);
        return newSeekBarLayout.getSeeker();
    }

    public final SeekBar getSeekBar() {
        Object value = this.seekBar.getValue();
        o.f(value, "getValue(...)");
        return (SeekBar) value;
    }

    private final float getSeekPercent() {
        if (getRealSeekBar() == null) {
            return 0.0f;
        }
        return (r0.getProgress() * 1.0f) / r0.getMax();
    }

    private final View getVideoMsgLayout() {
        return (View) this.videoMsgLayout.getValue();
    }

    private final View getVideoOrientationTurnBtn() {
        Object value = this.videoOrientationTurnBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public static void n(FinderFullSeekBarLayout finderFullSeekBarLayout, View view, long j16, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        finderFullSeekBarLayout.getClass();
        if (z16) {
            view.animate().alpha(0.0f).setDuration(j16).setListener(new b1(view, z17)).start();
            return;
        }
        int i17 = z17 ? 8 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "animDisappearView", "(Landroid/view/View;JZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "animDisappearView", "(Landroid/view/View;JZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "animDisappearView", "(Landroid/view/View;JZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "animDisappearView", "(Landroid/view/View;JZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setNewSeekBarStatus(boolean r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L30
            boolean r3 = r2.G()
            if (r3 == 0) goto L30
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r3 = r2.S
            r0 = 0
            if (r3 == 0) goto L1b
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r3.getFeedObject()
            if (r3 == 0) goto L1b
            boolean r3 = r3.isNativeDramaFeedLock()
            r1 = 1
            if (r3 != r1) goto L1b
            goto L1c
        L1b:
            r1 = r0
        L1c:
            if (r1 != 0) goto L30
            com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout r3 = r2.getNewSeekBarLayout()
            if (r3 == 0) goto L29
            com.tencent.mm.plugin.finder.video.seek.FinderSeekBar r3 = r3.getSeeker()
            goto L2a
        L29:
            r3 = 0
        L2a:
            if (r3 != 0) goto L2d
            goto L30
        L2d:
            r3.setVisibility(r0)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout.setNewSeekBarStatus(boolean):void");
    }

    public final void A(boolean z16) {
        TextView textView;
        int iD = z16 ? is4.a.d(getContext(), R.color.adh) : is4.a.d(getContext(), R.color.adi);
        getAllTimeTv().setTextColor(iD);
        getAllTimeLongTv().setTextColor(iD);
        ((TextView) getSeekLayout().findViewById(R.id.kx4)).setTextColor(iD);
        View longVideoOrientationTurnBtn = getLongVideoOrientationTurnBtn();
        WeImageView weImageView = longVideoOrientationTurnBtn instanceof WeImageView ? (WeImageView) longVideoOrientationTurnBtn : null;
        if (weImageView != null) {
            weImageView.setIconColor(iD);
        }
        View videoOrientationTurnBtn = getVideoOrientationTurnBtn();
        WeImageView weImageView2 = videoOrientationTurnBtn instanceof WeImageView ? (WeImageView) videoOrientationTurnBtn : null;
        if (weImageView2 != null) {
            weImageView2.setIconColor(iD);
        }
        View bulletBtn = getBulletBtn();
        WeImageView weImageView3 = bulletBtn instanceof WeImageView ? (WeImageView) bulletBtn : null;
        if (weImageView3 != null) {
            weImageView3.setIconColor(iD);
        }
        View subtitleBtn = getSubtitleBtn();
        WeImageView weImageView4 = subtitleBtn instanceof WeImageView ? (WeImageView) subtitleBtn : null;
        if (weImageView4 != null) {
            weImageView4.setIconColor(iD);
        }
        FinderFullDislikeEntryView dislikeEntryLayout = getDislikeEntryLayout();
        WeImageView weImageView5 = dislikeEntryLayout != null ? (WeImageView) dislikeEntryLayout.findViewById(R.id.od1) : null;
        if (weImageView5 != null) {
            weImageView5.setIconColor(iD);
        }
        FinderFullDislikeEntryView dislikeEntryLayout2 = getDislikeEntryLayout();
        if (dislikeEntryLayout2 == null || (textView = (TextView) dislikeEntryLayout2.findViewById(R.id.onl)) == null) {
            return;
        }
        textView.setTextColor(iD);
    }

    public final void B() {
        View autoSeekHint = getAutoSeekHint();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(autoSeekHint, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "hideAutoSeekHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        autoSeekHint.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(autoSeekHint, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "hideAutoSeekHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean D() {
        a aVar = this.isInScaleModeCallback;
        return aVar != null && ((Boolean) aVar.invoke()).booleanValue();
    }

    public final boolean E(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        Rect rect = new Rect();
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = getNewSeekBarTouchArea();
        if (newSeekBarTouchArea != null) {
            newSeekBarTouchArea.getGlobalVisibleRect(rect);
        }
        int pointerCount = motionEvent.getPointerCount();
        for (int i16 = 0; i16 < pointerCount; i16++) {
            if (rect.contains((int) motionEvent.getX(i16), (int) motionEvent.getY(i16))) {
                return true;
            }
        }
        return false;
    }

    public final boolean F() {
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.S;
        if (baseFinderFeed != null && baseFinderFeed.getNeedShowAnchor()) {
            return true;
        }
        if (D()) {
            return false;
        }
        if (this.hasHighlightInfo) {
            return true;
        }
        BaseFinderFeed baseFinderFeed2 = this.S;
        if (!((baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || !feedObject.isLongVideo()) ? false : true)) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        g gVar = a20.f119206rc;
        return ((Number) ((o32.g) ((n) gVar).getValue()).p()).intValue() == 3 || ((Number) ((o32.g) ((n) gVar).getValue()).p()).intValue() == 5;
    }

    public final boolean G() {
        return (!this.f122777s || getNewSeekBarLayout() == null || getNewSeekBarTouchArea() == null) ? false : true;
    }

    public final void H() throws JSONException {
        String str;
        if (this.L) {
            str = "pause_by_icon";
        } else {
            this.L = true;
            str = "pause_by_clckscreen";
        }
        String str2 = str;
        BaseFinderFeed baseFinderFeed = this.S;
        if (baseFinderFeed != null) {
            p5 p5Var = p5.f230556a;
            Context context = getContext();
            o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            p5Var.c(jzVar != null ? jzVar.J3() : null, str2, false, baseFinderFeed.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x05cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I(boolean r31, com.tencent.mm.plugin.finder.model.BaseFinderFeed r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout.I(boolean, com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean):void");
    }

    public final void J(WeImageView weImageView, WeImageView weImageView2, WeImageView weImageView3) {
        this.N = weImageView;
        if (weImageView != null) {
            weImageView.setOnClickListener(new i2(this));
        }
        getFastSeekHelper().c(weImageView, weImageView2, weImageView3, new j2(this), new k2(this));
    }

    public final void K(View view, boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator listener2;
        if (view != null) {
            if (z16) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
                if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) == null || (duration2 = viewPropertyAnimatorAlpha2.setDuration(200L)) == null || (listener2 = duration2.setListener(null)) == null) {
                    return;
                }
                listener2.start();
                return;
            }
            if (view.getVisibility() != 0) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view.animate();
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.cancel();
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "setIconState", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ViewPropertyAnimator viewPropertyAnimatorAnimate4 = view.animate();
            if (viewPropertyAnimatorAnimate4 == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate4.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(200L)) == null || (listener = duration.setListener(new l2(view))) == null) {
                return;
            }
            listener.start();
        }
    }

    public final void L() {
        FinderFeedNewSeekBarLayout newSeekBarLayout;
        if (!F() || (newSeekBarLayout = getNewSeekBarLayout()) == null) {
            return;
        }
        newSeekBarLayout.G();
    }

    public final void N() {
        int i16;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_NEW_SEEK_BAR_GUIDE_LAST_TIME_LONG_SYNC;
        long jT = r2VarD.t(y2Var, 0L);
        if (getGuideConfig() == 0) {
            return;
        }
        if (getGuideConfig() == 1) {
            if (jT == -1) {
                return;
            }
            if (jT == 0) {
                rg0.j1.u().d().x(y2Var, Long.valueOf(kc.c()));
            } else if (kc.c() - jT <= 86400000) {
                return;
            } else {
                rg0.j1.u().d().x(y2Var, -1L);
            }
        }
        TextView guideTv = getGuideTv();
        if (guideTv != null) {
            sj.a(guideTv);
        }
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = getNewSeekBarTouchArea();
        if (newSeekBarTouchArea != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(newSeekBarTouchArea, "alpha", 1.0f, 0.3f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(300L);
            View guideLayout = getGuideLayout();
            if (guideLayout == null) {
                i16 = 0;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                i16 = 0;
                ie0.a.d(guideLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "tryDoNewSeekBarGuideAnimate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                guideLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(guideLayout, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "tryDoNewSeekBarGuideAnimate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            PAGView guidePag = getGuidePag();
            if (guidePag != null) {
                guidePag.setVisibility(i16);
            }
            PAGView guidePag2 = getGuidePag();
            if (guidePag2 != null) {
                guidePag2.flush();
            }
            PAGView guidePag3 = getGuidePag();
            if (guidePag3 != null) {
                guidePag3.setProgress(0.0d);
            }
            PAGView guidePag4 = getGuidePag();
            if (guidePag4 != null) {
                guidePag4.setComposition(PAGFile.Load(getContext().getAssets(), this.f122786w1));
            }
            PAGView guidePag5 = getGuidePag();
            if (guidePag5 != null) {
                guidePag5.setRepeatCount(3);
            }
            PAGView guidePag6 = getGuidePag();
            if (guidePag6 != null) {
                guidePag6.play();
            }
            PAGView guidePag7 = getGuidePag();
            if (guidePag7 != null) {
                guidePag7.addListener(new e2(this));
            }
            View guideLayout2 = getGuideLayout();
            if (guideLayout2 != null) {
                guideLayout2.setOnTouchListener(new p2(this));
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getGuideLayout(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.setDuration(300L);
            AnimatorSet animatorSet = this.f122789x1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f122789x1 = animatorSet2;
            Animator[] animatorArr = new Animator[2];
            animatorArr[i16] = objectAnimatorOfFloat2;
            animatorArr[1] = objectAnimatorOfFloat;
            animatorSet2.playTogether(animatorArr);
            AnimatorSet animatorSet3 = this.f122789x1;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }

    public final void O(int i16, int i17) {
        j4 j4Var = j4.f304079a;
        String strL = j4Var.l(i17);
        int importantForAccessibility = getAllTimeLongTv().getImportantForAccessibility();
        getAllTimeLongTv().setImportantForAccessibility(2);
        int i18 = i17 - i16;
        getAllTimeLongTv().setText(j4Var.l(i18));
        getAllTimeLongTv().setImportantForAccessibility(importantForAccessibility);
        getAllTimeLongTv().setTag(R.id.rl_, Integer.valueOf(i18));
        if (!G()) {
            getAllTimeTv().setText(strL);
            return;
        }
        FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
        if (newSeekBarLayout != null) {
            newSeekBarLayout.J(i16, i17);
        }
    }

    public final void P(int i16) {
        if (!G()) {
            getCurrentTimeTv().setText(j4.f304079a.l(i16));
            return;
        }
        FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
        if (newSeekBarLayout != null) {
            newSeekBarLayout.K(i16);
        }
    }

    public final void Q(List list, int i16) throws Resources.NotFoundException {
        Drawable drawableMutate;
        FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
        if (newSeekBarLayout != null) {
            newSeekBarLayout.R = list;
            newSeekBarLayout.getSeeker().highlightMarkList.clear();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    float integer = ((v51) it.next()).getInteger(0) / i16;
                    Drawable drawable = newSeekBarLayout.getContext().getDrawable(R.drawable.d4k);
                    if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                        int dimensionPixelSize = newSeekBarLayout.getContext().getResources().getDimensionPixelSize(R.dimen.bl);
                        int dimensionPixelSize2 = newSeekBarLayout.getContext().getResources().getDimensionPixelSize(R.dimen.bn);
                        FinderSeekBar seeker = newSeekBarLayout.getSeeker();
                        hn2.a aVar = new hn2.a(integer, drawableMutate, dimensionPixelSize, dimensionPixelSize2);
                        seeker.getClass();
                        seeker.highlightMarkList.add(aVar);
                    }
                }
            }
        }
        boolean z16 = list != null ? !list.isEmpty() : false;
        if (z16 != this.hasHighlightInfo) {
            this.hasHighlightInfo = z16;
            FinderFeedNewSeekBarLayout newSeekBarLayout2 = getNewSeekBarLayout();
            if (newSeekBarLayout2 != null) {
                newSeekBarLayout2.getSeeker().setVisibility(4);
            }
            L();
        }
    }

    @Override // xm2.n9
    public void b(float f16) {
    }

    @Override // com.tencent.mm.plugin.finder.view.u
    public boolean canScrollHorizontally(int i16, ViewGroup parent, float f16, float f17) {
        o.g(parent, "parent");
        if (G()) {
            FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = getNewSeekBarTouchArea();
            Rect rectQ = newSeekBarTouchArea != null ? v.q(newSeekBarTouchArea) : null;
            return rectQ != null && f17 >= ((float) rectQ.top) && f17 <= ((float) rectQ.bottom) && f16 >= ((float) rectQ.left) && f16 <= ((float) rectQ.right);
        }
        if (!this.isSeekMode) {
            return false;
        }
        Rect rect = this.f122794z1;
        if (rect.isEmpty()) {
            getSeekBar().getGlobalVisibleRect(rect);
        }
        int i17 = rect.top;
        int i18 = this.B1;
        return f17 >= ((float) (i17 - i18)) && f17 <= ((float) (rect.bottom + i18)) && f16 >= ((float) rect.left) && f16 <= ((float) rect.right);
    }

    @Override // xm2.n9
    public boolean d() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!w(this, motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // xm2.n9
    public void f(String source, boolean z16) throws JSONException {
        FinderItem feedObject;
        j5 j5Var;
        FinderItem feedObject2;
        FinderItem feedObject3;
        FinderItem feedObject4;
        FinderObject feedObject5;
        FinderItem feedObject6;
        o.g(source, "source");
        if (!this.isSeekMode || this.isPendingExitMode) {
            this.isSeekMode = true;
            setPlayingStatus(false);
            boolean zD = D();
            BaseFinderFeed baseFinderFeed = this.S;
            boolean zIsNativeDramaFeedLock = (baseFinderFeed == null || (feedObject6 = baseFinderFeed.getFeedObject()) == null) ? false : feedObject6.isNativeDramaFeedLock();
            BaseFinderFeed baseFinderFeed2 = this.S;
            boolean zQ = (baseFinderFeed2 == null || (feedObject4 = baseFinderFeed2.getFeedObject()) == null || (feedObject5 = feedObject4.getFeedObject()) == null) ? false : i0.q(feedObject5);
            BaseFinderFeed baseFinderFeed3 = this.S;
            if ((baseFinderFeed3 == null || (feedObject3 = baseFinderFeed3.getFeedObject()) == null || !feedObject3.isLongVideo()) ? false : true) {
                getAllTimeTv().setVisibility(8);
                View longVideoLayout = getLongVideoLayout();
                int i16 = (zD || zIsNativeDramaFeedLock) ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(longVideoLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                longVideoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(longVideoLayout, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View videoMsgLayout = getVideoMsgLayout();
                if (videoMsgLayout != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(videoMsgLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    videoMsgLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(videoMsgLayout, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View playCtrlBtn = getPlayCtrlBtn();
                BaseFinderFeed baseFinderFeed4 = this.S;
                int i17 = (!(baseFinderFeed4 != null && (feedObject2 = baseFinderFeed4.getFeedObject()) != null && feedObject2.isPostFinish()) || zQ) ? 8 : 0;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(i17));
                Collections.reverse(arrayList3);
                ie0.a.d(playCtrlBtn, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                playCtrlBtn.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(playCtrlBtn, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                p5 p5Var = p5.f230556a;
                Context context = getContext();
                o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                JSONObject jSONObject = new JSONObject();
                BaseFinderFeed baseFinderFeed5 = this.S;
                if (baseFinderFeed5 != null) {
                    jSONObject.put("feedid", v.t(baseFinderFeed5.getItemId()));
                }
                p5.e(p5Var, al2VarJ3, "accelerate_play", 0, jSONObject, false, 16, null);
            } else {
                View longVideoLayout2 = getLongVideoLayout();
                int i18 = (!o() || zD || zIsNativeDramaFeedLock) ? 8 : 0;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(Integer.valueOf(i18));
                Collections.reverse(arrayList4);
                ie0.a.d(longVideoLayout2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                longVideoLayout2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(longVideoLayout2, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View videoMsgLayout2 = getVideoMsgLayout();
                if (videoMsgLayout2 != null) {
                    int i19 = (zD || zIsNativeDramaFeedLock) ? 8 : 0;
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(Integer.valueOf(i19));
                    Collections.reverse(arrayList5);
                    ie0.a.d(videoMsgLayout2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    videoMsgLayout2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(videoMsgLayout2, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                getAllTimeTv().setVisibility((zD || zIsNativeDramaFeedLock) ? 8 : 0);
                View playCtrlBtn2 = getPlayCtrlBtn();
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(playCtrlBtn2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                playCtrlBtn2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(playCtrlBtn2, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FinderFullDislikeEntryView dislikeEntryLayout = getDislikeEntryLayout();
            if (dislikeEntryLayout != null) {
                dislikeEntryLayout.b((zD || zIsNativeDramaFeedLock) ? false : true);
            }
            if (getBulletBtn().getVisibility() != 0) {
                BaseFinderFeed baseFinderFeed6 = this.S;
                r1 r1Var = baseFinderFeed6 instanceof r1 ? (r1) baseFinderFeed6 : null;
                if ((r1Var != null && r1Var.L1()) && !zD && !zIsNativeDramaFeedLock) {
                    View bulletBtn = getBulletBtn();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(0);
                    Collections.reverse(arrayList7);
                    ie0.a.d(bulletBtn, arrayList7.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    bulletBtn.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(bulletBtn, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            Context context2 = getContext();
            o.f(context2, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            di diVar = (di) zVar.a((AppCompatActivity) context2).a(di.class);
            BaseFinderFeed baseFinderFeed7 = this.S;
            long itemId = baseFinderFeed7 != null ? baseFinderFeed7.getItemId() : 0L;
            s0 s0Var = diVar.f126114n;
            if (!((s0Var == null || (j5Var = (j5) s0Var.f20435i) == null || j5Var.getItemId() != itemId) ? false : true) || zD || zIsNativeDramaFeedLock) {
                View longVideoOrientationTurnBtn = getLongVideoOrientationTurnBtn();
                int i26 = (!o() || zD || zIsNativeDramaFeedLock) ? 8 : 0;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(Integer.valueOf(i26));
                Collections.reverse(arrayList8);
                ie0.a.d(longVideoOrientationTurnBtn, arrayList8.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                longVideoOrientationTurnBtn.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(longVideoOrientationTurnBtn, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View videoOrientationTurnBtn = getVideoOrientationTurnBtn();
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(videoOrientationTurnBtn, arrayList9.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                videoOrientationTurnBtn.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(videoOrientationTurnBtn, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View longVideoOrientationTurnBtn2 = getLongVideoOrientationTurnBtn();
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(0);
                Collections.reverse(arrayList10);
                ie0.a.d(longVideoOrientationTurnBtn2, arrayList10.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                longVideoOrientationTurnBtn2.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(longVideoOrientationTurnBtn2, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroup = (ViewGroup) getSeekLayout().findViewById(R.id.kp7);
            int childCount = viewGroup.getChildCount();
            if (G()) {
                y(true);
                FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
                if (newSeekBarLayout != null) {
                    newSeekBarLayout.H();
                }
            } else {
                for (int i27 = 0; i27 < childCount; i27++) {
                    View childAt = viewGroup.getChildAt(i27);
                    if (childAt.getId() != R.id.qgk && childAt.getId() != R.id.ggw && childAt.getId() != R.id.ghg) {
                        BaseFinderFeed baseFinderFeed8 = this.S;
                        if ((((baseFinderFeed8 == null || (feedObject = baseFinderFeed8.getFeedObject()) == null || feedObject.isLongVideo()) ? false : true) || childAt.getId() != getAllTimeTv().getId()) && childAt.getVisibility() != 0) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = childAt.animate();
                            if (viewPropertyAnimatorAnimate != null) {
                                viewPropertyAnimatorAnimate.cancel();
                            }
                            ArrayList arrayList11 = new ArrayList();
                            ThreadLocal threadLocal3 = je0.c.f279565a;
                            arrayList11.add(0);
                            Collections.reverse(arrayList11);
                            ie0.a.d(childAt, arrayList11.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            childAt.setVisibility(((Integer) arrayList11.get(0)).intValue());
                            ie0.a.f(childAt, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            ArrayList arrayList12 = new ArrayList();
                            arrayList12.add(Float.valueOf(0.0f));
                            Collections.reverse(arrayList12);
                            ie0.a.d(childAt, arrayList12.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            childAt.setAlpha(((Float) arrayList12.get(0)).floatValue());
                            ie0.a.f(childAt, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            childAt.animate().alpha(1.0f).setDuration(130L).setListener(null).start();
                        }
                    }
                }
            }
            if (getAllTimeTv().getVisibility() != 0 && !zD && !zIsNativeDramaFeedLock) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate2 = getAllTimeTv().animate();
                if (viewPropertyAnimatorAnimate2 != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                }
                getAllTimeTv().setVisibility(0);
                getAllTimeTv().setAlpha(0.0f);
                getAllTimeTv().animate().alpha(1.0f).setDuration(130L).setListener(null).start();
            }
            if (z16) {
                View viewFindViewById = getSeekLayout().findViewById(R.id.kp5);
                if (viewFindViewById != null && viewFindViewById.getVisibility() != 0 && !zD && !zIsNativeDramaFeedLock) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = viewFindViewById.animate();
                    if (viewPropertyAnimatorAnimate3 != null) {
                        viewPropertyAnimatorAnimate3.cancel();
                    }
                    ArrayList arrayList13 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList13.add(0);
                    Collections.reverse(arrayList13);
                    ie0.a.d(viewFindViewById, arrayList13.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList13.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList14);
                    ie0.a.d(viewFindViewById, arrayList14.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewFindViewById.setAlpha(((Float) arrayList14.get(0)).floatValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "showSeekLayout", "(ZZLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewFindViewById.animate().alpha(1.0f).setDuration(130L).setListener(new xm2.m2(this)).start();
                }
                if (((Boolean) this.isPlayingCallback.invoke()).booleanValue() || this.f122776r1) {
                    this.L = false;
                    if (((Boolean) this.onPauseClickListener.invoke()).booleanValue()) {
                        H();
                    }
                }
                u0 u0Var = t0.f344539d;
                n2 n2Var = new n2(this);
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(n2Var, 130L, false);
            }
            this.lastProgress = getRealSeekBar().getProgress();
            Context context3 = getContext();
            o.f(context3, "getContext(...)");
            z zVar2 = z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            e eVar = (e) zVar2.a((AppCompatActivity) context3).e(e.class);
            if (eVar != null) {
                eVar.D3();
            }
        }
    }

    public final a getAdjustPositionCallback() {
        return this.adjustPositionCallback;
    }

    public final int getAllSec() {
        return this.allSec;
    }

    public final int getBeforeDragStyle() {
        return this.beforeDragStyle;
    }

    public final View getBulletBtn() {
        Object value = this.bulletBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // xm2.n9
    /* renamed from: getCurrentProgress */
    public int getF122923p1() {
        return getRealSeekBar().getProgress();
    }

    public final FinderFullDislikeEntryView getDislikeEntryLayout() {
        return (FinderFullDislikeEntryView) this.dislikeEntryLayout.getValue();
    }

    @Override // xm2.n9
    public int getDragStyle() {
        return this.beforeDragStyle;
    }

    public final View getFloatPlayIcon() {
        return this.N;
    }

    public final View getForwardIcon() {
        return getFastSeekHelper().f298917e;
    }

    public final PAGView getGuidePag() {
        return (PAGView) this.guidePag.getValue();
    }

    public final TextView getGuideTv() {
        return (TextView) this.guideTv.getValue();
    }

    public final boolean getHasHighlightInfo() {
        return this.hasHighlightInfo;
    }

    public final boolean getHidePrivateLike() {
        return this.hidePrivateLike;
    }

    public final c getHideSeekbarTask() {
        return this.hideSeekbarTask;
    }

    public final int getLastProgress() {
        return this.lastProgress;
    }

    public int getMaxProgress() {
        return getRealSeekBar().getMax();
    }

    public final FinderInterceptHorizontalLinearLayout getNewSeekBarTouchArea() {
        return (FinderInterceptHorizontalLinearLayout) this.newSeekBarTouchArea.getValue();
    }

    public final a getOnLongVideoBtnClickListener() {
        return this.onLongVideoBtnClickListener;
    }

    public final a getOnPauseClickListener() {
        return this.onPauseClickListener;
    }

    public final a getOnResumePlayListener() {
        return this.onResumePlayListener;
    }

    public final View getPlayCtrlBtn() {
        Object value = this.playCtrlBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final boolean getRequestNotSeek() {
        return this.requestNotSeek;
    }

    public final View getRewindIcon() {
        return getFastSeekHelper().f298918f;
    }

    public final ViewGroup getSeekLayout() {
        Object value = this.seekLayout.getValue();
        o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final View getSubtitleBtn() {
        Object value = this.subtitleBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // xm2.n9
    public void h(float f16, long j16, long j17) {
        setProgress(d.b(f16 * getRealSeekBar().getMax()));
    }

    @Override // xm2.n9
    /* renamed from: i, reason: from getter */
    public boolean getIsSeekBarTrackingTouch() {
        return this.isSeekBarTrackingTouch;
    }

    @Override // xm2.n9
    public void k(int i16, int i17) {
        m2.j("Finder.FullSeekBarLayout", "showAutoSeekHint: playTime = " + i16 + ", durationSec = " + i17, null);
        this.allSec = i17;
        if (i17 > 0 && getAutoSeekHint().getVisibility() != 0) {
            setProgress(d.b((i16 / this.allSec) * getRealSeekBar().getMax()));
            BaseFinderFeed baseFinderFeed = this.S;
            r1 r1Var = baseFinderFeed instanceof r1 ? (r1) baseFinderFeed : null;
            if (r1Var == null) {
                return;
            }
            r1Var.f355561f = true;
        }
    }

    @Override // xm2.n9
    public boolean l() {
        BaseFinderFeed baseFinderFeed = this.S;
        r1 r1Var = baseFinderFeed instanceof r1 ? (r1) baseFinderFeed : null;
        if (r1Var == null) {
            m2.e("Finder.FullSeekBarLayout", "enableAutoSeek: feed is null", null);
            return false;
        }
        if (!r1Var.f355561f || getAutoSeekHint().getVisibility() == 0) {
            return true;
        }
        BaseFinderFeed baseFinderFeed2 = this.S;
        m2.j("Finder.FullSeekBarLayout", "enableAutoSeek: has been auto seek, feedId = ".concat(v.t(baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L)), null);
        return false;
    }

    public final boolean o() {
        FinderItem feedObject;
        FinderItem feedObject2;
        BaseFinderFeed baseFinderFeed = this.S;
        if ((baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || !a0.h(feedObject2)) ? false : true) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((n) a20.f119266vc).getValue()).p()).booleanValue()) {
                return true;
            }
            BaseFinderFeed baseFinderFeed2 = this.S;
            if ((baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || !feedObject.isLongVideo()) ? false : true) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View playCtrlBtn = getPlayCtrlBtn();
        TextView textView = playCtrlBtn instanceof TextView ? (TextView) playCtrlBtn : null;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(getContext(), R.dimen.b3) * is4.a.m(getContext()));
        }
        ViewGroup.LayoutParams layoutParams = getLongVideoOrientationTurnBtn().getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.width = is4.a.a(getContext(), 32 * is4.a.m(getContext()));
            layoutParams2.height = is4.a.a(getContext(), 30 * is4.a.m(getContext()));
            getLongVideoOrientationTurnBtn().setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = getBulletBtn().getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = is4.a.a(getContext(), 32 * is4.a.m(getContext()));
            layoutParams4.height = is4.a.a(getContext(), 30 * is4.a.m(getContext()));
            getBulletBtn().setLayoutParams(layoutParams4);
        }
        ViewGroup.LayoutParams layoutParams5 = getSubtitleBtn().getLayoutParams();
        LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 != null) {
            layoutParams6.width = is4.a.a(getContext(), 32 * is4.a.m(getContext()));
            layoutParams6.height = is4.a.a(getContext(), 30 * is4.a.m(getContext()));
            getSubtitleBtn().setLayoutParams(layoutParams6);
        }
        getAllTimeLongTv().setTextSize(1, is4.a.m(getContext()) * 14.0f);
        getAllTimeTv().setTextSize(1, 14.0f);
        getCurrentTimeTv().setTextSize(1, 14.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws JSONException {
        super.onDetachedFromWindow();
        z();
        if (this.isPendingExitMode) {
            c cVar = this.hideSeekbarTask;
            if (cVar != null) {
                cVar.cancel(false);
            }
            v("hideSeekbarTask");
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.A1 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        o.g(seekBar, "seekBar");
        if (z16) {
            float max = i16 / seekBar.getMax();
            float f16 = this.allSec;
            P((int) a4.a.a(max * f16, 0.0f, f16 - 1.0f));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        o.g(seekBar, "seekBar");
        this.isSeekBarTrackingTouch = true;
        m9 m9Var = this.f122788x0;
        if (m9Var != null) {
            ((FinderVideoLayout) m9Var).O();
        }
        c cVar = this.hideSeekbarTask;
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        o.g(seekBar, "seekBar");
        this.isSeekBarTrackingTouch = false;
        this.f122772p1 = seekBar.getProgress();
        this.isPendingExitMode = true;
        getFastSeekHelper().f();
        lo2.g.e(getFastSeekHelper(), 0L, null, 3, null);
        m9 m9Var = this.f122788x0;
        if (m9Var != null) {
            ((FinderVideoLayout) m9Var).P(getSeekPercent());
        }
        this.lastProgress = -1;
        this.onResumePlayListener.invoke();
        WeImageView weImageView = this.N;
        if (weImageView != null) {
            weImageView.setVisibility(4);
        }
        c cVar = this.hideSeekbarTask;
        if (cVar != null) {
            cVar.cancel(false);
        }
        u0 u0Var = t0.f344539d;
        b2 b2Var = new b2(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.hideSeekbarTask = t0Var.z(b2Var, 3000L, false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.D1.onTouch(this, motionEvent) || super.onTouchEvent(motionEvent);
    }

    @Override // xm2.n9
    public void onVideoEnded() {
    }

    @Override // xm2.n9
    public void p(boolean z16) {
    }

    public final boolean q(View view, MotionEvent motionEvent) {
        if (view == null || motionEvent == null || !G()) {
            return false;
        }
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = getNewSeekBarTouchArea();
        if (!(newSeekBarTouchArea != null && newSeekBarTouchArea.isHorizontalEvent)) {
            return false;
        }
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea2 = getNewSeekBarTouchArea();
        Rect rect = this.f122794z1;
        if (newSeekBarTouchArea2 != null) {
            newSeekBarTouchArea2.getGlobalVisibleRect(rect);
        }
        if (!this.A1 && motionEvent.getRawY() >= rect.top && motionEvent.getRawY() <= rect.bottom && motionEvent.getRawX() >= rect.left && motionEvent.getRawX() <= rect.right) {
            this.A1 = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return this.A1;
    }

    @Override // xm2.n9
    public void r(FeedData feed) {
        FinderSeekBar seeker;
        o.g(feed, "feed");
        if (!G()) {
            FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
            if (newSeekBarLayout != null) {
                newSeekBarLayout.setVisibility(8);
            }
            FinderFeedNewSeekBarLayout newSeekBarLayout2 = getNewSeekBarLayout();
            seeker = newSeekBarLayout2 != null ? newSeekBarLayout2.getSeeker() : null;
            if (seeker == null) {
                return;
            }
            seeker.setVisibility(4);
            return;
        }
        getCurrentTimeTv().setVisibility(8);
        getSeekBar().setVisibility(8);
        FinderFeedNewSeekBarLayout newSeekBarLayout3 = getNewSeekBarLayout();
        if (newSeekBarLayout3 != null) {
            newSeekBarLayout3.setVisibility(0);
        }
        boolean z16 = this.f122779t == 2;
        this.f122781u = z16;
        if (z16) {
            FinderFeedNewSeekBarLayout newSeekBarLayout4 = getNewSeekBarLayout();
            seeker = newSeekBarLayout4 != null ? newSeekBarLayout4.getSeeker() : null;
            if (seeker == null) {
                return;
            }
            seeker.setVisibility(0);
        }
    }

    @Override // xm2.n9
    public void s(float f16, int i16, int i17) {
        this.allSec = i17;
        if (i16 <= 1) {
            this.f122772p1 = -1;
        }
        O(i16, i17);
        P(i16);
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        hd hdVar = (hd) zVar.a((AppCompatActivity) context).e(hd.class);
        if (hdVar != null) {
            hdVar.f126551n.put(Long.valueOf(hdVar.f126547g), Integer.valueOf(i16));
        }
    }

    public final void setAdjustPositionCallback(a aVar) {
        this.adjustPositionCallback = aVar;
    }

    public final void setAllSec(int i16) {
        this.allSec = i16;
    }

    public final void setBeforeDragStyle(int i16) {
        this.beforeDragStyle = i16;
    }

    public final void setFakeFloatPlayIcon(WeImageView weImageView) {
        this.R = weImageView;
    }

    public final void setFinderSelfScene(boolean z16) {
        this.isFinderSelfScene = z16;
    }

    public final void setHasHighlightInfo(boolean z16) {
        this.hasHighlightInfo = z16;
    }

    public final void setHidePrivateLike(boolean z16) {
        this.hidePrivateLike = z16;
    }

    public final void setHideSeekbarTask(c cVar) {
        this.hideSeekbarTask = cVar;
    }

    public final void setInScaleModeCallback(a aVar) {
        this.isInScaleModeCallback = aVar;
    }

    public final void setLastProgress(int i16) {
        this.lastProgress = i16;
    }

    public final void setOnLongVideoBtnClickListener(a aVar) {
        o.g(aVar, "<set-?>");
        this.onLongVideoBtnClickListener = aVar;
    }

    public final void setOnPauseClickListener(a aVar) {
        o.g(aVar, "<set-?>");
        this.onPauseClickListener = aVar;
    }

    public final void setOnResumePlayListener(a aVar) {
        o.g(aVar, "<set-?>");
        this.onResumePlayListener = aVar;
    }

    public final void setPendingExitMode(boolean z16) {
        this.isPendingExitMode = z16;
    }

    public final void setPlayIconState(boolean z16) {
        if (this.isShareGuidePause) {
            return;
        }
        WeImageView weImageView = this.R;
        if (weImageView != null) {
            K(weImageView, z16);
        } else {
            K(this.N, z16);
        }
    }

    public final void setPlayingCallback(a aVar) {
        o.g(aVar, "<set-?>");
        this.isPlayingCallback = aVar;
    }

    public final void setPlayingStatus(boolean z16) {
        FinderItem feedObject;
        this.V = z16;
        if (z16) {
            WeImageView pauseIcon = getPauseIcon();
            if (pauseIcon != null) {
                pauseIcon.setImageDrawable(this.f122771p0);
            }
            setPlayIconState(false);
        } else {
            WeImageView pauseIcon2 = getPauseIcon();
            if (pauseIcon2 != null) {
                pauseIcon2.setImageDrawable(this.W);
            }
            setPlayIconState(true);
        }
        setNewSeekBarStatus(z16);
        if (this.S != null) {
            a20 a20Var = a20.f118939a;
            if (((Number) a20Var.f0().p()).intValue() == 1) {
                A(true);
            } else {
                BaseFinderFeed baseFinderFeed = this.S;
                if ((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !a0.g(feedObject, false)) ? false : true) {
                    A(false);
                } else if (((Number) a20Var.f0().p()).intValue() == 2) {
                    if (z16) {
                        A(false);
                    } else {
                        A(true);
                    }
                } else if (((Number) a20Var.f0().p()).intValue() == 3) {
                    A(true);
                } else {
                    A(false);
                }
            }
        }
        if (z16) {
            if (this.isSeekMode) {
                return;
            }
            lo2.g.e(getFastSeekHelper(), 0L, null, 2, null);
        } else {
            getFastSeekHelper().f();
            lo2.g.e(getFastSeekHelper(), 0L, null, 3, null);
            c cVar = this.hideSeekbarTask;
            if (cVar != null) {
                cVar.cancel(false);
            }
        }
    }

    @Override // xm2.n9
    public void setProgress(int i16) {
        if (i16 <= 1) {
            this.f122772p1 = -1;
        }
        if (!this.A1) {
            getRealSeekBar().setProgress(Math.max(this.f122772p1, i16));
        }
        lo2.g fastSeekHelper = getFastSeekHelper();
        m9 m9Var = this.f122788x0;
        FinderVideoLayout finderVideoLayout = m9Var instanceof FinderVideoLayout ? (FinderVideoLayout) m9Var : null;
        k4 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        fastSeekHelper.f298914b = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
    }

    public final void setRequestNotSeek(boolean z16) {
        this.requestNotSeek = z16;
    }

    @Override // xm2.n9
    public void setSeekBarCallback(m9 callback) {
        o.g(callback, "callback");
        this.f122788x0 = callback;
        lo2.g fastSeekHelper = getFastSeekHelper();
        FinderVideoLayout finderVideoLayout = callback instanceof FinderVideoLayout ? (FinderVideoLayout) callback : null;
        k4 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        fastSeekHelper.f298914b = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
    }

    public final void setSeekBarTrackingTouch(boolean z16) {
        this.isSeekBarTrackingTouch = z16;
    }

    public final void setSeekMode(boolean z16) {
        this.isSeekMode = z16;
    }

    public final void setShareGuidePause(boolean z16) {
        this.isShareGuidePause = z16;
    }

    @Override // xm2.n9
    /* renamed from: t, reason: from getter */
    public boolean getIsSeekMode() {
        return this.isSeekMode;
    }

    @Override // xm2.n9
    public void u() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0141  */
    @Override // xm2.n9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(java.lang.String r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout.v(java.lang.String):void");
    }

    public final boolean w(View view, MotionEvent motionEvent) {
        if (view == null || motionEvent == null || !this.isSeekMode || G()) {
            return false;
        }
        int action = motionEvent.getAction();
        Rect rect = this.f122794z1;
        if (action == 0) {
            getSeekBar().getGlobalVisibleRect(rect);
        }
        if (!this.A1 && motionEvent.getAction() == 0) {
            float rawY = motionEvent.getRawY();
            int i16 = rect.top;
            int i17 = this.B1;
            if (rawY >= i16 - i17 && motionEvent.getRawY() <= rect.bottom + i17 && motionEvent.getRawX() >= rect.left && motionEvent.getRawX() <= rect.right) {
                this.A1 = true;
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return this.A1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004c, code lost:
    
        if (((r1 == null || (r1 = r1.getFeedObject()) == null || !r1.canShowSubtitleBtn()) ? false : true) != false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() {
        /*
            r19 = this;
            r0 = r19
            boolean r1 = r19.D()
            r2 = 0
            if (r1 != 0) goto L95
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = r0.S
            r3 = 1
            if (r1 == 0) goto L1c
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r1.getFeedObject()
            if (r1 == 0) goto L1c
            boolean r1 = r1.isNativeDramaFeedLock()
            if (r1 != r3) goto L1c
            r1 = r3
            goto L1d
        L1c:
            r1 = r2
        L1d:
            if (r1 != 0) goto L95
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = r0.S
            if (r1 == 0) goto L31
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r1.getFeedObject()
            if (r1 == 0) goto L31
            boolean r1 = r1.isLongVideo()
            if (r1 != r3) goto L31
            r1 = r3
            goto L32
        L31:
            r1 = r2
        L32:
            if (r1 != 0) goto L4e
            boolean r1 = r19.o()
            if (r1 != 0) goto L4e
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = r0.S
            if (r1 == 0) goto L4b
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r1.getFeedObject()
            if (r1 == 0) goto L4b
            boolean r1 = r1.canShowSubtitleBtn()
            if (r1 != r3) goto L4b
            goto L4c
        L4b:
            r3 = r2
        L4c:
            if (r3 == 0) goto L95
        L4e:
            android.view.View r1 = r19.getLongVideoLayout()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r3.add(r4)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r5 = r3.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout"
            java.lang.String r7 = "checkShowLongVideoLayout"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r1
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r2 = r3.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout"
            java.lang.String r6 = "checkShowLongVideoLayout"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r1
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            goto Ldd
        L95:
            android.view.View r1 = r19.getLongVideoLayout()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            r4 = 8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r12 = r3.toArray()
            java.lang.String r13 = "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout"
            java.lang.String r14 = "checkShowLongVideoLayout"
            java.lang.String r15 = "()V"
            java.lang.String r16 = "android/view/View_EXEC_"
            java.lang.String r17 = "setVisibility"
            java.lang.String r18 = "(I)V"
            r11 = r1
            ie0.a.d(r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.Object r2 = r3.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r12 = "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout"
            java.lang.String r13 = "checkShowLongVideoLayout"
            java.lang.String r14 = "()V"
            java.lang.String r15 = "android/view/View_EXEC_"
            java.lang.String r16 = "setVisibility"
            java.lang.String r17 = "(I)V"
            r11 = r1
            ie0.a.f(r11, r12, r13, r14, r15, r16, r17)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout.x():void");
    }

    public final void y(boolean z16) {
        if (D()) {
            if (!z16) {
                Object parent = getParent();
                o.e(parent, "null cannot be cast to non-null type android.view.View");
                View viewFindViewById = ((View) parent).findViewById(R.id.ee3);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "checkShowNewSeekBarInScaleMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "checkShowNewSeekBarInScaleMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                Context context = getContext();
                o.f(context, "getContext(...)");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                e eVar = (e) zVar.a((AppCompatActivity) context).e(e.class);
                if (eVar != null) {
                    eVar.I3(0);
                }
                FinderFeedNewSeekBarLayout newSeekBarLayout = getNewSeekBarLayout();
                if (newSeekBarLayout != null) {
                    newSeekBarLayout.setInScaleModeCallback(null);
                }
                FinderFeedNewSeekBarLayout newSeekBarLayout2 = getNewSeekBarLayout();
                if (newSeekBarLayout2 == null) {
                    return;
                }
                newSeekBarLayout2.setVisibility(8);
                return;
            }
            if (!G()) {
                FinderFeedNewSeekBarLayout newSeekBarLayout3 = getNewSeekBarLayout();
                if (newSeekBarLayout3 != null) {
                    newSeekBarLayout3.setVisibility(8);
                }
                FinderFeedNewSeekBarLayout newSeekBarLayout4 = getNewSeekBarLayout();
                FinderSeekBar seeker = newSeekBarLayout4 != null ? newSeekBarLayout4.getSeeker() : null;
                if (seeker == null) {
                    return;
                }
                seeker.setVisibility(4);
                return;
            }
            Object parent2 = getParent();
            o.e(parent2, "null cannot be cast to non-null type android.view.View");
            View viewFindViewById2 = ((View) parent2).findViewById(R.id.ee3);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "checkShowNewSeekBarInScaleMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "checkShowNewSeekBarInScaleMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FinderFeedNewSeekBarLayout newSeekBarLayout5 = getNewSeekBarLayout();
            if (newSeekBarLayout5 != null) {
                newSeekBarLayout5.setInScaleModeCallback(this.isInScaleModeCallback);
            }
            Context context2 = getContext();
            o.f(context2, "getContext(...)");
            z zVar2 = z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            e eVar2 = (e) zVar2.a((AppCompatActivity) context2).e(e.class);
            if (eVar2 != null) {
                eVar2.I3(8);
            }
            getCurrentTimeTv().setVisibility(8);
            getSeekBar().setVisibility(8);
            FinderFeedNewSeekBarLayout newSeekBarLayout6 = getNewSeekBarLayout();
            if (newSeekBarLayout6 == null) {
                return;
            }
            newSeekBarLayout6.setVisibility(0);
        }
    }

    public final void z() {
        View guideLayout = getGuideLayout();
        if (guideLayout != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(guideLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "dismissNewSeekBarGuide", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            guideLayout.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(guideLayout, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "dismissNewSeekBarGuide", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View guideLayout2 = getGuideLayout();
        if (guideLayout2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(guideLayout2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "dismissNewSeekBarGuide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            guideLayout2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(guideLayout2, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout", "dismissNewSeekBarGuide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderInterceptHorizontalLinearLayout newSeekBarTouchArea = getNewSeekBarTouchArea();
        if (newSeekBarTouchArea != null) {
            newSeekBarTouchArea.setAlpha(1.0f);
        }
        AnimatorSet animatorSet = this.f122789x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f122792y1;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFullSeekBarLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.newSeekBarLayout = h.a(new w1(this));
        this.newSeekBarTouchArea = h.a(new x1(this));
        this.seekBar = h.a(new f2(this));
        this.onResumePlayListener = a2.f424804d;
        this.onPauseClickListener = z1.f425313d;
        this.isPlayingCallback = s1.f425161d;
        this.onLongVideoBtnClickListener = y1.f425280d;
        this.lastProgress = -1;
        this.f122777s = ((Number) a20.f118939a.n0().p()).intValue() == 1;
        this.f122779t = ((Number) ((o32.g) ((n) a20.f119039g9).getValue()).p()).intValue();
        this.seekLayout = h.a(new g2(this));
        this.currentTimeTv = h.a(new e1(this));
        this.allTimeTv = h.a(new a1(this));
        this.allTimeLongTv = h.a(new z0(this));
        this.longVideoLayout = h.a(new u1(this));
        this.videoMsgLayout = h.a(new q2(this));
        this.autoSeekHint = h.a(new c1(this));
        this.longVideoOrientationTurnBtn = h.a(new v1(this));
        this.videoOrientationTurnBtn = h.a(new r2(this));
        this.playCtrlBtn = h.a(new d2(this));
        this.bulletBtn = h.a(new d1(this));
        this.subtitleBtn = h.a(new o2(this));
        this.dislikeEntryLayout = h.a(new f1(this));
        this.fastSeekHelper = h.a(new h1(this));
        this.L = true;
        this.pauseIcon = h.a(new c2(this));
        this.W = getResources().getDrawable(R.raw.icons_filled_play);
        this.f122771p0 = getResources().getDrawable(R.raw.icons_filled_pause);
        this.f122772p1 = -1;
        this.guideConfig = h.a(j1.f424980d);
        this.guideLayout = h.a(new k1(this));
        this.guideTv = h.a(new m1(this));
        this.guidePag = h.a(new l1(this));
        this.f122786w1 = "finder_new_seek_bar_guid_finger.pag";
        this.f122794z1 = new Rect();
        this.B1 = getContext().getResources().getDimensionPixelOffset(R.dimen.cz);
        this.beforeDragStyle = -1;
        this.D1 = new g1(this);
    }
}
