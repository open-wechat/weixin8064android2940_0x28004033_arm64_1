package com.tencent.mm.plugin.emojicapture.ui.capture;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import ev1.r0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ou4.j;
import pu4.i;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\f\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame;", "Landroid/widget/FrameLayout;", "", "selected", "Loh5/f0;", "setSelected", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerSelectFrame extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f93145d;

    /* renamed from: e, reason: collision with root package name */
    public final int f93146e;

    /* renamed from: f, reason: collision with root package name */
    public final View f93147f;

    /* renamed from: g, reason: collision with root package name */
    public final View f93148g;

    /* renamed from: h, reason: collision with root package name */
    public String f93149h;

    /* renamed from: i, reason: collision with root package name */
    public final r0 f93150i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSelectFrame(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93145d = R.drawable.emoji_sticker_select_frame_loading;
        this.f93146e = R.drawable.emoji_sticker_select_frame;
        this.f93150i = new r0(this);
        View.inflate(context, R.layout.a7i, this);
        View viewFindViewById = findViewById(R.id.ddz);
        o.f(viewFindViewById, "findViewById(...)");
        this.f93147f = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40803de0);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f93148g = viewFindViewById2;
    }

    public final void a(String lensId) {
        this.f93149h = lensId;
        boolean z16 = lensId == null || lensId.length() == 0;
        int i16 = this.f93146e;
        View view = this.f93147f;
        if (z16) {
            view.setBackgroundResource(i16);
            View view2 = this.f93148g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "bindLensId", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "bindLensId", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        i iVar = i.f330806a;
        o.g(lensId, "lensId");
        if (j.f322567l.a(iVar.b(lensId))) {
            view.setBackgroundResource(i16);
            View view3 = this.f93148g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "bindLensId", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "bindLensId", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        view.setBackgroundResource(this.f93145d);
        View view4 = this.f93148g;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "bindLensId", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view4, "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "bindLensId", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i.f330806a.f(this.f93150i);
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        super.setSelected(z16);
        r0 r0Var = this.f93150i;
        if (z16) {
            i.f330806a.e(r0Var);
            setVisibility(0);
        } else {
            i.f330806a.f(r0Var);
            setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerSelectFrame(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
