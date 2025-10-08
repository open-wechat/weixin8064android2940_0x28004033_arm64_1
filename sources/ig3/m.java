package ig3;

import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabMsgFragment f269984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        super(1);
        this.f269984d = bizProfileTabMsgFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j(this.f269984d.f145272i, "user click topic arrow", null);
        if (zBooleanValue) {
            fg3.b bVar = new fg3.b();
            bVar.f229204a = 2002;
            bVar.f229205b = true;
            fg3.a.f229200a.a(bVar);
        }
        return oh5.f0.f319900a;
    }
}
