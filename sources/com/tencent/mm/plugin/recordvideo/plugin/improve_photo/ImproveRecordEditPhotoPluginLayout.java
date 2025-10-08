package com.tencent.mm.plugin.recordvideo.plugin.improve_photo;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import fn0.b;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pi3.f3;
import pi3.g3;
import pi3.h3;
import pi3.i3;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveBaseEditPhotoLayout;", "Landroid/view/View;", "s", "Loh5/g;", "getTopLayout", "()Landroid/view/View;", "topLayout", "t", "getFuncBottomParent", "funcBottomParent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ImproveRecordEditPhotoPluginLayout extends ImproveBaseEditPhotoLayout {

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final g topLayout;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public final g funcBottomParent;

    /* renamed from: u, reason: collision with root package name */
    public int f146547u;

    /* renamed from: v, reason: collision with root package name */
    public int f146548v;

    /* renamed from: w, reason: collision with root package name */
    public final float f146549w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveRecordEditPhotoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.topLayout = h.a(new i3(this));
        this.funcBottomParent = h.a(new f3(this));
        this.f146547u = -1;
        this.f146548v = -1;
        this.f146549w = 0.8f;
        View funcBottomParent = getFuncBottomParent();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        a.d(funcBottomParent, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        funcBottomParent.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(funcBottomParent, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View topLayout = getTopLayout();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        a.d(topLayout, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        topLayout.setAlpha(((Float) arrayList2.get(0)).floatValue());
        a.f(topLayout, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getFuncBottomParent() {
        Object value = ((n) this.funcBottomParent).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getTopLayout() {
        Object value = ((n) this.topLayout).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) throws IOException {
        RecordConfigProvider configProvider = getConfigProvider();
        Bundle bundle = configProvider != null ? configProvider.M : null;
        if (bundle != null) {
            int i16 = bundle.getInt("key_preview_location_type", -1);
            int i17 = bundle.getInt("key_preview_margin_top", -1);
            int i18 = bundle.getInt("key_back_margin_top", -1);
            int i19 = bundle.getInt("key_edit_control_margin_bottom", -1);
            m2.j("MicroMsg.ImproveRecordEditPhotoPluginLayout", "changeUILocation >> previewLocationType: " + i16 + ", previewMarginTop: " + i17 + ", closeMarginTop: " + i18 + ", editControlMarginBottom: " + i19, null);
            if (i16 != -1 && i17 != -1 && i18 != -1 && i19 != -1) {
                ViewGroup.LayoutParams layoutParams = getTopLayout().getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (i18 > 0) {
                    layoutParams2.topMargin = i18;
                    getTopLayout().setLayoutParams(layoutParams2);
                }
                ViewGroup.LayoutParams layoutParams3 = getFuncBottomParent().getLayoutParams();
                o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                int iA = i19 - lk.a(getContext(), 9);
                m2.j("MicroMsg.ImproveRecordEditPhotoPluginLayout", "changeEditControlLocation >> " + i19 + ", " + iA, null);
                if (iA > 0) {
                    layoutParams4.bottomMargin = iA;
                    getFuncBottomParent().setLayoutParams(layoutParams4);
                }
                if (i16 != 2) {
                    this.f146547u = i16;
                    this.f146548v = i17;
                } else {
                    this.f146547u = i16;
                    this.f146548v = -1;
                }
            }
        }
        getFuncBottomParent().post(new g3(this));
        getTopLayout().post(new h3(this));
        if (this.f146547u != -1) {
            getPreviewPlugin().f327661v = this.f146548v;
        }
        getPreviewPlugin().f327660u = this.f146549w;
        super.q(bVar);
    }
}
