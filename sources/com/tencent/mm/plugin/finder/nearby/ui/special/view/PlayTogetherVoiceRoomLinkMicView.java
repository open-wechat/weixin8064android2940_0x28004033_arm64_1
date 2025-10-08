package com.tencent.mm.plugin.finder.nearby.ui.special.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.y;
import c75.s0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import d05.z;
import dc5.f;
import di5.a;
import di5.l;
import di5.p;
import fi2.a0;
import fi2.b0;
import fi2.c0;
import fi2.e0;
import fi2.f0;
import fi2.j0;
import fi2.k;
import fi2.k0;
import fi2.l0;
import fi2.t;
import g82.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import l92.d;
import ld2.g2;
import md2.j4;
import md2.k4;
import mz.m;
import nt0.kc;
import nz.q;
import oe2.o1;
import oe2.p1;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import p41.t0;
import ph5.h0;
import ph5.n0;
import pp2.k9;
import qa2.r;
import sh0.v;
import ua2.e;
import ug2.g0;
import wq4.a32;
import wq4.b02;
import wq4.d32;
import wq4.e32;
import wq4.jp1;
import wq4.ls1;
import wq4.np3;
import wq4.o22;
import wq4.rz3;
import wq4.th1;
import wq4.tz3;
import wq4.uz3;
import wq4.xz3;
import wq4.y6;
import x61.x0;
import xh0.w;
import yc2.y4;
import yh0.c;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001PB\u001b\b\u0016\u0012\u0006\u0010I\u001a\u00020H\u0012\b\u0010K\u001a\u0004\u0018\u00010J\u00a2\u0006\u0004\bL\u0010MB#\b\u0016\u0012\u0006\u0010I\u001a\u00020H\u0012\b\u0010K\u001a\u0004\u0018\u00010J\u0012\u0006\u0010N\u001a\u00020\u000f\u00a2\u0006\u0004\bL\u0010OJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\u001b\u0010\u001c\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010(8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00105\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u00104R\"\u0010<\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R!\u0010B\u001a\b\u0012\u0004\u0012\u00020>0=8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\u0019\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010\u0019\u001a\u0004\bE\u0010F\u00a8\u0006Q"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView;", "Landroid/widget/FrameLayout;", "Ldc5/f;", "", "getLivePlayer", "", "getStreamId", "", "getBindFeedId", "Landroid/view/View;", "getCoverView", "Landroid/view/TextureView;", "getTextureView", "", "getVideoRatioWH", "", "getVideoWidth", "getVideoHeight", "", "isMute", "Loh5/f0;", "setMute", "volume", x0.NAME, "d", "Loh5/g;", "getViewSize", "()I", "viewSize", "e", "getAvatarSize", "avatarSize", "Lfi2/k;", "o", "Lfi2/k;", "getOnPlayerStatusChange", "()Lfi2/k;", "setOnPlayerStatusChange", "(Lfi2/k;)V", "onPlayerStatusChange", "Lkotlin/Function0;", "p", "Ldi5/a;", "getOnLiveFinish", "()Ldi5/a;", "setOnLiveFinish", "(Ldi5/a;)V", "onLiveFinish", "q", "I", "getPlayStatus", "setPlayStatus", "(I)V", "playStatus", "s", "Z", "i", "()Z", "setPauseToRemovePlayer", "(Z)V", "isPauseToRemovePlayer", "Ljava/util/LinkedList;", "Lwq4/xz3;", "x", "getEnterLiveStep", "()Ljava/util/LinkedList;", "enterLiveStep", "Lyh0/c;", "z", "getPlayer", "()Lyh0/c;", "player", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "fi2/z", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class PlayTogetherVoiceRoomLinkMicView extends FrameLayout implements f {
    public static final /* synthetic */ int B = 0;
    public int A;

    /* renamed from: d, reason: from kotlin metadata */
    public final g viewSize;

    /* renamed from: e, reason: from kotlin metadata */
    public final g avatarSize;

    /* renamed from: f */
    public final LinkedHashMap f115207f;

    /* renamed from: g */
    public final LinkedHashMap f115208g;

    /* renamed from: h */
    public final LinkedHashMap f115209h;

    /* renamed from: i */
    public g0 f115210i;

    /* renamed from: m */
    public final int f115211m;

    /* renamed from: n */
    public int f115212n;

    /* renamed from: o, reason: from kotlin metadata */
    public k onPlayerStatusChange;

    /* renamed from: p, reason: from kotlin metadata */
    public a onLiveFinish;

    /* renamed from: q, reason: from kotlin metadata */
    public int playStatus;

    /* renamed from: r */
    public d f115216r;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isPauseToRemovePlayer;

    /* renamed from: t */
    public int f115218t;

    /* renamed from: u */
    public boolean f115219u;

    /* renamed from: v */
    public boolean f115220v;

    /* renamed from: w */
    public String f115221w;

    /* renamed from: x, reason: from kotlin metadata */
    public final g enterLiveStep;

    /* renamed from: y */
    public ni0.g f115223y;

    /* renamed from: z, reason: from kotlin metadata */
    public final g player;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView$1", "Landroidx/lifecycle/f;", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView$1 */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements androidx.lifecycle.f {
        public AnonymousClass1() {
        }

        @Override // androidx.lifecycle.f, androidx.lifecycle.h
        public void onDestroy(y owner) {
            o.g(owner, "owner");
            int i16 = PlayTogetherVoiceRoomLinkMicView.B;
            PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = PlayTogetherVoiceRoomLinkMicView.this;
            k kVar = playTogetherVoiceRoomLinkMicView.onPlayerStatusChange;
            if (kVar != null) {
                ((PlayTogetherActiveMsgLayout) kVar).i();
            }
            playTogetherVoiceRoomLinkMicView.onPlayerStatusChange = null;
            playTogetherVoiceRoomLinkMicView.onLiveFinish = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayTogetherVoiceRoomLinkMicView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final void a(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, int i16, JSONObject jSONObject, WeakReference weakReference) {
        JSONObject jSONObject2;
        FinderItem feedObject;
        jp1 liveInfo;
        tz3 tz3Var;
        l lVar;
        playTogetherVoiceRoomLinkMicView.getClass();
        v vVar = v.f356151e;
        if (ah0.v.y(i16, 16)) {
            JSONObject jSONObject3 = new JSONObject(jSONObject.optString("d"));
            String strOptString = jSONObject.optString("lm");
            if (strOptString == null) {
                strOptString = "";
            }
            if (x8.K0(strOptString)) {
                jSONObject2 = new JSONObject();
            } else {
                try {
                    jSONObject2 = new JSONObject(strOptString);
                } catch (JSONException unused) {
                    jSONObject2 = new JSONObject();
                }
            }
            int iOptInt = jSONObject2.optInt("lm");
            jSONObject2.optInt("lsm");
            int iOptInt2 = jSONObject3.optInt("as");
            boolean z16 = true;
            boolean z17 = (iOptInt == 0 && (iOptInt2 == 2 || iOptInt2 == 1 || iOptInt2 == 2)) || iOptInt == 2;
            int iOptInt3 = jSONObject3.optInt("userStatus");
            String strOptString2 = jSONObject3.optString("userId");
            String str = strOptString2 == null ? "" : strOptString2;
            long jOptLong = jSONObject3.optLong("st");
            if (weakReference != null && (lVar = (l) weakReference.get()) != null) {
                y6 y6Var = new y6();
                y6Var.set(0, Integer.valueOf(iOptInt3));
                y6Var.set(1, Integer.valueOf((int) Math.abs(kc.a() - jOptLong)));
                lVar.invoke(y6Var);
            }
            String strOptString3 = z17 ? jSONObject.optString("am") : jSONObject.optString("m");
            if (strOptString3 != null && strOptString3.length() != 0) {
                z16 = false;
            }
            JSONObject jSONObject4 = !z16 ? new JSONObject(strOptString3) : new JSONObject();
            r rVar = r.f334077a;
            g0 g0Var = playTogetherVoiceRoomLinkMicView.f115210i;
            String str2 = (g0Var == null || (feedObject = g0Var.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (tz3Var = (tz3) liveInfo.getCustom(23)) == null) ? null : tz3Var.f411178n;
            if (!rVar.b(str2 != null ? str2 : "", jSONObject4, playTogetherVoiceRoomLinkMicView.f115216r)) {
                ah0.v.V(new f0(playTogetherVoiceRoomLinkMicView, str, iOptInt3));
                return;
            }
            int iOptInt4 = jSONObject4.optInt("m", 0);
            String strOptString4 = jSONObject4.optString("a");
            o.f(strOptString4, "optString(...)");
            Float fE = wk5.g0.e(strOptString4);
            ah0.v.V(new e0(playTogetherVoiceRoomLinkMicView, str, iOptInt3, jSONObject4, iOptInt4, fE != null ? fE.floatValue() : 0.0f));
        }
    }

    public static final void b(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) throws JSONException {
        FinderItem feedObject;
        jp1 liveInfo;
        Context context = playTogetherVoiceRoomLinkMicView.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        if (context == null) {
            context = w1.f97146a.b();
        }
        String strO = playTogetherVoiceRoomLinkMicView.o(context);
        xz3 xz3Var = (xz3) n0.X(playTogetherVoiceRoomLinkMicView.getEnterLiveStep());
        long j16 = 0;
        long j17 = xz3Var != null ? xz3Var.getLong(1) : 0L;
        long jElapsedRealtime = j17 > 0 ? SystemClock.elapsedRealtime() - j17 : 0L;
        playTogetherVoiceRoomLinkMicView.r("externalDataReport player:" + playTogetherVoiceRoomLinkMicView.getPlayer() + ",commentScene:" + strO + ", firstFrameDuration:" + jElapsedRealtime + '!', 2);
        c player = playTogetherVoiceRoomLinkMicView.getPlayer();
        if (player != null) {
            player.e(strO, playTogetherVoiceRoomLinkMicView.f115221w, jElapsedRealtime);
            j4 j4Var = j4.f304079a;
            g0 g0Var = playTogetherVoiceRoomLinkMicView.f115210i;
            if (g0Var != null && (feedObject = g0Var.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
                j16 = liveInfo.getLong(0);
            }
            j4Var.K(strO, j16, playTogetherVoiceRoomLinkMicView.f115221w, jElapsedRealtime, playTogetherVoiceRoomLinkMicView.getEnterLiveStep(), player.i(), (64 & 64) != 0 ? "" : null);
        }
        playTogetherVoiceRoomLinkMicView.getEnterLiveStep().clear();
    }

    private final int getAvatarSize() {
        return ((Number) ((n) this.avatarSize).getValue()).intValue();
    }

    private final LinkedList<xz3> getEnterLiveStep() {
        return (LinkedList) ((n) this.enterLiveStep).getValue();
    }

    public final c getPlayer() {
        return (c) ((n) this.player).getValue();
    }

    private final int getViewSize() {
        return ((Number) ((n) this.viewSize).getValue()).intValue();
    }

    public static final void h(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        FinderItem feedObject;
        playTogetherVoiceRoomLinkMicView.r("notifyLiveFinish", 2);
        g0 g0Var = playTogetherVoiceRoomLinkMicView.f115210i;
        if (g0Var != null && (feedObject = g0Var.getFeedObject()) != null) {
            k4 k4Var = k4.f304092a;
            jp1 liveInfo = feedObject.getFeedObject().getLiveInfo();
            long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
            String username = feedObject.getFeedObject().getUsername();
            if (username == null) {
                username = "";
            }
            k4.D2(k4Var, j16, username, 2, 0, 8, null);
        }
        a aVar = playTogetherVoiceRoomLinkMicView.onLiveFinish;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static final void m(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, String str, int i16) {
        playTogetherVoiceRoomLinkMicView.getClass();
        boolean z16 = !ah0.v.y(i16, 2);
        LinkedHashMap linkedHashMap = playTogetherVoiceRoomLinkMicView.f115208g;
        if (o.b(linkedHashMap.get(str), Boolean.valueOf(z16))) {
            return;
        }
        linkedHashMap.put(str, Boolean.valueOf(z16));
        View view = (View) playTogetherVoiceRoomLinkMicView.f115209h.get(str);
        View viewFindViewById = view != null ? view.findViewById(R.id.rtv) : null;
        if (viewFindViewById == null) {
            return;
        }
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        View view2 = viewFindViewById;
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", t0.NAME, "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", t0.NAME, "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static /* synthetic */ void s(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, String str, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 2;
        }
        playTogetherVoiceRoomLinkMicView.r(str, i16);
    }

    public static final void v(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, int i16, String str) {
        FinderItem feedObject;
        jp1 liveInfo;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar;
        c player = playTogetherVoiceRoomLinkMicView.getPlayer();
        if (player != null) {
            w.s(player, false, false, false, 6, null);
        }
        g0 g0Var = playTogetherVoiceRoomLinkMicView.f115210i;
        rz3 rz3Var = null;
        if (g0Var != null && (feedObject = g0Var.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null && (tz3Var = (tz3) liveInfo.getCustom(23)) != null && (gVar = tz3Var.f411177m) != null) {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar.g());
            rz3Var = uz3Var.f412116f;
        }
        playTogetherVoiceRoomLinkMicView.u(str, i16, rz3Var, "restart", true);
    }

    @Override // dc5.f
    public Object d() {
        return null;
    }

    @Override // dc5.f
    public View e() {
        return null;
    }

    @Override // dc5.f
    public long getBindFeedId() {
        g0 g0Var = this.f115210i;
        if (g0Var != null) {
            return g0Var.getItemId();
        }
        return 0L;
    }

    @Override // dc5.f
    public View getCoverView() {
        return this;
    }

    @Override // dc5.f
    public Object getLivePlayer() {
        return getPlayer();
    }

    public final a getOnLiveFinish() {
        return this.onLiveFinish;
    }

    public final k getOnPlayerStatusChange() {
        return this.onPlayerStatusChange;
    }

    @Override // dc5.f
    public int getPlayStatus() {
        return this.playStatus;
    }

    @Override // dc5.f
    public String getStreamId() {
        return vi0.g0.f381988a.d(getPlayer().f423681m);
    }

    @Override // dc5.f
    public TextureView getTextureView() {
        return null;
    }

    @Override // dc5.f
    /* renamed from: getVideoHeight */
    public int getD() {
        return 0;
    }

    @Override // dc5.f
    /* renamed from: getVideoRatioWH */
    public float getE() {
        return 0.0f;
    }

    @Override // dc5.f
    /* renamed from: getVideoWidth */
    public int getC() {
        return 0;
    }

    @Override // dc5.f
    /* renamed from: i, reason: from getter */
    public boolean getIsPauseToRemovePlayer() {
        return this.isPauseToRemovePlayer;
    }

    @Override // dc5.f
    /* renamed from: isMute */
    public boolean getF114619q() {
        return getPlayer().f423680i;
    }

    @Override // dc5.f
    public boolean isPlaying() {
        return getPlayer().u();
    }

    @Override // dc5.f
    /* renamed from: j */
    public boolean getIsFirstFrameRendered() {
        return false;
    }

    @Override // dc5.f
    public Object k() {
        return null;
    }

    @Override // dc5.f
    public void l(a aVar, a aVar2, p pVar, l lVar) throws JSONException {
        rz3 rz3Var;
        String string;
        rz3 rz3Var2;
        com.tencent.mm.protobuf.g gVar;
        FinderItem feedObject;
        FinderObject feedObject2;
        jp1 liveInfo;
        FinderItem feedObject3;
        jp1 liveInfo2;
        StringBuilder sb6 = new StringBuilder("start player:");
        sb6.append(getPlayer());
        sb6.append(" isPause:");
        sb6.append(this.f115219u);
        sb6.append(" objectId:");
        g0 g0Var = this.f115210i;
        sb6.append(ah0.v.t(g0Var != null ? g0Var.getItemId() : 0L));
        sb6.append(",liveStatus:");
        g0 g0Var2 = this.f115210i;
        sb6.append((g0Var2 == null || (feedObject3 = g0Var2.getFeedObject()) == null || (liveInfo2 = feedObject3.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo2.getInteger(2)));
        r(sb6.toString(), 2);
        if (this.f115219u) {
            getPlayer().B();
        } else {
            this.f115219u = false;
            g0 g0Var3 = this.f115210i;
            if (g0Var3 == null) {
                m2.e("VoiceRoomLinkMicView", "start player return for cardItem is null", null);
                return;
            }
            String string2 = (g0Var3 == null || (feedObject = g0Var3.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? null : liveInfo.getString(3);
            if (string2 == null || string2.length() == 0) {
                m2.e("VoiceRoomLinkMicView", "start player return for url is null", null);
                return;
            }
            g0 g0Var4 = this.f115210i;
            if (g0Var4 != null) {
                jp1 liveInfo3 = g0Var4.getFeedObject().getLiveInfo();
                if (liveInfo3 != null) {
                    tz3 tz3Var = (tz3) liveInfo3.getCustom(23);
                    if (tz3Var == null || (gVar = tz3Var.f411177m) == null) {
                        rz3Var2 = null;
                    } else {
                        uz3 uz3Var = new uz3();
                        uz3Var.parseFrom(gVar.g());
                        rz3Var2 = uz3Var.f412116f;
                    }
                    rz3Var = rz3Var2;
                } else {
                    rz3Var = null;
                }
                getPlayer().C(g2.c(g2.f297647a, "VoiceRoomLinkMicView", true, null, rz3Var, 0, 0, 52, null));
                u(b.f236753a.a(string2, rz3Var), 1, rz3Var, "start", false);
                jp1 liveInfo4 = g0Var4.getFeedObject().getLiveInfo();
                if (liveInfo4 == null || (string = liveInfo4.getString(22)) == null) {
                    string = "";
                }
                boolean z16 = !(string.length() == 0);
                m2.j("VoiceRoomLinkMicView", "PlayTogetherVoiceRoomLinkMicView set isLowDelayMode[" + z16 + "],gameAppId[" + string + ']', null);
                if (z16) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ProviderConstants.API_PATH, "setAudioJitterBufferFactory");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("controllerFactory", 0);
                    jSONObject.put("params", jSONObject2);
                    String string3 = jSONObject.toString();
                    o.f(string3, "toString(...)");
                    c player = getPlayer();
                    if (player != null) {
                        player.callExperimentalAPI(string3);
                    }
                }
            }
        }
        this.f115220v = false;
        w();
    }

    public final void n(s0 holder, g0 item) {
        oh5.f0 f0Var;
        d32 d32Var;
        e32 e32Var;
        LinkedList list;
        LinearLayout linearLayout;
        View viewInflate;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        String headUrl;
        d32 d32Var2;
        e32 e32Var2;
        LinkedList list2;
        tz3 tz3Var;
        String str;
        o.g(holder, "holder");
        o.g(item, "item");
        this.f115210i = item;
        LinkedHashMap linkedHashMap = this.f115207f;
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.f115208g;
        linkedHashMap2.clear();
        LinkedHashMap linkedHashMap3 = this.f115209h;
        linkedHashMap3.clear();
        this.f115212n = this.f115211m;
        k4 k4Var = k4.f304092a;
        String avatarUrl = item.getFeedObject().getAvatarUrl();
        String str2 = "";
        if (avatarUrl == null) {
            avatarUrl = "";
        }
        k4Var.Z(avatarUrl, new b0(this));
        jp1 liveInfo = item.getFeedObject().getLiveInfo();
        if (liveInfo != null && (tz3Var = (tz3) liveInfo.getCustom(23)) != null && (str = tz3Var.f411178n) != null) {
            String strN = item.n();
            linkedHashMap.put(str, new xd2.p(str, strN == null ? "" : strN, item.getFeedObject().getUserName(), item.getFeedObject().getFeedObject().getNickname(), 0, null, null, false, 0, null, null, 0, 0, false, null, false, 0L, null, false, null, null, 1, 0, null, null, 0L, null, 0, 0L, null, null, 2145386432, null));
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.s_s);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.s_t);
        ArrayList arrayList = new ArrayList();
        o.d(linearLayout2);
        int childCount = linearLayout2.getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = linearLayout2.getChildAt(i17);
            o.f(childAt, "getChildAt(...)");
            arrayList.add(childAt);
        }
        o.d(linearLayout3);
        int childCount2 = linearLayout3.getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = linearLayout3.getChildAt(i18);
            o.f(childAt2, "getChildAt(...)");
            arrayList.add(childAt2);
        }
        linearLayout2.removeAllViews();
        linearLayout3.removeAllViews();
        o22 o22Var = item.f381530n;
        a32 a32Var = (a32) o22Var.getCustom(15);
        int i19 = 1;
        if (a32Var != null && (d32Var2 = (d32) a32Var.getCustom(1)) != null && (e32Var2 = (e32) d32Var2.getCustom(1)) != null && (list2 = e32Var2.getList(1)) != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                np3 np3Var = (np3) it.next();
                String string = np3Var.getString(i16);
                linkedHashMap2.put(string == null ? "" : string, Boolean.valueOf(ah0.v.z(np3Var.getLong(i19), 1L)));
                it = it;
                i16 = 0;
                i19 = 1;
            }
        }
        a32 a32Var2 = (a32) o22Var.getCustom(15);
        int i26 = 2;
        if (a32Var2 == null || (d32Var = (d32) a32Var2.getCustom(1)) == null || (e32Var = (e32) d32Var.getCustom(1)) == null || (list = e32Var.getList(0)) == null) {
            f0Var = null;
        } else {
            int size = list.size();
            Collection<ls1> collectionSubList = list;
            if (size > 5) {
                collectionSubList = list.subList(0, 4);
            }
            o.d(collectionSubList);
            for (ls1 ls1Var : collectionSubList) {
                String string2 = ls1Var.getString(i26);
                if (string2 == null) {
                    string2 = "";
                }
                th1 th1Var = (th1) ls1Var.getCustom(0);
                String str3 = (th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null || (headUrl = finderContact3.getHeadUrl()) == null) ? "" : headUrl;
                th1 th1Var2 = (th1) ls1Var.getCustom(0);
                String username = (th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername();
                th1 th1Var3 = (th1) ls1Var.getCustom(0);
                linkedHashMap.put(string2, new xd2.p(string2, str3, username, (th1Var3 == null || (finderContact = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact.getNickname(), ls1Var.getInteger(1), null, null, false, 0, null, null, 0, 0, false, null, false, 0L, null, false, null, null, 1, 0, null, null, 0L, null, 0, 0L, null, null, 2145386432, null));
                i26 = 2;
            }
            int i27 = 3;
            linearLayout3.setVisibility(linkedHashMap.size() > 3 ? 0 : 8);
            int size2 = linkedHashMap.size();
            float f16 = size2 != 1 ? size2 != 2 ? 0.8f : 0.9f : 1.0f;
            int viewSize = (int) (getViewSize() * f16);
            int avatarSize = (int) (getAvatarSize() * f16);
            int i28 = 0;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                ViewGroup viewGroup = i28 < i27 ? linearLayout2 : linearLayout3;
                View view = (View) h0.B(arrayList);
                if (view == null) {
                    linearLayout = linearLayout2;
                    viewInflate = ad.b(getContext()).inflate(R.layout.dsb, (ViewGroup) null);
                    h12.f fVar = h12.f.f257991a;
                    o.d(viewInflate);
                    h12.f.n(fVar, viewInflate, true, false, true, 2, null);
                    View viewFindViewById = viewInflate.findViewById(R.id.rtz);
                    if (viewFindViewById != null) {
                        h12.f.n(fVar, viewFindViewById, true, false, true, 2, null);
                    }
                    View viewFindViewById2 = viewInflate.findViewById(R.id.rtw);
                    if (viewFindViewById2 != null) {
                        h12.f.n(fVar, viewFindViewById2, true, false, true, 2, null);
                    }
                    View viewFindViewById3 = viewInflate.findViewById(R.id.rtx);
                    if (viewFindViewById3 != null) {
                        h12.f.n(fVar, viewFindViewById3, true, false, true, 2, null);
                    }
                } else {
                    linearLayout = linearLayout2;
                    viewInflate = view;
                }
                if (viewInflate.getParent() != null) {
                    ViewParent parent = viewInflate.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(viewInflate);
                    }
                }
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.rtw);
                imageView.getLayoutParams().width = avatarSize;
                imageView.getLayoutParams().height = avatarSize;
                RipperAnimateView ripperAnimateView = (RipperAnimateView) viewInflate.findViewById(R.id.rtz);
                LinearLayout linearLayout4 = linearLayout3;
                if (ripperAnimateView != null) {
                    ripperAnimateView.setInitRadius(avatarSize / 2.0f);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(viewSize, viewSize);
                String str4 = str2;
                layoutParams.setMarginStart(linkedHashMap.size() == 2 ? getContext().getResources().getDimensionPixelOffset(R.dimen.bj) : 0);
                viewGroup.addView(viewInflate, layoutParams);
                imageView.setVisibility(0);
                View viewFindViewById4 = viewInflate.findViewById(R.id.rtx);
                if (viewFindViewById4 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", "bindLinkMicUser", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/PlayTogetherCardConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", "bindLinkMicUser", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/PlayTogetherCardConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById5 = viewInflate.findViewById(R.id.rtz);
                RipperAnimateView ripperAnimateView2 = viewFindViewById5 instanceof RipperAnimateView ? (RipperAnimateView) viewFindViewById5 : null;
                if (ripperAnimateView2 != null) {
                    ripperAnimateView2.e(false);
                    ripperAnimateView2.setAnimateMode(e.f371652d);
                    ripperAnimateView2.b(holder.f20430d);
                }
                p1 p1Var = p1.f319052a;
                fj0.d dVarA = p1Var.a();
                String str5 = ((xd2.p) entry.getValue()).f422720b;
                ArrayList arrayList3 = arrayList;
                int i29 = avatarSize;
                if (str5 == null) {
                    str5 = str4;
                }
                dVarA.c(new oe2.w(str5, null, 2, null), imageView, p1Var.h(o1.f319031m));
                View viewFindViewById6 = viewInflate.findViewById(R.id.rtv);
                if (viewFindViewById6 != null) {
                    int i36 = o.b(linkedHashMap2.get(entry.getKey()), Boolean.TRUE) ? 0 : 8;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(Integer.valueOf(i36));
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", "bindLinkMicUser", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/PlayTogetherCardConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", "bindLinkMicUser", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/PlayTogetherCardConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById7 = viewInflate.findViewById(R.id.rtt);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setBackgroundColor(holder.f20431e.getResources().getColor(R.color.BW_0_Alpha_0_4));
                    k4 k4Var2 = k4.f304092a;
                    String strN2 = item.n();
                    if (strN2 == null) {
                        strN2 = str4;
                    }
                    k4Var2.a0(strN2, new c0(viewFindViewById7));
                }
                linkedHashMap3.put(entry.getKey(), viewInflate);
                i28++;
                arrayList = arrayList3;
                linearLayout3 = linearLayout4;
                avatarSize = i29;
                str2 = str4;
                linearLayout2 = linearLayout;
                i27 = 3;
            }
            StringBuilder sb6 = new StringBuilder("bindLinkMicUser: [");
            ArrayList arrayList5 = new ArrayList(linkedHashMap.size());
            Iterator it5 = linkedHashMap.entrySet().iterator();
            while (it5.hasNext()) {
                arrayList5.add((String) ((Map.Entry) it5.next()).getKey());
            }
            sb6.append(n0.e0(arrayList5, ",", null, null, 0, null, null, 62, null));
            sb6.append(']');
            r(sb6.toString(), 2);
            View viewN = holder.n(R.id.s_r);
            if (viewN != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewN, arrayList6.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", "bindLinkMicUser", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/PlayTogetherCardConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/nearby/ui/special/view/PlayTogetherVoiceRoomLinkMicView", "bindLinkMicUser", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/convertdata/PlayTogetherCardConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            w();
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            r("bindLinkMicUser: error mic_audience_list is null, objectId=".concat(ah0.v.t(item.getItemId())), 2);
        }
    }

    public final String o(Context context) {
        ((m) ((q) bv4.n0.c(q.class))).getClass();
        String strValueOf = ex1.a.f224471n;
        if (context instanceof AppCompatActivity) {
            if (strValueOf == null || strValueOf.length() == 0) {
                AppCompatActivity activity = (AppCompatActivity) context;
                o.g(activity, "activity");
                int a16 = ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).f126830m;
                if (a16 == 0 && (context instanceof MMFinderUI)) {
                    a16 = ((MMFinderUI) context).getA();
                }
                if (a16 != 0) {
                    strValueOf = String.valueOf(a16);
                }
            }
        }
        o.d(strValueOf);
        return strValueOf;
    }

    @Override // dc5.f
    public View p() {
        return this;
    }

    @Override // dc5.f
    public boolean pause() {
        this.f115219u = true;
        r("pause player: " + getPlayer(), 2);
        w.y(getPlayer(), false, 1, null);
        return true;
    }

    public final MMActivity q(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof MMActivity)) {
            ViewParent parent = view.getParent();
            return q(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return (MMActivity) context;
    }

    public final void r(String str, int i16) {
        String nickName;
        FinderItem feedObject;
        jp1 liveInfo;
        FinderItem feedObject2;
        g0 g0Var = this.f115210i;
        if (g0Var == null || (feedObject2 = g0Var.getFeedObject()) == null || (nickName = feedObject2.getNickName()) == null) {
            nickName = "";
        }
        g0 g0Var2 = this.f115210i;
        String strT = ah0.v.t((g0Var2 == null || (feedObject = g0Var2.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0));
        if (i16 == 1) {
            return;
        }
        m2.j("VoiceRoomLinkMicView", nickName + ' ' + strT + ' ' + hashCode() + " == " + str, null);
    }

    @Override // dc5.f
    public void release() {
        r("release", 2);
        getPlayer().x();
    }

    @Override // dc5.f
    public void resume() {
        if (this.f115219u) {
            this.f115219u = false;
            getPlayer().B();
        }
    }

    @Override // dc5.f
    public void setMute(boolean z16) {
        getPlayer().D(z16);
    }

    public final void setOnLiveFinish(a aVar) {
        this.onLiveFinish = aVar;
    }

    public final void setOnPlayerStatusChange(k kVar) {
        this.onPlayerStatusChange = kVar;
    }

    public void setPauseToRemovePlayer(boolean z16) {
        this.isPauseToRemovePlayer = z16;
    }

    public void setPlayStatus(int i16) {
        this.playStatus = i16;
    }

    public void setVolume(int i16) {
        getPlayer().m().setVolume(i16);
    }

    @Override // dc5.f
    public void stop() {
        w.s(getPlayer(), true, false, false, 6, null);
        this.f115220v = true;
        this.f115219u = false;
        ni0.g gVar = this.f115223y;
        if (gVar != null) {
            gVar.c();
        }
        w();
        k kVar = this.onPlayerStatusChange;
        if (kVar != null) {
            ((PlayTogetherActiveMsgLayout) kVar).i();
        }
    }

    public final void t() {
        r("restart", 2);
        c player = getPlayer();
        if (player != null) {
            w.s(player, false, false, false, 6, null);
        }
        this.f115219u = false;
        f.K(this, null, null, null, null, 15, null);
    }

    public final void u(String str, int i16, rz3 rz3Var, String str2, boolean z16) {
        String nickName;
        FinderItem feedObject;
        jp1 liveInfo;
        FinderItem feedObject2;
        String nickName2;
        FinderItem feedObject3;
        jp1 liveInfo2;
        FinderItem feedObject4;
        FinderItem feedObject5;
        jp1 liveInfo3;
        FinderItem feedObject6;
        getEnterLiveStep().clear();
        LinkedList<xz3> enterLiveStep = getEnterLiveStep();
        xz3 xz3Var = new xz3();
        xz3Var.set(0, "ViewFocus");
        xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
        enterLiveStep.add(xz3Var);
        c player = getPlayer();
        String strD = vi0.g0.f381988a.d(str);
        String str3 = strD == null ? "" : strD;
        g0 g0Var = this.f115210i;
        if (g0Var == null || (feedObject6 = g0Var.getFeedObject()) == null || (nickName = feedObject6.getNickName()) == null) {
            nickName = "NULL";
        }
        String str4 = nickName;
        g0 g0Var2 = this.f115210i;
        long j16 = 0;
        long j17 = (g0Var2 == null || (feedObject5 = g0Var2.getFeedObject()) == null || (liveInfo3 = feedObject5.getLiveInfo()) == null) ? 0L : liveInfo3.getLong(0);
        g0 g0Var3 = this.f115210i;
        long itemId = g0Var3 != null ? g0Var3.getItemId() : 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        g0 g0Var4 = this.f115210i;
        player.H(new xh0.g0(str3, str4, j17, itemId, jElapsedRealtime, (g0Var4 == null || (feedObject4 = g0Var4.getFeedObject()) == null) ? null : feedObject4.getLiveInfo()));
        this.f115221w = "NearbyPlayTogether_" + kc.c();
        getPlayer().D(true);
        c player2 = getPlayer();
        b02 b02Var = new b02();
        Context context = getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        if (context == null) {
            context = w1.f97146a.b();
        }
        b02Var.set(0, o(context));
        b02Var.set(1, this.f115221w);
        g0 g0Var5 = this.f115210i;
        b02Var.set(3, Long.valueOf(g0Var5 != null ? g0Var5.getItemId() : 0L));
        g0 g0Var6 = this.f115210i;
        if (g0Var6 != null && (feedObject3 = g0Var6.getFeedObject()) != null && (liveInfo2 = feedObject3.getLiveInfo()) != null) {
            j16 = liveInfo2.getLong(0);
        }
        b02Var.set(4, Long.valueOf(j16));
        b02Var.set(5, 1);
        player2.M(str, i16, rz3Var, b02Var, z16);
        String str5 = str2 + ";url:" + str;
        g0 g0Var7 = this.f115210i;
        if (g0Var7 != null && (feedObject = g0Var7.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
            y4 y4Var = y4.f434721a;
            long j18 = liveInfo.getLong(0);
            g0 g0Var8 = this.f115210i;
            y4Var.g(str5, j18, (g0Var8 == null || (feedObject2 = g0Var8.getFeedObject()) == null || (nickName2 = feedObject2.getNickName()) == null) ? "" : nickName2, 2);
        }
        k kVar = this.onPlayerStatusChange;
        if (kVar != null) {
            PlayTogetherActiveMsgLayout playTogetherActiveMsgLayout = (PlayTogetherActiveMsgLayout) kVar;
            boolean z17 = playTogetherActiveMsgLayout.getVisibility() == 0;
            StringBuilder sb6 = new StringBuilder("focus: isVisible=");
            sb6.append(z17);
            sb6.append(", activeMsgSize=");
            ArrayList arrayList = playTogetherActiveMsgLayout.f115196f;
            sb6.append(arrayList.size());
            sb6.append(", objectId=");
            sb6.append(ah0.v.t(playTogetherActiveMsgLayout.f115195e));
            m2.j("PlayTogetherActiveMsgLayout", sb6.toString(), null);
            if (!z17 || arrayList.size() < 2) {
                playTogetherActiveMsgLayout.i();
                return;
            }
            q2 q2Var = playTogetherActiveMsgLayout.f115194d;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.x0 x0Var = playTogetherActiveMsgLayout.f115197g;
            playTogetherActiveMsgLayout.f115194d = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new t(playTogetherActiveMsgLayout, null), 3, null) : null;
        }
    }

    public final void w() {
        ah0.v.V(new k0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayTogetherVoiceRoomLinkMicView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        androidx.lifecycle.o lifecycle;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.viewSize = h.a(new l0(this));
        this.avatarSize = h.a(new a0(this));
        this.f115207f = new LinkedHashMap();
        this.f115208g = new LinkedHashMap();
        this.f115209h = new LinkedHashMap();
        int color = getContext().getResources().getColor(R.color.Brand_100);
        this.f115211m = color;
        this.f115212n = color;
        Context context2 = getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
            lifecycle.a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView.1
                public AnonymousClass1() {
                }

                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(y owner) {
                    o.g(owner, "owner");
                    int i162 = PlayTogetherVoiceRoomLinkMicView.B;
                    PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = PlayTogetherVoiceRoomLinkMicView.this;
                    k kVar = playTogetherVoiceRoomLinkMicView.onPlayerStatusChange;
                    if (kVar != null) {
                        ((PlayTogetherActiveMsgLayout) kVar).i();
                    }
                    playTogetherVoiceRoomLinkMicView.onPlayerStatusChange = null;
                    playTogetherVoiceRoomLinkMicView.onLiveFinish = null;
                }
            });
        }
        this.f115221w = "";
        this.enterLiveStep = h.a(fi2.g0.f229529d);
        this.player = h.a(new j0(this));
        ad.b(context).inflate(R.layout.dsc, (ViewGroup) this, true);
    }
}
