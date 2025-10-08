package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.MoreStickerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0 implements yu1.c {

    /* renamed from: a */
    public final /* synthetic */ MoreStickerView f224187a;

    public o0(MoreStickerView moreStickerView) {
        this.f224187a = moreStickerView;
    }

    @Override // yu1.c
    public void a(int i16, int i17) {
        this.f224187a.f93143y.notifyItemRangeChanged(i16, i17);
    }

    @Override // yu1.c
    public void b(List lensList) {
        kotlin.jvm.internal.o.g(lensList, "lensList");
        MoreStickerView moreStickerView = this.f224187a;
        dv1.f fVar = moreStickerView.f93143y;
        fVar.getClass();
        m2.j("MicroMsg.MoreStickerAdapter", "update: " + lensList.size(), null);
        ArrayList arrayList = fVar.f216475d;
        arrayList.clear();
        arrayList.addAll(lensList);
        if (moreStickerView.C) {
            moreStickerView.f93141w.postDelayed(new n0(moreStickerView), 300L);
            moreStickerView.C = false;
        }
    }

    @Override // yu1.c
    public void c(int i16, int i17) {
        this.f224187a.f93143y.notifyItemRangeInserted(i16, i17);
    }

    @Override // yu1.c
    public void d(int i16, int i17) {
        this.f224187a.f93143y.notifyItemRangeRemoved(i16, i17);
    }

    @Override // yu1.c
    public void onMove(int i16, int i17) {
        this.f224187a.f93143y.notifyItemMoved(i16, i17);
    }
}
