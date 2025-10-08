package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.text.Editable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import nt0.kc;
import org.chromium.base.BaseSwitches;
import org.json.JSONArray;
import org.json.JSONObject;
import pp2.f5;
import tw4.u7;
import vj.y9;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001yB#\b\u0016\u0012\n\u0010\u00b5\u0001\u001a\u0005\u0018\u00010\u00b4\u0001\u0012\n\u0010\u00b7\u0001\u001a\u0005\u0018\u00010\u00b6\u0001\u00a2\u0006\u0006\b\u00b8\u0001\u0010\u00b9\u0001J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\t\u001a\u00020\bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u00148\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020\b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b8\u0010\u000e\u001a\u0004\b9\u0010\u0010\"\u0004\b:\u0010\u0012R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010N\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010U\u001a\u00020\u001c8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bR\u0010\u001e\u001a\u0004\bS\u0010 \"\u0004\bT\u0010\"R\"\u0010Y\u001a\u00020\u001c8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bV\u0010\u001e\u001a\u0004\bW\u0010 \"\u0004\bX\u0010\"R$\u0010]\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bZ\u0010\u0016\u001a\u0004\b[\u0010\u0018\"\u0004\b\\\u0010\u001aR$\u0010e\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010i\u001a\u00020\b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bf\u0010\u000e\u001a\u0004\bg\u0010\u0010\"\u0004\bh\u0010\u0012R\"\u0010q\u001a\u00020j8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010u\u001a\u00020j8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\br\u0010l\u001a\u0004\bs\u0010n\"\u0004\bt\u0010pR\"\u0010w\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bv\u0010M\u001a\u0004\bw\u0010O\"\u0004\bx\u0010QR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR2\u0010\u0088\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R2\u0010\u008c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u0083\u0001\u001a\u0006\b\u008a\u0001\u0010\u0085\u0001\"\u0006\b\u008b\u0001\u0010\u0087\u0001R&\u0010\u0090\u0001\u001a\u00020j8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008d\u0001\u0010l\u001a\u0005\b\u008e\u0001\u0010n\"\u0005\b\u008f\u0001\u0010pR&\u0010\u0094\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0091\u0001\u0010M\u001a\u0005\b\u0092\u0001\u0010O\"\u0005\b\u0093\u0001\u0010QR/\u0010\u0099\u0001\u001a\u00020j2\u0007\u0010\u0095\u0001\u001a\u00020j8\u0006@FX\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0096\u0001\u0010l\u001a\u0005\b\u0097\u0001\u0010n\"\u0005\b\u0098\u0001\u0010pR&\u0010\u009b\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009a\u0001\u0010M\u001a\u0005\b\u009b\u0001\u0010O\"\u0005\b\u009c\u0001\u0010QR&\u0010\u00a0\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009d\u0001\u0010M\u001a\u0005\b\u009e\u0001\u0010O\"\u0005\b\u009f\u0001\u0010QR/\u0010\u00a4\u0001\u001a\u00020j2\u0007\u0010\u0095\u0001\u001a\u00020j8\u0006@FX\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a1\u0001\u0010l\u001a\u0005\b\u00a2\u0001\u0010n\"\u0005\b\u00a3\u0001\u0010pR&\u0010\u00a8\u0001\u001a\u00020D8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a5\u0001\u0010F\u001a\u0005\b\u00a6\u0001\u0010H\"\u0005\b\u00a7\u0001\u0010JR&\u0010\u00ac\u0001\u001a\u00020D8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a9\u0001\u0010F\u001a\u0005\b\u00aa\u0001\u0010H\"\u0005\b\u00ab\u0001\u0010JR+\u0010\u00b3\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00af\u0001\u0010\u00b0\u0001\"\u0006\b\u00b1\u0001\u0010\u00b2\u0001\u00a8\u0006\u00ba\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/tools/w3;", "", "", "isShowSmiley", "Loh5/f0;", "setSmileyIcon", "Landroid/widget/ImageView;", "getAvatarView", "", "Ldm2/a;", "getMentionListWhenReply", "d", "Landroid/widget/ImageView;", "getSwitchSceneAvatar", "()Landroid/widget/ImageView;", "setSwitchSceneAvatar", "(Landroid/widget/ImageView;)V", "switchSceneAvatar", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getSwitchSceneName", "()Landroid/widget/TextView;", "setSwitchSceneName", "(Landroid/widget/TextView;)V", "switchSceneName", "Landroid/view/View;", "f", "Landroid/view/View;", "getSwitchSceneTip", "()Landroid/view/View;", "setSwitchSceneTip", "(Landroid/view/View;)V", "switchSceneTip", "g", "getSwitchSceneTipTv", "setSwitchSceneTipTv", "switchSceneTipTv", "Lcom/tencent/mm/api/SmileyPanel;", "h", "Lcom/tencent/mm/api/SmileyPanel;", "getSmileyPanel", "()Lcom/tencent/mm/api/SmileyPanel;", "setSmileyPanel", "(Lcom/tencent/mm/api/SmileyPanel;)V", "smileyPanel", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "i", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getSmileyBtn", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "setSmileyBtn", "(Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "smileyBtn", "m", "getMentionBtn", "setMentionBtn", "mentionBtn", "Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;", "n", "Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;", "getEditText", "()Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;", "setEditText", "(Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;)V", "editText", "", "o", "Ljava/lang/String;", "getMFeedUserName", "()Ljava/lang/String;", "setMFeedUserName", "(Ljava/lang/String;)V", "mFeedUserName", "p", "Z", "isUseDraft", "()Z", "setUseDraft", "(Z)V", "q", "getReplyBtn", "setReplyBtn", "replyBtn", "r", "getCommentEditTextLayout", "setCommentEditTextLayout", "commentEditTextLayout", "s", "getTvTextCountLimit", "setTvTextCountLimit", "tvTextCountLimit", "Landroid/view/ViewGroup;", "t", "Landroid/view/ViewGroup;", "getCommentEditTextContainer", "()Landroid/view/ViewGroup;", "setCommentEditTextContainer", "(Landroid/view/ViewGroup;)V", "commentEditTextContainer", "u", "getTargetAvatar", "setTargetAvatar", "targetAvatar", "", BaseSwitches.V, "I", "getCommentTextLimit", "()I", "setCommentTextLimit", "(I)V", "commentTextLimit", "w", "getCommentTextTipsLimit", "setCommentTextTipsLimit", "commentTextTipsLimit", "z", "isFrozen", "setFrozen", "Lcom/tencent/mm/plugin/finder/uniComments/p0;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tencent/mm/plugin/finder/uniComments/p0;", "getModeChangeCallback", "()Lcom/tencent/mm/plugin/finder/uniComments/p0;", "setModeChangeCallback", "(Lcom/tencent/mm/plugin/finder/uniComments/p0;)V", "modeChangeCallback", "Lkotlin/Function0;", "B", "Ldi5/a;", "getBackClickListener", "()Ldi5/a;", "setBackClickListener", "(Ldi5/a;)V", "backClickListener", "C", "getSwitchSceneListener", "setSwitchSceneListener", "switchSceneListener", "D", "getReplyBtnWidth", "setReplyBtnWidth", "replyBtnWidth", ExifInterface.LONGITUDE_EAST, "getSendBtnEnabled", "setSendBtnEnabled", "sendBtnEnabled", "value", "F", "getScene", "setScene", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "G", "isSelfProfile", "setSelfProfile", "H", "getBanSwitchScene", "setBanSwitchScene", "banSwitchScene", "J", "getFooterMode", "setFooterMode", "footerMode", "K", "getLastFromName", "setLastFromName", "lastFromName", "L", "getLastActionStr", "setLastActionStr", "lastActionStr", "M", "Ljava/lang/Object;", "getLastTag", "()Ljava/lang/Object;", "setLastTag", "(Ljava/lang/Object;)V", "lastTag", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class TextStatusCommentFooter extends LinearLayout implements com.tencent.mm.ui.tools.w3, r75.a0 {
    public static final com.tencent.mm.storage.y2 N = com.tencent.mm.storage.y2.USERINFO_RECENT_AT_FINDER_COMMENT_GROUP_STRING_SYNC;

    /* renamed from: A, reason: from kotlin metadata */
    public p0 modeChangeCallback;

    /* renamed from: B, reason: from kotlin metadata */
    public di5.a backClickListener;

    /* renamed from: C, reason: from kotlin metadata */
    public di5.a switchSceneListener;

    /* renamed from: D, reason: from kotlin metadata */
    public int replyBtnWidth;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean sendBtnEnabled;

    /* renamed from: F, reason: from kotlin metadata */
    public int scene;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean isSelfProfile;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean banSwitchScene;
    public ArrayList I;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public int footerMode;

    /* renamed from: K, reason: from kotlin metadata */
    public String lastFromName;

    /* renamed from: L, reason: from kotlin metadata */
    public String lastActionStr;

    /* renamed from: M, reason: from kotlin metadata */
    public Object lastTag;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public ImageView switchSceneAvatar;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public TextView switchSceneName;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View switchSceneTip;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TextView switchSceneTipTv;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public SmileyPanel smileyPanel;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public WeImageView smileyBtn;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public ImageView mentionBtn;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public FinderCommentEditText editText;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public String mFeedUserName;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public boolean isUseDraft;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public View replyBtn;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public View commentEditTextLayout;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public TextView tvTextCountLimit;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public ViewGroup commentEditTextContainer;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public ImageView targetAvatar;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public int commentTextLimit;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public int commentTextTipsLimit;

    /* renamed from: x, reason: collision with root package name */
    public float f122359x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f122360y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public boolean isFrozen;

    public TextStatusCommentFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFeedUserName = "";
        this.commentTextLimit = 1000;
        this.commentTextTipsLimit = 100;
        this.f122359x = com.tencent.mm.sdk.platformtools.d2.a(getContext());
        this.replyBtnWidth = lk.e(getContext(), R.dimen.f36539dj);
        this.scene = 2;
        this.I = new ArrayList();
        this.lastFromName = "";
        this.lastActionStr = "";
    }

    public static final void a(TextStatusCommentFooter textStatusCommentFooter, View view, int i16, di5.l lVar) {
        textStatusCommentFooter.getClass();
        ImageView imageView = (ImageView) view.findViewById(R.id.h5n);
        TextView textView = (TextView) view.findViewById(R.id.obc);
        TextView textView2 = (TextView) view.findViewById(R.id.f40666cu2);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.m3v);
        if (textStatusCommentFooter.scene == i16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textStatusCommentFooter.getContext();
        String strC = j42.s.c(view.getContext(), i16);
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC));
        if (i16 != 1) {
            x05.a.a(imageView, nt0.w1.s());
            textView.setText(R.string.f68);
        }
        view.setOnClickListener(new u0(lVar, i16));
    }

    public static final void b(TextStatusCommentFooter textStatusCommentFooter) {
        di5.a aVar = textStatusCommentFooter.switchSceneListener;
        if (aVar != null) {
            aVar.invoke();
        }
        textStatusCommentFooter.setScene(textStatusCommentFooter.scene == 2 ? 1 : 2);
        textStatusCommentFooter.k(true);
    }

    public static final void c(TextStatusCommentFooter textStatusCommentFooter, boolean z16) {
        boolean z17 = textStatusCommentFooter.isFrozen;
        if (z17) {
            return;
        }
        if (z16) {
            boolean z18 = textStatusCommentFooter.footerMode != 2;
            if (!z17) {
                textStatusCommentFooter.getSmileyPanel().setVisibility(0);
                textStatusCommentFooter.setSmileyIcon(false);
                textStatusCommentFooter.getSmileyBtn().setTag(Boolean.TRUE);
                if (z18) {
                    i1 i1Var = new i1(textStatusCommentFooter);
                    if (textStatusCommentFooter.getSmileyPanel().getHeight() <= 0.0f) {
                        textStatusCommentFooter.getSmileyPanel().addOnLayoutChangeListener(new h1(textStatusCommentFooter, i1Var));
                    } else {
                        i1Var.invoke();
                    }
                } else {
                    textStatusCommentFooter.getSmileyPanel().setAlpha(0.0f);
                    textStatusCommentFooter.getSmileyPanel().animate().alpha(1.0f).setDuration(220L).setListener(null).start();
                }
            }
            textStatusCommentFooter.setFooterMode(1);
            Context context = textStatusCommentFooter.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) context).hideVKB();
        } else {
            textStatusCommentFooter.setFooterMode(2);
            textStatusCommentFooter.j(false);
            textStatusCommentFooter.getEditText().setShowSoftInputOnFocus(true);
            textStatusCommentFooter.getEditText().requestFocus();
            Context context2 = textStatusCommentFooter.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) context2).showVKB();
        }
        textStatusCommentFooter.setSmileyIcon(z16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSmileyIcon(boolean z16) {
        if (z16) {
            getSmileyBtn().s(R.raw.icons_outlined_keyboard, R.color.FG_0);
            getSmileyBtn().setContentDescription(getSmileyBtn().getContext().getString(R.string.axm));
        } else {
            getSmileyBtn().s(R.raw.icons_outlined_emoji, R.color.FG_0);
            getSmileyBtn().setContentDescription(getSmileyBtn().getContext().getString(R.string.axk));
        }
    }

    public final boolean e() {
        return ((Number) a20.f118939a.j().p()).intValue() == 1 && !this.isSelfProfile && ((w6) ((f5) bv4.n0.c(f5.class))).Ie() && !this.banSwitchScene;
    }

    public final void f(String str, String str2, Object obj, boolean z16) {
        if (str == null) {
            str = "";
        }
        this.lastFromName = str;
        this.lastActionStr = str2;
        this.lastTag = obj;
        FinderCommentEditText editText = getEditText();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        ((w90.e) xVar).getClass();
        editText.setHint(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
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

    public final void g(String fromName, String toName, Object obj) {
        kotlin.jvm.internal.o.g(fromName, "fromName");
        kotlin.jvm.internal.o.g(toName, "toName");
        f(this.lastFromName, " " + getResources().getString(R.string.f46894ba1, toName), obj, true);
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
        kotlin.jvm.internal.o.o("commentEditTextLayout");
        throw null;
    }

    public final int getCommentTextLimit() {
        return this.commentTextLimit;
    }

    public final int getCommentTextTipsLimit() {
        return this.commentTextTipsLimit;
    }

    public final FinderCommentEditText getEditText() {
        FinderCommentEditText finderCommentEditText = this.editText;
        if (finderCommentEditText != null) {
            return finderCommentEditText;
        }
        kotlin.jvm.internal.o.o("editText");
        throw null;
    }

    public final int getFooterMode() {
        return this.footerMode;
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

    public final String getMFeedUserName() {
        return this.mFeedUserName;
    }

    public final ImageView getMentionBtn() {
        ImageView imageView = this.mentionBtn;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("mentionBtn");
        throw null;
    }

    public final List<dm2.a> getMentionListWhenReply() {
        String string;
        boolean z16;
        Object next;
        if (this.scene == 1) {
            this.I.clear();
            return ph5.p0.f327427d;
        }
        Editable text = getEditText().getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            this.I.clear();
            return this.I;
        }
        vk5.j jVar = new vk5.j((vk5.k) wk5.t.b(new wk5.t("@.*?\u2005"), string, 0, 2, null));
        while (jVar.hasNext()) {
            String strW = wk5.n0.W(wk5.n0.T(((wk5.q) ((wk5.m) jVar.next())).c(), "@"), "\u2005");
            Iterator it = this.I.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                dm2.a aVar = (dm2.a) next;
                if (kotlin.jvm.internal.o.b(aVar.f214992b, strW) && !aVar.f214995e) {
                    break;
                }
            }
            dm2.a aVar2 = (dm2.a) next;
            if (aVar2 != null) {
                aVar2.f214993c = r0.b().f280342d;
            }
            if (aVar2 != null) {
                aVar2.f214995e = true;
            }
        }
        ArrayList arrayList = this.I;
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            if (((dm2.a) next2).f214995e) {
                arrayList2.add(next2);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            dm2.a aVar3 = (dm2.a) it6.next();
            if (!x8.K0(aVar3.f214991a)) {
                StringBuilder sb6 = new StringBuilder("getMentionListWhenReply at user: ");
                String username = aVar3.f214991a;
                sb6.append(username);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentFooter", sb6.toString(), null);
                com.tencent.mm.plugin.finder.ui.at.z zVar = com.tencent.mm.plugin.finder.ui.at.z.f121252a;
                com.tencent.mm.storage.y2 key = N;
                kotlin.jvm.internal.o.g(key, "key");
                kotlin.jvm.internal.o.g(username, "username");
                Object objM = rg0.j1.u().d().m(key, "");
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
                List listA = zVar.a((String) objM);
                ArrayList arrayList4 = (ArrayList) listA;
                Iterator it7 = arrayList4.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        z16 = false;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.finder.ui.at.y) it7.next()).f121250a, username)) {
                        z16 = true;
                        break;
                    }
                }
                if (z16) {
                    Iterator it8 = arrayList4.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it8.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.finder.ui.at.y) it8.next()).f121250a, username)) {
                            break;
                        }
                        i16++;
                    }
                    arrayList4.remove(i16);
                }
                arrayList4.add(0, new com.tencent.mm.plugin.finder.ui.at.y(username, kc.a()));
                if (arrayList4.size() > 5) {
                    eo.l.b(listA);
                }
                JSONArray jSONArray = new JSONArray();
                Iterator it9 = arrayList4.iterator();
                while (it9.hasNext()) {
                    com.tencent.mm.plugin.finder.ui.at.y yVar = (com.tencent.mm.plugin.finder.ui.at.y) it9.next();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, yVar.f121250a);
                        jSONObject.put("time", yVar.f121251b);
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.RecentAtLogic", "addToRecentAt error: %s", th6.getMessage());
                    }
                    jSONArray.put(jSONObject);
                }
                String string2 = jSONArray.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RecentAtLogic", "addToRecentAt recentAt list: ".concat(string2), null);
                rg0.j1.u().d().x(key, string2);
            }
        }
        this.I.clear();
        return arrayList3;
    }

    public final p0 getModeChangeCallback() {
        return this.modeChangeCallback;
    }

    public final View getReplyBtn() {
        View view = this.replyBtn;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("replyBtn");
        throw null;
    }

    public final int getReplyBtnWidth() {
        return this.replyBtnWidth;
    }

    public final int getScene() {
        return this.scene;
    }

    public final boolean getSendBtnEnabled() {
        return this.sendBtnEnabled;
    }

    public final WeImageView getSmileyBtn() {
        WeImageView weImageView = this.smileyBtn;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("smileyBtn");
        throw null;
    }

    public final SmileyPanel getSmileyPanel() {
        SmileyPanel smileyPanel = this.smileyPanel;
        if (smileyPanel != null) {
            return smileyPanel;
        }
        kotlin.jvm.internal.o.o("smileyPanel");
        throw null;
    }

    public final ImageView getSwitchSceneAvatar() {
        ImageView imageView = this.switchSceneAvatar;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("switchSceneAvatar");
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
        kotlin.jvm.internal.o.o("switchSceneName");
        throw null;
    }

    public final View getSwitchSceneTip() {
        View view = this.switchSceneTip;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("switchSceneTip");
        throw null;
    }

    public final TextView getSwitchSceneTipTv() {
        TextView textView = this.switchSceneTipTv;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("switchSceneTipTv");
        throw null;
    }

    public final ImageView getTargetAvatar() {
        ImageView imageView = this.targetAvatar;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("targetAvatar");
        throw null;
    }

    public final TextView getTvTextCountLimit() {
        return this.tvTextCountLimit;
    }

    public final void h(String fromName, String toName, Object obj) {
        kotlin.jvm.internal.o.g(fromName, "fromName");
        kotlin.jvm.internal.o.g(toName, "toName");
        f(this.lastFromName, " " + getResources().getString(R.string.jut), obj, true);
    }

    public final String i(String str) {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a20 a20Var = a20.f118939a;
        int iA = j42.s.a(context, a20Var.R0());
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iA2 = j42.s.a(context2, a20Var.R0() + 1);
        TextPaint paint = getEditText().getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        return j42.a1.e(paint, str, iA, iA2);
    }

    public final void j(boolean z16) {
        if (this.isFrozen) {
            return;
        }
        setSmileyIcon(false);
        getSmileyBtn().setTag(Boolean.FALSE);
        p0 p0Var = this.modeChangeCallback;
        if (p0Var != null) {
            ((o0) p0Var).n();
        }
        if (z16) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).translationY(this.f122359x).setListener(new d1(this, z16)).start();
        } else {
            getSmileyPanel().animate().alpha(0.0f).setDuration(220L).setListener(new e1(this)).start();
        }
    }

    public final void k(boolean z16) {
        String string;
        if (this.scene == 2) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f118947a7).getValue()).p()).intValue() == 1) {
                getMentionBtn().setVisibility(0);
            }
            x05.a.a(getSwitchSceneAvatar(), nt0.w1.s());
            getSwitchSceneTipTv().setText(R.string.f66);
        }
        TextView switchSceneName = getSwitchSceneName();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        String strC = j42.s.c(getSwitchSceneName().getContext(), this.scene);
        ((w90.e) xVar).getClass();
        switchSceneName.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC));
        String strC2 = j42.s.c(getSwitchSceneName().getContext(), this.scene);
        f(i(strC2), this.lastActionStr, this.lastTag, z16);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.f40496c80);
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e7g, strC2);
        }
        if (a20.f118939a.Y0() <= 0 && getSwitchSceneTip().getVisibility() == 0) {
            View switchSceneTip = getSwitchSceneTip();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshCommentScene", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshCommentScene", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Editable text = getEditText().getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            this.I.clear();
        }
        ArrayList arrayList2 = new ArrayList();
        vk5.j jVar = new vk5.j((vk5.k) wk5.t.b(new wk5.t("@.*?\u2005"), string, 0, 2, null));
        while (jVar.hasNext()) {
            arrayList2.add(wk5.n0.W(wk5.n0.T(((wk5.q) ((wk5.m) jVar.next())).c(), "@"), "\u2005"));
        }
        ArrayList arrayList3 = this.I;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (arrayList2.contains(((dm2.a) next).f214992b)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList(arrayList4);
        this.I = arrayList5;
        if (this.scene != 1 || x8.L0(arrayList5)) {
            return;
        }
        String string2 = getContext().getString(R.string.f2i);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        u7.f(getContext(), string2, j1.f122496a);
    }

    public final void l(boolean z16) {
        View switchSceneTip = getSwitchSceneTip();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k(z16);
        View viewFindViewById = findViewById(R.id.f40496c80);
        if (e()) {
            View viewFindViewById2 = viewFindViewById.findViewById(R.id.c7y);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new m1(this));
        } else {
            viewFindViewById.setOnClickListener(n1.f122542d);
            View viewFindViewById3 = viewFindViewById.findViewById(R.id.c7y);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        a20.f118939a.Y0();
        getTargetAvatar().setVisibility(8);
        FinderCommentEditText editText = getEditText();
        editText.setPadding((int) editText.getContext().getResources().getDimension(R.dimen.f36550dv), 0, (int) editText.getContext().getResources().getDimension(R.dimen.f36550dv), 0);
    }

    public final void m(boolean z16) {
        MMFragmentActivity mMFragmentActivity;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentFooter", "showVKB: isFrozen:" + this.isFrozen + " isShowKeyboard:" + this.f122360y + " isShow:" + z16 + " this.visibility:" + getVisibility(), null);
        if (this.isFrozen) {
            return;
        }
        if (!(this.f122360y && z16) && getVisibility() == 0) {
            if (z16) {
                Context context = getContext();
                mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
                if (mMFragmentActivity != null) {
                    mMFragmentActivity.showVKB();
                    return;
                }
                return;
            }
            Context context2 = getContext();
            mMFragmentActivity = context2 instanceof MMFragmentActivity ? (MMFragmentActivity) context2 : null;
            if (mMFragmentActivity != null) {
                mMFragmentActivity.hideVKB();
            }
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentFooter", "onKeyboardHeightChanged() called with: height = " + i16 + ", isResized = " + z16 + " isFrozen:" + this.isFrozen + " smileyPanelHeight:" + this.f122359x + " isShowKeyboard:" + this.f122360y, null);
        boolean z17 = i16 > 0;
        if (this.isFrozen) {
            return;
        }
        if (i16 > 0 && i16 != ((int) this.f122359x)) {
            com.tencent.mm.sdk.platformtools.d2.k(getContext(), i16);
            this.f122359x = i16;
            getSmileyPanel().setLayoutParams(new LinearLayout.LayoutParams(-1, (int) this.f122359x));
        }
        if (this.f122360y != z17) {
            this.f122360y = z17;
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentFooter", "onKeyboardHeightChanged: animate", null);
                animate().setDuration(90L).translationY(0.0f).setListener(new f1(this)).start();
            } else {
                int i17 = this.footerMode;
                if (i17 == 2 || i17 == 0) {
                    p0 p0Var = this.modeChangeCallback;
                    if (p0Var != null) {
                        ((o0) p0Var).n();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentFooter", "onKeyboardHeightChanged: footerMode:" + this.footerMode, null);
                    animate().setDuration(180L).translationY(this.f122359x).setListener(new g1(this)).start();
                }
            }
        }
        if (a20.f118939a.Y0() <= 0 || !e()) {
            View switchSceneTip = getSwitchSceneTip();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.c7x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setSwitchSceneAvatar((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.c7z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setSwitchSceneName((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.f40497c81);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        setSwitchSceneTip(viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.f40498c82);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        setSwitchSceneTipTv((TextView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.n0r);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        setSmileyBtn((WeImageView) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.jg8);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        setMentionBtn((ImageView) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.c6v);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        setEditText((FinderCommentEditText) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.f40499c83);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        setTargetAvatar((ImageView) viewFindViewById8);
        View viewFindViewById9 = findViewById(R.id.f42924lz3);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        setReplyBtn(viewFindViewById9);
        this.tvTextCountLimit = (TextView) findViewById(R.id.oq6);
        View viewFindViewById10 = findViewById(R.id.c6x);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        setCommentEditTextLayout(viewFindViewById10);
        this.commentEditTextContainer = (ViewGroup) findViewById(R.id.c6w);
        if (oj.C()) {
            getSwitchSceneTip().setBackgroundResource(R.drawable.f38605ad2);
        } else {
            getSwitchSceneTip().setBackgroundResource(R.drawable.f38604ad1);
        }
        getSmileyBtn().setTag(Boolean.FALSE);
        setSmileyPanel(y9.c(getContext(), false));
        getSmileyPanel().setEntranceScene(101);
        getSmileyPanel().setSearchSource(2);
        getSmileyPanel().setBackgroundResource(R.drawable.c3w);
        getSmileyPanel().c();
        getSmileyPanel().d(true);
        getSmileyPanel().e(false, false);
        getSmileyPanel().setVisibility(4);
        getSmileyPanel().i();
        getSmileyPanel().setOnTextOperationListener(new w0(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) this.f122359x);
        getSmileyPanel().setLayoutParams(layoutParams);
        addView(getSmileyPanel(), layoutParams);
        getSmileyBtn().setOnClickListener(new x0(this));
        getMentionBtn().setOnClickListener(new z0(this));
        setTranslationY(this.f122359x);
        View replyBtn = getReplyBtn();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(replyBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "onFinishInflate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        replyBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(replyBtn, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter", "onFinishInflate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getEditText().addTextChangedListener(new b1(this));
        getEditText().setOnKeyListener(new c1(this));
        l(false);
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
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.commentEditTextLayout = view;
    }

    public final void setCommentTextLimit(int i16) {
        this.commentTextLimit = i16;
    }

    public final void setCommentTextTipsLimit(int i16) {
        this.commentTextTipsLimit = i16;
    }

    public final void setEditText(FinderCommentEditText finderCommentEditText) {
        kotlin.jvm.internal.o.g(finderCommentEditText, "<set-?>");
        this.editText = finderCommentEditText;
    }

    public final void setFooterMode(int i16) {
        if (this.modeChangeCallback != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "[onModeChange] from=" + this.footerMode + " to=" + i16, null);
        }
        this.footerMode = i16;
    }

    public final void setFrozen(boolean z16) {
        this.isFrozen = z16;
    }

    public final void setLastActionStr(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.lastActionStr = str;
    }

    public final void setLastFromName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.lastFromName = str;
    }

    public final void setLastTag(Object obj) {
        this.lastTag = obj;
    }

    public final void setMFeedUserName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mFeedUserName = str;
    }

    public final void setMentionBtn(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.mentionBtn = imageView;
    }

    public final void setModeChangeCallback(p0 p0Var) {
        this.modeChangeCallback = p0Var;
    }

    public final void setReplyBtn(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.replyBtn = view;
    }

    public final void setReplyBtnWidth(int i16) {
        this.replyBtnWidth = i16;
    }

    public final void setScene(int i16) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.scene = i16;
    }

    public final void setSelfProfile(boolean z16) {
        this.isSelfProfile = z16;
    }

    public final void setSendBtnEnabled(boolean z16) {
        this.sendBtnEnabled = z16;
    }

    public final void setSmileyBtn(WeImageView weImageView) {
        kotlin.jvm.internal.o.g(weImageView, "<set-?>");
        this.smileyBtn = weImageView;
    }

    public final void setSmileyPanel(SmileyPanel smileyPanel) {
        kotlin.jvm.internal.o.g(smileyPanel, "<set-?>");
        this.smileyPanel = smileyPanel;
    }

    public final void setSwitchSceneAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.switchSceneAvatar = imageView;
    }

    public final void setSwitchSceneListener(di5.a aVar) {
        this.switchSceneListener = aVar;
    }

    public final void setSwitchSceneName(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.switchSceneName = textView;
    }

    public final void setSwitchSceneTip(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.switchSceneTip = view;
    }

    public final void setSwitchSceneTipTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.switchSceneTipTv = textView;
    }

    public final void setTargetAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.targetAvatar = imageView;
    }

    public final void setTvTextCountLimit(TextView textView) {
        this.tvTextCountLimit = textView;
    }

    public final void setUseDraft(boolean z16) {
        this.isUseDraft = z16;
    }
}
