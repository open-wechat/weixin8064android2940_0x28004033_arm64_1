package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingTabsUI;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes10.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f292484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanChattingTabsUI f292485e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(VASCommonFragment vASCommonFragment, CleanChattingTabsUI cleanChattingTabsUI) {
        super(1);
        this.f292484d = vASCommonFragment;
        this.f292485e = cleanChattingTabsUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        VASActivity vASActivity = this.f292484d.f197740p;
        kotlin.jvm.internal.o.e(vASActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI");
        CleanChattingBaseUI cleanChattingBaseUI = (CleanChattingBaseUI) vASActivity;
        cleanChattingBaseUI.F = new t4(cleanChattingBaseUI, this.f292485e);
        return oh5.f0.f319900a;
    }
}
