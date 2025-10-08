package o80;

import android.os.Bundle;
import com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wk5.n0;

/* loaded from: classes4.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RevokeChattingLandingPageUIC f317297d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(RevokeChattingLandingPageUIC revokeChattingLandingPageUIC) {
        super(0);
        this.f317297d = revokeChattingLandingPageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        List keyList = RevokeChattingLandingPageUIC.f63844q;
        RevokeChattingLandingPageUIC revokeChattingLandingPageUIC = this.f317297d;
        revokeChattingLandingPageUIC.getClass();
        o.g(keyList, "keyList");
        String stringExtra = revokeChattingLandingPageUIC.getIntent().getStringExtra("KEY_CLICK_MSG_TALKER");
        if (!(stringExtra == null || n0.K(stringExtra))) {
            return stringExtra;
        }
        Iterator it = keyList.iterator();
        do {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            Bundle extras = revokeChattingLandingPageUIC.getIntent().getExtras();
            Object obj = extras != null ? extras.get(str2) : null;
            if ((obj instanceof String) && !n0.K((CharSequence) obj)) {
                str = (String) obj;
            }
        } while (!(!n0.K(str)));
        return str;
    }
}
