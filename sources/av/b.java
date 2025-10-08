package av;

import com.tencent.wechat.mm.biz.l2;
import cv.a3;
import java.util.LinkedList;
import java.util.List;
import yt.p2;

@cv4.b
/* loaded from: classes8.dex */
public final class b extends bv4.w implements p2 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f9386d = oh5.h.a(a.f9368d);

    public List aa(int i16) {
        LinkedList<com.tencent.wechat.mm.biz.k2> linkedList;
        if (!cv.w0.f206343a.j()) {
            return new LinkedList();
        }
        com.tencent.wechat.mm.biz.r0 r0VarB = a3.f206169a.b();
        l2 l2VarB = r0VarB != null ? r0VarB.b(i16) : null;
        LinkedList linkedList2 = new LinkedList();
        if (l2VarB != null && (linkedList = l2VarB.f203293d) != null) {
            for (com.tencent.wechat.mm.biz.k2 k2Var : linkedList) {
                long j16 = k2Var.f203277d;
                String frameSetName = k2Var.f203278e;
                kotlin.jvm.internal.o.f(frameSetName, "frameSetName");
                String frameSetData = k2Var.f203279f;
                kotlin.jvm.internal.o.f(frameSetData, "frameSetData");
                int i17 = k2Var.f203280g;
                String cardId = k2Var.f203281h;
                kotlin.jvm.internal.o.f(cardId, "cardId");
                linkedList2.add(new bu0.l(j16, frameSetName, frameSetData, i17, cardId, k2Var.f203282i));
            }
        }
        return linkedList2;
    }

    public void da(int i16, String frameSetName, String frameSetData) {
        com.tencent.wechat.mm.biz.r0 r0VarB;
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        if (cv.w0.f206343a.j() && (r0VarB = a3.f206169a.b()) != null) {
            r0VarB.c(i16, frameSetName, frameSetData);
        }
    }
}
