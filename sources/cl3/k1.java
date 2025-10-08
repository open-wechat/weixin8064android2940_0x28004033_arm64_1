package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerItemSettingUI;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerItemSettingUI f24864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(RepairerItemSettingUI repairerItemSettingUI) {
        super(1);
        this.f24864d = repairerItemSettingUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ol3.b state = (ol3.b) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof ol3.a)) {
            String str = ((ol3.a) dVar).f320519b.f394670e;
            if (str == null) {
                str = "";
            }
            this.f24864d.setMMTitle(str);
        }
        return oh5.f0.f319900a;
    }
}
