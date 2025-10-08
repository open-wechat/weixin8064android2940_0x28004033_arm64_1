package vx0;

import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.r0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes7.dex */
public class a implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f387056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f387057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f387058f;

    public a(LinkedList linkedList, h hVar, r0 r0Var) {
        this.f387056d = linkedList;
        this.f387057e = hVar;
        this.f387058f = r0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        LinkedList linkedList = this.f387056d;
        int size = linkedList.size() < 25 ? linkedList.size() : 25;
        linkedList.size();
        h hVar = this.f387057e;
        if (size == 0) {
            if (hVar != null) {
                hVar.a(1);
            }
            m2.j("OpenIMChatRoomContactLogic", "updateMemberDetail update img done loopCount is 0", null);
            return false;
        }
        if (linkedList.isEmpty()) {
            if (hVar != null) {
                hVar.a(1);
            }
            m2.j("OpenIMChatRoomContactLogic", "updateMemberDetail update img done newImgFlagList is empty", null);
            return false;
        }
        System.currentTimeMillis();
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        for (int i16 = 0; i16 < size; i16++) {
            q0 q0Var = (q0) linkedList.poll();
            if (q0Var == null) {
                break;
            }
            this.f387058f.x0(q0Var);
        }
        j1.u().f345459f.h(jB);
        System.currentTimeMillis();
        if (!linkedList.isEmpty()) {
            return true;
        }
        if (hVar != null) {
            hVar.a(1);
        }
        m2.j("OpenIMChatRoomContactLogic", "updateMemberDetail update img done newImgFlagList is empty", null);
        return false;
    }
}
