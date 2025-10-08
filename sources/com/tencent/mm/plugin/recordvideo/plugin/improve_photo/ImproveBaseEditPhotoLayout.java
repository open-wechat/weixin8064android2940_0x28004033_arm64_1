package com.tencent.mm.plugin.recordvideo.plugin.improve_photo;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterLifeCyclePluginLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import ki3.i;
import kk3.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import mc0.e;
import nc0.a0;
import oh5.g;
import oh5.h;
import oh5.n;
import org.xwalk.core.XWalkEnvironment;
import pi3.a;
import pi3.e1;
import pi3.e3;
import pi3.n0;
import pi3.q1;
import pi3.q2;
import qe0.u0;
import uh3.y;
import uk.b;
import yi3.j;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\t\u001a\u00020\u00048DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveBaseEditPhotoLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterLifeCyclePluginLayout;", "", "getLayoutId", "Lqe0/u0;", "m", "Loh5/g;", "getStateModel", "()Lqe0/u0;", "stateModel", "Lpi3/q2;", "n", "Lpi3/q2;", "getPreviewPlugin", "()Lpi3/q2;", "previewPlugin", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "r", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class ImproveBaseEditPhotoLayout extends AutoRegisterLifeCyclePluginLayout {

    /* renamed from: m, reason: from kotlin metadata */
    public final g stateModel;

    /* renamed from: n, reason: from kotlin metadata */
    public final q2 previewPlugin;

    /* renamed from: o */
    public final i f146541o;

    /* renamed from: p */
    public final pi3.g f146542p;

    /* renamed from: q */
    public y f146543q;

    /* renamed from: r, reason: from kotlin metadata */
    public RecordConfigProvider configProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveBaseEditPhotoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.stateModel = h.a(new a(context, this));
        new e1(this, this);
        new q1(this, this);
        new e3(this, this);
        new pi3.o(this, this);
        new n0(this, this);
        new pi3.y(this, this);
        this.previewPlugin = new q2(this, this);
        View.inflate(context, getLayoutId(), this);
        View viewFindViewById = findViewById(R.id.pvn);
        o.f(viewFindViewById, "findViewById(...)");
        i iVar = new i(this, (ImageView) viewFindViewById, this);
        u0 stateModel = getStateModel();
        o.g(stateModel, "stateModel");
        iVar.f290085h = stateModel;
        this.f146541o = iVar;
        View viewFindViewById2 = findViewById(R.id.pxb);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f146542p = new pi3.g(this, this, (EditorInputView) viewFindViewById2);
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final int getLayoutId() {
        return R.layout.dcq;
    }

    public final q2 getPreviewPlugin() {
        return this.previewPlugin;
    }

    public final u0 getStateModel() {
        return (u0) ((n) this.stateModel).getValue();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterLifeCyclePluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        Bundle bundle;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.f146543q = navigator;
        this.configProvider = configProvider;
        c0.f290904a.b(configProvider);
        RecordConfigProvider recordConfigProvider = this.configProvider;
        boolean z16 = false;
        boolean z17 = (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null) ? false : bundle.getBoolean("key_edit_enable_emoji_search", false);
        ((a0) ((e) bv4.n0.c(e.class))).getClass();
        boolean z18 = XWalkEnvironment.d() > 0;
        if (z17 && z18) {
            z16 = true;
        }
        if (z16) {
            this.f146541o.z();
        }
        m2.j("MicroMsg.EditPhotoPluginLayout", "checkShowEmojiSearch: needShow=[" + z17 + "], isXWebKernelAvailable:[" + z18 + ']', null);
    }

    @Override // ui3.z
    public void l(ui3.y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 32) {
            j.f437087a.j(2, 3L);
            onBackPress();
            return;
        }
        if (iOrdinal == 45 && bundle != null) {
            CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
            int i16 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
            int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
            pi3.g gVar = this.f146542p;
            gVar.getClass();
            int i18 = b.f373543a;
            m2.j("MicroMsg.ImproveEditPhotoAddTextPlugin", "editText >> " + ((Object) charSequence) + ", " + i16 + ", " + i17 + " ", null);
            gVar.f327578h = true;
            EditorInputView editorInputView = gVar.f327577g;
            editorInputView.mode = 0;
            editorInputView.setShow(true);
            editorInputView.setTypeFace("");
            editorInputView.e(charSequence, i16, i17);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        super.onAttach();
        m2.j("MicroMsg.ImproveBaseEditPhotoLayout", "onAttach", null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (super.onBackPress()) {
            return true;
        }
        g0.INSTANCE.idkeyStat(985L, 124L, 1L, false);
        this.previewPlugin.G();
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_AFTER_EDIT_INT", 0);
        hVar.h();
        y yVar = this.f146543q;
        if (yVar == null) {
            return true;
        }
        y.a(yVar, 0, null, 2, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0036  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetach() {
        /*
            r7 = this;
            qe0.u0 r0 = r7.getStateModel()
            r0.getClass()
            java.lang.String r1 = "MicroMsg.ImproveEditPhotoStateModel"
            java.lang.String r2 = "reset"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            qe0.o r1 = r0.f335960o
            r2 = 0
            if (r1 == 0) goto L3e
            java.util.HashMap r4 = r0.f335953e
            int r1 = r1.f335921a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Object r4 = r4.get(r5)
            androidx.lifecycle.j0 r4 = (androidx.lifecycle.j0) r4
            if (r4 == 0) goto L33
            java.lang.Object r5 = r4.getValue()
            qe0.o r5 = (qe0.o) r5
            if (r5 == 0) goto L33
            boolean r5 = r5.f335922b
            r6 = 1
            if (r5 != r6) goto L33
            goto L34
        L33:
            r6 = r2
        L34:
            if (r6 == 0) goto L3e
            qe0.o r5 = new qe0.o
            r5.<init>(r1, r2)
            r4.postValue(r5)
        L3e:
            r0.K3()
            androidx.lifecycle.j0 r1 = new androidx.lifecycle.j0
            r1.<init>()
            r0.f335955g = r1
            androidx.lifecycle.j0 r1 = new androidx.lifecycle.j0
            r1.<init>()
            r0.f335956h = r1
            qe0.z r1 = new qe0.z
            r1.<init>()
            r0.f335957i = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            kotlinx.coroutines.flow.i2 r1 = kotlinx.coroutines.flow.h3.a(r1)
            r0.f335958m = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            kotlinx.coroutines.flow.i2 r1 = kotlinx.coroutines.flow.h3.a(r1)
            r0.f335959n = r1
            r0.f335960o = r3
            r0.f335964s = r2
            r0.f335965t = r2
            r0.f335962q = r2
            r0.f335963r = r2
            super.onDetach()
            java.lang.String r0 = "MicroMsg.ImproveBaseEditPhotoLayout"
            java.lang.String r1 = "onDetach"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            lp1.f r0 = lp1.g.f299044a
            long r1 = r7.getBrowserTimeMs()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            jp1.u r2 = jp1.u.f281697e
            java.lang.String r3 = "SnsPublishProcess"
            java.lang.String r4 = "mediaEditPageStaytime_"
            r0.j(r3, r4, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout.onDetach():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00da  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout.q(fn0.b):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterLifeCyclePluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        m2.j("MicroMsg.ImproveBaseEditPhotoLayout", "release", null);
        u0 stateModel = getStateModel();
        stateModel.getClass();
        m2.j("MicroMsg.ImproveEditPhotoStateModel", "release", null);
        y0.e(stateModel.f335961p, null, 1, null);
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }
}
