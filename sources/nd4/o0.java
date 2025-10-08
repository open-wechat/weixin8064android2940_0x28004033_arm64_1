package nd4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class o0 {

    /* renamed from: a, reason: collision with root package name */
    public int f310485a;

    /* renamed from: b, reason: collision with root package name */
    public Map f310486b;

    public o0(int i16) {
        this.f310485a = i16;
    }

    public void a(int i16, int i17, int i18) {
        Map map;
        if (this.f310486b == null) {
            this.f310486b = new HashMap();
        }
        if (this.f310486b.containsKey(Integer.valueOf(i16))) {
            map = (Map) this.f310486b.get(Integer.valueOf(i16));
        } else {
            map = new HashMap();
            this.f310486b.put(Integer.valueOf(i16), map);
        }
        map.put(Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public boolean b(int i16) {
        Map map = this.f310486b;
        if (map != null) {
            if (((HashMap) map).containsKey(Integer.valueOf(this.f310485a))) {
                if (((Map) ((HashMap) this.f310486b).get(Integer.valueOf(this.f310485a))).containsKey(Integer.valueOf(i16))) {
                    return true;
                }
                m2.e("MicroMsg.Voip.VoipStateMachine", "state: %s don't contain rule for action: %s", n0.d(this.f310485a), n0.d(i16));
                return false;
            }
        }
        m2.e("MicroMsg.Voip.VoipStateMachine", "no rule for state: %s", n0.d(this.f310485a));
        return false;
    }
}
