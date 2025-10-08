package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.r2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.r16;

/* loaded from: classes10.dex */
public class g0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137170e;

    public g0(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137170e = envelopeAppBarLayout;
    }

    @Override // c75.r
    public int e() {
        return R.layout.bu_;
    }

    @Override // c75.r
    public void h(c75.s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) {
        h0 h0Var = (h0) s0Var.f20435i;
        r16 r16Var = h0Var.f137186d;
        int i18 = r16Var.f408645d;
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137170e;
        if (i18 == 1) {
            ImageView imageView = (ImageView) s0Var.n(R.id.j09);
            imageView.setTag(R.id.nwn, "1");
            imageView.setImportantForAccessibility(1);
            imageView.setImageBitmap(null);
            View viewN = s0Var.n(R.id.j0a);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryDetailConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryDetailConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s0Var.n(R.id.j0a).setTag(R.id.j1c, r16Var.f408646e);
            ((r2) ((i13.f) bv4.n0.c(i13.f.class))).Sa(imageView, r16Var.f408646e, r16Var.f408647f, envelopeAppBarLayout.f137105y1, envelopeAppBarLayout.f137084l1, envelopeAppBarLayout.f137104y0, false, 40, new e0(this, s0Var, r16Var), h0Var.f137189g, 4, h0Var.f137190h);
            s0Var.s(R.id.j0c, 8);
            return;
        }
        View viewN2 = s0Var.n(R.id.j0a);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryDetailConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$StoryDetailConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h0Var.a();
        new FrameLayout.LayoutParams(h0Var.f137187e, h0Var.f137188f).gravity = 17;
        s0Var.s(R.id.j7k, 4);
        s0Var.s(R.id.j0d, 8);
        ImageView imageView2 = (ImageView) s0Var.n(R.id.j09);
        imageView2.setTag(R.id.nwn, "2");
        imageView2.setImportantForAccessibility(2);
        imageView2.setImageBitmap(null);
        ((r2) ((i13.f) bv4.n0.c(i13.f.class))).Sa(imageView2, r16Var.f408650i, r16Var.f408651m, envelopeAppBarLayout.f137105y1, envelopeAppBarLayout.f137084l1, envelopeAppBarLayout.f137104y0, false, 0, null, h0Var.f137189g, 5, h0Var.f137190h);
        s0Var.s(R.id.j0c, 0);
        String strA = EnvelopeStoryVideoManager.a(r16Var.f408646e);
        String str = "MMVideo_" + r16Var.f408646e.hashCode();
        boolean z17 = EnvelopeStoryVideoManager.b().getInt(str, 0) == 1;
        if (w6.k(strA) || z17) {
            return;
        }
        if (EnvelopeStoryVideoManager.c(h0Var.f137189g, h0Var.f137191i)) {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "[static luckymoney resource] has local video", null);
        } else {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "preload video", null);
            EnvelopeStoryVideoManager.g(str, strA, r16Var.f408646e, r16Var.f408647f, true, null, new f0(this));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 s0Var, int i16) {
    }
}
