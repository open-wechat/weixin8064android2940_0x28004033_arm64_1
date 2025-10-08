package vx0;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes7.dex */
public class b implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f387059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f387060e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h7 f387061f;

    public b(LinkedList linkedList, h hVar, h7 h7Var) {
        this.f387059d = linkedList;
        this.f387060e = hVar;
        this.f387061f = h7Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        LinkedList linkedList = this.f387059d;
        int size = linkedList.size() < 25 ? linkedList.size() : 25;
        linkedList.size();
        h hVar = this.f387060e;
        if (size == 0) {
            if (hVar != null) {
                hVar.a(2);
            }
            m2.j("OpenIMChatRoomContactLogic", "updateMemberDetail update ctg done loopCount is 0", null);
            return false;
        }
        System.currentTimeMillis();
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        for (int i16 = 0; i16 < size; i16++) {
            Pair pair = (Pair) linkedList.poll();
            ((o3) this.f387061f).o0((String) pair.first, (d3) pair.second);
        }
        j1.u().f345459f.h(jB);
        System.currentTimeMillis();
        if (!linkedList.isEmpty()) {
            return true;
        }
        if (hVar != null) {
            hVar.a(2);
        }
        m2.j("OpenIMChatRoomContactLogic", "updateMemberDetail update ctg done updateList is empty", null);
        return false;
    }
}
