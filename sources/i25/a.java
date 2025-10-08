package i25;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.mmec.NewCardPackageTipPreference;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import wq4.f96;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewCardPackageTipPreference f266487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(NewCardPackageTipPreference newCardPackageTipPreference) {
        super(1);
        this.f266487d = newCardPackageTipPreference;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        if (aVar != null) {
            StringBuilder sb6 = new StringBuilder("[onRedDotNotify] view=");
            NewCardPackageTipPreference newCardPackageTipPreference = this.f266487d;
            sb6.append(newCardPackageTipPreference.O1 != null);
            sb6.append(" isShow=");
            boolean z16 = aVar.f99557a;
            sb6.append(z16);
            sb6.append(" path=");
            sb6.append(aVar.f99561e);
            sb6.append(" showType=");
            kr2 kr2Var = aVar.f99558b;
            sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null);
            sb6.append(" uuid=");
            ra raVar = aVar.f99559c;
            sb6.append(raVar != null ? raVar.field_tips_uuid : null);
            m2.j("NewCardPackageTipPreference", sb6.toString(), null);
            if (newCardPackageTipPreference.O1 != null) {
                if (o.b(aVar.f99561e, "Card.Entrance.Left")) {
                    if (kr2Var != null && kr2Var.f403372d == 1) {
                        newCardPackageTipPreference.i(z16);
                    }
                } else if (o.b(aVar.f99561e, "Card.Entrance.Right")) {
                    if (kr2Var != null && kr2Var.f403372d == 3) {
                        f96 f96Var = new f96();
                        f96Var.f398895e = kr2Var != null ? kr2Var.f403374f : null;
                        f96Var.f398907t = raVar != null ? raVar.field_tips_uuid : null;
                        newCardPackageTipPreference.d1(aVar.f99557a, f96Var, 6, true, false, false, false, 0);
                    } else if (!z16) {
                        newCardPackageTipPreference.i(false);
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
