package com.tencent.mm.plugin.ting.comment.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.y9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import dz0.a7;
import dz0.w6;
import j42.s;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import k00.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m00.k0;
import n74.a;
import n74.b;
import n74.b0;
import n74.c0;
import n74.i;
import n74.j;
import n74.k;
import n74.p;
import n74.q;
import n74.r;
import n74.t;
import n74.u;
import n74.v;
import n74.y;
import nt0.w1;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.f5;
import pp2.i5;
import pp2.ua;
import r75.a0;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\r\u00b8\u0001B#\b\u0016\u0012\n\u0010\u00c0\u0001\u001a\u0005\u0018\u00010\u00bf\u0001\u0012\n\u0010\u00c2\u0001\u001a\u0005\u0018\u00010\u00c1\u0001\u00a2\u0006\u0006\b\u00c3\u0001\u0010\u00c4\u0001J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R#\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bG\u0010\u001d\u001a\u0004\bH\u0010\u001f\"\u0004\bI\u0010!R\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010V\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bS\u0010%\u001a\u0004\bT\u0010'\"\u0004\bU\u0010)R\"\u0010Z\u001a\u00020+8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bW\u0010-\u001a\u0004\bX\u0010/\"\u0004\bY\u00101R$\u0010b\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bc\u0010\u001d\u001a\u0004\bd\u0010\u001f\"\u0004\be\u0010!R\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010q\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR*\u0010|\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010u8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R+\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010u8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b}\u0010w\u001a\u0004\b~\u0010y\"\u0004\b\u007f\u0010{R&\u0010\u0084\u0001\u001a\u00020g8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0081\u0001\u0010i\u001a\u0005\b\u0082\u0001\u0010k\"\u0005\b\u0083\u0001\u0010mR&\u0010\u0088\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0085\u0001\u0010p\u001a\u0005\b\u0086\u0001\u0010r\"\u0005\b\u0087\u0001\u0010tR&\u0010\u008c\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0089\u0001\u0010p\u001a\u0005\b\u008a\u0001\u0010r\"\u0005\b\u008b\u0001\u0010tR/\u0010\u0091\u0001\u001a\u00020g2\u0007\u0010\u008d\u0001\u001a\u00020g8\u0006@FX\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008e\u0001\u0010i\u001a\u0005\b\u008f\u0001\u0010k\"\u0005\b\u0090\u0001\u0010mR&\u0010\u0093\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0092\u0001\u0010p\u001a\u0005\b\u0093\u0001\u0010r\"\u0005\b\u0094\u0001\u0010tR&\u0010\u0098\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0095\u0001\u0010p\u001a\u0005\b\u0096\u0001\u0010r\"\u0005\b\u0097\u0001\u0010tR)\u0010\u009e\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u0095\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001e\u0010\u00a1\u0001\u001a\u00020g8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u0018\u001a\u0005\b\u00a0\u0001\u0010kR.\u0010\u00a4\u0001\u001a\u00020g2\u0007\u0010\u008d\u0001\u001a\u00020g8\u0006@FX\u0086\u000e\u00a2\u0006\u0014\n\u0004\bi\u0010i\u001a\u0005\b\u00a2\u0001\u0010k\"\u0005\b\u00a3\u0001\u0010mR*\u0010\u00ac\u0001\u001a\u00030\u00a5\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a6\u0001\u0010\u00a7\u0001\u001a\u0006\b\u00a8\u0001\u0010\u00a9\u0001\"\u0006\b\u00aa\u0001\u0010\u00ab\u0001R*\u0010\u00b0\u0001\u001a\u00030\u00a5\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u00a7\u0001\u001a\u0006\b\u00ae\u0001\u0010\u00a9\u0001\"\u0006\b\u00af\u0001\u0010\u00ab\u0001R+\u0010\u00b7\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b1\u0001\u0010\u00b2\u0001\u001a\u0006\b\u00b3\u0001\u0010\u00b4\u0001\"\u0006\b\u00b5\u0001\u0010\u00b6\u0001R,\u0010\u00b9\u0001\u001a\u0005\u0018\u00010\u00b8\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b9\u0001\u0010\u00ba\u0001\u001a\u0006\b\u00bb\u0001\u0010\u00bc\u0001\"\u0006\b\u00bd\u0001\u0010\u00be\u0001\u00a8\u0006\u00c5\u0001"}, d2 = {"Lcom/tencent/mm/plugin/ting/comment/view/TingCommentFooter;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/tools/w3;", "", "", "getFooterHideTranslationY", "", "isShowSmiley", "Loh5/f0;", "setSmileyIcon", "getInitTranslationY", "Landroid/widget/ImageView;", "getAvatarView", "Ln74/a;", "d", "Ln74/a;", "getCommentFooterStateListener", "()Ln74/a;", "setCommentFooterStateListener", "(Ln74/a;)V", "commentFooterStateListener", "Lm00/k0;", "kotlin.jvm.PlatformType", "e", "Loh5/g;", "getFinderConfigService", "()Lm00/k0;", "finderConfigService", "f", "Landroid/widget/ImageView;", "getSwitchSceneAvatar", "()Landroid/widget/ImageView;", "setSwitchSceneAvatar", "(Landroid/widget/ImageView;)V", "switchSceneAvatar", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "getSwitchSceneName", "()Landroid/widget/TextView;", "setSwitchSceneName", "(Landroid/widget/TextView;)V", "switchSceneName", "Landroid/view/View;", "h", "Landroid/view/View;", "getSwitchSceneTip", "()Landroid/view/View;", "setSwitchSceneTip", "(Landroid/view/View;)V", "switchSceneTip", "i", "getSwitchSceneTipTv", "setSwitchSceneTipTv", "switchSceneTipTv", "Lcom/tencent/mm/api/SmileyPanel;", "m", "Lcom/tencent/mm/api/SmileyPanel;", "getSmileyPanel", "()Lcom/tencent/mm/api/SmileyPanel;", "setSmileyPanel", "(Lcom/tencent/mm/api/SmileyPanel;)V", "smileyPanel", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "n", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getSmileyBtn", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "setSmileyBtn", "(Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "smileyBtn", "o", "getMentionBtn", "setMentionBtn", "mentionBtn", "Lcom/tencent/mm/ui/widget/MMEditText;", "p", "Lcom/tencent/mm/ui/widget/MMEditText;", "getEditText", "()Lcom/tencent/mm/ui/widget/MMEditText;", "setEditText", "(Lcom/tencent/mm/ui/widget/MMEditText;)V", "editText", "q", "getReplyBtn", "setReplyBtn", "replyBtn", "r", "getCommentEditTextLayout", "setCommentEditTextLayout", "commentEditTextLayout", "Landroid/view/ViewGroup;", "s", "Landroid/view/ViewGroup;", "getCommentEditTextContainer", "()Landroid/view/ViewGroup;", "setCommentEditTextContainer", "(Landroid/view/ViewGroup;)V", "commentEditTextContainer", "t", "getTargetAvatar", "setTargetAvatar", "targetAvatar", "", "u", "I", "getCommentTextLimit", "()I", "setCommentTextLimit", "(I)V", "commentTextLimit", "x", "Z", "isFrozen", "()Z", "setFrozen", "(Z)V", "Lkotlin/Function0;", "y", "Ldi5/a;", "getBackClickListener", "()Ldi5/a;", "setBackClickListener", "(Ldi5/a;)V", "backClickListener", "z", "getSwitchSceneListener", "setSwitchSceneListener", "switchSceneListener", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getReplyBtnWidth", "setReplyBtnWidth", "replyBtnWidth", "B", "getSendBtnEnabled", "setSendBtnEnabled", "sendBtnEnabled", "C", "getAutoHideWithKeyboard", "setAutoHideWithKeyboard", "autoHideWithKeyboard", "value", "D", "getScene", "setScene", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, ExifInterface.LONGITUDE_EAST, "isSelfProfile", "setSelfProfile", "F", "getBanSwitchScene", "setBanSwitchScene", "banSwitchScene", "G", "getHideExtraTranslationY", "()F", "setHideExtraTranslationY", "(F)V", "hideExtraTranslationY", "H", "getEditLayoutMinHeight", "editLayoutMinHeight", "getFooterMode", "setFooterMode", "footerMode", "", "J", "Ljava/lang/String;", "getLastFromName", "()Ljava/lang/String;", "setLastFromName", "(Ljava/lang/String;)V", "lastFromName", "K", "getLastActionStr", "setLastActionStr", "lastActionStr", "L", "Ljava/lang/Object;", "getLastTag", "()Ljava/lang/Object;", "setLastTag", "(Ljava/lang/Object;)V", "lastTag", "Ln74/b;", "modeChangeCallback", "Ln74/b;", "getModeChangeCallback", "()Ln74/b;", "setModeChangeCallback", "(Ln74/b;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class TingCommentFooter extends LinearLayout implements w3, a0 {

    /* renamed from: A */
    public int replyBtnWidth;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean sendBtnEnabled;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean autoHideWithKeyboard;

    /* renamed from: D, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: E */
    public boolean isSelfProfile;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean banSwitchScene;

    /* renamed from: G, reason: from kotlin metadata */
    public float hideExtraTranslationY;

    /* renamed from: H, reason: from kotlin metadata */
    public final g editLayoutMinHeight;

    /* renamed from: I, reason: from kotlin metadata */
    public int footerMode;

    /* renamed from: J, reason: from kotlin metadata */
    public String lastFromName;

    /* renamed from: K, reason: from kotlin metadata */
    public String lastActionStr;

    /* renamed from: L, reason: from kotlin metadata */
    public Object lastTag;

    /* renamed from: d, reason: from kotlin metadata */
    public a commentFooterStateListener;

    /* renamed from: e, reason: from kotlin metadata */
    public final g finderConfigService;

    /* renamed from: f, reason: from kotlin metadata */
    public ImageView switchSceneAvatar;

    /* renamed from: g, reason: from kotlin metadata */
    public TextView switchSceneName;

    /* renamed from: h, reason: from kotlin metadata */
    public View switchSceneTip;

    /* renamed from: i, reason: from kotlin metadata */
    public TextView switchSceneTipTv;

    /* renamed from: m, reason: from kotlin metadata */
    public SmileyPanel smileyPanel;

    /* renamed from: n, reason: from kotlin metadata */
    public WeImageView smileyBtn;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView mentionBtn;

    /* renamed from: p, reason: from kotlin metadata */
    public MMEditText editText;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView replyBtn;

    /* renamed from: r, reason: from kotlin metadata */
    public View commentEditTextLayout;

    /* renamed from: s, reason: from kotlin metadata */
    public ViewGroup commentEditTextContainer;

    /* renamed from: t, reason: from kotlin metadata */
    public ImageView targetAvatar;

    /* renamed from: u, reason: from kotlin metadata */
    public int commentTextLimit;

    /* renamed from: v */
    public float f164686v;

    /* renamed from: w */
    public boolean f164687w;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isFrozen;

    /* renamed from: y, reason: from kotlin metadata */
    public di5.a backClickListener;

    /* renamed from: z, reason: from kotlin metadata */
    public di5.a switchSceneListener;

    static {
        y2 y2Var = y2.USERINFO_REPORT_LAST_TIME_REPORT_DYNACFG_VER_LONG;
    }

    public TingCommentFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.finderConfigService = h.a(n74.h.f309305d);
        this.f164686v = d2.a(getContext());
        this.replyBtnWidth = lk.e(getContext(), R.dimen.dj);
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        new ArrayList();
        this.editLayoutMinHeight = h.a(new n74.g(this));
        this.lastFromName = "";
        this.lastActionStr = "";
    }

    public static final void b(TingCommentFooter tingCommentFooter, View view, int i16, l lVar) {
        tingCommentFooter.getClass();
        ImageView imageView = (ImageView) view.findViewById(R.id.h5n);
        TextView textView = (TextView) view.findViewById(R.id.obc);
        TextView textView2 = (TextView) view.findViewById(R.id.cu2);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.m3v);
        if (tingCommentFooter.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String == i16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        x xVar = (x) n0.c(x.class);
        Context context = tingCommentFooter.getContext();
        ((w6) ((f5) n0.c(f5.class))).getClass();
        String strC = s.c(a3.f181960a, i16);
        ((e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC));
        String strSa = ((f) ((l00.e) n0.c(l00.e.class))).sa(tingCommentFooter.getContext());
        if (i16 == 1) {
            ua uaVarI = tingCommentFooter.i(strSa);
            String avatarUrl = uaVarI != null ? ((s1) uaVarI).getAvatarUrl() : null;
            if (avatarUrl == null) {
                avatarUrl = "";
            }
            ((f5) n0.c(f5.class)).getClass();
            o.d(imageView);
            f40 f40Var = f40.W;
            p1 p1Var = p1.f319052a;
            p1Var.a().c(new w(avatarUrl, f40Var), imageView, p1Var.h(o1.f319029h));
            textView.setText(R.string.jym);
        } else {
            x05.a.a(imageView, w1.s());
            textView.setText(R.string.jyn);
        }
        view.setOnClickListener(new i(lVar, i16));
    }

    public static final void c(TingCommentFooter tingCommentFooter) {
        di5.a aVar = tingCommentFooter.switchSceneListener;
        if (aVar != null) {
            aVar.invoke();
        }
        f5 f5Var = (f5) n0.c(f5.class);
        int i16 = tingCommentFooter.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
        ((w6) f5Var).getClass();
        tingCommentFooter.setScene(i16 == 2 ? 1 : 2);
        tingCommentFooter.l(true);
    }

    public static final void d(TingCommentFooter tingCommentFooter, boolean z16) {
        boolean z17 = tingCommentFooter.isFrozen;
        if (z17) {
            return;
        }
        if (z16) {
            boolean z18 = tingCommentFooter.footerMode != 2;
            if (!z17) {
                tingCommentFooter.getSmileyPanel().setVisibility(0);
                tingCommentFooter.setSmileyIcon(false);
                tingCommentFooter.getSmileyBtn().setTag(Boolean.TRUE);
                if (z18) {
                    y yVar = new y(tingCommentFooter);
                    if (tingCommentFooter.getSmileyPanel().getHeight() <= 0.0f) {
                        tingCommentFooter.getSmileyPanel().addOnLayoutChangeListener(new v(tingCommentFooter, yVar));
                    } else {
                        yVar.invoke();
                    }
                } else {
                    tingCommentFooter.getSmileyPanel().setAlpha(0.0f);
                    tingCommentFooter.getSmileyPanel().animate().alpha(1.0f).setDuration(220L).setListener(new n74.w(tingCommentFooter)).start();
                }
            }
            tingCommentFooter.setFooterMode(1);
            Context context = tingCommentFooter.getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            y9.M((Activity) context);
        } else {
            tingCommentFooter.setFooterMode(2);
            tingCommentFooter.k(false);
            tingCommentFooter.getEditText().setShowSoftInputOnFocus(true);
            tingCommentFooter.getEditText().requestFocus();
            Context context2 = tingCommentFooter.getContext();
            o.e(context2, "null cannot be cast to non-null type android.app.Activity");
            y9.M0((Activity) context2);
        }
        tingCommentFooter.setSmileyIcon(z16);
    }

    public final k0 getFinderConfigService() {
        return (k0) ((n) this.finderConfigService).getValue();
    }

    private final float getFooterHideTranslationY() {
        return getF164686v() + this.hideExtraTranslationY + (this.autoHideWithKeyboard ? getEditLayoutMinHeight() : 0);
    }

    public final void setSmileyIcon(boolean z16) {
        if (z16) {
            getSmileyBtn().s(R.raw.icons_outlined_keyboard, R.color.FG_0);
            getSmileyBtn().setContentDescription(getSmileyBtn().getContext().getString(R.string.axm));
        } else {
            getSmileyBtn().s(R.raw.icons_outlined_emoji, R.color.FG_0);
            getSmileyBtn().setContentDescription(getSmileyBtn().getContext().getString(R.string.axk));
        }
    }

    public final boolean f() {
        ((a7) getFinderConfigService()).getClass();
        return ((Number) a20.f118939a.j().p()).intValue() == 1 && !this.isSelfProfile && ((w6) ((f5) n0.c(f5.class))).Ie() && !this.banSwitchScene;
    }

    public final void g(String str, String str2, Object obj, boolean z16) {
        this.lastFromName = str == null ? "" : str;
        this.lastActionStr = str2;
        this.lastTag = obj;
        String str3 = str + str2;
        MMEditText editText = getEditText();
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        ((e) xVar).getClass();
        editText.setHint(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3));
        getEditText().setTag(obj);
        ViewGroup viewGroup = this.commentEditTextContainer;
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e5s, getEditText().getHint());
        }
        if (getEditText().hasFocus() || !z16) {
            return;
        }
        getEditText().requestFocus();
    }

    public final boolean getAutoHideWithKeyboard() {
        return this.autoHideWithKeyboard;
    }

    public final ImageView getAvatarView() {
        return getTargetAvatar();
    }

    public final di5.a getBackClickListener() {
        return this.backClickListener;
    }

    public final boolean getBanSwitchScene() {
        return this.banSwitchScene;
    }

    public final ViewGroup getCommentEditTextContainer() {
        return this.commentEditTextContainer;
    }

    public final View getCommentEditTextLayout() {
        View view = this.commentEditTextLayout;
        if (view != null) {
            return view;
        }
        o.o("commentEditTextLayout");
        throw null;
    }

    public final a getCommentFooterStateListener() {
        return this.commentFooterStateListener;
    }

    public final int getCommentTextLimit() {
        return this.commentTextLimit;
    }

    public final int getEditLayoutMinHeight() {
        return ((Number) ((n) this.editLayoutMinHeight).getValue()).intValue();
    }

    public final MMEditText getEditText() {
        MMEditText mMEditText = this.editText;
        if (mMEditText != null) {
            return mMEditText;
        }
        o.o("editText");
        throw null;
    }

    public final int getFooterMode() {
        return this.footerMode;
    }

    public final float getHideExtraTranslationY() {
        return this.hideExtraTranslationY;
    }

    /* renamed from: getInitTranslationY, reason: from getter */
    public final float getF164686v() {
        return this.f164686v;
    }

    public final String getLastActionStr() {
        return this.lastActionStr;
    }

    public final String getLastFromName() {
        return this.lastFromName;
    }

    public final Object getLastTag() {
        return this.lastTag;
    }

    public final ImageView getMentionBtn() {
        ImageView imageView = this.mentionBtn;
        if (imageView != null) {
            return imageView;
        }
        o.o("mentionBtn");
        throw null;
    }

    public final b getModeChangeCallback() {
        return null;
    }

    public final TextView getReplyBtn() {
        TextView textView = this.replyBtn;
        if (textView != null) {
            return textView;
        }
        o.o("replyBtn");
        throw null;
    }

    public final int getReplyBtnWidth() {
        return this.replyBtnWidth;
    }

    /* renamed from: getScene, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
    }

    public final boolean getSendBtnEnabled() {
        return this.sendBtnEnabled;
    }

    public final WeImageView getSmileyBtn() {
        WeImageView weImageView = this.smileyBtn;
        if (weImageView != null) {
            return weImageView;
        }
        o.o("smileyBtn");
        throw null;
    }

    public final SmileyPanel getSmileyPanel() {
        SmileyPanel smileyPanel = this.smileyPanel;
        if (smileyPanel != null) {
            return smileyPanel;
        }
        o.o("smileyPanel");
        throw null;
    }

    public final ImageView getSwitchSceneAvatar() {
        ImageView imageView = this.switchSceneAvatar;
        if (imageView != null) {
            return imageView;
        }
        o.o("switchSceneAvatar");
        throw null;
    }

    public final di5.a getSwitchSceneListener() {
        return this.switchSceneListener;
    }

    public final TextView getSwitchSceneName() {
        TextView textView = this.switchSceneName;
        if (textView != null) {
            return textView;
        }
        o.o("switchSceneName");
        throw null;
    }

    public final View getSwitchSceneTip() {
        View view = this.switchSceneTip;
        if (view != null) {
            return view;
        }
        o.o("switchSceneTip");
        throw null;
    }

    public final TextView getSwitchSceneTipTv() {
        TextView textView = this.switchSceneTipTv;
        if (textView != null) {
            return textView;
        }
        o.o("switchSceneTipTv");
        throw null;
    }

    public final ImageView getTargetAvatar() {
        ImageView imageView = this.targetAvatar;
        if (imageView != null) {
            return imageView;
        }
        o.o("targetAvatar");
        throw null;
    }

    public final void h(String fromName, String toName, Object obj) {
        o.g(fromName, "fromName");
        o.g(toName, "toName");
        g(this.lastFromName, " " + getResources().getString(R.string.jyp), obj, true);
    }

    public final ua i(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return ((t1) ((i5) n0.c(i5.class))).Ka(str);
    }

    public final boolean j() {
        ((a7) getFinderConfigService()).getClass();
        return ((Number) ((o32.g) ((n) a20.f118947a7).getValue()).p()).intValue() == 1;
    }

    public final void k(boolean z16) {
        if (this.isFrozen) {
            return;
        }
        setSmileyIcon(false);
        getSmileyBtn().setTag(Boolean.FALSE);
        if (z16) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).translationY(getFooterHideTranslationY()).setListener(new r(this, z16)).start();
        } else {
            getSmileyPanel().animate().alpha(0.0f).setDuration(220L).setListener(new n74.s(this)).start();
        }
    }

    public final void l(boolean z16) {
        String strA;
        m2.j("MicroMsg.Ting.TingCommentFooter", "refreshCommentScene scene: " + this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String + ", banSwitch: " + this.banSwitchScene, null);
        if (this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String == 2) {
            if (j()) {
                getMentionBtn().setVisibility(0);
            }
            x05.a.a(getSwitchSceneAvatar(), w1.s());
            getSwitchSceneTipTv().setText(R.string.jyl);
        } else {
            getMentionBtn().setVisibility(8);
            ua uaVarI = i(((f) ((l00.e) n0.c(l00.e.class))).sa(getContext()));
            String avatarUrl = uaVarI != null ? ((s1) uaVarI).getAvatarUrl() : null;
            if (avatarUrl == null) {
                avatarUrl = "";
            }
            ((f5) n0.c(f5.class)).getClass();
            ImageView view = getSwitchSceneAvatar();
            f40 f40Var = f40.W;
            o.g(view, "view");
            p1 p1Var = p1.f319052a;
            p1Var.a().c(new w(avatarUrl, f40Var), view, p1Var.h(o1.f319029h));
            getSwitchSceneTipTv().setText(R.string.jyl);
        }
        int i16 = this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
        ((w6) ((f5) n0.c(f5.class))).getClass();
        String strC = s.c(a3.f181960a, i16);
        TextView switchSceneName = getSwitchSceneName();
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        ((e) xVar).getClass();
        switchSceneName.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        ((a7) getFinderConfigService()).getClass();
        a20 a20Var = a20.f118939a;
        int iB = is4.a.b(context2, (a20Var.R0() * 15) + 1);
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        ((a7) getFinderConfigService()).getClass();
        int iB2 = is4.a.b(context3, ((a20Var.R0() + 1) * 15) + 1);
        TextPaint paint = getEditText().getPaint();
        o.f(paint, "getPaint(...)");
        if (x8.K0(strC)) {
            strA = strC;
        } else {
            try {
                strA = m74.a.f303024a.a(paint, strC, iB, iB2);
            } catch (Throwable th6) {
                m2.n("MicroMsg.Ting.TingCommentUtils", th6, "ellipseText: ".concat(strC), new Object[0]);
            }
        }
        g(strA, this.lastActionStr, this.lastTag, z16);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.c80);
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e7g, strC);
        }
        if (((a7) getFinderConfigService()).ya() > 0 || getSwitchSceneTip().getVisibility() != 0) {
            return;
        }
        View switchSceneTip = getSwitchSceneTip();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshCommentScene", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshCommentScene", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void m(boolean z16) {
        View switchSceneTip = getSwitchSceneTip();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l(z16);
        View viewFindViewById = findViewById(R.id.c80);
        if (f()) {
            View viewFindViewById2 = viewFindViewById.findViewById(R.id.c7y);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new b0(this));
        } else {
            viewFindViewById.setOnClickListener(c0.f309300d);
            View viewFindViewById3 = viewFindViewById.findViewById(R.id.c7y);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((a7) getFinderConfigService()).ya() > 0) {
            View switchSceneTip2 = getSwitchSceneTip();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(switchSceneTip2, arrayList4.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(switchSceneTip2, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        getTargetAvatar().setVisibility(8);
        MMEditText editText = getEditText();
        editText.setPadding((int) editText.getContext().getResources().getDimension(R.dimen.dv), 0, (int) editText.getContext().getResources().getDimension(R.dimen.dv), 0);
    }

    public final void n(boolean z16) {
        if (this.isFrozen) {
            return;
        }
        if (this.f164687w && z16) {
            return;
        }
        if (z16) {
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            y9.M0((Activity) context);
        } else {
            Context context2 = getContext();
            o.e(context2, "null cannot be cast to non-null type android.app.Activity");
            y9.M((Activity) context2);
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        a aVar;
        boolean z17 = i16 > 0;
        if (this.isFrozen) {
            return;
        }
        if (i16 > 0 && i16 != ((int) this.f164686v)) {
            d2.k(getContext(), i16);
            this.f164686v = i16;
            getSmileyPanel().setLayoutParams(new LinearLayout.LayoutParams(-1, (int) this.f164686v));
        }
        if (this.f164687w != z17) {
            this.f164687w = z17;
            if (z17) {
                animate().setInterpolator(new DecelerateInterpolator()).setDuration(150L).translationY(0.0f).setListener(new t(this, i16)).start();
            } else {
                int i17 = this.footerMode;
                if (i17 == 2 || i17 == 0) {
                    animate().setDuration(180L).setInterpolator(new DecelerateInterpolator()).translationY(getFooterHideTranslationY()).setListener(new u(this)).start();
                } else if (i17 == 1 && (aVar = this.commentFooterStateListener) != null) {
                    aVar.f();
                }
            }
        }
        if (((a7) getFinderConfigService()).ya() <= 0 || !f()) {
            View switchSceneTip = getSwitchSceneTip();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View switchSceneTip2 = getSwitchSceneTip();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(switchSceneTip2, arrayList2.toArray(), "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        switchSceneTip2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(switchSceneTip2, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.c7x);
        o.f(viewFindViewById, "findViewById(...)");
        setSwitchSceneAvatar((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.c7z);
        o.f(viewFindViewById2, "findViewById(...)");
        setSwitchSceneName((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.c81);
        o.f(viewFindViewById3, "findViewById(...)");
        setSwitchSceneTip(viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.c82);
        o.f(viewFindViewById4, "findViewById(...)");
        setSwitchSceneTipTv((TextView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.n0r);
        o.f(viewFindViewById5, "findViewById(...)");
        setSmileyBtn((WeImageView) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.jg8);
        o.f(viewFindViewById6, "findViewById(...)");
        setMentionBtn((ImageView) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.c6v);
        o.f(viewFindViewById7, "findViewById(...)");
        setEditText((MMEditText) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.c83);
        o.f(viewFindViewById8, "findViewById(...)");
        setTargetAvatar((ImageView) viewFindViewById8);
        View viewFindViewById9 = findViewById(R.id.lz3);
        o.f(viewFindViewById9, "findViewById(...)");
        setReplyBtn((TextView) viewFindViewById9);
        View viewFindViewById10 = findViewById(R.id.c6x);
        o.f(viewFindViewById10, "findViewById(...)");
        setCommentEditTextLayout(viewFindViewById10);
        this.commentEditTextContainer = (ViewGroup) findViewById(R.id.c6w);
        if (oj.C()) {
            getSwitchSceneTip().setBackgroundResource(R.drawable.ad2);
        } else {
            getSwitchSceneTip().setBackgroundResource(R.drawable.ad1);
        }
        getSmileyBtn().setTag(Boolean.FALSE);
        setSmileyPanel(vj.y9.c(getContext(), false));
        getSmileyPanel().setEntranceScene(0);
        getSmileyPanel().setSearchSource(4);
        getSmileyPanel().setBackgroundResource(R.drawable.c3w);
        getSmileyPanel().c();
        getSmileyPanel().d(true);
        getSmileyPanel().e(false, false);
        getSmileyPanel().setVisibility(4);
        getSmileyPanel().i();
        getSmileyPanel().setOnTextOperationListener(new j(this));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundColor(linearLayout.getContext().getResources().getColor(R.color.b));
        linearLayout.addView(getSmileyPanel(), new LinearLayout.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) this.f164686v);
        linearLayout.setLayoutParams(layoutParams);
        addView(linearLayout, layoutParams);
        getSmileyBtn().setOnClickListener(new k(this));
        getMentionBtn().setOnClickListener(n74.l.f309310d);
        ((a7) getFinderConfigService()).getClass();
        this.commentTextLimit = ((Number) a20.f118939a.o().p()).intValue() * 2;
        getReplyBtn().setVisibility(8);
        getEditText().setOnLongClickListener(new n74.n(this));
        getEditText().addTextChangedListener(new p(this));
        getEditText().setOnKeyListener(new q(this));
        a45.f fVarB = a45.f.b(getEditText());
        int i16 = this.commentTextLimit;
        fVarB.f1004f = 0;
        fVarB.f1003e = i16;
        fVarB.d(null);
        m(false);
    }

    public final void setAutoHideWithKeyboard(boolean z16) {
        this.autoHideWithKeyboard = z16;
    }

    public final void setBackClickListener(di5.a aVar) {
        this.backClickListener = aVar;
    }

    public final void setBanSwitchScene(boolean z16) {
        this.banSwitchScene = z16;
    }

    public final void setCommentEditTextContainer(ViewGroup viewGroup) {
        this.commentEditTextContainer = viewGroup;
    }

    public final void setCommentEditTextLayout(View view) {
        o.g(view, "<set-?>");
        this.commentEditTextLayout = view;
    }

    public final void setCommentFooterStateListener(a aVar) {
        this.commentFooterStateListener = aVar;
    }

    public final void setCommentTextLimit(int i16) {
        this.commentTextLimit = i16;
    }

    public final void setEditText(MMEditText mMEditText) {
        o.g(mMEditText, "<set-?>");
        this.editText = mMEditText;
    }

    public final void setFooterMode(int i16) {
        this.footerMode = i16;
    }

    public final void setFrozen(boolean z16) {
        this.isFrozen = z16;
    }

    public final void setHideExtraTranslationY(float f16) {
        this.hideExtraTranslationY = f16;
    }

    public final void setLastActionStr(String str) {
        o.g(str, "<set-?>");
        this.lastActionStr = str;
    }

    public final void setLastFromName(String str) {
        o.g(str, "<set-?>");
        this.lastFromName = str;
    }

    public final void setLastTag(Object obj) {
        this.lastTag = obj;
    }

    public final void setMentionBtn(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.mentionBtn = imageView;
    }

    public final void setModeChangeCallback(b bVar) {
    }

    public final void setReplyBtn(TextView textView) {
        o.g(textView, "<set-?>");
        this.replyBtn = textView;
    }

    public final void setReplyBtnWidth(int i16) {
        this.replyBtnWidth = i16;
    }

    public final void setScene(int i16) {
        String str = z.f182616a;
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = i16;
    }

    public final void setSelfProfile(boolean z16) {
        this.isSelfProfile = z16;
    }

    public final void setSendBtnEnabled(boolean z16) {
        this.sendBtnEnabled = z16;
    }

    public final void setSmileyBtn(WeImageView weImageView) {
        o.g(weImageView, "<set-?>");
        this.smileyBtn = weImageView;
    }

    public final void setSmileyPanel(SmileyPanel smileyPanel) {
        o.g(smileyPanel, "<set-?>");
        this.smileyPanel = smileyPanel;
    }

    public final void setSwitchSceneAvatar(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.switchSceneAvatar = imageView;
    }

    public final void setSwitchSceneListener(di5.a aVar) {
        this.switchSceneListener = aVar;
    }

    public final void setSwitchSceneName(TextView textView) {
        o.g(textView, "<set-?>");
        this.switchSceneName = textView;
    }

    public final void setSwitchSceneTip(View view) {
        o.g(view, "<set-?>");
        this.switchSceneTip = view;
    }

    public final void setSwitchSceneTipTv(TextView textView) {
        o.g(textView, "<set-?>");
        this.switchSceneTipTv = textView;
    }

    public final void setTargetAvatar(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.targetAvatar = imageView;
    }
}
