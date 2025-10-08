package wh1;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class p implements l {

    /* renamed from: a, reason: collision with root package name */
    public final Map f392051a = new HashMap();

    public p(n nVar) {
    }

    @Override // wh1.l
    public boolean a(Context context, BallInfo ballInfo) {
        l lVar = (l) ((HashMap) this.f392051a).get(Integer.valueOf(ballInfo.f87634d));
        if (lVar == null) {
            return false;
        }
        return lVar.a(context, ballInfo);
    }

    @Override // wh1.l
    public boolean b(TextView textView, BallInfo ballInfo) {
        l lVar = (l) ((HashMap) this.f392051a).get(Integer.valueOf(ballInfo.f87634d));
        if (lVar == null) {
            return false;
        }
        return lVar.b(textView, ballInfo);
    }
}
