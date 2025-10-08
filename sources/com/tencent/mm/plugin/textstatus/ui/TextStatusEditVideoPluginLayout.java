package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditorVideoPluginLayoutNew;", "", "getLayoutId", "Landroid/widget/RelativeLayout;", "D", "Loh5/g;", "getSinghtBtnContainer", "()Landroid/widget/RelativeLayout;", "singhtBtnContainer", "Landroid/view/View;", ExifInterface.LONGITUDE_EAST, "getRevertBtn", "()Landroid/view/View;", "revertBtn", "F", "getSendBtn", "sendBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class TextStatusEditVideoPluginLayout extends EditorVideoPluginLayoutNew {
    public static final /* synthetic */ int G = 0;

    /* renamed from: D, reason: from kotlin metadata */
    public final oh5.g singhtBtnContainer;

    /* renamed from: E, reason: from kotlin metadata */
    public final oh5.g revertBtn;

    /* renamed from: F, reason: from kotlin metadata */
    public final oh5.g sendBtn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusEditVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.singhtBtnContainer = oh5.h.a(new wa(this));
        this.revertBtn = oh5.h.a(new ua(this));
        this.sendBtn = oh5.h.a(new va(this));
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

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public int getLayoutId() {
        return R.layout.d0i;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 63) {
            super.l(ui3.y.f373248u1, bundle);
            return;
        }
        if (iOrdinal != 66) {
            super.l(status, bundle);
            return;
        }
        super.l(status, bundle);
        if (!((bundle == null || bundle.getBoolean("PARAM_VIDEO_NEED_CROP")) ? false : true)) {
            getSinghtBtnContainer().setVisibility(4);
            return;
        }
        getSinghtBtnContainer().setVisibility(0);
        getRevertBtn().setOnClickListener(new xa(this));
        getSendBtn().setOnClickListener(new ya(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        super.onAttach();
        View view = getEditFinishPlugin().f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(fn0.b bVar) {
        getReMuxPlugin().f290250n = new ta(bVar, this);
        getAddEmojiPlugin().setVisibility(4);
        getAddTextPlugin().setVisibility(4);
        getAddMusicPlugin().setVisibility(4);
        getCropVideoPlugin().f305532f.setVisibility(4);
        View view = getEditFinishPlugin().f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout", "setInvisiblePlugin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout", "setInvisiblePlugin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getBackToRecordPlugin().setVisibility(4);
        super.q(bVar);
    }
}
