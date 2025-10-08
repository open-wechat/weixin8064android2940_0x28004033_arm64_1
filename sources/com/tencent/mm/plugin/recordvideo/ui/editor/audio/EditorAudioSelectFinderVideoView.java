package com.tencent.mm.plugin.recordvideo.ui.editor.audio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.e;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.nk;
import ij3.i;
import ij3.j;
import ij3.k;
import ij3.l;
import ij3.m;
import ij3.n;
import ij3.p;
import ij3.q;
import ij3.r;
import ij3.s;
import ij3.t;
import ij3.u;
import ij3.v;
import ij3.w;
import ij3.x;
import ij3.y;
import java.util.ArrayList;
import java.util.LinkedList;
import kk3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.n0;
import rg0.j1;
import u3.f;
import wq4.bb2;
import wq4.bd2;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001%B\u001d\b\u0016\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b1\u00102B%\b\u0016\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\b1\u00105J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R#\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0014\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR#\u0010\u0017\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000bR#\u0010\u001a\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0019\u0010\u000bR#\u0010\u001f\u001a\n \u0007*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001d\u0010\u001eR#\u0010$\u001a\n \u0007*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b\"\u0010#R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+\u00a8\u00066"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView;", "Landroid/widget/RelativeLayout;", "", "isShow", "Loh5/f0;", "setShow", "Landroid/view/View;", "kotlin.jvm.PlatformType", "e", "Loh5/g;", "getCancelBtn", "()Landroid/view/View;", "cancelBtn", "Landroid/widget/Button;", "f", "getFinishBtn", "()Landroid/widget/Button;", "finishBtn", "g", "getClickCloseArea", "clickCloseArea", "h", "getFinderLikeTab", "finderLikeTab", "i", "getFinderFavTab", "finderFavTab", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioFinderLikeFragment;", "m", "getFinderLikeFragment", "()Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioFinderLikeFragment;", "finderLikeFragment", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioFinderFavFragment;", "n", "getFinderFavFragment", "()Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioFinderFavFragment;", "finderFavFragment", "Lij3/q;", "p", "Lij3/q;", "getCallback", "()Lij3/q;", "setCallback", "(Lij3/q;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EditorAudioSelectFinderVideoView extends RelativeLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f146865q = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f146866d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g cancelBtn;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g finishBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g clickCloseArea;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g finderLikeTab;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g finderFavTab;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g finderLikeFragment;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g finderFavFragment;

    /* renamed from: o, reason: collision with root package name */
    public AudioCacheInfo f146874o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public q callback;

    public EditorAudioSelectFinderVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cancelBtn = h.a(new r(this));
        this.finishBtn = h.a(new x(this));
        this.clickCloseArea = h.a(new s(this));
        this.finderLikeTab = h.a(new w(this));
        this.finderFavTab = h.a(new u(this));
        this.finderLikeFragment = h.a(new v(this));
        this.finderFavFragment = h.a(new t(this));
        LayoutInflater.from(getContext()).inflate(R.layout.cwg, (ViewGroup) this, true);
        int i16 = nk.b(getContext()).y;
        this.f146866d = i16;
        setTranslationY(i16);
        getCancelBtn().setOnClickListener(new i(this));
        getClickCloseArea().setOnClickListener(new j(this));
        getFinishBtn().setOnClickListener(new k(this));
        b bVar = b.f290901a;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        float fA = bVar.a(context2, 17.0f);
        View cancelBtn = getCancelBtn();
        TextView textView = cancelBtn instanceof TextView ? (TextView) cancelBtn : null;
        if (textView != null) {
            textView.setTextSize(1, fA);
        }
        View cancelBtn2 = getCancelBtn();
        o.f(cancelBtn2, "<get-cancelBtn>(...)");
        bVar.b(cancelBtn2);
        Button finishBtn = getFinishBtn();
        Button button = finishBtn instanceof TextView ? finishBtn : null;
        if (button != null) {
            button.setTextSize(1, fA);
        }
        Button finishBtn2 = getFinishBtn();
        o.f(finishBtn2, "<get-finishBtn>(...)");
        bVar.b(finishBtn2);
        TextView textView2 = (TextView) findViewById(R.id.od6);
        textView2.setTextSize(1, fA);
        bVar.b(textView2);
        getFinderLikeFragment().setOnFinderVideoSelectListener(new l(this));
        getFinderFavFragment().setOnFinderVideoSelectListener(new m(this));
        getFinderLikeTab().setOnClickListener(new n(this));
        getFinderFavTab().setOnClickListener(new ij3.o(this));
        View finderLikeTab = getFinderLikeTab();
        o.f(finderLikeTab, "<get-finderLikeTab>(...)");
        g(finderLikeTab);
        setOnClickListener(p.f270518d);
    }

    public static final void d(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView, FinderObject finderObject, int i16) {
        String string;
        long videoDuration;
        EditorAudioView.a callback;
        editorAudioSelectFinderVideoView.getClass();
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc != null) {
            LinkedList<FinderMedia> media = objectDesc.getMedia();
            o.f(media, "getMedia(...)");
            FinderMedia finderMedia = (FinderMedia) n0.X(media);
            if (finderMedia != null) {
                AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
                String string2 = finderObject.getNickname() + "\u7684\u89c6\u9891\u539f\u58f0";
                boolean z16 = true;
                if (finderMedia.getMediaType() != 4) {
                    if (finderMedia.getMediaType() == 2) {
                        bd2 feedBgmInfo = objectDesc.getFeedBgmInfo();
                        if ((feedBgmInfo != null ? (bb2) feedBgmInfo.getCustom(0) : null) != null) {
                            bd2 feedBgmInfo2 = objectDesc.getFeedBgmInfo();
                            o.d(feedBgmInfo2);
                            bb2 bb2Var = (bb2) feedBgmInfo2.getCustom(0);
                            o.d(bb2Var);
                            string2 = bb2Var.getString(2);
                            if (string2 == null) {
                                string2 = "";
                            }
                            string = bb2Var.getString(5);
                            if (string == null) {
                                string = "";
                            }
                            videoDuration = 60000;
                        }
                    }
                    m2.e("MicroMsg.EditorAudioSelectFinderVideoView", "select finderObject invalid!", null);
                    return;
                }
                string = finderMedia.getUrl() + finderMedia.getUrl_token();
                videoDuration = finderMedia.getVideoDuration() * 1000;
                audioCacheInfo.f146514z = true;
                String str = j1.u().e() + "finder/video/" + z2.a(string);
                audioCacheInfo.f146496e = (int) finderObject.getId();
                audioCacheInfo.f146497f = string;
                audioCacheInfo.f146504p = i16;
                o.g(string2, "<set-?>");
                audioCacheInfo.f146508t = string2;
                audioCacheInfo.f146505q = (int) videoDuration;
                audioCacheInfo.f146506r = false;
                ArrayList arrayList = audioCacheInfo.f146498g;
                if (arrayList != null) {
                    arrayList.clear();
                }
                audioCacheInfo.f146500i = str;
                String decodeKey = finderMedia.getDecodeKey();
                audioCacheInfo.f146509u = decodeKey != null ? decodeKey : "";
                audioCacheInfo.f146513y = finderObject;
                String coverUrl = finderMedia.getCoverUrl();
                if (coverUrl != null && coverUrl.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    String str2 = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
                    o.g(str2, "<set-?>");
                    audioCacheInfo.f146510v = str2;
                } else {
                    String str3 = finderMedia.getCoverUrl() + finderMedia.getCover_url_token();
                    o.g(str3, "<set-?>");
                    audioCacheInfo.f146510v = str3;
                }
                editorAudioSelectFinderVideoView.f146874o = audioCacheInfo;
                q qVar = editorAudioSelectFinderVideoView.callback;
                if (qVar == null || (callback = ((e) qVar).f146879a.getCallback()) == null) {
                    return;
                }
                callback.j(audioCacheInfo);
            }
        }
    }

    private final View getCancelBtn() {
        return (View) this.cancelBtn.getValue();
    }

    private final View getClickCloseArea() {
        return (View) this.clickCloseArea.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EditorAudioFinderFavFragment getFinderFavFragment() {
        return (EditorAudioFinderFavFragment) this.finderFavFragment.getValue();
    }

    private final View getFinderFavTab() {
        return (View) this.finderFavTab.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EditorAudioFinderLikeFragment getFinderLikeFragment() {
        return (EditorAudioFinderLikeFragment) this.finderLikeFragment.getValue();
    }

    private final View getFinderLikeTab() {
        return (View) this.finderLikeTab.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getFinishBtn() {
        return (Button) this.finishBtn.getValue();
    }

    public final void e() {
        EditorAudioFinderLikeFragment finderLikeFragment = getFinderLikeFragment();
        finderLikeFragment.getClass();
        j1.d().s(3965, finderLikeFragment);
        EditorAudioFinderFavFragment finderFavFragment = getFinderFavFragment();
        finderFavFragment.getClass();
        j1.d().s(3966, finderFavFragment);
    }

    public final void f(Integer num, Integer num2, String str) {
        Button finishBtn = getFinishBtn();
        if (num != null && num.intValue() != 0) {
            finishBtn.setBackgroundResource(num.intValue());
        }
        if (num2 != null && num2.intValue() != 0) {
            Context context = finishBtn.getContext();
            int iIntValue = num2.intValue();
            Object obj = u3.j.f369215a;
            finishBtn.setTextColor(f.a(context, iIntValue));
        }
        if (str != null) {
            finishBtn.setText(str);
        }
    }

    public final void g(View view) {
        if (o.b(getFinderLikeTab(), view)) {
            getFinderLikeTab().setSelected(true);
            getFinderFavTab().setSelected(false);
            getFinderLikeFragment().setVisibility(0);
            getFinderFavFragment().setVisibility(8);
            return;
        }
        getFinderLikeTab().setSelected(false);
        getFinderFavTab().setSelected(true);
        getFinderLikeFragment().setVisibility(8);
        getFinderFavFragment().setVisibility(0);
    }

    public final q getCallback() {
        return this.callback;
    }

    public final void setCallback(q qVar) {
        this.callback = qVar;
    }

    public final void setShow(boolean z16) {
        if (!z16) {
            animate().translationY(this.f146866d).withEndAction(new y(this)).start();
            return;
        }
        this.f146874o = null;
        getFinishBtn().setEnabled(false);
        getFinderLikeFragment().e();
        getFinderFavFragment().e();
        View finderLikeTab = getFinderLikeTab();
        o.f(finderLikeTab, "<get-finderLikeTab>(...)");
        g(finderLikeTab);
        setVisibility(0);
        animate().translationY(0.0f).start();
    }

    public EditorAudioSelectFinderVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.cancelBtn = h.a(new r(this));
        this.finishBtn = h.a(new x(this));
        this.clickCloseArea = h.a(new s(this));
        this.finderLikeTab = h.a(new w(this));
        this.finderFavTab = h.a(new u(this));
        this.finderLikeFragment = h.a(new v(this));
        this.finderFavFragment = h.a(new t(this));
        LayoutInflater.from(getContext()).inflate(R.layout.cwg, (ViewGroup) this, true);
        int i17 = nk.b(getContext()).y;
        this.f146866d = i17;
        setTranslationY(i17);
        getCancelBtn().setOnClickListener(new i(this));
        getClickCloseArea().setOnClickListener(new j(this));
        getFinishBtn().setOnClickListener(new k(this));
        b bVar = b.f290901a;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        float fA = bVar.a(context2, 17.0f);
        View cancelBtn = getCancelBtn();
        TextView textView = cancelBtn instanceof TextView ? (TextView) cancelBtn : null;
        if (textView != null) {
            textView.setTextSize(1, fA);
        }
        View cancelBtn2 = getCancelBtn();
        o.f(cancelBtn2, "<get-cancelBtn>(...)");
        bVar.b(cancelBtn2);
        Button finishBtn = getFinishBtn();
        Button button = finishBtn instanceof TextView ? finishBtn : null;
        if (button != null) {
            button.setTextSize(1, fA);
        }
        Button finishBtn2 = getFinishBtn();
        o.f(finishBtn2, "<get-finishBtn>(...)");
        bVar.b(finishBtn2);
        TextView textView2 = (TextView) findViewById(R.id.od6);
        textView2.setTextSize(1, fA);
        bVar.b(textView2);
        getFinderLikeFragment().setOnFinderVideoSelectListener(new l(this));
        getFinderFavFragment().setOnFinderVideoSelectListener(new m(this));
        getFinderLikeTab().setOnClickListener(new n(this));
        getFinderFavTab().setOnClickListener(new ij3.o(this));
        View finderLikeTab = getFinderLikeTab();
        o.f(finderLikeTab, "<get-finderLikeTab>(...)");
        g(finderLikeTab);
        setOnClickListener(p.f270518d);
    }
}
