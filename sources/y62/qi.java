package y62;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.FakeEditText;

/* loaded from: classes3.dex */
public final class qi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f431541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(ti tiVar) {
        super(1);
        this.f431541d = tiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ti tiVar = this.f431541d;
        if (zBooleanValue) {
            RelativeLayout relativeLayout = tiVar.f431807o;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            FakeEditText fakeEditText = tiVar.f431818z;
            if (fakeEditText != null) {
                fakeEditText.setVisibility(0);
            }
            Object obj2 = tiVar.A.get(0);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            tiVar.S3((TextView) obj2);
            ti.N3(tiVar);
        } else {
            FakeEditText fakeEditText2 = tiVar.f431818z;
            if (fakeEditText2 != null) {
                fakeEditText2.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = tiVar.f431807o;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
