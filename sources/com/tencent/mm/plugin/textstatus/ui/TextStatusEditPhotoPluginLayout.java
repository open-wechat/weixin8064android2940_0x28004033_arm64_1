package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordEditPhotoPluginLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0015\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "setOutputSize", "", "getLayoutId", "Landroid/widget/RelativeLayout;", ExifInterface.LONGITUDE_EAST, "Loh5/g;", "getSinghtBtnContainer", "()Landroid/widget/RelativeLayout;", "singhtBtnContainer", "Landroid/view/View;", "F", "getRevertBtn", "()Landroid/view/View;", "revertBtn", "G", "getSendBtn", "sendBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class TextStatusEditPhotoPluginLayout extends RecordEditPhotoPluginLayout {
    public static final /* synthetic */ int H = 0;

    /* renamed from: E, reason: from kotlin metadata */
    public final oh5.g singhtBtnContainer;

    /* renamed from: F, reason: from kotlin metadata */
    public final oh5.g revertBtn;

    /* renamed from: G, reason: from kotlin metadata */
    public final oh5.g sendBtn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusEditPhotoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.singhtBtnContainer = oh5.h.a(new sa(this));
        this.revertBtn = oh5.h.a(new qa(this));
        this.sendBtn = oh5.h.a(new ra(this));
    }

    private final View getRevertBtn() {
        Object value = ((oh5.n) this.revertBtn).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getSendBtn() {
        Object value = ((oh5.n) this.sendBtn).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    private final RelativeLayout getSinghtBtnContainer() {
        Object value = ((oh5.n) this.singhtBtnContainer).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    private final void setOutputSize(String str) throws Throwable {
        int i16;
        int i17;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.sdk.platformtools.x.F(str, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusEditPhotoPluginLayout", "setOutputSize getOption error. path:" + str, null);
            return;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_text_state_image_size, 1920);
        int i18 = options.outWidth;
        int i19 = options.outHeight;
        if (i18 > i19) {
            i17 = (i19 * iSa) / i18;
            i16 = iSa;
        } else {
            i16 = (i18 * iSa) / i19;
            i17 = iSa;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusEditPhotoPluginLayout", "setOutputSize config[" + iSa + "] origin[" + options.outWidth + ',' + options.outHeight + "] target[" + i16 + ',' + i17 + ']', null);
        qq4.q qVar = getEditPhotoWrapper().f290184o;
        if (qVar != null) {
            ((qq4.n) qVar).w(i16, i17);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout
    public int getLayoutId() {
        return R.layout.czz;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        super.onAttach();
        View view = getEditFinishPlugin().f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordEditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(fn0.b bVar) throws Throwable {
        getEditPencilPlugin().f290295g.setVisibility(4);
        getAddEmojiPlugin().setVisibility(4);
        getEditAddTextPlugin().setVisibility(4);
        getEditCropPhotoPlugin().f290283d.setVisibility(4);
        getBackToRecordPlugin().setVisibility(4);
        getSinghtBtnContainer().setVisibility(0);
        getRevertBtn().setOnClickListener(new oa(this));
        getSendBtn().setOnClickListener(new pa(this));
        super.q(bVar);
        kotlin.jvm.internal.o.d(bVar);
        setOutputSize(bVar.f231932j);
    }
}
