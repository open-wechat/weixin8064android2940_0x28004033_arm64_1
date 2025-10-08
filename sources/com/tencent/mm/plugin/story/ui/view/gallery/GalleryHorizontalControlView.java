package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.layout.IndicatorLayoutManager;
import com.tencent.mm.ui.nk;
import g24.b;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000b\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\u000b\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryHorizontalControlView;", "Landroid/widget/FrameLayout;", "", "position", "Loh5/f0;", "setSelection", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GalleryHorizontalControlView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f162156d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f162157e;

    /* renamed from: f, reason: collision with root package name */
    public final b f162158f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryHorizontalControlView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f162156d = new ArrayList();
        View.inflate(context, R.layout.cwj, this);
        View viewFindViewById = findViewById(R.id.nnt);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f162157e = recyclerView;
        recyclerView.setLayoutManager(new IndicatorLayoutManager(context, 0, false));
        b bVar = new b();
        this.f162158f = bVar;
        recyclerView.setAdapter(bVar);
        recyclerView.setFocusable(false);
        recyclerView.setVisibility(8);
        setPadding(0, 0, 0, nk.c(context));
    }

    public final void a(List items) {
        o.g(items, "items");
        ArrayList items2 = this.f162156d;
        items2.clear();
        items2.addAll(items);
        b bVar = this.f162158f;
        bVar.getClass();
        o.g(items2, "items");
        ArrayList arrayList = bVar.f235236e;
        arrayList.clear();
        arrayList.addAll(items2);
        bVar.notifyDataSetChanged();
        int size = items2.size();
        RecyclerView recyclerView = this.f162157e;
        if (size <= 1) {
            recyclerView.setVisibility(8);
        } else {
            recyclerView.setVisibility(0);
        }
    }

    public final void setSelection(int i16) {
        b bVar = this.f162158f;
        int i17 = bVar.f235235d;
        if (i17 != i16) {
            bVar.notifyItemChanged(i17);
            bVar.f235235d = i16;
            bVar.notifyItemChanged(i16);
        }
        RecyclerView recyclerView = this.f162157e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryHorizontalControlView", "setSelection", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        a.f(recyclerView, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryHorizontalControlView", "setSelection", "(I)V", "Undefined", "scrollToPosition", "(I)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GalleryHorizontalControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
