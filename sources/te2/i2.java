package te2;

import android.content.res.Resources;
import com.tencent.mm.ui.widget.dialog.o3;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363954d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(o2 o2Var) {
        super(2);
        this.f363954d = o2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        f fVar;
        b bVar = (b) obj;
        int iIntValue = ((Number) obj2).intValue();
        o2 o2Var = this.f363954d;
        if (bVar != null && (fVar = o2Var.f363997f) != null) {
            ((x0) fVar).J(bVar.f363867c);
        }
        o3 o3Var = o2Var.M;
        if (o3Var != null) {
            o3Var.z();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", "choosePrizeSource " + bVar + ", pos:" + iIntValue, null);
        return oh5.f0.f319900a;
    }
}
