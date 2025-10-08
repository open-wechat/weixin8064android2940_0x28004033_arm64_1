package com.tencent.mm.plugin.luckymoney.story;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class d1 implements n3 {

    /* renamed from: d */
    public final /* synthetic */ EnvelopeStoryViewPager f137156d;

    public d1(EnvelopeStoryViewPager envelopeStoryViewPager) {
        this.f137156d = envelopeStoryViewPager;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        EnvelopeStoryViewPager envelopeStoryViewPager = this.f137156d;
        if (envelopeStoryViewPager.getNeedLoopPlay()) {
            envelopeStoryViewPager.setFirstLoopPlay(false);
            if (it.what == 1) {
                int currentPosition = envelopeStoryViewPager.getCurrentPosition() + 1;
                WxRecyclerAdapter wxRecyclerAdapter = envelopeStoryViewPager.f137124e2;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("storyDataAdapter");
                    throw null;
                }
                wxRecyclerAdapter.getItemCount();
                WxRecyclerAdapter wxRecyclerAdapter2 = envelopeStoryViewPager.f137124e2;
                if (wxRecyclerAdapter2 == null) {
                    kotlin.jvm.internal.o.o("storyDataAdapter");
                    throw null;
                }
                if (currentPosition < wxRecyclerAdapter2.getItemCount()) {
                    EnvelopeStoryViewPager envelopeStoryViewPager2 = this.f137156d;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(currentPosition));
                    Collections.reverse(arrayList);
                    ie0.a.d(envelopeStoryViewPager2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryViewPager$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "smoothScrollToPosition", "(I)V");
                    envelopeStoryViewPager2.b1(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(envelopeStoryViewPager2, "com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryViewPager$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "smoothScrollToPosition", "(I)V");
                } else {
                    WxRecyclerAdapter wxRecyclerAdapter3 = envelopeStoryViewPager.f137124e2;
                    if (wxRecyclerAdapter3 == null) {
                        kotlin.jvm.internal.o.o("storyDataAdapter");
                        throw null;
                    }
                    if (currentPosition == wxRecyclerAdapter3.getItemCount()) {
                        EnvelopeStoryViewPager envelopeStoryViewPager3 = this.f137156d;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(envelopeStoryViewPager3, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryViewPager$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "scrollToPosition", "(I)V");
                        envelopeStoryViewPager3.Z0(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(envelopeStoryViewPager3, "com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryViewPager$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "scrollToPosition", "(I)V");
                    }
                }
            }
        }
        return true;
    }
}
