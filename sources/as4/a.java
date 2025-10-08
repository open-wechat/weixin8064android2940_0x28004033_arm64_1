package as4;

import com.tencent.mm.repairer.config.profile.RepairerConfigSendCardFromCard;
import kotlin.jvm.internal.q;
import qy1.d;

/* loaded from: classes7.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public static final a f9014d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(d.g().c(new RepairerConfigSendCardFromCard()) == 1);
    }
}
