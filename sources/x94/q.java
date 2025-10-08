package x94;

import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421736d;

    public q(TopStoryBaseVideoUI topStoryBaseVideoUI) {
        this.f421736d = topStoryBaseVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421736d;
        e eVar = topStoryBaseVideoUI.f165157s;
        int iW = eVar.w();
        int itemCount = eVar.getItemCount();
        t0.o oVar = eVar.f421629e;
        int i16 = oVar.f360079g;
        Object[] objArr = oVar.f360078f;
        for (int i17 = 0; i17 < i16; i17++) {
            objArr[i17] = null;
        }
        oVar.f360079g = 0;
        oVar.f360076d = false;
        eVar.notifyItemRangeRemoved(itemCount - iW, iW);
        e eVar2 = topStoryBaseVideoUI.f165161w;
        int iW2 = eVar2.w();
        int itemCount2 = eVar2.getItemCount();
        t0.o oVar2 = eVar2.f421629e;
        int i18 = oVar2.f360079g;
        Object[] objArr2 = oVar2.f360078f;
        for (int i19 = 0; i19 < i18; i19++) {
            objArr2[i19] = null;
        }
        oVar2.f360079g = 0;
        oVar2.f360076d = false;
        eVar2.notifyItemRangeRemoved(itemCount2 - iW2, iW2);
    }
}
