package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveCdnUserEnterLiveTimeCostStruct;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.ai;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.be0;
import com.tencent.mm.plugin.finder.live.plugin.bi;
import com.tencent.mm.plugin.finder.live.plugin.ci;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.ei;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.plugin.finder.live.plugin.eu;
import com.tencent.mm.plugin.finder.live.plugin.ev;
import com.tencent.mm.plugin.finder.live.plugin.fg0;
import com.tencent.mm.plugin.finder.live.plugin.g80;
import com.tencent.mm.plugin.finder.live.plugin.gd0;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.he0;
import com.tencent.mm.plugin.finder.live.plugin.hv;
import com.tencent.mm.plugin.finder.live.plugin.ie0;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.jc0;
import com.tencent.mm.plugin.finder.live.plugin.je0;
import com.tencent.mm.plugin.finder.live.plugin.k70;
import com.tencent.mm.plugin.finder.live.plugin.ke0;
import com.tencent.mm.plugin.finder.live.plugin.kn;
import com.tencent.mm.plugin.finder.live.plugin.l60;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.lf0;
import com.tencent.mm.plugin.finder.live.plugin.lj0;
import com.tencent.mm.plugin.finder.live.plugin.m10;
import com.tencent.mm.plugin.finder.live.plugin.mg0;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.plugin.finder.live.plugin.mx;
import com.tencent.mm.plugin.finder.live.plugin.ne0;
import com.tencent.mm.plugin.finder.live.plugin.ni;
import com.tencent.mm.plugin.finder.live.plugin.ni0;
import com.tencent.mm.plugin.finder.live.plugin.no;
import com.tencent.mm.plugin.finder.live.plugin.oh0;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.pd;
import com.tencent.mm.plugin.finder.live.plugin.q80;
import com.tencent.mm.plugin.finder.live.plugin.rg0;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.si;
import com.tencent.mm.plugin.finder.live.plugin.si0;
import com.tencent.mm.plugin.finder.live.plugin.th0;
import com.tencent.mm.plugin.finder.live.plugin.uc0;
import com.tencent.mm.plugin.finder.live.plugin.ug0;
import com.tencent.mm.plugin.finder.live.plugin.uh0;
import com.tencent.mm.plugin.finder.live.plugin.ul;
import com.tencent.mm.plugin.finder.live.plugin.v10;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.vf0;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.plugin.zd0;
import com.tencent.mm.plugin.finder.live.widget.vd;
import com.tencent.mm.plugin.finder.live.widget.wl;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.rfx.RfxPagView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import org.libpag.PAGView;
import wq4.a02;
import wq4.a72;
import wq4.aj1;
import wq4.al2;
import wq4.dd1;
import wq4.fd1;
import wq4.gy0;
import wq4.jp1;
import wq4.mz3;
import wq4.qw1;
import wq4.rg1;
import wq4.rw1;
import wq4.xa1;
import wq4.y61;
import x52.nl;
import y62.at;

