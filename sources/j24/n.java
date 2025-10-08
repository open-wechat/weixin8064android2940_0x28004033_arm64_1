package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f276363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(0);
        this.f276363d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f276363d;
        w wVar = pVar.f276382c;
        GalleryRecyclerView galleryRecyclerView = pVar.f276381b;
        wVar.b(galleryRecyclerView);
        x3.l(pVar.f276385f);
        pVar.f276380a.removeView(pVar.f276386g);
        galleryRecyclerView.U0(pVar.f276384e);
        return oh5.f0.f319900a;
    }
}
