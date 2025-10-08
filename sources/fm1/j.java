package fm1;

import android.text.TextUtils;
import com.tencent.mm.plugin.card.model.CardInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final Map f231691a;

    /* renamed from: b, reason: collision with root package name */
    public CardInfo f231692b;

    public j() {
        HashMap map = new HashMap();
        this.f231691a = map;
        this.f231692b = null;
        map.clear();
    }

    public Object a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map map = this.f231691a;
        if (((HashMap) map).containsKey(str)) {
            return ((HashMap) map).get(str);
        }
        return null;
    }

    public void b(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((HashMap) this.f231691a).put(str, obj);
    }
}
