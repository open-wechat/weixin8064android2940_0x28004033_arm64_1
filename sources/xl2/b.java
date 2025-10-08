package xl2;

import cl2.k;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.sdk.platformtools.m2;
import h42.s;
import org.json.JSONException;
import wq4.mj;

/* loaded from: classes2.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f424684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f424685e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderHomeSlideProfileUI f424686f;

    public b(h42.a aVar, c cVar, FinderHomeSlideProfileUI finderHomeSlideProfileUI) {
        this.f424684d = aVar;
        this.f424685e = cVar;
        this.f424686f = finderHomeSlideProfileUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        h42.a aVar = this.f424684d;
        int i16 = ((s) aVar).f258965d;
        FinderHomeSlideProfileUI finderHomeSlideProfileUI = this.f424686f;
        c cVar = this.f424685e;
        if ((i16 == 6 && cVar.f424688h == 0) || ((s) aVar).f258965d == 0) {
            if (cVar.f424688h != ((s) aVar).f258972k && finderHomeSlideProfileUI.X6()) {
                m2.j("FinderHomeSlideProfileUI", "selected change, feed: " + ((s) aVar).f258972k, null);
                cVar.f424688h = ((s) aVar).f258972k;
                FinderItem finderItemH = k.f24702a.h(((s) aVar).f258972k);
                if (finderItemH != null) {
                    finderHomeSlideProfileUI.U6(finderItemH);
                    return;
                }
                return;
            }
            return;
        }
        if (((s) aVar).f258965d == 5 && ((s) aVar).f258972k == cVar.f424688h && !finderHomeSlideProfileUI.f122081r) {
            m2.j("FinderHomeSlideProfileUI", "try update Biz", null);
            FinderItem finderItemH2 = k.f24702a.h(((s) aVar).f258972k);
            if (finderItemH2 != null) {
                mj bizInfo = finderItemH2.getBizInfo();
                boolean z16 = false;
                if (bizInfo != null) {
                    FinderItem finderItem = finderHomeSlideProfileUI.f122080q;
                    if (bizInfo.compareContent(finderItem != null ? finderItem.getBizInfo() : null)) {
                        z16 = true;
                    }
                }
                if (z16) {
                    return;
                }
                m2.j("FinderHomeSlideProfileUI", "real update Biz", null);
                finderHomeSlideProfileUI.U6(finderItemH2);
            }
        }
    }
}
