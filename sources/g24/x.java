package g24;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryItemView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x extends c2 {

    /* renamed from: d */
    public final int f235296d;

    /* renamed from: e */
    public final int f235297e;

    /* renamed from: f */
    public final ArrayList f235298f = new ArrayList();

    /* renamed from: g */
    public boolean f235299g;

    public x(int i16, int i17) {
        this.f235296d = i16;
        this.f235297e = i17;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235298f.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x035e  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r28, int r29) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g24.x.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        m2.j("MicroMsg.StoryGalleryAdapter", "onCreateViewHolder " + this, null);
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        StoryGalleryItemView storyGalleryItemView = new StoryGalleryItemView(context, null, 0);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.width = this.f235296d;
        layoutParams.height = this.f235297e;
        storyGalleryItemView.setLayoutParams(layoutParams);
        return new y(storyGalleryItemView);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 h3Var) {
        y holder = (y) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MicroMsg.StoryGalleryAdapter", "onViewAttachedToWindow " + this, null);
        super.onViewAttachedToWindow(holder);
        holder.h();
    }
}
