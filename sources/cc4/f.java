package cc4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.EditSliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.thumb.EditFrameListView;

/* loaded from: classes13.dex */
public final class f extends c {

    /* renamed from: d */
    public final int f22858d;

    /* renamed from: e */
    public final int f22859e;

    /* renamed from: f */
    public final EditFrameListView f22860f;

    /* renamed from: g */
    public final EditSliderSeekBar f22861g;

    /* renamed from: h */
    public final /* synthetic */ h f22862h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, View itemView, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f22862h = hVar;
        this.f22858d = i16;
        this.f22859e = is4.a.b(itemView.getContext(), 8);
        View viewFindViewById = itemView.findViewById(R.id.gdt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f22860f = (EditFrameListView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.oi1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f22861g = (EditSliderSeekBar) viewFindViewById2;
    }

    @Override // cc4.c
    public void h(c1 trackInfo) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        EditFrameListView editFrameListView = this.f22860f;
        editFrameListView.f165932n = true;
        editFrameListView.f165933o = true;
        editFrameListView.f165934p = false;
        editFrameListView.f165935q = false;
        EditSliderSeekBar editSliderSeekBar = this.f22861g;
        editSliderSeekBar.setMaskColor(1999383596);
        editSliderSeekBar.setEnableHapticAtEdge(true);
        editFrameListView.a(trackInfo, this.f22858d, true, true);
        editSliderSeekBar.setOnSliderTouchListener(new e(trackInfo, this, true, true, this.f22862h));
        if (trackInfo.f22835i == this.f22862h.f22867f) {
            int showWidth = editFrameListView.getShowWidth();
            int i16 = this.f22859e;
            editSliderSeekBar.d(showWidth - (i16 * 2), editFrameListView.getMinWidth(), i16);
        } else {
            editSliderSeekBar.f140034e = false;
            editSliderSeekBar.f140035f = 0;
            editSliderSeekBar.f140036g = 0;
            editSliderSeekBar.f140039m.setBounds(0, 0, 0, 0);
            editSliderSeekBar.f140040n.setBounds(0, 0, 0, 0);
            editSliderSeekBar.invalidate();
        }
        View view = this.itemView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = editFrameListView.getValidWidth();
        view.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = editSliderSeekBar.getLayoutParams();
        layoutParams2.width = editFrameListView.getValidWidth();
        editSliderSeekBar.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = editFrameListView.getLayoutParams();
        layoutParams3.width = editFrameListView.getValidWidth();
        editFrameListView.setLayoutParams(layoutParams3);
    }

    @Override // cc4.c
    public void i() {
        EditFrameListView editFrameListView = this.f22860f;
        l65.k kVar = editFrameListView.f165940v;
        if (kVar != null) {
            kVar.destroy();
        }
        editFrameListView.f165940v = null;
    }

    @Override // cc4.c
    public void j(c1 trackInfo, boolean z16) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        int i16 = trackInfo.f22835i;
        int i17 = this.f22862h.f22867f;
        EditSliderSeekBar editSliderSeekBar = this.f22861g;
        if (i16 == i17) {
            int iB = is4.a.b(this.itemView.getContext(), 8);
            EditFrameListView editFrameListView = this.f22860f;
            if (editFrameListView.getShowWidth() > 0) {
                editSliderSeekBar.d(editFrameListView.getShowWidth() - (iB * 2), editFrameListView.getMinWidth(), iB);
                return;
            }
            return;
        }
        editSliderSeekBar.f140034e = false;
        editSliderSeekBar.f140035f = 0;
        editSliderSeekBar.f140036g = 0;
        editSliderSeekBar.f140039m.setBounds(0, 0, 0, 0);
        editSliderSeekBar.f140040n.setBounds(0, 0, 0, 0);
        editSliderSeekBar.invalidate();
    }
}