@Metadata(d1 = {"\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\u0010\u0099\u0001\u001a\u00030\u0098\u0001\u0012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001\u0012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u0001\u0012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010v\u00a2\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0005J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J=\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u00a2\u0006\u0004\b \u0010!J\u0006\u0010\"\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019J)\u0010$\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u000fJ\u0018\u0010)\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001bH\u0016J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0007H\u0016J\b\u0010,\u001a\u00020\u001bH\u0016J\b\u0010-\u001a\u00020\u0005H\u0016J\b\u0010.\u001a\u00020\u0005H\u0016J\b\u0010/\u001a\u00020\u0005H\u0016J\b\u00100\u001a\u00020\u0005H\u0016J\b\u00101\u001a\u00020\u0005H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u0005H\u0016J\b\u00104\u001a\u00020\u000fH\u0016J\b\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u00020\u0005H\u0016J\b\u00108\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0005H\u0016J\u001a\u0010>\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016J2\u0010D\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010<H\u0016J,\u0010J\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020\u000f2\b\u0010G\u001a\u0004\u0018\u00010\u001b2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016J\u001a\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u000f2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016J\u001a\u0010P\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u000f2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016J\u0010\u0010S\u001a\u00020\u00052\u0006\u0010R\u001a\u00020QH\u0016J\u0010\u0010V\u001a\u00020\u00052\u0006\u0010U\u001a\u00020TH\u0016J\u0010\u0010X\u001a\u00020\u00052\u0006\u0010U\u001a\u00020WH\u0016J\b\u0010Y\u001a\u00020\u0005H\u0016J\u0010\u0010\\\u001a\u00020\u00052\u0006\u0010[\u001a\u00020ZH\u0016J\b\u0010]\u001a\u00020\u0005H\u0016J\u0018\u0010`\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u001b2\u0006\u0010_\u001a\u00020\u001bH\u0016J\u0010\u0010b\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u0007H\u0016J\b\u0010c\u001a\u00020\u0005H\u0016J\b\u0010e\u001a\u0004\u0018\u00010dJ/\u0010k\u001a\u00020\u00052\u0006\u0010f\u001a\u00020\u000f2\u000e\u0010h\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0g2\u0006\u0010j\u001a\u00020iH\u0016\u00a2\u0006\u0004\bk\u0010lJ\u0006\u0010m\u001a\u00020\u0005J\u0006\u0010o\u001a\u00020nJ\u0006\u0010p\u001a\u00020\u0005J\u0006\u0010q\u001a\u00020\u0005J\u0006\u0010r\u001a\u00020\u0007J\u0006\u0010s\u001a\u00020\u0007J\u0010\u0010u\u001a\u00020\u00052\u0006\u0010t\u001a\u00020nH\u0016R\u0019\u0010w\u001a\u0004\u0018\u00010v8\u0006\u00a2\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0014\u0010{\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b{\u0010|R%\u0010}\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R(\u0010\u0083\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b\u0083\u0001\u0010~\u001a\u0006\b\u0083\u0001\u0010\u0080\u0001\"\u0006\b\u0084\u0001\u0010\u0082\u0001R(\u0010\u0085\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b\u0085\u0001\u0010~\u001a\u0006\b\u0086\u0001\u0010\u0080\u0001\"\u0006\b\u0087\u0001\u0010\u0082\u0001R/\u0010A\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f8\u0006@FX\u0086\u000e\u00a2\u0006\u0017\n\u0005\bA\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010\u008d\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u0088\u0001\u001a\u0006\b\u008e\u0001\u0010\u008a\u0001\"\u0006\b\u008f\u0001\u0010\u008c\u0001R \u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050\u0090\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R \u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050\u0090\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R\"\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020:0g8\u0006\u00a2\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\u00a8\u0006\u00a0\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveVisitorPluginLayout;", "Ltd2/c;", "Lcom/tencent/mm/modelbase/u0;", "Landroid/view/ViewGroup;", "vg", "Loh5/f0;", "releasePAG", "", "restart", "Lxd2/m;", "data", "tryShowRoleChangeTips", "tryReportJoinLiveWaitResp", "tryReportPauseRecovery", "tryReportPause", "", "getRelativeLayoutId", "bindData", "Lei0/v0;", "getTRTCLiveCore", "isHistoryGuide", "showFinderNewGuide", "hideFinderNewGuide", "isFromFloat", "activate", "", "liveId", "", "streamUrl", "audienceMode", "mute", "withAnim", "preloadLive", "(JLjava/lang/String;Ljava/lang/Integer;ZZ)V", "notifyUpdateMessage", "notifyShowCommentStorage", "preloadNextLive", "(JLjava/lang/String;Ljava/lang/Integer;)Z", "prepareNextLive", "state", "incomingNumber", "onCallStateChanged", "rotationEnable", "onRotationSwitchChange", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "start", "stop", "resume", "pause", "mount", "unMount", "release", "getLiveRole", "onBattleStart", "onBattleEnd", "onBattleDismiss", "onBattleApply", "onBattleClose", "Laj0/b;", "status", "Landroid/os/Bundle;", "param", "statusChange", "liveState", "liveStateChange", "uiState", "uiStateChange", "extraMsg", "applyState", "errType", "errCode", "errMsg", "Lcom/tencent/mm/modelbase/n1;", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "onSceneEnd", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, "onLiveEventCallback", "code", "Lwq4/mz3;", "seiData", "callbackSEIData", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Lxi0/a;", "info", "onAcceptLiveMic", "Lxi0/f;", "onCloseLiveMic", "onPayCloseCheck", "Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;", "jumpInfo", "jumpPayEvaluate", "onApplyMicTimeout", gl.d4.COL_USERNAME, "tip", "showBlurBgWithTimeCount", "withAnimation", "hideLoadingLayer", "hideTimeCount", "Lbc2/a;", "getIFinderLiveCommonAdapter", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "checkMiniWindow", "", "getBlurBgElevation", "clearForSideBar", "showFromSideBar", "isInputMode", "isPromotePluginOpen", "alpha", "setAlpha", "Lwq4/al2;", "reportObj", "Lwq4/al2;", "getReportObj", "()Lwq4/al2;", "TAG", "Ljava/lang/String;", "shouldReactiveAfterResume", "Z", "getShouldReactiveAfterResume", "()Z", "setShouldReactiveAfterResume", "(Z)V", "isPresentedInTimeLineUI", "setPresentedInTimeLineUI", "hasQuitLiveActionReported", "getHasQuitLiveActionReported", "setHasQuitLiveActionReported", "I", "getUiState", "()I", "setUiState", "(I)V", "hashCode", "getHashCode", "setHashCode", "Lkotlin/Function0;", "liveMessageCallback", "Ldi5/a;", "liveSlowMessageCallback", "skipStatus", "[Laj0/b;", "getSkipStatus", "()[Laj0/b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/Fragment;", "uicFragment", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/Fragment;Landroid/util/AttributeSet;Lwq4/al2;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVisitorPluginLayout extends td2.c implements com.tencent.mm.modelbase.u0 {
    private final String TAG;
    private boolean hasQuitLiveActionReported;
    private int hashCode;
    private boolean isPresentedInTimeLineUI;
    private di5.a liveMessageCallback;
    private di5.a liveSlowMessageCallback;
    private final al2 reportObj;
    private boolean shouldReactiveAfterResume;
    private final aj0.b[] skipStatus;
    private int uiState;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$activate$1 */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements di5.a {

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$activate$1$1 */
        public static final class C00581 extends kotlin.jvm.internal.q implements di5.a {
            final /* synthetic */ FinderLiveVisitorPluginLayout this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00581(FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout) {
                super(0);
                this.this$0 = finderLiveVisitorPluginLayout;
            }

            @Override // di5.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m115invoke();
                return oh5.f0.f319900a;
            }

            /* renamed from: invoke */
            public final void m115invoke() {
                aj0.c.e(this.this$0, aj0.b.H, null, 2, null);
            }
        }

        public AnonymousClass1() {
            super(0);
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m114invoke();
            return oh5.f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m114invoke() {
            ah0.v.V(new C00581(FinderLiveVisitorPluginLayout.this));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$activate$2 */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.q implements di5.a {

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$activate$2$1 */
        public static final class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                aj0.c.e(finderLiveVisitorPluginLayout, aj0.b.f3799q1, null, 2, null);
            }
        }

        public AnonymousClass2() {
            super(0);
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m116invoke();
            return oh5.f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m116invoke() {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout.activate.2.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    aj0.c.e(finderLiveVisitorPluginLayout, aj0.b.f3799q1, null, 2, null);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "available", "Loh5/f0;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$activate$3 */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.q implements di5.l {
        public AnonymousClass3() {
            super(1);
        }

        @Override // di5.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return oh5.f0.f319900a;
        }

        public final void invoke(boolean z16) {
            if (z16) {
                aj0.c.e(FinderLiveVisitorPluginLayout.this, aj0.b.A1, null, 2, null);
            } else {
                aj0.c.e(FinderLiveVisitorPluginLayout.this, aj0.b.f3829w1, null, 2, null);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "interrupted", "Loh5/f0;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$activate$4 */
    public static final class AnonymousClass4 extends kotlin.jvm.internal.q implements di5.l {
        public AnonymousClass4() {
            super(1);
        }

        @Override // di5.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
            invoke(((Boolean) obj).booleanValue());
            return oh5.f0.f319900a;
        }

        public final void invoke(boolean z16) throws Throwable {
            Bundle bundle = new Bundle();
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = FinderLiveVisitorPluginLayout.this;
            bundle.putInt("PARAM_LIVE_ANCHOR_STATUS_EXCEPTION_SECNE", 2);
            if (z16) {
                finderLiveVisitorPluginLayout.statusChange(aj0.b.V1, bundle);
            } else {
                finderLiveVisitorPluginLayout.statusChange(aj0.b.W1, bundle);
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout$notifyShowCommentStorage$1 */
    public static final class C01321 extends kotlin.jvm.internal.q implements di5.a {
        final /* synthetic */ long $liveId;
        final /* synthetic */ FinderLiveVisitorPluginLayout this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01321(long j16, FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout) {
            super(0);
            this.$liveId = j16;
            this.this$0 = finderLiveVisitorPluginLayout;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m119invoke();
            return oh5.f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m119invoke() {
            List list;
            List list2;
            qb2.t4 t4Var = qb2.t4.f334939a;
            long j16 = this.$liveId;
            com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", "[getComments] liveId=" + j16, null);
            synchronized (t4Var.b()) {
                qb2.o4 o4Var = (qb2.o4) t4Var.b().get(Long.valueOf(j16));
                StringBuilder sb6 = new StringBuilder("[getComments-enter] liveId=");
                sb6.append(j16);
                sb6.append(", size=");
                sb6.append((o4Var == null || (list2 = o4Var.f334728b) == null) ? 0 : list2.size());
                com.tencent.mm.sdk.platformtools.m2.j("Micro.FinderLiveCommentTemporaryStorage", sb6.toString(), null);
                if (o4Var == null) {
                    list = null;
                } else if (nt0.kc.c() - o4Var.f334729c < 30000) {
                    list = o4Var.f334728b;
                } else {
                    t4Var.b().remove(Long.valueOf(j16));
                    list = null;
                }
            }
            if (list != null) {
                List list3 = list.isEmpty() ^ true ? list : null;
                if (list3 != null) {
                    FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = this.this$0;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (!((zd2.t4) finderLiveVisitorPluginLayout.business(zd2.t4.class)).f444100x.contains(((qb2.fd) obj).t())) {
                            arrayList.add(obj);
                        }
                    }
                    FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = this.this$0;
                    List list4 = ((zd2.t4) finderLiveVisitorPluginLayout2.business(zd2.t4.class)).f444100x;
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((qb2.fd) it.next()).t());
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        String str = (String) obj2;
                        if (!(str == null || str.length() == 0)) {
                            arrayList3.add(obj2);
                        }
                    }
                    list4.addAll(arrayList3);
                    ((zd2.t4) finderLiveVisitorPluginLayout2.business(zd2.t4.class)).f444085f.addAll(arrayList);
                    finderLiveVisitorPluginLayout2.notifyUpdateMessage();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorPluginLayout(Context context, Fragment fragment, AttributeSet attributeSet, al2 al2Var) {
        super(context, fragment, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.reportObj = al2Var;
        this.TAG = "Finder.LiveVisitorPluginLayout@" + hashCode();
        this.liveMessageCallback = new FinderLiveVisitorPluginLayout$liveMessageCallback$1(this);
        this.liveSlowMessageCallback = new FinderLiveVisitorPluginLayout$liveSlowMessageCallback$1(this);
        this.skipStatus = new aj0.b[]{aj0.b.f3848z3, aj0.b.f3774k3, aj0.b.W2, aj0.b.L2};
    }

    private final void tryReportJoinLiveWaitResp() {
        String str;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(bd2.v.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        bd2.v vVar = (bd2.v) c1VarA;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str2 = ((jz) ((pp2.k9) zVar2.a((AppCompatActivity) context2).c(pp2.k9.class))).f126840s;
        String str3 = "";
        if (vVar.f14521e) {
            oh5.l lVarB = vVar.f14525i.b();
            boolean zBooleanValue = ((Boolean) lVarB.f319907d).booleanValue();
            String str4 = (String) lVarB.f319908e;
            if (zBooleanValue) {
                yc2.m1 m1Var = yc2.m1.f434097d;
                str3 = "temp_33";
            }
            str = str4;
        } else {
            str = str2;
        }
        String str5 = str3;
        vd2.a aVar = (vd2.a) business(vd2.a.class);
        int i16 = getContext().getResources().getConfiguration().orientation;
        HashMap map = new HashMap();
        map.put("hscreen_switch_status", rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_MODE_NEW_INT_SYNC, 1).toString());
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_RANGE_INT_SYNC, 1);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        map.put("barrage_range", String.valueOf(((Integer) objM).intValue() + 1));
        Object objM2 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_TRANS_INT_SYNC, 1);
        kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Int");
        map.put("transparency_range", String.valueOf(((Integer) objM2).intValue() + 1));
        map.put("watch_identity", String.valueOf(k12.b.f285577e.u1().getInteger(4)));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        if ((rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L) & 16) != 0) {
            map.put("user_identity_privacy", "2");
        } else {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            if ((32 & rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L)) != 0) {
                map.put("user_identity_privacy", "3");
            } else {
                map.put("user_identity_privacy", "1");
            }
        }
        aVar.A3(i16, str5, str, true, map);
    }

    private final void tryReportPause() throws JSONException {
        TextView textView = getLoadingTipWidget().f113539h;
        boolean z16 = false;
        if (textView != null && textView.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        p62.p8.b(p62.p8.f325054a, 1, ((zd2.v0) business(zd2.v0.class)).K4, 0, false, 12, null);
    }

    private final void tryReportPauseRecovery() throws JSONException {
        TextView textView = getLoadingTipWidget().f113539h;
        boolean z16 = false;
        if (textView != null && textView.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16 || getLoadingTipWidget().f113543l <= 0) {
            return;
        }
        p62.p8.b(p62.p8.f325054a, 2, getLoadingTipWidget().f113543l, 0, false, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void tryShowRoleChangeTips(boolean r4, xd2.m r5) throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            if (r4 == 0) goto L4b
            com.tencent.mm.autogen.events.FeedUpdateEvent r4 = r5.f422699p
            r5 = 0
            if (r4 == 0) goto L11
            dl.ka r4 = r4.f51600g
            if (r4 == 0) goto L11
            boolean r4 = r4.f213401m
            r0 = 1
            if (r4 != r0) goto L11
            goto L12
        L11:
            r0 = r5
        L12:
            if (r0 == 0) goto L4b
            boolean r4 = tryShowRoleChangeTips$isPayForChargeLive(r3)
            if (r4 != 0) goto L4b
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2131766464(0x7f102cc0, float:1.9164119E38)
            java.lang.String r4 = r4.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.o.f(r4, r0)
            r3.showProgressWithTips(r4)
            fe2.l5 r4 = r3.getLivingUIC()
            if (r4 == 0) goto L4b
            java.lang.String r0 = r4.f228160f
            java.lang.String r1 = "resetBgmPlayState!"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            r4.f228157d1 = r2
            r4.f228159e1 = r5
            com.tencent.mm.plugin.finder.live.plugin.rg0 r4 = r4.D()
            if (r4 == 0) goto L4b
            r4.f108100q = r2
            r4.f108101r = r5
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout.tryShowRoleChangeTips(boolean, xd2.m):void");
    }

    private static final boolean tryShowRoleChangeTips$isPayForChargeLive(FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout) {
        boolean z16 = ((zd2.g0) finderLiveVisitorPluginLayout.business(zd2.g0.class)).f443780f == 1;
        zd2.g0 g0Var = (zd2.g0) finderLiveVisitorPluginLayout.business(zd2.g0.class);
        if (g0Var.f443780f != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", "cacheLiveMode 0", null);
        }
        g0Var.f443780f = 0;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveVisitorPluginLayout.TAG, "activate isChargeLive:" + z16 + " but change normal mode now!", null);
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void activate(xd2.m data, boolean z16, boolean z17) throws Resources.NotFoundException {
        LiveBottomSheetPanel liveBottomSheetPanel;
        int i16;
        ViewGroup viewGroup;
        ViewStub viewStub;
        ViewStub viewStub2;
        ViewStub viewStub3;
        ViewStub viewStub4;
        View viewJ;
        View viewJ2;
        ViewGroup viewGroup2;
        kotlin.jvm.internal.o.g(data, "data");
        super.activate(data, z16, z17);
        tryShowRoleChangeTips(z17, data);
        aq2.b.f8722a.d(this.TAG, "activate " + data);
        ((r62.l) business(r62.l.class)).B3();
        if (!z16) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
            p0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#markBeginEnterLive " + j16, null);
            FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStructGa = p0Var.ga(j16);
            finderLiveCdnUserEnterLiveTimeCostStructGa.f54262e = j16;
            finderLiveCdnUserEnterLiveTimeCostStructGa.f54263f = nt0.kc.c();
        }
        ni0.s liveCore = getLiveCore();
        if (liveCore != null) {
            liveCore.w0(1);
        }
        fe2.p5 livePrepareUIC = getLivePrepareUIC();
        if (livePrepareUIC != null) {
            ((zd2.v0) livePrepareUIC.c(zd2.v0.class)).B4();
        }
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            aq2.c cVar = ld2.w2.f297840a;
            cVar.a("LivingUIC onSelected start");
            StringBuilder sb6 = new StringBuilder("onSelected thisCode: ");
            sb6.append(livingUIC.hashCode());
            sb6.append(" isLandscape: ");
            td2.c cVar2 = livingUIC.f389183c;
            sb6.append(cVar2 != null ? Boolean.valueOf(cVar2.isLandscape()) : null);
            sb6.append(" context: ");
            AppCompatActivity appCompatActivity = livingUIC.f389182b;
            sb6.append(appCompatActivity);
            sb6.append(" contextLandScape: ");
            sb6.append(appCompatActivity.getResources().getConfiguration().orientation == 2);
            sb6.append(' ');
            String string = sb6.toString();
            String str = livingUIC.f228160f;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            cVar.a("lazyInitPlugins start");
            td2.c cVar3 = livingUIC.f389183c;
            if (cVar3 != null) {
                StringBuilder sb7 = new StringBuilder("lazyInitPlugins thisCode: ");
                sb7.append(livingUIC.hashCode());
                sb7.append(" isLandscape: ");
                sb7.append(cVar3.isLandscape());
                sb7.append(" context: ");
                sb7.append(appCompatActivity);
                sb7.append(" basePlugin: ");
                sb7.append(cVar3);
                sb7.append(" configuration: ");
                sb7.append(appCompatActivity.getResources().getConfiguration());
                sb7.append(" hashCode: ");
                sb7.append(appCompatActivity.getResources().getConfiguration().hashCode());
                sb7.append(" contextLandScape: ");
                sb7.append(appCompatActivity.getResources().getConfiguration().orientation == 2);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                View viewFindViewById = cVar3.findViewById(R.id.iap);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new fe2.j2(livingUIC));
                }
                if (livingUIC.f228164g0 == null) {
                    com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = (com.tencent.mm.plugin.finder.live.plugin.w0) livingUIC.V(new fe2.u2(cVar3));
                    livingUIC.f228164g0 = w0Var;
                    if (w0Var != null) {
                        w0Var.K0(8);
                    }
                }
                if (livingUIC.f228167h0 == null) {
                    com.tencent.mm.plugin.finder.live.plugin.y0 y0Var = (com.tencent.mm.plugin.finder.live.plugin.y0) livingUIC.V(new fe2.e3(cVar3));
                    livingUIC.f228167h0 = y0Var;
                    if (y0Var != null) {
                        y0Var.K0(8);
                    }
                }
                if (livingUIC.f228170i0 == null) {
                    com.tencent.mm.plugin.finder.live.plugin.a1 a1Var = (com.tencent.mm.plugin.finder.live.plugin.a1) livingUIC.V(new fe2.f3(cVar3));
                    livingUIC.f228170i0 = a1Var;
                    if (a1Var != null) {
                        a1Var.K0(8);
                    }
                }
                if (livingUIC.L == null) {
                    livingUIC.j(R.id.ey9, cVar3);
                    y60 y60Var = (y60) livingUIC.V(new fe2.g3(livingUIC, cVar3));
                    livingUIC.L = y60Var;
                    if (y60Var != null) {
                        y60Var.K0(8);
                    }
                }
                rk rkVar = livingUIC.R;
                if (rkVar == null) {
                    rkVar = new rk((ViewGroup) livingUIC.e(R.id.f1i, cVar3), cVar3, null, 4, null);
                }
                livingUIC.R = rkVar;
                rkVar.K0(8);
                livingUIC.M = null;
                livingUIC.H();
                livingUIC.f228206u0 = (LinearLayout) cVar3.findViewById(R.id.eqz);
                livingUIC.f228208v0 = (ConstraintLayout) cVar3.findViewById(R.id.fox);
                if (livingUIC.Y == null) {
                    hv hvVar = (hv) livingUIC.V(new fe2.h3(cVar3));
                    livingUIC.Y = hvVar;
                    if (hvVar != null) {
                        hvVar.K0(8);
                    }
                }
                if (livingUIC.Z == null) {
                    ev evVar = (ev) livingUIC.V(new fe2.j3((ViewGroup) cVar3.findViewById(R.id.ffu), cVar3));
                    livingUIC.Z = evVar;
                    if (evVar != null) {
                        evVar.K0(8);
                    }
                }
                if (livingUIC.f228150a0 == null) {
                    ev evVar2 = (ev) livingUIC.V(new fe2.l3((ViewGroup) cVar3.findViewById(R.id.eqx), cVar3));
                    livingUIC.f228150a0 = evVar2;
                    if (evVar2 != null) {
                        evVar2.K0(8);
                    }
                }
                if (livingUIC.f228190p == null) {
                    View viewJ3 = livingUIC.j(R.id.i95, cVar3);
                    if (viewJ3 != null) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "initCommonInfoPlugin isLandscape = " + cVar3.isLandscape() + " commonInfoPlugin: " + livingUIC.f228190p, null);
                        sg sgVar = livingUIC.f228190p;
                        if (sgVar == null) {
                            sgVar = new sg((ViewGroup) viewJ3, cVar3);
                        }
                        livingUIC.f228190p = sgVar;
                    }
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (cVar3.isLandscape()) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "initCommonInfoPlugin finder_live_visitor_lanscape_header_content_ui", null);
                        viewJ2 = livingUIC.j(R.id.fph, cVar3);
                    } else {
                        sg sgVar2 = livingUIC.f228190p;
                        viewJ2 = sgVar2 != null ? sgVar2.f3734d : null;
                    }
                    h0Var.f292782d = viewJ2;
                    if (viewJ2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "initCommonInfoPlugin rootview = null", null);
                    } else if (viewJ2.findViewById(R.id.fj9) == null) {
                        ah0.z.a(np2.b.f313277b, "safetyInflateException", false, null, null, false, false, null, 124, null);
                        com.tencent.mm.sdk.platformtools.m2.e(str, "initCommonInfoPlugin bannerView = null", null);
                    } else {
                        l60 l60Var = livingUIC.f228185n0;
                        if (l60Var == null) {
                            l60Var = (l60) livingUIC.V(new fe2.p0(h0Var, cVar3));
                        }
                        livingUIC.f228185n0 = l60Var;
                        com.tencent.mm.plugin.finder.live.plugin.ma maVar = livingUIC.V;
                        if (maVar == null) {
                            maVar = (com.tencent.mm.plugin.finder.live.plugin.ma) livingUIC.V(new fe2.q0(h0Var, cVar3));
                        }
                        livingUIC.V = maVar;
                        lj0 lj0Var = livingUIC.C;
                        if (lj0Var == null) {
                            lj0Var = (lj0) livingUIC.V(new fe2.r0(h0Var, cVar3));
                        }
                        livingUIC.C = lj0Var;
                        View viewFindViewById2 = ((View) h0Var.f292782d).findViewById(R.id.eiz);
                        ViewGroup viewGroup3 = viewFindViewById2 instanceof ViewGroup ? (ViewGroup) viewFindViewById2 : null;
                        if (viewGroup3 != null) {
                            com.tencent.mm.plugin.finder.live.plugin.t0 t0Var = livingUIC.f228172j;
                            if (t0Var == null) {
                                t0Var = (com.tencent.mm.plugin.finder.live.plugin.t0) livingUIC.V(new fe2.s0(viewGroup3, cVar3));
                            }
                            livingUIC.f228172j = t0Var;
                        }
                        g80 g80Var = livingUIC.A0;
                        if (g80Var == null) {
                            g80Var = (g80) livingUIC.V(new fe2.t0(h0Var, cVar3));
                        }
                        livingUIC.A0 = g80Var;
                        sg sgVar3 = livingUIC.f228190p;
                        ViewGroup viewGroup4 = (sgVar3 == null || (viewGroup2 = sgVar3.f3734d) == null) ? null : (ViewGroup) viewGroup2.findViewById(R.id.jp);
                        if (!(viewGroup4 instanceof ViewGroup)) {
                            viewGroup4 = null;
                        }
                        if (viewGroup4 != null) {
                            ul2.t tVar = livingUIC.C0;
                            if (tVar == null) {
                                tVar = (ul2.t) livingUIC.V(new fe2.u0(viewGroup4, cVar3));
                            }
                            livingUIC.C0 = tVar;
                        }
                        com.tencent.mm.plugin.finder.live.plugin.c8 c8Var = livingUIC.f228193q;
                        if (c8Var == null) {
                            Object obj = h0Var.f292782d;
                            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.ViewGroup");
                            c8Var = new com.tencent.mm.plugin.finder.live.plugin.c8((ViewGroup) obj, cVar3);
                        }
                        livingUIC.f228193q = c8Var;
                        eu euVar = livingUIC.W;
                        if (euVar == null) {
                            euVar = (eu) livingUIC.V(new fe2.v0(h0Var, cVar3));
                        }
                        livingUIC.W = euVar;
                        ni niVar = livingUIC.f228173j0;
                        if (niVar == null) {
                            niVar = (ni) livingUIC.V(new fe2.w0(cVar3, livingUIC));
                        }
                        livingUIC.f228173j0 = niVar;
                        re2.f fVar = livingUIC.f228154c0;
                        if (fVar == null) {
                            fVar = (re2.f) livingUIC.V(new fe2.m0(h0Var, cVar3));
                        }
                        livingUIC.f228154c0 = fVar;
                        cp2.e eVar = livingUIC.f228158e0;
                        if (eVar == null) {
                            eVar = (cp2.e) livingUIC.V(new fe2.n0(h0Var, cVar3));
                        }
                        livingUIC.f228158e0 = eVar;
                        ka2.w wVar = livingUIC.F0;
                        if (wVar == null) {
                            wVar = (ka2.w) livingUIC.V(new fe2.o0(livingUIC, cVar3, h0Var));
                        }
                        livingUIC.F0 = wVar;
                    }
                }
                if (livingUIC.M0 == null && (viewJ = livingUIC.j(R.id.eoj, cVar3)) != null) {
                    livingUIC.M0 = (com.tencent.mm.plugin.finder.live.plugin.sa) livingUIC.V(new fe2.m3(viewJ, cVar3));
                }
                vf0 vf0Var = livingUIC.f228194q0;
                if (vf0Var == null) {
                    vf0Var = new vf0(new FrameLayout(cVar3.getContext()), cVar3);
                }
                livingUIC.f228194q0 = vf0Var;
                be0 be0Var = livingUIC.f228152b0;
                if (be0Var == null) {
                    View viewJ4 = livingUIC.j(R.id.fp3, cVar3);
                    ViewGroup viewGroup5 = viewJ4 instanceof ViewGroup ? (ViewGroup) viewJ4 : null;
                    be0Var = viewGroup5 != null ? new be0(viewGroup5, cVar3) : null;
                }
                livingUIC.f228152b0 = be0Var;
                if (livingUIC.f228214y0 == null) {
                    iv ivVar = (iv) livingUIC.V(new fe2.a2(cVar3));
                    livingUIC.f228214y0 = ivVar;
                    if (ivVar != null) {
                        ivVar.K0(8);
                    }
                }
                if (livingUIC.U == null) {
                    pb0 pb0Var = (pb0) livingUIC.V(new fe2.b2(livingUIC, cVar3));
                    livingUIC.U = pb0Var;
                    if (pb0Var != null) {
                        pb0Var.K0(8);
                    }
                }
                if (livingUIC.f228202t == null) {
                    oz ozVar = (oz) livingUIC.V(new fe2.c2(livingUIC, cVar3));
                    livingUIC.f228202t = ozVar;
                    if (ozVar != null) {
                        ozVar.K0(0);
                    }
                }
                if (livingUIC.f228205u == null) {
                    td2.c cVar4 = livingUIC.f389183c;
                    if (cVar4 != null && cVar4.isLandscape()) {
                        livingUIC.f228205u = (pd) livingUIC.V(new fe2.d2(livingUIC, cVar3));
                    }
                }
                if (livingUIC.f228207v == null) {
                    livingUIC.f228207v = (com.tencent.mm.plugin.finder.live.plugin.ya) livingUIC.V(new fe2.e2(cVar3));
                }
                if (livingUIC.G == null) {
                    com.tencent.mm.plugin.finder.live.plugin.n6 n6Var = (com.tencent.mm.plugin.finder.live.plugin.n6) livingUIC.V(new fe2.f2(livingUIC, cVar3));
                    livingUIC.G = n6Var;
                    if (n6Var != null) {
                        n6Var.K0(8);
                    }
                }
                if (livingUIC.f228215z == null) {
                    av avVar = (av) livingUIC.V(new fe2.g2(livingUIC, cVar3));
                    livingUIC.f228215z = avVar;
                    if (avVar != null) {
                        avVar.B1();
                    }
                }
                if (livingUIC.Q == null) {
                    ne0 ne0Var = (ne0) livingUIC.V(new fe2.h2(livingUIC, cVar3));
                    livingUIC.Q = ne0Var;
                    if (ne0Var != null) {
                        ne0Var.K0(8);
                    }
                }
                if (livingUIC.S == null) {
                    ul ulVar = (ul) livingUIC.V(new fe2.i2(livingUIC, cVar3));
                    livingUIC.S = ulVar;
                    if (ulVar != null) {
                        ulVar.K0(8);
                    }
                }
                if (livingUIC.f228176k0 == null) {
                    fg0 fg0Var = (fg0) livingUIC.V(new fe2.k2(livingUIC, cVar3));
                    livingUIC.f228176k0 = fg0Var;
                    if (fg0Var != null) {
                        fg0Var.K0(8);
                    }
                }
                if (livingUIC.f228179l0 == null && (viewStub4 = (ViewStub) cVar3.findViewById(R.id.fae)) != null) {
                    kb2.b0 b0Var = (kb2.b0) livingUIC.V(new fe2.l2(viewStub4, cVar3));
                    livingUIC.f228179l0 = b0Var;
                    if (b0Var != null) {
                        b0Var.K0(8);
                    }
                }
                if (livingUIC.f228182m0 == null && livingUIC.f228208v0 != null && (viewStub3 = (ViewStub) cVar3.findViewById(R.id.fab)) != null) {
                    kb2.s sVar = (kb2.s) livingUIC.V(new fe2.m2(viewStub3, cVar3, livingUIC));
                    livingUIC.f228182m0 = sVar;
                    if (sVar != null) {
                        sVar.K0(8);
                    }
                }
                if (livingUIC.f228188o0 == null && (viewStub2 = (ViewStub) cVar3.findViewById(R.id.ff9)) != null) {
                    m10 m10Var = (m10) livingUIC.V(new fe2.n2(viewStub2, cVar3));
                    livingUIC.f228188o0 = m10Var;
                    if (m10Var != null) {
                        m10Var.K0(8);
                    }
                }
                if (livingUIC.f228191p0 == null && (viewStub = (ViewStub) cVar3.findViewById(R.id.ff8)) != null) {
                    x00 x00Var = (x00) livingUIC.V(new fe2.o2(viewStub, cVar3));
                    livingUIC.f228191p0 = x00Var;
                    if (x00Var != null) {
                        x00Var.K0(8);
                    }
                }
                if (livingUIC.f228200s0 == null) {
                    ld0 ld0Var = (ld0) livingUIC.V(new fe2.p2(livingUIC, cVar3));
                    livingUIC.f228200s0 = ld0Var;
                    if (ld0Var != null) {
                        ld0Var.K0(8);
                    }
                }
                if (livingUIC.f228203t0 == null) {
                    ci ciVar = (ci) livingUIC.V(new fe2.q2(livingUIC, cVar3));
                    livingUIC.f228203t0 = ciVar;
                    if (ciVar != null) {
                        ciVar.K0(8);
                    }
                }
                if (livingUIC.Q0 == null) {
                    si0 si0Var = (si0) livingUIC.V(new fe2.r2(livingUIC, cVar3));
                    livingUIC.Q0 = si0Var;
                    if (si0Var != null) {
                        si0Var.K0(8);
                    }
                }
                if (livingUIC.R0 == null) {
                    mx mxVar = (mx) livingUIC.V(new fe2.s2(livingUIC, cVar3));
                    livingUIC.R0 = mxVar;
                    if (mxVar != null) {
                        mxVar.K0(8);
                    }
                }
                if (livingUIC.Y0 == null && (viewGroup = (ViewGroup) cVar3.findViewById(R.id.em7)) != null) {
                    com.tencent.mm.plugin.finder.live.plugin.v9 v9Var = (com.tencent.mm.plugin.finder.live.plugin.v9) livingUIC.V(new fe2.t2(viewGroup, cVar3));
                    livingUIC.Y0 = v9Var;
                    if (v9Var != null) {
                        v9Var.K0(8);
                    }
                }
                q80 q80Var = livingUIC.L0;
                if (q80Var == null) {
                    q80Var = (q80) livingUIC.V(new fe2.v2(livingUIC, cVar3));
                }
                livingUIC.L0 = q80Var;
                if (q80Var != null) {
                    q80Var.K0(8);
                }
                kn knVar = livingUIC.f228197r0;
                if (knVar == null) {
                    knVar = (kn) livingUIC.V(new fe2.w2(cVar3, livingUIC));
                }
                livingUIC.f228197r0 = knVar;
                if (knVar != null) {
                    knVar.K0(8);
                }
                no noVar = livingUIC.T;
                if (noVar == null) {
                    noVar = (no) livingUIC.V(new fe2.x2(cVar3));
                }
                livingUIC.T = noVar;
                if (noVar != null) {
                    noVar.K0(8);
                }
                if (livingUIC.H == null) {
                    v40 v40Var = (v40) livingUIC.V(new fe2.y2(cVar3));
                    livingUIC.H = v40Var;
                    if (v40Var != null) {
                        v40Var.K0(8);
                    }
                }
                livingUIC.B = (uc2.r) livingUIC.V(new fe2.z2(livingUIC, cVar3));
                livingUIC.A = (n62.h) livingUIC.V(new fe2.a3(livingUIC, cVar3));
                td2.c cVar5 = livingUIC.f389183c;
                if (cVar5 != null && livingUIC.D == null) {
                    livingUIC.D = (mk0) livingUIC.V(new fe2.x1(cVar5));
                }
                td2.c cVar6 = livingUIC.f389183c;
                if (cVar6 != null && livingUIC.f228216z0 == null) {
                    livingUIC.f228216z0 = (ug0) livingUIC.V(new fe2.c1(cVar6));
                }
                td2.c cVar7 = livingUIC.f389183c;
                if (cVar7 != null && livingUIC.B0 == null) {
                    livingUIC.B0 = (lf0) livingUIC.V(new fe2.x0(cVar7));
                }
                td2.c cVar8 = livingUIC.f389183c;
                if (cVar8 != null) {
                    if (appCompatActivity instanceof MMActivity) {
                        if (livingUIC.f228181m == null) {
                            livingUIC.f228181m = (com.tencent.mm.plugin.finder.live.plugin.dc) livingUIC.V(new fe2.k0(cVar8, livingUIC));
                        }
                        if (livingUIC.f228177k1 == null) {
                            livingUIC.f228177k1 = (d62.h) livingUIC.V(new fe2.l0(livingUIC, cVar8));
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "initBoxPlugin context is not !", null);
                    }
                }
                if (livingUIC.f228161f0 == null) {
                    cp2.k0 k0Var = (cp2.k0) livingUIC.V(new fe2.b3(cVar3));
                    livingUIC.f228161f0 = k0Var;
                    if (k0Var != null) {
                        k0Var.K0(8);
                    }
                }
                if (livingUIC.U0 == null) {
                    eh ehVar = (eh) livingUIC.V(new fe2.c3(livingUIC, cVar3));
                    livingUIC.U0 = ehVar;
                    if (ehVar != null) {
                        ehVar.K0(8);
                    }
                }
                if (livingUIC.V0 == null) {
                    livingUIC.V0 = (v10) livingUIC.V(new fe2.d3(cVar3));
                }
            }
            cVar.b("lazyInitPlugins end");
            td2.c cVar9 = livingUIC.f389183c;
            if (cVar9 != null) {
                cVar9.registerLazyInitPluginTask("Finder.Live:" + ni0.class.getCanonicalName(), new fe2.d5(cVar9));
                cVar9.registerLazyInitPluginTask("Finder.Live:" + com.tencent.mm.plugin.finder.live.plugin.kb.class.getCanonicalName(), new fe2.e5(cVar9));
            }
            View view = (View) ((oh5.n) livingUIC.f228180l1).getValue();
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "onSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "onSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = (View) ((oh5.n) livingUIC.f228183m1).getValue();
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "onSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "onSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            za0 za0Var = livingUIC.f228187o;
            if (za0Var != null) {
                i16 = 0;
                za0.N1(za0Var, null, false, 3, null);
            } else {
                i16 = 0;
            }
            he0 he0Var = livingUIC.f228211x;
            if (he0Var != null) {
                he0Var.K0(i16);
            }
            vf vfVar = livingUIC.f228196r;
            if (vfVar != null) {
                vfVar.K0(i16);
            }
            oz ozVar2 = livingUIC.f228202t;
            if (ozVar2 != null) {
                ozVar2.K0(i16);
            }
            cVar.b("LivingUIC onSelected end");
        }
        fe2.p5 livePrepareUIC2 = getLivePrepareUIC();
        if (livePrepareUIC2 != null) {
            int integer = k12.b.f285577e.u1().getInteger(4);
            String str2 = livePrepareUIC2.f228274f;
            StringBuilder sb8 = new StringBuilder("prepareLive liveFinish:");
            sb8.append(((zd2.v0) livePrepareUIC2.c(zd2.v0.class)).f444239w1);
            sb8.append(", needFetchFeedObject:");
            sb8.append(((zd2.v0) livePrepareUIC2.c(zd2.v0.class)).f444188n4);
            sb8.append(", isFromFloat:");
            sb8.append(z16);
            sb8.append(", restart:");
            sb8.append(z17);
            sb8.append("liveId:");
            jp1 jp1Var = ((zd2.x0) livePrepareUIC2.c(zd2.x0.class)).f444317q;
            sb8.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
            sb8.append(", anchorName:");
            sb8.append(((zd2.v0) livePrepareUIC2.c(zd2.v0.class)).f444185n);
            sb8.append(",cache visitorRole:");
            sb8.append(((zd2.v0) livePrepareUIC2.c(zd2.v0.class)).x4().getInteger(2));
            sb8.append(",lastVisitorRoleType:");
            sb8.append(integer);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb8.toString(), null);
            if (!z16) {
                Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ALIAS_GUIDE_SHOW_BOOLEAN_SYNC, Boolean.FALSE);
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) objM).booleanValue();
                String str3 = livePrepareUIC2.f228274f;
                com.tencent.mm.sdk.platformtools.m2.j(str3, "activate haveShowVisitorRoleGuide:" + zBooleanValue, null);
                if (zBooleanValue) {
                    livePrepareUIC2.k();
                } else {
                    boolean zG = md2.j4.f304079a.g();
                    com.tencent.mm.sdk.platformtools.m2.j(str3, "activate enableVisitorRoleEntrance:" + zG, null);
                    if (zG) {
                        td2.c cVar10 = livePrepareUIC2.f389183c;
                        if (cVar10 != null && livePrepareUIC2.f228275g == null) {
                            Context context = cVar10.getContext();
                            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                            Activity activity = (Activity) context;
                            ViewGroup viewGroup6 = (ViewGroup) activity.findViewById(((FinderLiveVisitorPluginLayout) activity.findViewById(R.id.fq1)).getIsPresentedInTimeLineUI() ? R.id.fs6 : R.id.evz);
                            View viewInflate = activity.getLayoutInflater().inflate(R.layout.b1c, viewGroup6, false);
                            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup7 = (ViewGroup) viewInflate;
                            if (viewGroup6 != null) {
                                viewGroup6.addView(viewGroup7);
                            }
                            cVar10.hideProgress();
                            uh0 uh0Var = new uh0(viewGroup7, cVar10, activity, livePrepareUIC2.f389185e);
                            livePrepareUIC2.f228275g = uh0Var;
                            uh0Var.f108555t = new fe2.o5(cVar10, livePrepareUIC2);
                        }
                        uh0 uh0Var2 = livePrepareUIC2.f228275g;
                        if (uh0Var2 != null && (liveBottomSheetPanel = uh0Var2.f108553r) != null) {
                            liveBottomSheetPanel.post(new th0(uh0Var2));
                        }
                        livePrepareUIC2.f228276h = true;
                    } else {
                        livePrepareUIC2.k();
                    }
                }
            } else if (((zd2.v0) livePrepareUIC2.c(zd2.v0.class)).f444239w1) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_KEY_LIVE_END_WITH_ANIMATION", false);
                td2.c cVar11 = livePrepareUIC2.f389183c;
                if (cVar11 != null) {
                    cVar11.statusChange(aj0.b.H, bundle);
                }
            } else {
                td2.c cVar12 = livePrepareUIC2.f389183c;
                if (cVar12 != null) {
                    cVar12.prepareToStart(true);
                }
            }
        }
        qb2.sc.f334915a.a(name(), new AnonymousClass1());
        String key = name();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "register kicked callback", null);
        HashMap map = qb2.sc.f334920f;
        if (map.get(key) == null) {
            map.put(key, anonymousClass2);
        }
        String key2 = name();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        kotlin.jvm.internal.o.g(key2, "key");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "register anchor connection change callback", null);
        HashMap map2 = qb2.sc.f334921g;
        if (map2.get(key2) == null) {
            map2.put(key2, anonymousClass3);
        }
        String key3 = name();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        kotlin.jvm.internal.o.g(key3, "key");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "register anchor connection change callback", null);
        HashMap map3 = qb2.sc.f334922h;
        if (map3.get(key3) == null) {
            map3.put(key3, anonymousClass4);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void applyState(int i16, boolean z16, int i17, boolean z17, Bundle bundle) throws JSONException, Resources.NotFoundException {
        uc0 uc0Var;
        ViewGroup viewGroup;
        int i18;
        td2.c cVar;
        td2.c cVar2;
        td2.c cVar3;
        int i19;
        l60 l60Var;
        si0 si0Var;
        td2.c cVar4;
        ViewGroup viewGroup2;
        za0 za0Var;
        View decorView;
        Intent intent;
        p62.b2 b2Var;
        rg0 rg0VarD;
        oc2.k kVar;
        uc0 uc0Var2;
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "applyState liveState:" + i16 + ",liveStateChange:" + z16 + ",uiState:" + i17 + ",uiStateChange:" + z17, null);
        if (((zd2.v0) business(zd2.v0.class)).X1 == 0) {
            showBlurBg();
            fe2.l5 livingUIC = getLivingUIC();
            if (livingUIC != null) {
                if (!(bundle != null && bundle.getBoolean("PARAM_FINDER_LIVE_UPDATE_BY_ROLE_CHANGE"))) {
                    livingUIC.G();
                    vf vfVar = livingUIC.f228196r;
                    if (vfVar != null) {
                        vfVar.I1();
                    }
                }
                livingUIC.s();
                com.tencent.mm.sdk.platformtools.m2.j(livingUIC.f228160f, "resetBgmPlayState!", null);
                livingUIC.f228157d1 = null;
                livingUIC.f228159e1 = 0;
                rg0 rg0VarD2 = livingUIC.D();
                if (rg0VarD2 != null) {
                    rg0VarD2.f108100q = null;
                    rg0VarD2.f108101r = 0;
                }
            }
            fe2.b liveEndUIC = getLiveEndUIC();
            if (liveEndUIC != null && (uc0Var2 = liveEndUIC.f228027f) != null) {
                uc0Var2.K0(8);
            }
            super.applyState(i16, z16, i17, z17, bundle);
            return;
        }
        if (((zd2.v0) business(zd2.v0.class)).T4()) {
            super.applyState(i16, z16, i17, z17, bundle);
            return;
        }
        if (((zd2.v0) business(zd2.v0.class)).Q4()) {
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getContext(), qq1.c.FinderLiveVisitorWithoutAffinityUI_End)).Wd(getContext(), "page_type", 1);
            forceScreenToPortrait();
            k0.hideLoadingLayer$default(this, false, 1, null);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            Context context = getContext();
            yc2.t3 t3Var = yc2.t3.f434556n;
            xd2.n nVar = qb2.nc.D;
            yc2.p0.Qe(p0Var, context, t3Var, nVar != null ? nVar.f422715k : null, false, null, 24, null);
            fe2.l5 livingUIC2 = getLivingUIC();
            if (livingUIC2 != null) {
                livingUIC2.G();
                if (livingUIC2.J0 && (rg0VarD = livingUIC2.D()) != null && (kVar = rg0VarD.f108106w) != null) {
                    kVar.a();
                }
                com.tencent.mm.plugin.finder.live.plugin.lc lcVar = livingUIC2.G0;
                if (lcVar != null && (b2Var = lcVar.f107302q) != null) {
                    ((p62.k2) b2Var).c();
                }
            }
            fe2.b liveEndUIC2 = getLiveEndUIC();
            if (liveEndUIC2 != null) {
                nz.q qVar = (nz.q) bv4.n0.c(nz.q.class);
                yc2.m1 m1Var = yc2.m1.f434097d;
                ((mz.m) qVar).getClass();
                ex1.a.f("temp_30");
                boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorEndUIC", "onLiveEnd isTeenMode " + zIsTeenMode, null);
                boolean zFa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).fa(5, ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444317q);
                boolean zFa2 = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Fa(((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444317q.getInteger(37));
                if (!zFa || zIsTeenMode || zFa2) {
                    nl nlVar = nl.f420402a;
                    if (((Number) ((o32.g) ((oh5.n) nl.f420465h6).getValue()).p()).intValue() == 1) {
                        View decorView2 = liveEndUIC2.f389182b.getWindow().getDecorView();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Float.valueOf(0.0f));
                        Collections.reverse(arrayList);
                        ie0.a.d(decorView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorEndUIC", "onLiveEnd", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        decorView2.setAlpha(((Float) arrayList.get(0)).floatValue());
                        ie0.a.f(decorView2, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorEndUIC", "onLiveEnd", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        bc.n nVar2 = (bc.n) bv4.n0.c(bc.n.class);
                        AppCompatActivity appCompatActivity = liveEndUIC2.f389182b;
                        Intent intent2 = new Intent();
                        qb2.dd ddVarH = liveEndUIC2.h();
                        a02 a02VarH = ddVarH != null ? ((qb2.e4) ddVarH).H(((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444317q.getLong(0)) : null;
                        intent2.putExtra("nearby_live_jump_live_end_page_key", true);
                        intent2.putExtra("nearby_live_jump_live_end_page_need_animation_key", liveEndUIC2.f228028g);
                        al2 al2Var = liveEndUIC2.f389185e;
                        intent2.putExtra("nearby_live_jump_live_end_page_report_obj_key", al2Var != null ? al2Var.toByteArray() : null);
                        intent2.putExtra("nearby_live_jump_live_end_page_base_report_info_key", a02VarH != null ? a02VarH.toByteArray() : null);
                        intent2.putExtra("nearby_live_disable_clean_red_params_key", true);
                        intent2.putExtra("nearby_live_preload_cache_business_params_key", "liveEndPage");
                        dc5.j[] jVarArr = dc5.j.f210113d;
                        intent2.putExtra("nearby_live_enter_source_params_key", 6);
                        intent2.putExtra("nearby_live_forbid_enter_preload_params_key", true);
                        ((v00.s) nVar2).aa(appCompatActivity, intent2);
                    } else {
                        uc0 uc0Var3 = liveEndUIC2.f228027f;
                        if (uc0Var3 != null) {
                            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                            el0.D(uc0Var3, kotlinx.coroutines.internal.b0.f293133a, null, new fe2.a(liveEndUIC2, null), 2, null);
                        }
                        uc0 uc0Var4 = liveEndUIC2.f228027f;
                        if (uc0Var4 != null) {
                            boolean zIsTeenMode2 = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
                            boolean z18 = uc0Var4.K;
                            ViewGroup viewGroup3 = uc0Var4.f3734d;
                            if (z18) {
                                viewGroup3.animate().translationX(0.0f).setDuration(200L).withStartAction(new jc0(uc0Var4));
                            } else {
                                viewGroup3.setTranslationX(0.0f);
                                uc0Var4.K0(0);
                            }
                            Context context2 = viewGroup3.getContext();
                            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                            Window window = ((Activity) context2).getWindow();
                            if (window != null && (decorView = window.getDecorView()) != null) {
                                decorView.setBackgroundColor(-16777216);
                            }
                            k0 k0VarX0 = uc0Var4.X0();
                            if (k0VarX0 != null) {
                                k0VarX0.setAlpha(1.0f);
                            }
                            uc0Var4.L = true;
                            yc2.z0.a(yc2.z0.f434729a, String.valueOf(uc0Var4.R0().hashCode()), null, 2, null);
                            ((yc2.p0) bv4.n0.c(yc2.p0.class)).qc(String.valueOf(uc0Var4.hashCode()), ((zd2.x0) uc0Var4.P0(zd2.x0.class)).f444317q.getLong(0));
                            ((yc2.p0) bv4.n0.c(yc2.p0.class)).le(((zd2.d) uc0Var4.P0(zd2.d.class)).f443676f ? ((zd2.d) uc0Var4.P0(zd2.d.class)).f443677g : ((zd2.v0) uc0Var4.P0(zd2.v0.class)).f444185n);
                            if (zIsTeenMode2) {
                                uc0Var4.M.setVisibility(8);
                                View view = uc0Var4.f108525v;
                                ArrayList arrayList2 = new ArrayList();
                                ThreadLocal threadLocal2 = je0.c.f279565a;
                                arrayList2.add(8);
                                Collections.reverse(arrayList2);
                                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorEndUIC", "onLiveEnd have replay transition,so go to replay ui!", null);
                    Intent intent3 = new Intent();
                    ((zd2.v0) liveEndUIC2.c(zd2.v0.class)).E1 = false;
                    td2.c cVar5 = liveEndUIC2.f389183c;
                    Context context3 = cVar5 != null ? cVar5.getContext() : null;
                    Activity activity = context3 instanceof Activity ? (Activity) context3 : null;
                    if (activity != null && (intent = activity.getIntent()) != null) {
                        intent.putExtra("LAUNCH_WITH_ANIM", true);
                    }
                    intent3.putExtra("CURRENT_FEED_ID", ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444313m);
                    zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
                    jp1 jp1Var = ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444317q;
                    AppCompatActivity appCompatActivity2 = liveEndUIC2.f389182b;
                    long j16 = ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444313m;
                    long j17 = ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444317q.getLong(0);
                    String str = ((zd2.v0) liveEndUIC2.c(zd2.v0.class)).f444185n;
                    String str2 = ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444321u;
                    FinderObjectDesc finderObjectDesc = ((zd2.x0) liveEndUIC2.c(zd2.x0.class)).f444320t;
                    ((v52.y4) i0Var).da(jp1Var, intent3, appCompatActivity2, j16, j17, str, str2, finderObjectDesc != null ? finderObjectDesc.getDescription() : null);
                }
                xj2.u0 u0Var = xj2.k1.f424159r;
                xj2.k1 k1Var = xj2.k1.f424160s;
                if (k1Var == null) {
                    return;
                }
                if (!zFa) {
                    ek2.b0 b0Var = k1Var.f424166e;
                    FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = b0Var instanceof FinderLiveReplayPluginLayout ? (FinderLiveReplayPluginLayout) b0Var : null;
                    if (finderLiveReplayPluginLayout != null) {
                        finderLiveReplayPluginLayout.finish();
                    }
                    dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
                    k1Var.l(9, jVar != null ? jVar.B3() : 0L, true);
                    return;
                }
                ek2.b0 b0Var2 = k1Var.f424166e;
                FinderLiveReplayPluginLayout finderLiveReplayPluginLayout2 = b0Var2 instanceof FinderLiveReplayPluginLayout ? (FinderLiveReplayPluginLayout) b0Var2 : null;
                if (finderLiveReplayPluginLayout2 != null) {
                    bk2.u1 u1Var = (bk2.u1) finderLiveReplayPluginLayout2.getPlugin(bk2.u1.class);
                    if (u1Var != null) {
                        u1Var.w1();
                    }
                    FinderLiveReplayPluginLayout.r(finderLiveReplayPluginLayout2, false, false, true, 3, null);
                    return;
                }
                return;
            }
            return;
        }
        if (((zd2.v0) business(zd2.v0.class)).W4()) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.B2()) {
                hideLoadingLayer(!((zd2.g0) business(zd2.g0.class)).G3());
                k0.fillBlurBg$default(this, ((zd2.v0) business(zd2.v0.class)).f444185n, false, 2, null);
            }
            fe2.l5 livingUIC3 = getLivingUIC();
            if (livingUIC3 != null) {
                if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 524288)) {
                    td2.c cVar6 = livingUIC3.f389183c;
                    if (cVar6 != null) {
                        cVar6.forceScreenToPortrait();
                    }
                    livingUIC3.W();
                }
                fe2.h.f228097a.b(livingUIC3);
                qb2.dd ddVarH2 = livingUIC3.h();
                if (ddVarH2 != null) {
                    ah0.v.V(new qb2.x2((qb2.e4) ddVarH2));
                }
                za0 za0Var2 = livingUIC3.f228187o;
                if (za0Var2 != null) {
                    za0.N1(za0Var2, null, false, 3, null);
                }
                td2.c cVar7 = livingUIC3.f389183c;
                if (((cVar7 == null || cVar7.getAudienPreloadCDNLiveConfig()) ? false : true) && (za0Var = livingUIC3.f228187o) != null) {
                    za0Var.K0(0);
                }
                vf vfVar2 = livingUIC3.f228196r;
                if (vfVar2 != null) {
                    vfVar2.K0(0);
                }
                sg sgVar = livingUIC3.f228190p;
                if (sgVar != null) {
                    sgVar.K0(0);
                }
                k70 k70Var = livingUIC3.f228184n;
                if (k70Var != null) {
                    k70Var.K0(0);
                }
                oz ozVar = livingUIC3.f228202t;
                if (ozVar != null) {
                    ozVar.K0(0);
                }
                he0 he0Var = livingUIC3.f228211x;
                if (he0Var != null) {
                    he0Var.K0(0);
                }
                mg0 mg0Var = livingUIC3.f228213y;
                if (mg0Var != null) {
                    mg0Var.K0(0);
                }
                av avVar = livingUIC3.f228215z;
                if (avVar != null) {
                    avVar.K0(0);
                }
                if (((zd2.c6) livingUIC3.f389186a.a(zd2.c6.class)).f443668w != null) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434203J = true;
                }
                y60 y60Var = livingUIC3.L;
                if (y60Var != null) {
                    y60Var.K0(0);
                }
                ei eiVar = livingUIC3.M;
                if (eiVar != null) {
                    eiVar.s1();
                }
                bi biVar = livingUIC3.N;
                if (biVar != null) {
                    biVar.s1();
                }
                ai aiVar = livingUIC3.O;
                if (aiVar != null) {
                    aiVar.s1();
                }
                ld0 ld0Var = livingUIC3.f228200s0;
                if (ld0Var != null && !((zd2.v0) ld0Var.P0(zd2.v0.class)).Q && !((zd2.e0) ld0Var.P0(zd2.e0.class)).D3()) {
                    ld0Var.f107313z.K0(0);
                }
                ld0 ld0Var2 = livingUIC3.f228200s0;
                if (ld0Var2 != null) {
                    ld0Var2.C1(true);
                }
                ci ciVar = livingUIC3.f228203t0;
                if (ciVar != null) {
                    ciVar.K0(0);
                }
                td2.c cVar8 = livingUIC3.f389183c;
                if (cVar8 != null && cVar8.isLandscape()) {
                    za0 za0Var3 = livingUIC3.f228187o;
                    if (za0Var3 != null && (viewGroup2 = za0Var3.f3734d) != null) {
                        viewGroup2.post(new fe2.g4(livingUIC3));
                    }
                } else {
                    sg sgVar2 = livingUIC3.f228190p;
                    if (sgVar2 != null && (viewGroup = sgVar2.f3734d) != null) {
                        viewGroup.post(new fe2.h4(livingUIC3));
                    }
                }
                if (((zd2.d4) livingUIC3.c(zd2.d4.class)).Y != null) {
                    com.tencent.mm.plugin.finder.live.plugin.sa saVar = livingUIC3.M0;
                    if (saVar != null) {
                        saVar.K0(0);
                    }
                } else {
                    com.tencent.mm.plugin.finder.live.plugin.sa saVar2 = livingUIC3.M0;
                    if (saVar2 != null) {
                        saVar2.K0(8);
                    }
                }
                re2.f fVar = livingUIC3.f228154c0;
                if (fVar != null) {
                    fVar.y1();
                }
                cp2.e eVar = livingUIC3.f228158e0;
                if (eVar != null) {
                    eVar.v1();
                }
                String str3 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444138e2.f422665a;
                Bundle bundle2 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444138e2.f422666b;
                Object obj = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444138e2.f422667c;
                String str4 = livingUIC3.f228160f;
                if (str3 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(str4, "parseInjectEvent injectEvent:".concat(str3), null);
                    if (kotlin.jvm.internal.o.b(str3, "EVENT_POST_PORTRAIT_ACTION")) {
                        td2.c cVar9 = livingUIC3.f389183c;
                        if (cVar9 != null) {
                            cVar9.onPortraitAction(((zd2.v0) livingUIC3.c(zd2.v0.class)).X1, ((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, bundle2, obj);
                        }
                    } else if (kotlin.jvm.internal.o.b(str3, "EVENT_POST_LANDSCAPE_ACTION") && (cVar4 = livingUIC3.f389183c) != null) {
                        cVar4.onLandscapeAction(((zd2.v0) livingUIC3.c(zd2.v0.class)).X1, ((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, bundle2, obj);
                    }
                    ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444138e2.f422665a = null;
                    ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444138e2.f422666b = null;
                    ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444138e2.f422667c = null;
                }
                boolean zE5 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).e5();
                AppCompatActivity appCompatActivity3 = livingUIC3.f389182b;
                if (!zE5 || (si0Var = livingUIC3.Q0) == null) {
                    i18 = 0;
                } else {
                    i18 = 0;
                    si0Var.t1(0, appCompatActivity3.getResources().getString(R.string.ek1));
                }
                long j18 = ((zd2.x0) livingUIC3.c(zd2.x0.class)).f444317q.getLong(i18);
                if (k4Var.g2(livingUIC3.f389186a)) {
                    Set set = l60.f107283r;
                    if (!l60.f107283r.contains(Long.valueOf(j18)) && (l60Var = livingUIC3.f228185n0) != null) {
                        l60Var.K0(0);
                    }
                }
                if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 128)) {
                    yc2.p0 p0Var2 = (yc2.p0) bv4.n0.c(yc2.p0.class);
                    yc2.t3 t3Var2 = yc2.t3.f434553h;
                    p0Var2.zf(t3Var2);
                    td2.c cVar10 = livingUIC3.f389183c;
                    if (cVar10 != null) {
                        cVar10.forceScreenToPortrait();
                    }
                    qb2.sc.f334915a.b();
                    td2.c cVar11 = livingUIC3.f389183c;
                    if (cVar11 != null) {
                        i19 = 0;
                        k0.hideLoadingLayer$default(cVar11, false, 1, null);
                    } else {
                        i19 = 0;
                    }
                    livingUIC3.G();
                    livingUIC3.A();
                    ne0 ne0Var = livingUIC3.Q;
                    if (ne0Var != null) {
                        ne0Var.K0(i19);
                    }
                    ne0 ne0Var2 = livingUIC3.Q;
                    if (ne0Var2 != null) {
                        String anchorUserName = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444185n;
                        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
                        com.tencent.mm.sdk.platformtools.m2.j(ne0Var2.f107554q, "showKickedMemberTip anchorUserName:".concat(anchorUserName), null);
                        ne0Var2.s1(anchorUserName);
                        vd vdVar = ne0Var2.f107555r;
                        if (vdVar != null) {
                            vd.d(vdVar, 6, null, 0, new je0(ne0Var2), 6, null);
                        }
                    }
                    bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.p0 p0Var3 = (yc2.p0) mVarC2;
                    AppCompatActivity appCompatActivity4 = livingUIC3.f389182b;
                    xd2.n nVar3 = qb2.nc.D;
                    yc2.p0.Qe(p0Var3, appCompatActivity4, t3Var2, nVar3 != null ? nVar3.f422715k : null, false, null, 24, null);
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 256)) {
                    td2.c cVar12 = livingUIC3.f389183c;
                    if (cVar12 != null) {
                        cVar12.forceScreenToPortrait();
                    }
                    qb2.sc.f334915a.b();
                    td2.c cVar13 = livingUIC3.f389183c;
                    if (cVar13 != null) {
                        k0.hideLoadingLayer$default(cVar13, false, 1, null);
                    }
                    livingUIC3.G();
                    ne0 ne0Var3 = livingUIC3.Q;
                    if (ne0Var3 != null) {
                        String anchorUserName2 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444185n;
                        kotlin.jvm.internal.o.g(anchorUserName2, "anchorUserName");
                        com.tencent.mm.sdk.platformtools.m2.j(ne0Var3.f107554q, "showPrivateCount anchorUserName:".concat(anchorUserName2), null);
                        ne0Var3.s1(anchorUserName2);
                        vd vdVar2 = ne0Var3.f107555r;
                        if (vdVar2 != null) {
                            vd.d(vdVar2, 5, null, 0, new ke0(ne0Var3), 6, null);
                        }
                    }
                    ne0 ne0Var4 = livingUIC3.Q;
                    if (ne0Var4 != null) {
                        ne0Var4.K0(0);
                    }
                    livingUIC3.A();
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 1048576)) {
                    aj1 aj1Var = new aj1();
                    byte[] byteArray = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_JOIN_ERR_PAGE") : null;
                    if (byteArray != null) {
                        try {
                            aj1Var.parseFrom(byteArray);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                        }
                    }
                    td2.c cVar14 = livingUIC3.f389183c;
                    if (cVar14 != null) {
                        cVar14.forceScreenToPortrait();
                    }
                    qb2.sc.f334915a.b();
                    td2.c cVar15 = livingUIC3.f389183c;
                    if (cVar15 != null) {
                        k0.hideLoadingLayer$default(cVar15, false, 1, null);
                    }
                    livingUIC3.G();
                    ne0 ne0Var5 = livingUIC3.Q;
                    if (ne0Var5 != null) {
                        String anchorUserName3 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444185n;
                        kotlin.jvm.internal.o.g(anchorUserName3, "anchorUserName");
                        com.tencent.mm.sdk.platformtools.m2.j(ne0Var5.f107554q, "showKickedMemberTip anchorUserName:".concat(anchorUserName3), null);
                        ne0Var5.s1(anchorUserName3);
                        vd vdVar3 = ne0Var5.f107555r;
                        if (vdVar3 != null) {
                            vd.d(vdVar3, 8, aj1Var, 0, new ie0(ne0Var5), 4, null);
                        }
                    }
                    ne0 ne0Var6 = livingUIC3.Q;
                    if (ne0Var6 != null) {
                        ne0Var6.K0(0);
                    }
                    livingUIC3.A();
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 32)) {
                    td2.c cVar16 = livingUIC3.f389183c;
                    if (cVar16 != null) {
                        cVar16.forceScreenToPortrait();
                    }
                    livingUIC3.F();
                    if (!((ae2.j) livingUIC3.c(ae2.j.class)).E3() && (cVar3 = livingUIC3.f389183c) != null) {
                        String str5 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444185n;
                        String string = appCompatActivity3.getResources().getString(R.string.d4j);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        cVar3.showBlurBgWithTimeCount(str5, string);
                    }
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 64)) {
                    List list = ((zd2.d4) livingUIC3.c(zd2.d4.class)).f443714w;
                    kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
                    if (ah0.v.E(list)) {
                        List list2 = ((zd2.d4) livingUIC3.c(zd2.d4.class)).f443706s;
                        kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserList>(...)");
                        if (ah0.v.E(list2)) {
                            td2.c cVar17 = livingUIC3.f389183c;
                            if (cVar17 != null) {
                                cVar17.forceScreenToPortrait();
                            }
                            livingUIC3.F();
                            if (!((ae2.j) livingUIC3.c(ae2.j.class)).E3() && (cVar2 = livingUIC3.f389183c) != null) {
                                String str6 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444185n;
                                String string2 = appCompatActivity3.getResources().getString(R.string.d4j);
                                kotlin.jvm.internal.o.f(string2, "getString(...)");
                                cVar2.showBlurBgWithTimeCount(str6, string2);
                            }
                        }
                    }
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 262144)) {
                    if ((bundle != null ? bundle.getInt("PARAM_LIVE_ANCHOR_STATUS_EXCEPTION_SECNE") : 0) == 2) {
                        List list3 = ((zd2.d4) livingUIC3.c(zd2.d4.class)).f443714w;
                        kotlin.jvm.internal.o.f(list3, "<get-audienceLinkMicUserList>(...)");
                        if (ah0.v.E(list3)) {
                            List list4 = ((zd2.d4) livingUIC3.c(zd2.d4.class)).f443706s;
                            kotlin.jvm.internal.o.f(list4, "<get-anchorPkMicUserList>(...)");
                            if (ah0.v.E(list4)) {
                                td2.c cVar18 = livingUIC3.f389183c;
                                if (cVar18 != null) {
                                    cVar18.forceScreenToPortrait();
                                }
                                livingUIC3.F();
                                if (!((ae2.j) livingUIC3.c(ae2.j.class)).E3() && (cVar = livingUIC3.f389183c) != null) {
                                    String str7 = ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444185n;
                                    String string3 = appCompatActivity3.getResources().getString(R.string.d4j);
                                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                                    cVar.showBlurBgWithTimeCount(str7, string3);
                                }
                            }
                        }
                    }
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 512)) {
                    td2.c cVar19 = livingUIC3.f389183c;
                    if (cVar19 != null) {
                        cVar19.showProgress();
                    }
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 32768)) {
                    vf0 vf0Var = livingUIC3.f228194q0;
                    if (vf0Var != null) {
                        vf0Var.K0(0);
                    }
                    int i26 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", 0) : 0;
                    byte[] byteArray2 = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_LINK_MIC_BUFFER") : null;
                    boolean z19 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_LINK_MIC_CAN_AUTO_LINK", false) : true;
                    vf0 vf0Var2 = livingUIC3.f228194q0;
                    if (vf0Var2 != null) {
                        s92.a aVar = new s92.a(byteArray2, z19);
                        y92.d0 d0Var = vf0Var2.f108700p;
                        d0Var.u();
                        d0Var.f432994p = i26;
                        d0Var.f432995q = aVar;
                        TextView textView = d0Var.f432990i;
                        if (textView == null) {
                            kotlin.jvm.internal.o.o("okBtn");
                            throw null;
                        }
                        textView.setActivated(d0Var.f432996r != 0);
                        TextView textView2 = d0Var.f432992n;
                        if (textView2 == null) {
                            kotlin.jvm.internal.o.o("lisenceTv");
                            throw null;
                        }
                        String string4 = textView2.getContext().getResources().getString(R.string.d4l);
                        kotlin.jvm.internal.o.f(string4, "getString(...)");
                        String string5 = textView2.getContext().getResources().getString(R.string.d5n);
                        kotlin.jvm.internal.o.f(string5, "getString(...)");
                        String string6 = textView2.getContext().getResources().getString(R.string.d3y);
                        kotlin.jvm.internal.o.f(string6, "getString(...)");
                        String str8 = String.format(string6, Arrays.copyOf(new Object[]{string4, string5}, 2));
                        kotlin.jvm.internal.o.f(str8, "format(...)");
                        int I = wk5.n0.I(str8, string4, 0, false, 6, null);
                        int length = string4.length() + I;
                        int I2 = wk5.n0.I(str8, string5, 0, false, 6, null);
                        int length2 = string5.length() + I2;
                        SpannableString spannableString = new SpannableString(str8);
                        y92.b0 b0Var3 = new y92.b0(d0Var);
                        y92.c0 c0Var = new y92.c0(d0Var);
                        spannableString.setSpan(b0Var3, I, length, 33);
                        spannableString.setSpan(c0Var, I2, length2, 33);
                        textView2.setHighlightColor(textView2.getContext().getResources().getColor(android.R.color.transparent));
                        textView2.setMovementMethod(LinkMovementMethod.getInstance());
                        textView2.setText(spannableString);
                    }
                } else if (ah0.v.y(((zd2.v0) livingUIC3.c(zd2.v0.class)).W1, 65536)) {
                    ld0 ld0Var3 = livingUIC3.f228200s0;
                    String strV1 = ld0Var3 != null ? ld0Var3.v1(15) : null;
                    rg1 rg1Var = (rg1) ((zd2.v0) livingUIC3.c(zd2.v0.class)).f444120a4.get(15);
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Cd(yc2.m4.f434133e, "", 0, strV1, rg1Var != null ? rg1Var.getString(2) : null, rg1Var != null ? rg1Var.getString(1) : null);
                    String string7 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_SING_SONG_NAME") : null;
                    String string8 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_LINK_USERNAME") : null;
                    String string9 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_LINK_NICKNAME") : null;
                    String string10 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_LINK_AVATAR") : null;
                    com.tencent.mm.sdk.platformtools.m2.j(str4, "UI_STATE_GIFT targetUsername:" + string8 + " targetNickname:" + string9 + " targetAvatar:" + string10, null);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string8)) {
                        si siVar = new si(string8, string9, string10);
                        rk rkVar = livingUIC3.R;
                        if (rkVar != null) {
                            rk.H1(rkVar, siVar, string7, null, 4, null);
                        }
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(string7)) {
                        rk rkVar2 = livingUIC3.R;
                        if (rkVar2 != null) {
                            rk.H1(rkVar2, null, null, null, 7, null);
                        }
                    } else {
                        rk rkVar3 = livingUIC3.R;
                        if (rkVar3 != null) {
                            rk.H1(rkVar3, null, string7, null, 5, null);
                        }
                    }
                }
            }
            fe2.b liveEndUIC3 = getLiveEndUIC();
            if (liveEndUIC3 != null && (uc0Var = liveEndUIC3.f228027f) != null) {
                uc0Var.K0(8);
            }
            super.applyState(i16, z16, i17, z17, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void bindData(xd2.m data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.bindData(data);
        aq2.b.f8722a.d(this.TAG, "bindData " + data);
        ((r62.l) business(r62.l.class)).B3();
        fe2.p5 livePrepareUIC = getLivePrepareUIC();
        if (livePrepareUIC != null) {
            livePrepareUIC.i(this, this.reportObj);
        }
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.i(this, this.reportObj);
        }
        fe2.b liveEndUIC = getLiveEndUIC();
        if (liveEndUIC != null) {
            liveEndUIC.i(this, this.reportObj);
        }
        getLoadingTipWidget().c();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void callbackSEIData(int i16, mz3 mz3Var) {
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.b(i16, mz3Var);
        }
    }

    public final void checkMiniWindow() throws JSONException {
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.w();
        }
    }

    public final void clearForSideBar() {
        for (aj0.a aVar : getPluginList()) {
            boolean z16 = aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i;
            if (z16 && ((com.tencent.mm.plugin.finder.live.plugin.i) aVar).G()) {
                k0.Companion.getClass();
                String str = k0.TAG;
                StringBuilder sb6 = new StringBuilder("clearForSideBar ");
                sb6.append(aVar.name());
                sb6.append(" screen switch, visibility:");
                sb6.append(aVar.f3734d.getVisibility());
                sb6.append(", cacheVisibility:");
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                sb6.append(iVar.f106922i);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                iVar.f106923m = 8;
                aVar.K0(iVar.f106922i);
                iVar.b1(true);
            } else if (z16) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar2 = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                if (!iVar2.G()) {
                    iVar2.b1(true);
                }
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.d0(liveRoomControllerStore));
    }

    public final float getBlurBgElevation() {
        return getLoadingTipWidget().f113535d.getElevation();
    }

    public final boolean getHasQuitLiveActionReported() {
        return this.hasQuitLiveActionReported;
    }

    public final int getHashCode() {
        return this.hashCode;
    }

    public final bc2.a getIFinderLiveCommonAdapter() {
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            return livingUIC;
        }
        return null;
    }

    @Override // td2.c, com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public int getLiveRole() {
        return 0;
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public int getRelativeLayoutId() {
        return R.layout.db3;
    }

    public final al2 getReportObj() {
        return this.reportObj;
    }

    public final boolean getShouldReactiveAfterResume() {
        return this.shouldReactiveAfterResume;
    }

    public final aj0.b[] getSkipStatus() {
        return this.skipStatus;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public ei0.v0 getTRTCLiveCore() {
        return getLiveCore();
    }

    public final int getUiState() {
        return this.uiState;
    }

    public final void hideFinderNewGuide() {
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            View view = (View) ((oh5.n) livingUIC.f228180l1).getValue();
            if (view != null) {
                if (!view.isShown()) {
                    view = null;
                }
                if (view != null) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setAnimationListener(new fe2.i0(view));
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
            }
            View view2 = (View) ((oh5.n) livingUIC.f228183m1).getValue();
            if (view2 != null) {
                View view3 = view2.isShown() ? view2 : null;
                if (view3 != null) {
                    AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation2.setAnimationListener(new fe2.j0(view3));
                    alphaAnimation2.setDuration(500L);
                    view3.startAnimation(alphaAnimation2);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void hideLoadingLayer(boolean z16) throws JSONException {
        tryReportPauseRecovery();
        super.hideLoadingLayer(z16);
    }

    public void hideTimeCount() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "hideTimeCount", null);
        TextView textView = getLoadingTipWidget().f113539h;
        boolean z16 = false;
        if (textView != null && textView.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            tryReportPauseRecovery();
            TextView textView2 = getLoadingTipWidget().f113539h;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var = getLoadingTipWidget().f113548q;
            if (e4Var != null) {
                e4Var.d();
            }
        }
    }

    public final boolean isInputMode() {
        View viewFindViewById = findViewById(R.id.ia3);
        if (viewFindViewById != null) {
            return viewFindViewById.isShown();
        }
        return false;
    }

    @Override // aj0.c
    public /* bridge */ /* synthetic */ boolean isLiving() {
        return true;
    }

    /* renamed from: isPresentedInTimeLineUI, reason: from getter */
    public final boolean getIsPresentedInTimeLineUI() {
        return this.isPresentedInTimeLineUI;
    }

    public final boolean isPromotePluginOpen() {
        View viewFindViewById = findViewById(R.id.em7);
        if (viewFindViewById != null) {
            return viewFindViewById.isShown();
        }
        return false;
    }

    @Override // xi0.g
    public void jumpPayEvaluate(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.K(jumpInfo);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void mount() {
        qb2.dd ddVarH;
        super.mount();
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "mount " + getBuContext(), null);
        xi0.h hVar = xi0.h.f423953a;
        hVar.c(name(), this.liveMessageCallback);
        hVar.d(name(), this.liveSlowMessageCallback);
        rg0.j1.n().f345592b.a(3736, this);
        rg0.j1.n().f345592b.a(3867, this);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            td2.c cVar = livingUIC.f389183c;
            if (((cVar == null || cVar.getAudienPreloadCDNLiveConfig()) ? false : true) && (ddVarH = livingUIC.h()) != null) {
                ((qb2.e4) ddVarH).w(((zd2.v0) livingUIC.c(zd2.v0.class)).f444185n);
            }
            td2.c cVar2 = livingUIC.f389183c;
            if (cVar2 != null) {
                cVar2.post(new fe2.j4(livingUIC));
            }
            td2.c cVar3 = livingUIC.f389183c;
            td2.c cVar4 = cVar3 instanceof k0 ? cVar3 : null;
            if (cVar4 != null) {
                ld2.u.o(cVar4, null, null, new fe2.l4(livingUIC, null), 3, null);
            }
            AppCompatActivity appCompatActivity = livingUIC.f389182b;
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
            td2.c cVar5 = livingUIC.f389183c;
            if (!(cVar5 instanceof k0)) {
                cVar5 = null;
            }
            ViewGroup viewGroup = cVar5 != null ? (ViewGroup) cVar5.findViewById(R.id.fq0) : null;
            td2.c cVar6 = livingUIC.f389183c;
            if (cVar6 != null) {
                ld2.u.o(cVar6, null, null, new fe2.u5(livingUIC, appCompatActivity, viewGroup, null), 3, null);
            }
            td2.c cVar7 = livingUIC.f389183c;
            if ((cVar7 == null || cVar7.isLiveFinished()) ? false : true) {
                zd2.v0 v0Var = (zd2.v0) livingUIC.c(zd2.v0.class);
                td2.c cVar8 = livingUIC.f389183c;
                if (cVar8 != null && cVar8.isLandscape()) {
                    v0Var.Q5(SystemClock.elapsedRealtime());
                } else {
                    v0Var.w6(SystemClock.elapsedRealtime());
                }
            }
            ((f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class))).f227257d = ((zd2.x0) livingUIC.c(zd2.x0.class)).f444317q.getLong(0);
        }
        getLiveEndUIC();
    }

    @Override // dj0.a
    public String name() {
        return "FinderLiveVisitorPluginLayout";
    }

    public final void notifyShowCommentStorage(long j16) {
        ah0.v.v(new C01321(j16, this));
    }

    public final void notifyUpdateMessage() {
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            ah0.v.V(new fe2.k5(livingUIC));
        }
    }

    @Override // xi0.g
    public void onAcceptLiveMic(xi0.a info) {
        ni0.s sVarT1;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.m3 m3Var;
        xd2.m data2;
        LiveRoomControllerStore liveRoomControllerStore2;
        at atVar;
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "onAcceptLiveMic self:" + ((zd2.v0) business(zd2.v0.class)).k5() + " acceptInfo:" + info, null);
        onAcceptLiveMicSizeCheck(info);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            String str = "onAcceptLiveMic self:" + ((zd2.v0) livingUIC.c(zd2.v0.class)).k5() + " acceptInfo:" + info;
            String str2 = livingUIC.f228160f;
            com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
            boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(((zd2.v0) livingUIC.c(zd2.v0.class)).k5(), info.f423935c);
            Integer num = info.f423943k;
            if (!zD0) {
                livingUIC.N(num);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "onAcceptLinkMicSelf curLinkState:" + ((zd2.d4) livingUIC.c(zd2.d4.class)).C + " curLiveUser:" + ((zd2.d4) livingUIC.c(zd2.d4.class)).V3() + " audienceMode:" + ((zd2.v0) livingUIC.c(zd2.v0.class)).C3() + " pmk:" + info.f423940h, null);
            zb2.h.f443354a.e();
            td2.c cVar = livingUIC.f389183c;
            if (cVar != null && (data2 = cVar.getData()) != null && (liveRoomControllerStore2 = data2.f422692f) != null && (atVar = (at) liveRoomControllerStore2.controller(at.class)) != null) {
                at.N3(atVar, false, true, false, 5, null);
            }
            xd2.p pVarV3 = ((zd2.d4) livingUIC.c(zd2.d4.class)).V3();
            if (pVarV3 != null) {
                boolean zY = ah0.v.y(pVarV3.f422740v, 16);
                String str3 = pVarV3.f422721c;
                if (str3 == null) {
                    str3 = "";
                }
                livingUIC.L(zY, str3);
            }
            td2.c cVar2 = livingUIC.f389183c;
            if (cVar2 != null && (data = cVar2.getData()) != null && (liveRoomControllerStore = data.f422692f) != null && (m3Var = (i72.m3) liveRoomControllerStore.controller(i72.m3.class)) != null) {
                m3Var.P3();
            }
            if (((zd2.v0) livingUIC.c(zd2.v0.class)).C3() == 0) {
                ah0.v.V(new fe2.s3(livingUIC, info));
            } else {
                oh0 oh0Var = livingUIC.f228166h;
                if (oh0Var != null && (sVarT1 = oh0Var.t1()) != null) {
                    sVarT1.f221505u = oh0Var.f107731q;
                }
                ah0.v.V(new fe2.t3(livingUIC, info));
            }
            ni0.s sVarC = livingUIC.C();
            if (sVarC != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                sVarC.M0(livingUIC.f228155c1 ? 5 : 2);
            }
            ld0 ld0Var = livingUIC.f228200s0;
            if (ld0Var != null) {
                ah0.v.V(new gd0(ld0Var));
            }
            td2.c cVar3 = livingUIC.f389183c;
            if (cVar3 != null) {
                cVar3.announceForAccessibility(livingUIC.f389182b.getString(R.string.dnq));
            }
            be0 be0Var = livingUIC.f228152b0;
            if (be0Var != null) {
                if (num != null) {
                    num.intValue();
                }
                ah0.v.V(new zd0(be0Var));
            }
            av avVar = livingUIC.f228215z;
            if (avVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j(avVar.f106017p, "onAcceptLinkMicSelf", null);
                avVar.w1(true);
            }
        }
    }

    @Override // zb2.a
    public /* bridge */ /* synthetic */ void onAcceptMicNewPkTimeout(String str) {
    }

    @Override // zb2.a
    public /* bridge */ /* synthetic */ void onApplyMicNewPkTimeout(String str) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, zb2.a
    public void onApplyMicTimeout() {
        Object next;
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            com.tencent.mm.sdk.platformtools.m2.j(livingUIC.f228160f, "apply link mic timeout, will auto cancel. curLinkUser:" + ((zd2.d4) livingUIC.c(zd2.d4.class)).V3() + " liveData.business(LiveCommonSlice::class.java).audienceLinkMicUserList:" + ((zd2.d4) livingUIC.c(zd2.d4.class)).f443714w, null);
            List list = ((zd2.d4) livingUIC.c(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) livingUIC.c(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
            if (next == null) {
                fg0 fg0Var = livingUIC.f228176k0;
                if (fg0Var != null) {
                    fg0Var.t1();
                }
                ((zd2.d4) livingUIC.c(zd2.d4.class)).C = 0;
                fe2.l5.T(livingUIC, 3, false, null, 6, null);
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Xd((yc2.p0) mVarC, yc2.a4.f433741m, null, 0, 6, null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_apply_for_link_time_out", livingUIC.f389183c, null, 25561);
        }
    }

    @Override // xi0.g
    public void onBattleApply() {
    }

    @Override // xi0.g
    public void onBattleClose() {
    }

    @Override // xi0.g
    public void onBattleDismiss() {
        com.tencent.mm.plugin.finder.live.plugin.sa saVar;
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC == null || (saVar = livingUIC.M0) == null) {
            return;
        }
        saVar.A1();
    }

    @Override // xi0.g
    public void onBattleEnd() {
        td2.c cVar;
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC == null || (cVar = livingUIC.f389183c) == null) {
            return;
        }
        aj0.c.e(cVar, aj0.b.f3761g4, null, 2, null);
    }

    @Override // xi0.g
    public void onBattleStart() {
        td2.c cVar;
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC == null || (cVar = livingUIC.f389183c) == null) {
            return;
        }
        aj0.c.e(cVar, aj0.b.f3757f4, null, 2, null);
    }

    @Override // com.tencent.mm.live.view.BaseLivePluginLayout
    public void onCallStateChanged(int i16, String incomingNumber) {
        td2.c cVar;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        td2.c cVar2;
        xd2.m data2;
        LiveRoomControllerStore liveRoomControllerStore2;
        td2.c cVar3;
        xd2.m data3;
        LiveRoomControllerStore liveRoomControllerStore3;
        vh0.p pVar;
        kotlin.jvm.internal.o.g(incomingNumber, "incomingNumber");
        String str = this.TAG;
        StringBuilder sb6 = new StringBuilder("onCallStateChanged state:");
        sb6.append(i16);
        sb6.append(", isFloatMode:");
        ni0.s liveCore = getLiveCore();
        Object obj = null;
        sb6.append((liveCore == null || (pVar = liveCore.D) == null) ? null : Boolean.valueOf(pVar.f()));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (i16 == 0) {
            if (((zd2.v0) business(zd2.v0.class)).Q4()) {
                return;
            }
            List list = ((zd2.d4) business(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) business(zd2.v0.class)).k5())) {
                        obj = next;
                        break;
                    }
                }
            }
            if (obj != null) {
                ni0.s liveCore2 = getLiveCore();
                if (liveCore2 != null) {
                    liveCore2.a0(false);
                }
                ni0.s liveCore3 = getLiveCore();
                if (liveCore3 != null) {
                    liveCore3.Z(false);
                }
                fe2.l5 livingUIC = getLivingUIC();
                if (livingUIC == null || (cVar = livingUIC.f389183c) == null || (data = cVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null) {
                    return;
                }
                d72.y.f208552a.i(liveRoomControllerStore, new h72.g0(liveRoomControllerStore));
                return;
            }
            return;
        }
        if (i16 == 1) {
            fe2.l5 livingUIC2 = getLivingUIC();
            if (livingUIC2 == null || (cVar2 = livingUIC2.f389183c) == null || (data2 = cVar2.getData()) == null || (liveRoomControllerStore2 = data2.f422692f) == null) {
                return;
            }
            d72.y.f208552a.i(liveRoomControllerStore2, new h72.i0(liveRoomControllerStore2));
            return;
        }
        if (i16 == 2 && !((zd2.v0) business(zd2.v0.class)).Q4()) {
            List list2 = ((zd2.d4) business(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
            synchronized (list2) {
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next2).f422719a, ((zd2.v0) business(zd2.v0.class)).k5())) {
                        obj = next2;
                        break;
                    }
                }
            }
            if (obj != null) {
                ni0.s liveCore4 = getLiveCore();
                if (liveCore4 != null) {
                    liveCore4.a0(true);
                }
                ni0.s liveCore5 = getLiveCore();
                if (liveCore5 != null) {
                    liveCore5.Z(true);
                }
            }
            fe2.l5 livingUIC3 = getLivingUIC();
            if (livingUIC3 == null || (cVar3 = livingUIC3.f389183c) == null || (data3 = cVar3.getData()) == null || (liveRoomControllerStore3 = data3.f422692f) == null) {
                return;
            }
            d72.y.f208552a.i(liveRoomControllerStore3, new h72.h0(liveRoomControllerStore3));
        }
    }

    @Override // xi0.g
    public void onCloseLiveMic(xi0.f info) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "onCloseLiveMic self:" + ((zd2.v0) business(zd2.v0.class)).k5() + " closeInfo:" + info + " curLinkMicUser:" + ((zd2.d4) business(zd2.d4.class)).V3() + " audienceLinkMicUserList:" + ((zd2.d4) business(zd2.d4.class)).f443714w, null);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC == null || !com.tencent.mm.sdk.platformtools.x8.D0(((zd2.v0) livingUIC.c(zd2.v0.class)).k5(), info.f423951d)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onCloseLinkMicSelf micType:");
        int i16 = info.f423952e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(livingUIC.f228160f, sb6.toString(), null);
        fg0 fg0Var = livingUIC.f228176k0;
        if (fg0Var != null) {
            fg0Var.t1();
        }
        if (i16 == 1) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434228v1 = false;
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Xd((yc2.p0) mVarC, yc2.a4.f433742n, null, 0, 6, null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_close_link_event", livingUIC.f389183c, ph5.b1.d(new oh5.l("link_type", 0)), 25561);
        } else if (i16 == 2) {
            ni0.s sVarC = livingUIC.C();
            if (sVarC != null) {
                sVarC.C0();
            }
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434228v1 = false;
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.Xd((yc2.p0) mVarC2, yc2.a4.f433743o, null, 0, 6, null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_close_link_event", livingUIC.f389183c, ph5.b1.d(new oh5.l("link_type", 1)), 25561);
        }
        ld0 ld0Var = livingUIC.f228200s0;
        if (ld0Var != null) {
            ld0Var.B1();
        }
        livingUIC.f228171i1 = 0;
        ah0.v.V(new fe2.v3(livingUIC));
        av avVar = livingUIC.f228215z;
        if (avVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(avVar.f106017p, "onCloseLinkMicSelf micType=" + i16, null);
            avVar.w1(false);
        }
    }

    @Override // xi0.g
    public /* bridge */ /* synthetic */ void onCloseLiveMicNotify() {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        xh0.w wVarY1;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null && (oj.A() || oj.Q())) {
            AppCompatActivity appCompatActivity = livingUIC.f389182b;
            int i16 = nk.b(appCompatActivity).x;
            int i17 = oj.h(appCompatActivity).x;
            StringBuilder sb6 = new StringBuilder("onConfigurationChanged folder screenWidth: ");
            sb6.append(i16);
            sb6.append(" realScreenWidth: ");
            sb6.append(i17);
            sb6.append(" baseRouterWidth: ");
            td2.c cVar = livingUIC.f389183c;
            sb6.append(cVar != null ? Integer.valueOf(cVar.getWidth()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(livingUIC.f228160f, sb6.toString(), null);
            fe2.l5.o(livingUIC, new oh5.l(Integer.valueOf(i17), Integer.valueOf(nk.b(appCompatActivity).y)), false, 2, null);
            h90 h90Var = livingUIC.f228163g;
            if (h90Var != null && (wVarY1 = h90Var.y1()) != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                tb2.e eVar = livingUIC.f389186a;
                td2.c cVar2 = livingUIC.f389183c;
                ((xh0.t) wVarY1).K(k4Var.U0(eVar, cVar2 != null ? cVar2.isLandscape() : false, livingUIC.f228155c1));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "onConfigurationChanged lastOrientation:" + getLastOrientation() + ",orientation:" + Integer.valueOf(newConfig.orientation), null);
        int lastOrientation = getLastOrientation();
        int i18 = newConfig.orientation;
        if (lastOrientation != i18) {
            setLastOrientation(i18);
        }
        if ((getContext() instanceof MMActivity) && oj.s0()) {
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (oj.N(((MMActivity) context).getTaskId())) {
                Integer numValueOf = Integer.valueOf(newConfig.screenWidthDp);
                Integer numValueOf2 = Integer.valueOf(newConfig.screenHeightDp);
                oh5.l lVar = new oh5.l(numValueOf, numValueOf2);
                if (((Number) ((zd2.v0) business(zd2.v0.class)).f444174k5.f319907d).intValue() == 0 && ((Number) ((zd2.v0) business(zd2.v0.class)).f444174k5.f319908e).intValue() == 0) {
                    zd2.v0 v0Var = (zd2.v0) business(zd2.v0.class);
                    v0Var.getClass();
                    v0Var.f444174k5 = lVar;
                } else if (((Number) ((zd2.v0) business(zd2.v0.class)).f444174k5.f319908e).intValue() == numValueOf2.intValue() && ((Number) ((zd2.v0) business(zd2.v0.class)).f444174k5.f319907d).intValue() != numValueOf.intValue()) {
                    zd2.v0 v0Var2 = (zd2.v0) business(zd2.v0.class);
                    v0Var2.getClass();
                    v0Var2.f444174k5 = lVar;
                    ((zd2.v0) business(zd2.v0.class)).T4 = false;
                }
            }
        }
        ((zd2.v0) business(zd2.v0.class)).H5 = true;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void onLiveEventCallback(int i16, Bundle bundle) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "sdk callback errorCode:" + i16, null);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.O(i16, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0067  */
    @Override // xi0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPayCloseCheck() {
        /*
            r8 = this;
            fe2.l5 r6 = r8.getLivingUIC()
            if (r6 == 0) goto Lab
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onPayCloseCheck mode: "
            r0.<init>(r1)
            boolean r1 = r6.J()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r6.f228160f
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<zd2.d4> r7 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r6.c(r7)
            zd2.d4 r0 = (zd2.d4) r0
            kotlinx.coroutines.flow.i2 r0 = r0.G
            kotlinx.coroutines.flow.g3 r0 = (kotlinx.coroutines.flow.g3) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L80
            td2.c r0 = r6.f389183c
            if (r0 == 0) goto L64
            xd2.m r0 = r0.getData()
            if (r0 == 0) goto L64
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r0 = r0.f422692f
            if (r0 == 0) goto L64
            java.lang.Class<i72.m3> r1 = i72.m3.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r0.controller(r1)
            i72.m3 r0 = (i72.m3) r0
            if (r0 == 0) goto L64
            wa2.i0 r0 = r0.f267848m
            if (r0 == 0) goto L58
            int r0 = r0.f390140g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L58:
            if (r2 != 0) goto L5b
            goto L64
        L5b:
            int r0 = r2.intValue()
            r1 = 2
            if (r0 != r1) goto L64
            r0 = 1
            goto L65
        L64:
            r0 = 0
        L65:
            if (r0 == 0) goto L80
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0 = r6
            fe2.l5.T(r0, r1, r2, r3, r4, r5)
            androidx.appcompat.app.AppCompatActivity r0 = r6.f389182b
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131763094(0x7f101f96, float:1.9157283E38)
            java.lang.String r1 = r1.getString(r2)
            tw4.u7.m(r0, r1)
        L80:
            androidx.lifecycle.c1 r0 = r6.c(r7)
            zd2.d4 r0 = (zd2.d4) r0
            kotlinx.coroutines.flow.i2 r0 = r0.G
            kotlinx.coroutines.flow.g3 r0 = (kotlinx.coroutines.flow.g3) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lab
            androidx.lifecycle.c1 r0 = r6.c(r7)
            zd2.d4 r0 = (zd2.d4) r0
            boolean r0 = r0.p4()
            if (r0 == 0) goto Lab
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0 = r6
            fe2.l5.T(r0, r1, r2, r3, r4, r5)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout.onPayCloseCheck():void");
    }

    @Override // xi0.g
    public /* bridge */ /* synthetic */ void onRandomMicAccept(xa1 xa1Var, dd1 dd1Var) {
        super.onRandomMicAccept(xa1Var, dd1Var);
    }

    @Override // xi0.g
    public void onRandomMicApply(fd1 info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        for (aj0.a aVar : getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                aVar.G0(requestCode, permissions, grantResults);
            }
        }
    }

    public void onRotationSwitchChange(boolean z16) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        List<aj0.a> plugins;
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "onSceneEnd errType:" + i16 + ", errCode:" + i17 + ", scene:" + n1Var, null);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            Integer numValueOf = n1Var != 0 ? Integer.valueOf(n1Var.getType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 3736) {
                if (n1Var instanceof f11.b) {
                    g32.r6 r6Var = (g32.r6) ((f11.b) n1Var);
                    FinderContact finderContactV = r6Var.V();
                    if (!r6Var.f235681i || finderContactV == null) {
                        return;
                    }
                    if (kotlin.jvm.internal.o.b(r6Var.f235679g, ((zd2.v0) livingUIC.c(zd2.v0.class)).f444185n)) {
                        za0 za0Var = livingUIC.f228187o;
                        if (za0Var != null) {
                            String username = finderContactV.getUsername();
                            if (username == null) {
                                username = "";
                            }
                            za0Var.M1(username, true);
                        }
                        ((zd2.v0) livingUIC.c(zd2.v0.class)).K1 = r6Var.f235691v;
                        return;
                    }
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 3867 && i16 == 0 && i17 == 0) {
                com.tencent.mm.network.v0 reqResp = n1Var.getReqResp();
                com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
                com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
                gy0 gy0Var = fVar instanceof gy0 ? (gy0) fVar : null;
                if (gy0Var != null) {
                    FinderContact finderContact = (FinderContact) gy0Var.getCustom(1);
                    String username2 = finderContact != null ? finderContact.getUsername() : null;
                    com.tencent.mm.sdk.platformtools.m2.j(livingUIC.f228160f, "MMFunc_FinderFollow,anchorUsername:" + username2, null);
                    if (kotlin.jvm.internal.o.b(username2, ((zd2.v0) livingUIC.c(zd2.v0.class)).f444185n)) {
                        boolean zLb = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).lb(((zd2.v0) livingUIC.c(zd2.v0.class)).f444185n);
                        td2.c cVar = livingUIC.f389183c;
                        if (cVar != null && (plugins = cVar.getPlugins()) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : plugins) {
                                if (obj instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((com.tencent.mm.plugin.finder.live.plugin.i) it.next()).h1(n1Var, zLb);
                            }
                        }
                        td2.c cVar2 = livingUIC.f389183c;
                        if (cVar2 == null || (data = cVar2.getData()) == null || (liveRoomControllerStore = data.f422692f) == null) {
                            return;
                        }
                        d72.y.f208552a.i(liveRoomControllerStore, new h72.b(liveRoomControllerStore, n1Var, zLb));
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void pause() {
        super.pause();
        disableRatation();
    }

    public final void preloadLive(long liveId, String streamUrl, Integer audienceMode, boolean mute, boolean withAnim) throws Throwable {
        int i16;
        fe2.l5 livingUIC;
        td2.c cVar;
        rw1 rw1Var;
        a72 a72Var;
        rw1 rw1Var2;
        a72 a72Var2;
        rw1 rw1Var3;
        rw1 rw1Var4;
        qw1 qw1Var;
        y61 y61Var;
        rw1 rw1Var5;
        ni0.s sVarC;
        sh0.u uVar;
        xh0.w wVar;
        vh0.p pVar;
        vh0.p pVar2;
        String str = streamUrl;
        wl loadingTipWidget = getLoadingTipWidget();
        loadingTipWidget.f113536e.postDelayed(loadingTipWidget.f113546o, 500L);
        fe2.l5 livingUIC2 = getLivingUIC();
        if (livingUIC2 != null) {
            zd2.v0 v0Var = (zd2.v0) livingUIC2.c(zd2.v0.class);
            td2.c cVar2 = livingUIC2.f389183c;
            v0Var.Q3 = (cVar2 != null && cVar2.getAudienPreloadCDNLiveConfig()) && !com.tencent.mm.sdk.platformtools.x8.K0(streamUrl) && audienceMode != null && audienceMode.intValue() == 1;
            StringBuilder sb6 = new StringBuilder("checkPreloadLive:");
            sb6.append(((zd2.v0) livingUIC2.c(zd2.v0.class)).Q3);
            sb6.append(",config:");
            td2.c cVar3 = livingUIC2.f389183c;
            sb6.append(cVar3 != null ? Boolean.valueOf(cVar3.getAudienPreloadCDNLiveConfig()) : null);
            sb6.append(", enablePreloadLive streamUrl:");
            sb6.append(str);
            sb6.append(" audienMode:");
            sb6.append(audienceMode);
            String string = sb6.toString();
            String str2 = livingUIC2.f228160f;
            com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
            boolean z16 = ((zd2.v0) livingUIC2.c(zd2.v0.class)).Q3;
            boolean zR = livingUIC2.r(liveId);
            boolean zY = ah0.v.y(((zd2.v0) livingUIC2.c(zd2.v0.class)).f444195p, 256);
            StringBuilder sb7 = new StringBuilder("preloadLive ");
            sb7.append(liveId);
            sb7.append(" enablePreload:");
            sb7.append(z16);
            sb7.append(",canPreload:");
            sb7.append(zR);
            sb7.append(", mute:");
            sb7.append(mute);
            sb7.append(", preloadLive:");
            sb7.append(((zd2.v0) livingUIC2.c(zd2.v0.class)).Q3);
            sb7.append(" isAudioMode:");
            sb7.append(zY);
            sb7.append(", streamUrl:");
            sb7.append(str);
            sb7.append(", liveSdkInfo is empty:");
            sb7.append(((zd2.x0) livingUIC2.c(zd2.x0.class)).f444316p == null);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
            aq2.b.f8722a.d(str2, "preloadLive enablePreload:" + z16 + ",canPreload:" + zR + ' ' + ((zd2.x0) livingUIC2.c(zd2.x0.class)).L3());
            if (z16 && zR) {
                if (str == null) {
                    str = "";
                }
                ni0.b.T1.b(livingUIC2.q(liveId, str, audienceMode != null ? audienceMode.intValue() : 1).f381682b);
                md2.k4.f304092a.p3(false, false);
                i16 = 1;
                fe2.l5.z(livingUIC2, false, mute, false, 5, null);
                if (((Number) ((o32.g) ((oh5.n) nl.f420546s).getValue()).p()).intValue() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "checkSwitchCdnStream disable", null);
                } else if (((zd2.v0) livingUIC2.c(zd2.v0.class)).C3() == 1) {
                    ni0.s sVarC2 = livingUIC2.C();
                    if (((sVarC2 == null || (wVar = sVarC2.G1.f356126a) == null || !((xh0.t) wVar).u()) ? false : true) && (sVarC = livingUIC2.C()) != null && (uVar = sVarC.G1) != null) {
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "checkSwitchCdnStream", null);
                        sh0.u.k(uVar, uVar.f356130e, null, false, ((h62.z) livingUIC2.c(h62.z.class)).C3(), 6, null);
                    }
                }
                td2.c cVar4 = livingUIC2.f389183c;
                if (cVar4 != null) {
                    aj0.c.e(cVar4, aj0.b.f3844y4, null, 2, null);
                }
                if (zY) {
                    ni0.s sVarC3 = livingUIC2.C();
                    if (sVarC3 != null && (pVar2 = sVarC3.D) != null) {
                        pVar2.l();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", true);
                    ni0.s sVarC4 = livingUIC2.C();
                    bundle.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", (sVarC4 == null || (pVar = sVarC4.D) == null) ? false : pVar.f381735i);
                    td2.c cVar5 = livingUIC2.f389183c;
                    if (cVar5 != null) {
                        cVar5.statusChange(aj0.b.T3, bundle);
                    }
                }
                td2.c cVar6 = livingUIC2.f389183c;
                if (cVar6 != null) {
                    k0.hideLoadingLayer$default(cVar6, false, 1, null);
                }
            } else {
                i16 = 1;
                yc2.y4 y4Var = yc2.y4.f434721a;
                String tag = "enter_" + z16 + '_' + zR;
                String nickname = ((zd2.x0) livingUIC2.c(zd2.x0.class)).f444323w;
                kotlin.jvm.internal.o.g(tag, "tag");
                kotlin.jvm.internal.o.g(nickname, "nickname");
                y4Var.e("disPreloadLive_".concat(tag), liveId, nickname);
            }
        } else {
            i16 = 1;
        }
        fe2.l5 livingUIC3 = getLivingUIC();
        if (livingUIC3 != null) {
            xd2.n nVar = qb2.nc.D;
            if (nVar != null && (rw1Var5 = nVar.f422714j) != null) {
                zd2.v0 v0Var2 = (zd2.v0) livingUIC3.c(zd2.v0.class);
                qw1 qw1Var2 = (qw1) rw1Var5.getCustom(0);
                v0Var2.f444161i = qw1Var2 != null ? (y61) qw1Var2.getCustom(0) : null;
                ((zd2.v0) livingUIC3.c(zd2.v0.class)).L1 = rw1Var5.getString(i16);
                ((zd2.v0) livingUIC3.c(zd2.v0.class)).M1 = rw1Var5.getString(3);
                ((zd2.v0) livingUIC3.c(zd2.v0.class)).R3 = (a72) rw1Var5.getCustom(2);
                qb2.u8 u8Var = qb2.u8.f334992a;
                u8Var.h(livingUIC3.f389186a);
                u8Var.i(livingUIC3.f389186a, null, rw1Var5.getString(3));
                u8Var.f(livingUIC3.f389186a);
                u8Var.c(livingUIC3.f389186a);
                List list = ((zd2.t4) livingUIC3.c(zd2.t4.class)).f444085f;
                kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
                if (((list.isEmpty() ? 1 : 0) ^ i16) != 0) {
                    ah0.v.V(new fe2.k5(livingUIC3));
                }
            }
            List list2 = ((zd2.t4) livingUIC3.c(zd2.t4.class)).f444090n;
            list2.clear();
            AppCompatActivity activity = livingUIC3.f389182b;
            kotlin.jvm.internal.o.g(activity, "activity");
            wd2.n nVar2 = (wd2.n) d05.z.f207384a.a(activity).a(wd2.n.class);
            long j16 = ((zd2.x0) livingUIC3.c(zd2.x0.class)).f444317q.getLong(0);
            nVar2.getClass();
            list2.addAll(s72.a.f352760a.a(j16));
            ((zd2.t4) livingUIC3.c(zd2.t4.class)).f444085f.addAll(list2);
            StringBuilder sb8 = new StringBuilder("lawTip:");
            xd2.n nVar3 = qb2.nc.D;
            sb8.append((nVar3 == null || (rw1Var4 = nVar3.f422714j) == null || (qw1Var = (qw1) rw1Var4.getCustom(0)) == null || (y61Var = (y61) qw1Var.getCustom(0)) == null) ? null : y61Var.getString(0));
            sb8.append(" welcomeTip:");
            xd2.n nVar4 = qb2.nc.D;
            sb8.append((nVar4 == null || (rw1Var3 = nVar4.f422714j) == null) ? null : rw1Var3.getString(i16));
            sb8.append(" location:");
            xd2.n nVar5 = qb2.nc.D;
            sb8.append((nVar5 == null || (rw1Var2 = nVar5.f422714j) == null || (a72Var2 = (a72) rw1Var2.getCustom(2)) == null) ? null : a72Var2.getString(2));
            sb8.append('.');
            xd2.n nVar6 = qb2.nc.D;
            sb8.append((nVar6 == null || (rw1Var = nVar6.f422714j) == null || (a72Var = (a72) rw1Var.getCustom(2)) == null) ? null : a72Var.getString(3));
            sb8.append(" msgList.size:");
            sb8.append(((zd2.t4) livingUIC3.c(zd2.t4.class)).f444085f.size());
            sb8.append(" commentPlugin:");
            sb8.append(livingUIC3.f228196r);
            com.tencent.mm.sdk.platformtools.m2.j(livingUIC3.f228160f, sb8.toString(), null);
        }
        if (!withAnim || (livingUIC = getLivingUIC()) == null || (cVar = livingUIC.f389183c) == null) {
            return;
        }
        View viewFindViewById = cVar.findViewById(R.id.fqd);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "enterLiveAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "enterLiveAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.post(new fe2.z(viewFindViewById));
        View viewFindViewById2 = cVar.findViewById(R.id.fou);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "enterLiveAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "enterLiveAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.post(new fe2.b0(viewFindViewById2));
        k70 k70Var = livingUIC.f228184n;
        if (k70Var != null) {
            k70Var.s1();
        }
    }

    public final boolean preloadNextLive(long liveId, String streamUrl, Integer audienceMode) throws Throwable {
        fe2.l5 livingUIC;
        if (audienceMode == null || audienceMode.intValue() != 1 || (livingUIC = getLivingUIC()) == null) {
            return false;
        }
        boolean zR = livingUIC.r(liveId);
        String str = livingUIC.f228160f;
        if (!zR) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "preloadNextLive can't preload!", null);
            yc2.y4 y4Var = yc2.y4.f434721a;
            String nickname = ((zd2.x0) livingUIC.c(zd2.x0.class)).f444323w;
            kotlin.jvm.internal.o.g(nickname, "nickname");
            y4Var.e("disPreloadLive_".concat("scroll"), liveId, nickname);
            return false;
        }
        ((zd2.v0) livingUIC.c(zd2.v0.class)).f444166i6 = SystemClock.elapsedRealtime();
        StringBuilder sb6 = new StringBuilder("preloadNextLive, liveId:");
        sb6.append(liveId);
        sb6.append(", streamUrl:");
        sb6.append(streamUrl);
        sb6.append(", liveSdkInfo is empty:");
        sb6.append(((zd2.x0) livingUIC.c(zd2.x0.class)).f444316p == null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        aq2.b.f8722a.d(str, "preloadNextLive " + ((zd2.x0) livingUIC.c(zd2.x0.class)).L3());
        if (streamUrl == null) {
            streamUrl = "";
        }
        ni0.b.T1.b(livingUIC.q(liveId, streamUrl, audienceMode.intValue()).f381682b);
        md2.k4.f304092a.p3(false, false);
        fe2.l5.z(livingUIC, false, true, false, 5, null);
        td2.c cVar = livingUIC.f389183c;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.f3844y4, null, 2, null);
        }
        td2.c cVar2 = livingUIC.f389183c;
        if (cVar2 != null) {
            k0.hideLoadingLayer$default(cVar2, false, 1, null);
        }
        return true;
    }

    public final boolean prepareNextLive(long liveId, String streamUrl, int audienceMode) throws Throwable {
        if (audienceMode != 1) {
            com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "prepareNextLive: do not prepare, audienceMode=" + audienceMode, null);
            return false;
        }
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC == null) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(audienceMode);
        String str = livingUIC.f228160f;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "prepareNextLive: is not cdn mode, audienceMode=" + numValueOf + ", liveId=" + liveId, null);
            return false;
        }
        if (livingUIC.f228192p1) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "prepareNextLive: has prepared\uff0c liveId=" + liveId, null);
            return false;
        }
        boolean zR = livingUIC.r(liveId);
        boolean zWe = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).we(((zd2.x0) livingUIC.c(zd2.x0.class)).f444317q);
        com.tencent.mm.sdk.platformtools.m2.j(str, "prepareNextLive: liveId=" + liveId + ", streamUrl=" + streamUrl + ", canPreloadLive=" + zR + ", isUnPurchaseChargeLive=" + zWe, null);
        if (!zR || zWe) {
            return false;
        }
        if (streamUrl == null) {
            streamUrl = "";
        }
        ni0.b.T1.b(livingUIC.q(liveId, streamUrl, numValueOf.intValue()).f381682b);
        livingUIC.f228189o1 = true;
        livingUIC.f228195q1 = SystemClock.elapsedRealtime();
        fe2.l5.z(livingUIC, false, true, true, 1, null);
        td2.c cVar = livingUIC.f389183c;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.f3844y4, null, 2, null);
        }
        td2.c cVar2 = livingUIC.f389183c;
        if (cVar2 != null) {
            k0.hideLoadingLayer$default(cVar2, false, 1, null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void release() {
        vh0.p pVar;
        vh0.p pVar2;
        vh0.p pVar3;
        ni0.s liveCore = getLiveCore();
        boolean zK = (liveCore == null || (pVar3 = liveCore.D) == null) ? false : pVar3.k();
        String str = this.TAG;
        StringBuilder sb6 = new StringBuilder("release liveId:");
        sb6.append(getData().f422690d.f64540e);
        sb6.append(",isFloatMode:");
        ni0.s liveCore2 = getLiveCore();
        sb6.append((liveCore2 == null || (pVar2 = liveCore2.D) == null) ? null : Boolean.valueOf(pVar2.f()));
        sb6.append(",isSquareMode: ");
        sb6.append(zK);
        sb6.append(" ,miniWinPermission:");
        sb6.append(getMiniWinPermission());
        sb6.append(" finishActivityNotReleaseLive: ");
        sb6.append(getFinishActivityNotReleaseLive());
        sb6.append(",releaseUIKeepData: ");
        sb6.append(((zd2.v0) business(zd2.v0.class)).T4);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.f228153b1 = null;
            livingUIC.f228155c1 = false;
            livingUIC.f228165g1.d();
        }
        getLiveEndUIC();
        xi0.h.f423953a.e();
        qb2.sc.f334915a.b();
        rg0.j1.n().f345592b.s(3736, this);
        rg0.j1.n().f345592b.s(3867, this);
        ViewGroup parent = getParent();
        if (parent != null) {
            parent.removeView(this);
        }
        if (zK) {
            return;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        if (ncVar.z()) {
            return;
        }
        ni0.s liveCore3 = getLiveCore();
        if (!((liveCore3 == null || (pVar = liveCore3.D) == null || pVar.f()) ? false : true) || getMiniWinPermission() || getFinishActivityNotReleaseLive() || ((zd2.v0) business(zd2.v0.class)).T4) {
            return;
        }
        ni0.s liveCore4 = getLiveCore();
        if (liveCore4 != null) {
            liveCore4.m0();
        }
        if (((zd2.v0) business(zd2.v0.class)).f444186n2) {
            return;
        }
        tryReportJoinLiveWaitResp();
        zb2.h hVar = zb2.h.f443354a;
        zb2.h.f443361h = null;
        disableRatation();
        xd2.w.f422772a.a(null, false);
        hVar.e();
        xi0.k.f423962a = null;
        ni0.s liveCore5 = getLiveCore();
        if (liveCore5 != null) {
            liveCore5.C0();
        }
        qb2.nc.Q(ncVar, "visitorRelease", false, getMiniWinPermission(), null, getFinishActivityNotReleaseLive(), 10, null);
    }

    public final void releasePAG() {
        releasePAG(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x00bf  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void resume() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout.resume():void");
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "[setAlpha] alpha=" + f16, null);
    }

    public final void setHasQuitLiveActionReported(boolean z16) {
        this.hasQuitLiveActionReported = z16;
    }

    public final void setHashCode(int i16) {
        this.hashCode = i16;
    }

    public final void setPresentedInTimeLineUI(boolean z16) {
        this.isPresentedInTimeLineUI = z16;
    }

    public final void setShouldReactiveAfterResume(boolean z16) {
        this.shouldReactiveAfterResume = z16;
    }

    public final void setUiState(int i16) {
        this.uiState = i16;
        int i17 = xb5.s.f422307a;
        if (i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "releasePAG after unbinding", null);
            releasePAG();
            com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "releasePAG done", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0
    public void showBlurBgWithTimeCount(String username, String tip) throws JSONException {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(tip, "tip");
        tryReportPause();
        super.showBlurBgWithTimeCount(username, tip);
    }

    public final void showFinderNewGuide(boolean z16) {
        View view;
        View view2;
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            String str = livingUIC.f228160f;
            com.tencent.mm.sdk.platformtools.m2.j(str, "#showFinderNewGuide isHistoryGuide=" + z16, null);
            if (z16) {
                nl nlVar = nl.f420402a;
                int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.X0).getValue()).p()).intValue();
                md2.j4 j4Var = md2.j4.f304079a;
                Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_LIVE_REAL_HISTORY_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) objM).booleanValue();
                com.tencent.mm.sdk.platformtools.m2.j(str, "#showFinderNewGuide, isEnable=" + iIntValue + ", wasShowed=" + zBooleanValue, null);
                if (iIntValue != 1 || zBooleanValue || (view2 = (View) ((oh5.n) livingUIC.f228183m1).getValue()) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "showFinderNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "showFinderNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            nl nlVar2 = nl.f420402a;
            int iIntValue2 = ((Number) ((o32.g) ((oh5.n) nl.U0).getValue()).p()).intValue();
            md2.j4 j4Var2 = md2.j4.f304079a;
            Object objM2 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_SERVER_FLAG_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) objM2).booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j(str, "#showFinderNewGuide, isEnable=" + iIntValue2 + ", isHasShowFlag=" + zBooleanValue2, null);
            if (iIntValue2 == 1 && zBooleanValue2 && (view = (View) ((oh5.n) livingUIC.f228180l1).getValue()) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "showFinderNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC", "showFinderNewGuide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void showFromSideBar() {
        for (aj0.a aVar : getPluginList()) {
            if (aVar instanceof com.tencent.mm.plugin.finder.live.plugin.i) {
                k0.Companion.getClass();
                String str = k0.TAG;
                StringBuilder sb6 = new StringBuilder("showForSideBar ");
                sb6.append(aVar.name());
                sb6.append(" screen switch, visibility:");
                sb6.append(aVar.f3734d.getVisibility());
                sb6.append(", cacheVisibility:");
                com.tencent.mm.plugin.finder.live.plugin.i iVar = (com.tencent.mm.plugin.finder.live.plugin.i) aVar;
                sb6.append(iVar.f106922i);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                iVar.f106923m = 65535;
                aVar.K0(iVar.f106922i);
                iVar.b1(false);
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = getData().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new d72.j0(liveRoomControllerStore));
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void start() {
        super.start();
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.Y();
            livingUIC.Z();
            re2.f fVar = livingUIC.f228154c0;
            if (fVar != null) {
                fVar.t1();
            }
            td2.c cVar = livingUIC.f389183c;
            if (cVar != null) {
                aj0.c.e(cVar, aj0.b.F, null, 2, null);
            }
            td2.c cVar2 = livingUIC.f389183c;
            if (cVar2 != null) {
                cVar2.setCheckMiniWin(true);
            }
        }
        getLivePrepareUIC();
        getLiveEndUIC();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public void statusChange(aj0.b status, Bundle bundle) throws Throwable {
        kotlin.jvm.internal.o.g(status, "status");
        if (ph5.z.E(this.skipStatus, status)) {
            aq2.b bVar = aq2.b.f8722a;
            String tag = this.TAG;
            String msg = "statusChange " + status + ' ' + status.name() + ' ' + bundle;
            kotlin.jvm.internal.o.g(tag, "tag");
            kotlin.jvm.internal.o.g(msg, "msg");
            bVar.c("Finder.TooOftenLiveTracker", tag + ':' + msg + ' ' + bVar.a(), 0);
        } else {
            aq2.b.f8722a.d(this.TAG, "statusChange " + status + ' ' + status.name() + ' ' + bundle);
        }
        super.statusChange(status, bundle);
        fe2.b liveEndUIC = getLiveEndUIC();
        if (liveEndUIC != null) {
            int iOrdinal = status.ordinal();
            if (iOrdinal == 8) {
            } else if (iOrdinal == 27) {
                td2.c cVar = liveEndUIC.f389183c;
                if (cVar != null) {
                    cVar.setMiniWinPermission(false);
                }
                liveEndUIC.f228028g = bundle != null ? bundle.getBoolean("PARAM_KEY_LIVE_END_WITH_ANIMATION") : false;
                uc0 uc0Var = liveEndUIC.f228027f;
                if (uc0Var != null) {
                    uc0Var.K = bundle != null ? bundle.getBoolean("PARAM_KEY_LIVE_END_WITH_ANIMATION") : false;
                }
                if (((zd2.v0) liveEndUIC.c(zd2.v0.class)).Q4()) {
                    md2.k4.D2(md2.k4.f304092a, ((zd2.x0) liveEndUIC.c(zd2.x0.class)).f444317q.getLong(0), ((zd2.v0) liveEndUIC.c(zd2.v0.class)).f444185n, 2, 0, 8, null);
                }
                qb2.d4.f334257a.c(liveEndUIC.f389182b, liveEndUIC.f389186a, 2);
                qb2.nc.f334681a.C();
            }
        }
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            livingUIC.Q(status, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x001a  */
    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void stop() throws org.json.JSONException {
        /*
            r5 = this;
            super.stop()
            fe2.l5 r0 = r5.getLivingUIC()
            if (r0 == 0) goto L30
            td2.c r1 = r0.f389183c
            boolean r2 = r1 instanceof com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout
            if (r2 == 0) goto L2d
            r2 = 0
            if (r1 == 0) goto L1a
            boolean r1 = r1.getOnJumpHalfActivity()
            r3 = 1
            if (r1 != r3) goto L1a
            goto L1b
        L1a:
            r3 = r2
        L1b:
            if (r3 == 0) goto L2d
            java.lang.String r1 = r0.f228160f
            java.lang.String r3 = "minitest checkMiniWin onStop reset false"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r4)
            td2.c r1 = r0.f389183c
            if (r1 != 0) goto L2a
            goto L2d
        L2a:
            r1.setCheckMiniWin(r2)
        L2d:
            r0.w()
        L30:
            r5.getLivePrepareUIC()
            r5.getLiveEndUIC()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout.stop():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout
    public void unMount() {
        super.unMount();
        fe2.l5 livingUIC = getLivingUIC();
        if (livingUIC != null) {
            ((zd2.v0) livingUIC.c(zd2.v0.class)).D3("onUnmount");
        }
    }

    private final void releasePAG(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof ViewGroup) {
                releasePAG((ViewGroup) childAt);
            } else if ((childAt instanceof PAGView) || (childAt instanceof RfxPagView)) {
                ah0.v.K("releasePAG", false, new FinderLiveVisitorPluginLayout$releasePAG$1$1(childAt));
            }
        }
    }

    public /* synthetic */ FinderLiveVisitorPluginLayout(Context context, Fragment fragment, AttributeSet attributeSet, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        this(context, fragment, attributeSet, (i16 & 8) != 0 ? null : al2Var);
    }
}
