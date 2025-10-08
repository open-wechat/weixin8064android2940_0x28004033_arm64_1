package com.tencent.mm.plugin.vlog.ui.video.textstatus;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.video.improve.ImproveEditorVideoCompositionPluginLayout;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import tc4.b;
import tc4.c;
import tc4.d;
import tc4.e;
import tc4.f;
import ui3.y;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout;", "Lcom/tencent/mm/plugin/vlog/ui/video/improve/ImproveEditorVideoCompositionPluginLayout;", "", "getLayoutId", "Landroid/widget/RelativeLayout;", "p0", "Loh5/g;", "getSinghtBtnContainer", "()Landroid/widget/RelativeLayout;", "singhtBtnContainer", "Landroid/view/View;", "x0", "getRevertBtn", "()Landroid/view/View;", "revertBtn", "y0", "getSendBtn", "sendBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RecordTextStatusEditVideoPluginLayout extends ImproveEditorVideoCompositionPluginLayout {

    /* renamed from: l1, reason: collision with root package name */
    public static final /* synthetic */ int f166051l1 = 0;

    /* renamed from: p0, reason: collision with root package name and from kotlin metadata */
    public final g singhtBtnContainer;

    /* renamed from: x0, reason: collision with root package name and from kotlin metadata */
    public final g revertBtn;

    /* renamed from: y0, reason: collision with root package name and from kotlin metadata */
    public final g sendBtn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordTextStatusEditVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.singhtBtnContainer = h.a(new d(this));
        this.revertBtn = h.a(new b(this));
        this.sendBtn = h.a(new c(this));
    }

    private final View getRevertBtn() {
        Object value = ((n) this.revertBtn).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getSendBtn() {
        Object value = ((n) this.sendBtn).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final RelativeLayout getSinghtBtnContainer() {
        Object value = ((n) this.singhtBtnContainer).getValue();
        o.f(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public int getLayoutId() {
        return R.layout.d0i;
    }

    @Override // com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    public void l(y status, Bundle bundle) throws JSONException {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 63) {
            super.l(y.f373248u1, bundle);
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
        getRevertBtn().setOnClickListener(new e(this));
        getSendBtn().setOnClickListener(new f(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        super.onAttach();
        View view = getEditFinishPlugin().f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.vlog.ui.video.improve.ImproveEditorVideoCompositionPluginLayout, com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(fn0.b bVar) throws Resources.NotFoundException {
        getReMuxPlugin().f290250n = new tc4.a(bVar, this);
        getAddEmojiPlugin().setVisibility(4);
        getAddTextPlugin().setVisibility(4);
        getAddMusicPlugin().setVisibility(4);
        getCropVideoPlugin().f305532f.setVisibility(4);
        View view = getEditFinishPlugin().f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout", "setInvisiblePlugin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout", "setInvisiblePlugin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getBackToRecordPlugin().setVisibility(4);
        super.q(bVar);
    }
}
