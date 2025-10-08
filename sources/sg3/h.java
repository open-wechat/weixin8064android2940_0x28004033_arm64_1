package sg3;

import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.sk0;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f356025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356026e;

    public h(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI, LinkedList linkedList) {
        this.f356026e = facingCreateChatRoomAllInOneUI;
        this.f356025d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356026e;
        LinkedList linkedList = facingCreateChatRoomAllInOneUI.A;
        if (linkedList != null) {
            linkedList.clear();
        }
        HashMap map = facingCreateChatRoomAllInOneUI.f145561z;
        if (map != null) {
            map.clear();
        }
        LinkedList linkedList2 = this.f356025d;
        if (linkedList2 != null && linkedList2.size() > 0) {
            int size = linkedList2.size();
            for (int i16 = 0; i16 < size; i16++) {
                sk0 sk0Var = (sk0) linkedList2.get(i16);
                if (!x8.K0(sk0Var.f409944e)) {
                    facingCreateChatRoomAllInOneUI.f145561z.put(sk0Var.f409944e, sk0Var);
                }
            }
        }
        int size2 = facingCreateChatRoomAllInOneUI.f145559y.size();
        for (int i17 = 0; i17 < size2; i17++) {
            sk0 sk0Var2 = (sk0) facingCreateChatRoomAllInOneUI.f145559y.get(i17);
            if (facingCreateChatRoomAllInOneUI.f145561z.containsKey(sk0Var2.f409944e)) {
                facingCreateChatRoomAllInOneUI.f145561z.remove(sk0Var2.f409944e);
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(sk0Var2.f409944e);
                sb6.append("");
            }
        }
        HashMap map2 = facingCreateChatRoomAllInOneUI.f145561z;
        if (map2 != null && map2.size() > 0) {
            Iterator it = facingCreateChatRoomAllInOneUI.f145561z.entrySet().iterator();
            while (it.hasNext()) {
                sk0 sk0Var3 = (sk0) ((Map.Entry) it.next()).getValue();
                facingCreateChatRoomAllInOneUI.A.add(sk0Var3);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(sk0Var3.f409944e);
                sb7.append("");
            }
        }
        facingCreateChatRoomAllInOneUI.f145559y.addAll(facingCreateChatRoomAllInOneUI.A);
        facingCreateChatRoomAllInOneUI.Q.sendEmptyMessage(10001);
    }
}
