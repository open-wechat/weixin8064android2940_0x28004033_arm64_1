package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.LyricsInfo;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView;
import com.tencent.mm.plugin.recordvideo.ui.editor.item.EditorItemContainer;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import ei3.k;
import fn0.b;
import ii3.v;
import is4.a;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import ki3.d1;
import ki3.e1;
import ki3.f0;
import ki3.g1;
import ki3.h1;
import ki3.i;
import ki3.j;
import ki3.m;
import ki3.o1;
import ki3.p;
import ki3.q;
import ki3.r4;
import ki3.s;
import ki3.t;
import kj3.a0;
import kj3.b0;
import kj3.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mi3.l;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import s63.d;
import ti3.e;
import uh3.y;
import ui3.z;
import wq4.i34;
import wq4.r95;

@Metadata(d1 = {"\u0000\u00c8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001\u0012\f\b\u0002\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001\u00a2\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010,\u001a\u00020'8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00108\u001a\u0002038\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010>\u001a\u0002098\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010J\u001a\u00020E8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010P\u001a\u00020K8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010V\u001a\u00020Q8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010\\\u001a\u00020W8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010b\u001a\u00020]8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010h\u001a\u00020c8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010n\u001a\u00020i8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010t\u001a\u00020o8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR$\u0010|\u001a\u0004\u0018\u00010u8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R)\u0010\u0084\u0001\u001a\u0004\u0018\u00010}8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001\u00a8\u0006\u008b\u0001"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BaseEditVideoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "", "getLayoutId", "Landroid/view/View;", "getPlayerView", "visibility", "Loh5/f0;", "setPluginVisibility", "getVideoControlLayoutId", "Luh3/y;", "h", "Luh3/y;", "getNavigator", "()Luh3/y;", "setNavigator", "(Luh3/y;)V", "navigator", "Lki3/o1;", "i", "Lki3/o1;", "getPreviewPlugin", "()Lki3/o1;", "setPreviewPlugin", "(Lki3/o1;)V", "previewPlugin", "Lki3/i;", "m", "Lki3/i;", "getAddEmojiPlugin", "()Lki3/i;", "addEmojiPlugin", "Lki3/z;", "n", "Lki3/z;", "getItemContainerPlugin", "()Lki3/z;", "itemContainerPlugin", "Lki3/g1;", "o", "Lki3/g1;", "getVideoControlContainerPlugin", "()Lki3/g1;", "videoControlContainerPlugin", "Lki3/m;", "p", "Lki3/m;", "getAddTextPlugin", "()Lki3/m;", "addTextPlugin", "Lki3/p;", "q", "Lki3/p;", "getAddTipPlugin", "()Lki3/p;", "addTipPlugin", "Lki3/j;", "r", "Lki3/j;", "getAddPoiPlugin", "()Lki3/j;", "addPoiPlugin", "Lti3/e;", "s", "Loh5/g;", "getAddMusicPlugin", "()Lti3/e;", "addMusicPlugin", "Lmi3/l;", "t", "Lmi3/l;", "getCropVideoPlugin", "()Lmi3/l;", "cropVideoPlugin", "Lki3/s;", "u", "Lki3/s;", "getEditFinishPlugin", "()Lki3/s;", "editFinishPlugin", "Lki3/q;", BaseSwitches.V, "Lki3/q;", "getBackToRecordPlugin", "()Lki3/q;", "backToRecordPlugin", "Lki3/r4;", "w", "Lki3/r4;", "getReMuxPlugin", "()Lki3/r4;", "reMuxPlugin", "Lki3/d1;", "x", "Lki3/d1;", "getAddonTextPlugin", "()Lki3/d1;", "addonTextPlugin", "Lki3/e1;", "y", "Lki3/e1;", "getBgPlugin", "()Lki3/e1;", "bgPlugin", "Lki3/f0;", "z", "Lki3/f0;", "getMoreMenuPlugin", "()Lki3/f0;", "moreMenuPlugin", "Lki3/t;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lki3/t;", "getInputPlugin", "()Lki3/t;", "inputPlugin", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "B", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "Lfn0/b;", "C", "Lfn0/b;", "getCaptureInfo", "()Lfn0/b;", "setCaptureInfo", "(Lfn0/b;)V", "captureInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class BaseEditVideoPluginLayout extends BasePluginLayout implements z {

    /* renamed from: A */
    public final t inputPlugin;

    /* renamed from: B, reason: from kotlin metadata */
    public RecordConfigProvider configProvider;

    /* renamed from: C, reason: from kotlin metadata */
    public b captureInfo;

    /* renamed from: h, reason: from kotlin metadata */
    public y navigator;

    /* renamed from: i, reason: from kotlin metadata */
    public o1 previewPlugin;

    /* renamed from: m, reason: from kotlin metadata */
    public final i addEmojiPlugin;

    /* renamed from: n, reason: from kotlin metadata */
    public final ki3.z itemContainerPlugin;

    /* renamed from: o, reason: from kotlin metadata */
    public final g1 videoControlContainerPlugin;

    /* renamed from: p, reason: from kotlin metadata */
    public final m addTextPlugin;

    /* renamed from: q, reason: from kotlin metadata */
    public final p addTipPlugin;

    /* renamed from: r, reason: from kotlin metadata */
    public final j addPoiPlugin;

    /* renamed from: s, reason: from kotlin metadata */
    public final g addMusicPlugin;

    /* renamed from: t, reason: from kotlin metadata */
    public final l cropVideoPlugin;

    /* renamed from: u, reason: from kotlin metadata */
    public final s editFinishPlugin;

    /* renamed from: v */
    public final q backToRecordPlugin;

    /* renamed from: w, reason: from kotlin metadata */
    public final r4 reMuxPlugin;

    /* renamed from: x, reason: from kotlin metadata */
    public final d1 addonTextPlugin;

    /* renamed from: y, reason: from kotlin metadata */
    public final e1 bgPlugin;

    /* renamed from: z, reason: from kotlin metadata */
    public final f0 moreMenuPlugin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEditVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.addMusicPlugin = h.a(new ui3.b(this));
        r4 r4Var = new r4(context);
        this.reMuxPlugin = r4Var;
        m2.j("MicroMsg.EditorVideoPluginLayout", "EditorVideoPluginLayoutNew invoke init", null);
        LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true);
        View playerView = getPlayerView();
        ViewStub viewStub = (ViewStub) findViewById(R.id.kw6);
        ViewParent parent = viewStub.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(viewStub);
        viewGroup.removeViewAt(iIndexOfChild);
        viewGroup.addView(playerView, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
        View viewFindViewById = findViewById(R.id.cia);
        o.f(viewFindViewById, "findViewById(...)");
        ViewStub viewStub2 = (ViewStub) viewFindViewById;
        viewStub2.setLayoutResource(getVideoControlLayoutId());
        View viewInflate = viewStub2.inflate();
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById2 = findViewById(R.id.d7f);
        o.f(viewFindViewById2, "findViewById(...)");
        i iVar = new i(this, (ImageView) viewFindViewById2, this);
        this.addEmojiPlugin = iVar;
        View viewFindViewById3 = findViewById(R.id.d8g);
        o.f(viewFindViewById3, "findViewById(...)");
        ki3.z zVar = new ki3.z((EditorItemContainer) viewFindViewById3, this);
        this.itemContainerPlugin = zVar;
        g1 g1Var = new g1((ViewGroup) viewInflate, this);
        this.videoControlContainerPlugin = g1Var;
        View viewFindViewById4 = findViewById(R.id.bet);
        o.f(viewFindViewById4, "findViewById(...)");
        t tVar = new t((EditorInputView) viewFindViewById4, this);
        this.inputPlugin = tVar;
        EditorInputView editorInputView = tVar.f290267f;
        m mVar = new m(this, this, editorInputView);
        this.addTextPlugin = mVar;
        l lVar = new l(this, this);
        this.cropVideoPlugin = lVar;
        View viewFindViewById5 = findViewById(R.id.d8n);
        o.f(viewFindViewById5, "findViewById(...)");
        s sVar = new s(viewFindViewById5, this);
        this.editFinishPlugin = sVar;
        View viewFindViewById6 = findViewById(R.id.d7v);
        o.f(viewFindViewById6, "findViewById(...)");
        q qVar = new q((ImageView) viewFindViewById6, this);
        this.backToRecordPlugin = qVar;
        View viewFindViewById7 = findViewById(R.id.dl2);
        o.f(viewFindViewById7, "findViewById(...)");
        d1 d1Var = new d1((TextView) viewFindViewById7, this);
        this.addonTextPlugin = d1Var;
        View viewFindViewById8 = findViewById(R.id.lq0);
        o.f(viewFindViewById8, "findViewById(...)");
        e1 e1Var = new e1((ImageView) viewFindViewById8, this);
        this.bgPlugin = e1Var;
        p pVar = new p(this, this, editorInputView);
        this.addTipPlugin = pVar;
        j jVar = new j(this, this);
        this.addPoiPlugin = jVar;
        f0 f0Var = new f0(this, this);
        this.moreMenuPlugin = f0Var;
        getPluginList().add(iVar);
        getPluginList().add(zVar);
        getPluginList().add(g1Var);
        getPluginList().add(mVar);
        getPluginList().add(lVar);
        getPluginList().add(sVar);
        getPluginList().add(r4Var);
        getPluginList().add(qVar);
        getPluginList().add(d1Var);
        getPluginList().add(e1Var);
        getPluginList().add(pVar);
        getPluginList().add(jVar);
        getPluginList().add(f0Var);
        float f16 = hi3.p.f261970b;
        float f17 = hi3.p.f261969a;
        float f18 = f16 / f17;
        float f19 = f16 / 2.18f;
        float f26 = 2;
        float f27 = (f17 - f19) / f26;
        float f28 = f17 * 1.78f;
        float f29 = (f16 - f28) / f26;
        if (f18 <= 1.78f) {
            tVar.A(f19, f27);
            zVar.i(f19, f27);
        } else if (f18 >= 2.18f) {
            tVar.z(f19, f27);
            zVar.h(f28, f29);
        } else {
            tVar.A(f19, f27);
            tVar.z(f19, f27);
            zVar.i(f19, f27);
            zVar.h(f28, f29);
        }
    }

    public final i getAddEmojiPlugin() {
        return this.addEmojiPlugin;
    }

    public final e getAddMusicPlugin() {
        return (e) ((n) this.addMusicPlugin).getValue();
    }

    public final j getAddPoiPlugin() {
        return this.addPoiPlugin;
    }

    public final m getAddTextPlugin() {
        return this.addTextPlugin;
    }

    public final p getAddTipPlugin() {
        return this.addTipPlugin;
    }

    public final d1 getAddonTextPlugin() {
        return this.addonTextPlugin;
    }

    public final q getBackToRecordPlugin() {
        return this.backToRecordPlugin;
    }

    public final e1 getBgPlugin() {
        return this.bgPlugin;
    }

    public final b getCaptureInfo() {
        return this.captureInfo;
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final l getCropVideoPlugin() {
        return this.cropVideoPlugin;
    }

    public final s getEditFinishPlugin() {
        return this.editFinishPlugin;
    }

    public final t getInputPlugin() {
        return this.inputPlugin;
    }

    public final ki3.z getItemContainerPlugin() {
        return this.itemContainerPlugin;
    }

    public int getLayoutId() {
        return R.layout.d3e;
    }

    public final f0 getMoreMenuPlugin() {
        return this.moreMenuPlugin;
    }

    public final y getNavigator() {
        return this.navigator;
    }

    public abstract View getPlayerView();

    public final o1 getPreviewPlugin() {
        o1 o1Var = this.previewPlugin;
        if (o1Var != null) {
            return o1Var;
        }
        o.o("previewPlugin");
        throw null;
    }

    public final r4 getReMuxPlugin() {
        return this.reMuxPlugin;
    }

    public final g1 getVideoControlContainerPlugin() {
        return this.videoControlContainerPlugin;
    }

    public int getVideoControlLayoutId() {
        return R.layout.d3c;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x01d5  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(uh3.y r25, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout.k(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    public void l(ui3.y status, Bundle bundle) {
        UICustomParam uICustomParam;
        UICustomParam uICustomParam2;
        boolean z16;
        CharSequence text;
        String string;
        int iB;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        o.g(status, "status");
        if (status != ui3.y.f373223l1) {
            m2.j("MicroMsg.EditorVideoPluginLayout", "statusChange " + status + " ,param : " + bundle, null);
        }
        int iOrdinal = status.ordinal();
        if (iOrdinal == 32) {
            yi3.j.f437087a.j(2, 3L);
            onBackPress();
            return;
        }
        if (iOrdinal == 33) {
            ImageView imageView = this.bgPlugin.f290012d;
            imageView.setBackgroundColor(imageView.getContext().getResources().getColor(R.color.f3));
            return;
        }
        boolean z17 = true;
        ki3.z zVar = this.itemContainerPlugin;
        if (iOrdinal == 40) {
            if (bundle != null) {
                CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                int i16 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                String string2 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                o.d(string2);
                a0 a0Var = new a0(charSequence, i16, i17, string2, 0, null, 48, null);
                zVar.getClass();
                b0 b0Var = zVar.f290331f;
                if (b0Var != null) {
                    b0Var.setVisibility(0);
                    b0 b0Var2 = zVar.f290331f;
                    if (b0Var2 != null) {
                        b0Var2.setText(a0Var);
                    }
                    zVar.f290331f = null;
                    return;
                }
                EditorItemContainer editorItemContainer = zVar.f290329d;
                editorItemContainer.getClass();
                b0 b0Var3 = new b0(editorItemContainer.getContext());
                RecordConfigProvider recordConfigProvider = editorItemContainer.f146890v;
                if (recordConfigProvider != null && (uICustomParam = recordConfigProvider.f146463o) != null) {
                    b0Var3.e(uICustomParam.f61690f, uICustomParam.f61691g);
                }
                editorItemContainer.f146882n.addView(b0Var3, new RelativeLayout.LayoutParams(-1, -1));
                b0Var3.j(xh3.n.f423882c, xh3.n.f423885f);
                b0Var3.setValidArea(xh3.n.f423883d);
                b0Var3.h(editorItemContainer.displayArea, editorItemContainer.I);
                b0Var3.setStateResolve(editorItemContainer.K);
                b0Var3.setText(a0Var);
                b0Var3.setOnClickListener(editorItemContainer.F);
                editorItemContainer.i(b0Var3, true);
                Runnable runnable = editorItemContainer.A;
                editorItemContainer.removeCallbacks(runnable);
                editorItemContainer.postDelayed(runnable, 1500L);
                editorItemContainer.g();
                return;
            }
            return;
        }
        if (iOrdinal == 109) {
            IEmojiInfo iEmojiInfo = bundle != null ? (IEmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO") : null;
            if (iEmojiInfo == null) {
                zVar.getClass();
                return;
            }
            EditorItemContainer editorItemContainer2 = zVar.f290329d;
            editorItemContainer2.getClass();
            Context context = editorItemContainer2.getContext();
            o.f(context, "getContext(...)");
            kj3.l lVar = new kj3.l(context);
            RecordConfigProvider recordConfigProvider2 = editorItemContainer2.f146890v;
            if (recordConfigProvider2 != null && (uICustomParam2 = recordConfigProvider2.f146463o) != null) {
                float f16 = uICustomParam2.f61688d;
                float f17 = uICustomParam2.f61689e;
                if (!(f16 == 0.0f)) {
                    if (!(f17 == 0.0f)) {
                        lVar.f290642s.f270595g.setScale(f16, f17);
                    }
                }
            }
            editorItemContainer2.f146882n.addView(lVar, new RelativeLayout.LayoutParams(-1, -1));
            lVar.j(xh3.n.f423882c, xh3.n.f423885f);
            lVar.setValidArea(xh3.n.f423883d);
            jk3.s.i(lVar, editorItemContainer2.displayArea, 0.0f, 2, null);
            lVar.setStateResolve(editorItemContainer2.K);
            lVar.setEmojiInfo(iEmojiInfo);
            lVar.resume();
            editorItemContainer2.i(lVar, true);
            Runnable runnable2 = editorItemContainer2.A;
            editorItemContainer2.removeCallbacks(runnable2);
            editorItemContainer2.postDelayed(runnable2, 1500L);
            editorItemContainer2.g();
            return;
        }
        if (iOrdinal == 66) {
            e addMusicPlugin = getAddMusicPlugin();
            b bVar = this.captureInfo;
            o.d(bVar);
            RecordConfigProvider recordConfigProvider3 = this.configProvider;
            addMusicPlugin.getClass();
            v.f270415i = new v();
            addMusicPlugin.f364775o = new k();
            ArrayList arrayList = bVar.f231933k;
            boolean z18 = !(arrayList == null || arrayList.isEmpty());
            m2.j("MicroMsg.EditAddMusicPlugin", "editorConfig : " + addMusicPlugin.f364775o, null);
            long j16 = (long) bVar.f231927e;
            Integer numValueOf = recordConfigProvider3 != null ? Integer.valueOf(recordConfigProvider3.F) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                k kVar = addMusicPlugin.f364775o;
                ei3.v vVar = ei3.v.f221697e;
                kVar.getClass();
                kVar.f221642f = vVar;
                addMusicPlugin.f364775o.f221638b = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_video_editor_lyrics_enable, 1) == 1;
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                k kVar2 = addMusicPlugin.f364775o;
                ei3.v vVar2 = ei3.v.f221699g;
                kVar2.getClass();
                kVar2.f221642f = vVar2;
                addMusicPlugin.f364775o.f221638b = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_video_editor_lyrics_enable_c2c, 0) == 1;
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                k kVar3 = addMusicPlugin.f364775o;
                ei3.v vVar3 = ei3.v.f221696d;
                kVar3.getClass();
                kVar3.f221642f = vVar3;
                k kVar4 = addMusicPlugin.f364775o;
                kVar4.f221638b = true;
                kVar4.f221637a = z18;
                kVar4.f221641e = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_story_visitor_enable, false);
            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                k kVar5 = addMusicPlugin.f364775o;
                ei3.v vVar4 = ei3.v.f221698f;
                kVar5.getClass();
                kVar5.f221642f = vVar4;
            } else if (numValueOf != null && numValueOf.intValue() == 11) {
                k kVar6 = addMusicPlugin.f364775o;
                ei3.v vVar5 = ei3.v.f221700h;
                kVar6.getClass();
                kVar6.f221642f = vVar5;
                k kVar7 = addMusicPlugin.f364775o;
                kVar7.f221638b = false;
                Bundle bundle2 = bVar.f231936n;
                kVar7.f221639c = bundle2 != null ? bundle2.getBoolean("SELECT_MUTE_ORIGIN_KEY", false) : false;
                int i18 = bVar.f231927e;
                int i19 = recordConfigProvider3.f146471w;
                if (i18 > i19) {
                    j16 = i19;
                }
            }
            addMusicPlugin.b().setPlayMusicWhenSearchFinish(true);
            IAudioPanelView.setup$default(addMusicPlugin.b(), bVar.f231923a, bVar.f231933k, bVar.f231926d, j16, z18, addMusicPlugin.f364775o, false, 64, null);
            zVar.f290329d.setVisibility(0);
            setPluginVisibility(0);
            if ((bundle == null || bundle.getBoolean("PARAM_VIDEO_NEED_CROP")) ? false : true) {
                getAddMusicPlugin().a();
                return;
            }
            return;
        }
        if (iOrdinal == 67) {
            if (bundle != null) {
                int i26 = bundle.getInt("PARAM_DELETE_VIEW_TYPE_INT");
                jk3.j jVar = jk3.j.f280647d;
                if (i26 == 4) {
                    getAddMusicPlugin().b().toggleLyrics(false);
                    return;
                }
                return;
            }
            return;
        }
        switch (iOrdinal) {
            case 35:
            case 36:
            case 37:
                break;
            case 38:
                if (bundle != null) {
                    int i27 = bundle.getInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT");
                    VideoPlayerTextureView videoPlayerTextureView = getPreviewPlugin().f290156d;
                    if (videoPlayerTextureView != null) {
                        videoPlayerTextureView.a(i27, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                String str = "";
                p pVar = this.addTipPlugin;
                switch (iOrdinal) {
                    case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                        if (bundle != null) {
                            CharSequence charSequence2 = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                            int i28 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                            int i29 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                            if (charSequence2 != null && charSequence2.length() != 0) {
                                z17 = false;
                            }
                            if (!z17) {
                                zVar.a(charSequence2.toString(), i28, i29);
                                return;
                            }
                            EditorItemContainer editorItemContainer3 = zVar.f290329d;
                            c0 c0Var = editorItemContainer3.tipItemView;
                            if (c0Var != null) {
                                editorItemContainer3.f146882n.removeView(c0Var);
                                editorItemContainer3.tipItemView = null;
                            }
                            int locationItemHeight = zVar.f290329d.getLocationItemHeight();
                            int iA = (locationItemHeight == 0 ? 0 : lk.a(getContext(), 24)) + locationItemHeight + lk.a(getContext(), 44);
                            ViewGroup.LayoutParams layoutParams = pVar.f290174f.getLayoutParams();
                            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iA;
                            return;
                        }
                        return;
                    case 44:
                        if (bundle != null) {
                            f from = new r95().parseFrom(bundle.getByteArray("PARAM_EDIT_POI_INFO"));
                            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.RecordLocationInfo");
                            r95 r95Var = (r95) from;
                            zVar.getClass();
                            boolean z19 = (x8.K0(r95Var.f408898g) && x8.K0(r95Var.f408897f)) ? false : true;
                            EditorItemContainer editorItemContainer4 = zVar.f290329d;
                            if (z19) {
                                kj3.z zVar2 = editorItemContainer4.locationView;
                                if (!(zVar2 != null)) {
                                    editorItemContainer4.e(r95Var);
                                } else if (zVar2 != null) {
                                    editorItemContainer4.f146882n.removeView(zVar2);
                                    editorItemContainer4.locationView = null;
                                    editorItemContainer4.e(r95Var);
                                }
                            } else {
                                kj3.z zVar3 = editorItemContainer4.locationView;
                                if (zVar3 != null) {
                                    if (zVar3 != null) {
                                        editorItemContainer4.f146882n.removeView(zVar3);
                                    }
                                    editorItemContainer4.locationView = null;
                                }
                            }
                            int locationItemHeight2 = editorItemContainer4.getLocationItemHeight();
                            int iA2 = (locationItemHeight2 == 0 ? 0 : lk.a(getContext(), 24)) + locationItemHeight2 + lk.a(getContext(), 44);
                            if (editorItemContainer4.tipItemView != null) {
                                c0 tipItemView = editorItemContainer4.getTipItemView();
                                if (tipItemView != null && (text = tipItemView.getText()) != null && (string = text.toString()) != null) {
                                    str = string;
                                }
                                c0 tipItemView2 = editorItemContainer4.getTipItemView();
                                int color = tipItemView2 != null ? tipItemView2.getColor() : 0;
                                c0 tipItemView3 = editorItemContainer4.getTipItemView();
                                zVar.a(str, color, tipItemView3 != null ? tipItemView3.getTextBg() : 0);
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                return;
                            }
                            ViewGroup.LayoutParams layoutParams2 = pVar.f290174f.getLayoutParams();
                            o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iA2;
                            return;
                        }
                        return;
                    case 45:
                        if (bundle != null) {
                            this.addTextPlugin.z(bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT"), bundle.getInt("PARAM_EDIT_TEXT_COLOR"), bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT"), "");
                            return;
                        }
                        return;
                    case 46:
                        if (bundle != null) {
                            CharSequence charSequence3 = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                            int i36 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                            int i37 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                            EditorInputView editorInputView = pVar.f290173e;
                            editorInputView.mode = 1;
                            editorInputView.setShow(true);
                            editorInputView.e(charSequence3, i36, i37);
                            return;
                        }
                        return;
                    case 47:
                        this.addPoiPlugin.a();
                        return;
                    case 48:
                        break;
                    default:
                        switch (iOrdinal) {
                            case 51:
                                break;
                            case 52:
                                setPluginVisibility(0);
                                b0 b0Var4 = zVar.f290331f;
                                if (b0Var4 != null) {
                                    b0Var4.setVisibility(0);
                                }
                                c0 c0Var2 = zVar.f290332g;
                                if (c0Var2 != null) {
                                    c0Var2.setVisibility(0);
                                    break;
                                }
                                break;
                            case 53:
                                if (bundle != null) {
                                    boolean z26 = bundle.getBoolean("PARAM_EDIT_ORIGIN_VOICE_MUTE_BOOLEAN");
                                    VideoPlayerTextureView videoPlayerTextureView2 = getPreviewPlugin().f290156d;
                                    if (videoPlayerTextureView2 != null) {
                                        videoPlayerTextureView2.setMute(z26);
                                        break;
                                    }
                                }
                                break;
                            default:
                                l lVar2 = this.cropVideoPlugin;
                                switch (iOrdinal) {
                                    case 55:
                                        if (bundle != null) {
                                            boolean z27 = bundle.getBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN");
                                            LyricsInfo lyricsInfo = (LyricsInfo) bundle.getParcelable("EDIT_SELECT_MUSIC_LYRICS_LIST");
                                            ArrayList arrayList2 = new ArrayList();
                                            if (lyricsInfo != null) {
                                                Iterator it = lyricsInfo.f146515d.iterator();
                                                while (it.hasNext()) {
                                                    byte[] bArr = (byte[]) it.next();
                                                    i34 i34Var = new i34();
                                                    if (bArr != null) {
                                                        try {
                                                            i34Var.parseFrom(bArr);
                                                        } catch (Exception e16) {
                                                            m2.m("safeParser", "", e16);
                                                        }
                                                    }
                                                    arrayList2.add(i34Var);
                                                }
                                            }
                                            zVar.getClass();
                                            EditorItemContainer editorItemContainer5 = zVar.f290329d;
                                            if (!z27) {
                                                kj3.v vVar6 = editorItemContainer5.lyricsView;
                                                if (vVar6 != null) {
                                                    editorItemContainer5.f146882n.removeView(vVar6);
                                                }
                                                editorItemContainer5.lyricsView = null;
                                                break;
                                            } else {
                                                kj3.v vVar7 = editorItemContainer5.lyricsView;
                                                if (!(vVar7 != null)) {
                                                    editorItemContainer5.f(arrayList2);
                                                    break;
                                                } else if (vVar7 != null) {
                                                    if (vVar7 != null) {
                                                        editorItemContainer5.f146882n.removeView(vVar7);
                                                    }
                                                    editorItemContainer5.lyricsView = null;
                                                    editorItemContainer5.f(arrayList2);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 56:
                                        setPluginVisibility(4);
                                        if (bundle != null) {
                                            boolean z28 = bundle.getBoolean("EDIT_CROP_VIDEO_SHOW_WESEE_SWITCH_BOOLEAN", false);
                                            o1 previewPlugin = getPreviewPlugin();
                                            previewPlugin.f290163n = true;
                                            ViewGroup viewGroupA = previewPlugin.a();
                                            int width = viewGroupA != null ? viewGroupA.getWidth() : 0;
                                            ViewGroup viewGroupA2 = previewPlugin.a();
                                            int height = viewGroupA2 != null ? viewGroupA2.getHeight() : 0;
                                            Context context2 = previewPlugin.f290159g;
                                            int iB2 = a.b(context2, 20) + a.b(context2, 95) + a.b(context2, 12);
                                            if (nk.f(context2)) {
                                                iB2 += nk.c(context2);
                                            }
                                            if (z28) {
                                                iB = a.b(context2, 56) + 0;
                                                if (oj.u(context2, false)) {
                                                    oj.p(context2);
                                                    iB += oj.p(context2);
                                                }
                                            } else {
                                                iB = 0;
                                            }
                                            int iB3 = (height - iB2) - iB;
                                            ViewGroup viewGroupA3 = previewPlugin.a();
                                            if ((viewGroupA3 != null ? viewGroupA3.getBottom() : iB2 + 0) < d.f(context2).y) {
                                                iB3 = (int) ((width - (a.b(context2, 32) * 2)) / (width / height));
                                            }
                                            float f18 = width;
                                            float f19 = height;
                                            float f26 = iB3;
                                            int i38 = (int) ((f18 / f19) * f26);
                                            float f27 = i38 / f18;
                                            float f28 = f26 / f19;
                                            float f29 = -(Math.abs(iB2 - iB) / 2.0f);
                                            m2.j("MicroMsg.EditVideoPlayPlugin", "scaleX: " + f27 + ", scaleY: " + f28 + ", translationY: " + f29, null);
                                            m2.j("MicroMsg.EditVideoPlayPlugin", "isShowWeseeBtn: " + z28 + ", videoViewWidth: " + width + ", videoViewHeight: " + height + ", videoViewBottomMargin:" + iB2 + ", videoViewTopMargin:" + iB + ", videoViewScaleHeight: " + iB3 + ", videoViewScaleWidth: " + i38, null);
                                            ViewGroup viewGroupA4 = previewPlugin.a();
                                            if (viewGroupA4 != null && (viewPropertyAnimatorAnimate = viewGroupA4.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f27)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(f28)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorScaleY.translationY(f29)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null) {
                                                duration.setListener(new h1(previewPlugin));
                                            }
                                        }
                                        zVar.f290329d.setEnableTouch(false);
                                        yi3.h.f437076a.n("KEY_ENTER_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                        break;
                                    case s1.CTRL_INDEX /* 57 */:
                                        lVar2.a(true);
                                        break;
                                    case 58:
                                        if (bundle != null) {
                                            int i39 = bundle.getInt("EDIT_CROP_VIDEO_LENGTH_START_TIME_INT");
                                            int i46 = bundle.getInt("EDIT_CROP_VIDEO_LENGTH_END_TIME_INT");
                                            o1 previewPlugin2 = getPreviewPlugin();
                                            previewPlugin2.f290164o = i39;
                                            previewPlugin2.f290165p = i46;
                                            VideoPlayerTextureView videoPlayerTextureView3 = previewPlugin2.f290156d;
                                            if (videoPlayerTextureView3 != null) {
                                                videoPlayerTextureView3.a(i39, true);
                                                break;
                                            }
                                        }
                                        break;
                                    case a9.CTRL_INDEX /* 59 */:
                                        if (bundle != null) {
                                            int i47 = bundle.getInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT");
                                            EditVideoSeekBarView editVideoSeekBarView = lVar2.f305533g;
                                            if (editVideoSeekBarView.getVisibility() == 0) {
                                                editVideoSeekBarView.recyclerThumbSeekBar.setCurrentCursorPosition(i47 / r2.getDurationMs());
                                                break;
                                            }
                                        }
                                        break;
                                    case 60:
                                        getPreviewPlugin().onPause();
                                        break;
                                    case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                                        getPreviewPlugin().onResume();
                                        break;
                                    case 62:
                                        b bVar2 = this.captureInfo;
                                        if (bVar2 != null) {
                                            RecordConfigProvider recordConfigProvider4 = this.configProvider;
                                            if (bVar2.f231927e - bVar2.f231926d <= (recordConfigProvider4 != null ? recordConfigProvider4.f146471w : 10000) + 250) {
                                                setPluginVisibility(0);
                                                getPreviewPlugin().b(false);
                                                zVar.f290329d.setEnableTouch(true);
                                                yi3.h.f437076a.n("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                                break;
                                            } else {
                                                yi3.j.f437087a.j(2, 3L);
                                                Context context3 = getContext();
                                                o.e(context3, "null cannot be cast to non-null type android.app.Activity");
                                                ((Activity) context3).setResult(3000);
                                                Context context4 = getContext();
                                                o.e(context4, "null cannot be cast to non-null type android.app.Activity");
                                                ((Activity) context4).finish();
                                                break;
                                            }
                                        }
                                        break;
                                    case 63:
                                        setPluginVisibility(0);
                                        getAddMusicPlugin().a();
                                        getPreviewPlugin().b(true);
                                        zVar.f290329d.setEnableTouch(true);
                                        yi3.h.f437076a.n("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                        break;
                                    default:
                                        m2.e("MicroMsg.EditorVideoPluginLayout", "unknown status " + status, null);
                                        break;
                                }
                        }
                        return;
                }
        }
        setPluginVisibility(4);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) {
        super.q(bVar);
        this.captureInfo = bVar;
    }

    public final void setCaptureInfo(b bVar) {
        this.captureInfo = bVar;
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }

    public final void setNavigator(y yVar) {
        this.navigator = yVar;
    }

    public void setPluginVisibility(int i16) {
        this.videoControlContainerPlugin.f290054d.setVisibility(i16);
    }

    public final void setPreviewPlugin(o1 o1Var) {
        o.g(o1Var, "<set-?>");
        this.previewPlugin = o1Var;
    }
}
